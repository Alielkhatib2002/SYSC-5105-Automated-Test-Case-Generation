#!/usr/bin/env bash
# AI declaration: ChatGPT assisted with this replication script.
# Usage: bash run_baseline.sh [baseline|after]
# Requires the project's Gradle wrapper, JDK and Python 3 (standard library only).
set -euo pipefail
export PYTHONIOENCODING=utf-8
cd "$(dirname "${BASH_SOURCE[0]}")"
if command -v python3 >/dev/null 2>&1 && python3 -c 'import sys; assert sys.version_info >= (3,8)' >/dev/null 2>&1; then
  py=(python3)
elif command -v python >/dev/null 2>&1 && python -c 'import sys; assert sys.version_info >= (3,8)' >/dev/null 2>&1; then
  py=(python)
elif command -v py >/dev/null 2>&1 && py -3 -c 'import sys; assert sys.version_info >= (3,8)' >/dev/null 2>&1; then
  py=(py -3)
else
  echo 'Python 3.8+ is required. Install Python and add it to PATH.' >&2; exit 1
fi
exec "${py[@]}" - "$@" <<'PY'
import csv, datetime, gzip, hashlib, itertools, os, pathlib, platform, shutil, statistics, subprocess, sys, time, xml.etree.ElementTree as ET
from collections import Counter
P = pathlib.Path
if len(sys.argv) > 2 or (len(sys.argv) == 2 and sys.argv[1] not in ('baseline', 'after')):
    sys.exit('Usage: bash run_baseline.sh [baseline|after]')
phase = sys.argv[1] if len(sys.argv) == 2 else 'baseline'
root = P.cwd()
if not (root/'gradlew').is_file() or not (root/'build.gradle.kts').is_file():
    sys.exit('Place this script beside gradlew and build.gradle.kts.')
config = (root/'build.gradle.kts').read_text(encoding='utf-8')
if 'pitClass' not in config or 'pitFilter' not in config:
    sys.exit('First apply the pitClass/pitFilter changes to build.gradle.kts; PIT must support both programs.')
out = root/'raw-data'/phase
if out.exists():
    sys.exit(f'{out.relative_to(root)} already exists. Rename or back it up before rerunning; existing evidence will not be overwritten.')
out.mkdir(parents=True)
# Use the Windows wrapper directly on Windows; no shell interpolation of filters.
gradle = ['cmd.exe','/d','/c','gradlew.bat'] if os.name == 'nt' else ['bash','./gradlew']
package = 'org.TestCaseGeneration.cases.'
programs = ('Quadratic','DateHelper')
suites = ('CategoryPartition','Combinatorial','Metamorphic','Combined')
repetitions = 5

def say(s): print(s, flush=True)
def run(args, log):
    log.parent.mkdir(parents=True, exist_ok=True)
    with log.open('wb') as f:
        return subprocess.run(gradle + args, cwd=root, stdout=f, stderr=subprocess.STDOUT).returncode

def capture(args):
    try:
        p = subprocess.run(args, cwd=root, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors='replace')
        return p.stdout.strip()
    except OSError as e: return str(e)

def ziplog(path):
    if path.exists():
        with path.open('rb') as src, gzip.open(str(path)+'.gz','wb') as dest: shutil.copyfileobj(src,dest)
        path.unlink()

def write_csv(path, fields, rows):
    with path.open('w', encoding='utf-8', newline='') as f:
        w=csv.DictWriter(f, fieldnames=fields); w.writeheader(); w.writerows(rows)

def remove(path):
    if path.is_dir(): shutil.rmtree(path)
    elif path.exists(): path.unlink()

def classes(program):
    pkg = package + ('QuadraticTests.' if program=='Quadratic' else 'DataHelperTests.')
    return {s: pkg+program+s+('Tests' if program=='DateHelper' and s!='Metamorphic' else 'Test') for s in suites[:-1]}

# Keep the target program unchanged; capture environment and source fingerprints.
meta = ['# Experiment environment', f'Phase: {phase}', f'Started: {datetime.datetime.now().astimezone().isoformat()}', f'OS: {platform.platform()}', f'CPU: {platform.processor()} / logical CPUs: {os.cpu_count()}', f'Python: {sys.version}', f'JAVA_TOOL_OPTIONS: {os.environ.get("JAVA_TOOL_OPTIONS", "(unset)")}', f'Local timezone: {time.tzname}', f'Locale environment: {os.environ.get("LANG", "(unset)")}', '', 'Java:','\n'.join(x for x in capture(['java','-XshowSettings:properties','-version']).splitlines() if any(k in x for k in ('java.version','java.vendor','java.vm.name','user.language','user.country','user.timezone','file.encoding','os.arch','version \"','Runtime Environment','VM ('))), '', 'Gradle:',capture(gradle+['--version']), '', 'Git commit:',capture(['git','rev-parse','HEAD']), 'Git status:',capture(['git','status','--short']), '', 'Gradle configuration:',config]
if (root/'gradle.properties').exists(): meta += ['','gradle.properties:',(root/'gradle.properties').read_text(errors='replace')]
(out/'environment.txt').write_text('\n'.join(meta)+'\n',encoding='utf-8')
(out/'source-changes.diff').write_text(capture(['git','diff','HEAD','--','src','build.gradle.kts','gradle.properties','gradle/wrapper'])+'\n',encoding='utf-8')
files = sorted([p for p in (root/'src').rglob('*') if p.is_file()] + [p for p in (root/'gradle/wrapper').glob('*') if p.is_file()] + [p for p in [root/'build.gradle.kts',root/'gradle.properties',root/'settings.gradle.kts',root/'gradlew',root/'gradlew.bat',root/'run_baseline.sh'] if p.is_file()])
write_csv(out/'source-manifest.csv',['file','sha256'],[{'file':p.relative_to(root).as_posix(),'sha256':hashlib.sha256(p.read_bytes()).hexdigest()} for p in files])
if run(['testClasses'],out/'compile.log'):
    sys.exit(f'Compilation failed. See {out.relative_to(root)}/compile.log')

runs=[]; results=[]; missed=[]; mutants=[]; cases=[]; warnings=[]
run_fields=['program','technique','run','gradle_exit','tests','passed','failures','errors','skipped','junit_seconds','main_covered','main_total','family_covered','family_total']
result_fields=['program','technique','runs','tests','failures','errors','skipped','failed_gradle_runs','main_branch_percent','family_branch_percent','mean_junit_seconds','sample_sd_seconds','mutants_total','mutants_detected','mutants_killed','mutants_no_coverage','mutants_survived','mutants_timed_out','mutants_other','mutation_score_percent','pit_exit']
miss_fields=['program','technique','run','source_file','line','covered_branches','missed_branches']
mut_fields=['program','technique','class','method','method_descriptor','line','mutator','indexes','status','detected','description','killing_test','classification']
case_fields=['program','technique','test_class','invocation_index','junit_display_name','outcome','failure_message']

def checkpoint():
    write_csv(out/'runs.csv',run_fields,runs)
    write_csv(out/'summary.csv',result_fields,results)
    write_csv(out/'uncovered_branches.csv',miss_fields,missed)
    write_csv(out/'mutants.csv',mut_fields,mutants)
    write_csv(out/'test_invocations.csv',case_fields,cases)

def coverage(xml,program):
    pkg = package.rstrip('.').replace('.','/')
    target = pkg+'/'+program
    r=ET.parse(xml).getroot()
    nodes=[c for c in r.findall('./package/class') if c.get('name')==target or c.get('name','').startswith(target+'$')]
    if not any(c.get('name')==target for c in nodes): raise ValueError('Target class missing in JaCoCo XML: '+target)
    def count(c):
        b=c.find("counter[@type='BRANCH']")
        return (int(b.get('covered')),int(b.get('missed'))+int(b.get('covered'))) if b is not None else (0,0)
    mc,mt=count(next(c for c in nodes if c.get('name')==target))
    fc,ft=map(sum,zip(*(count(c) for c in nodes)))
    if not mt or not ft: raise ValueError('No branch counters for '+program)
    lines=[]
    for p in r.findall('./package'):
        if p.get('name')!=pkg: continue
        for sf in p.findall('sourcefile'):
            if sf.get('name')!=program+'.java': continue
            for ln in sf.findall('line'):
                if int(ln.get('mb','0')): lines.append((sf.get('name'),ln.get('nr'),int(ln.get('cb','0')),int(ln.get('mb','0'))))
    return mc,mt,fc,ft,lines

def read_junit(paths,expected,program,suite,idx):
    counts=Counter(); seen=set(); seconds=0.; n=0
    for p in paths:
        r=ET.parse(p).getroot()
        if r.tag!='testsuite': raise ValueError('Unexpected JUnit XML root: '+r.tag)
        seen.add(r.get('name')); n+=1
        for k in ('tests','failures','errors','skipped'): counts[k]+=int(r.get(k,'0'))
        seconds+=float(r.get('time','0'))
        if idx==1:
            for j,t in enumerate(r.findall('testcase'),1):
                outcome=next((s for s in ('failure','error','skipped') if t.find(s) is not None),'passed')
                element=t.find(outcome)
                cases.append(dict(program=program,technique=suite,test_class=t.get('classname',r.get('name','')),invocation_index=j,junit_display_name=t.get('name',''),outcome=outcome,failure_message=element.get('message','') if element is not None else ''))
    if seen!=expected or not counts['tests']:
        raise ValueError(f'Unexpected JUnit suite selection: expected {sorted(expected)}, got {sorted(seen)}')
    return counts,seconds

def range_value(seq, formatter=str):
    lo,hi=min(seq),max(seq)
    return formatter(lo) if lo==hi else formatter(lo)+'–'+formatter(hi)

def percent(a,b): return 100*a/b if b else 0

for program in programs:
    mapping=classes(program)
    for suite in suites:
        say(f'\n===== {program} | {suite} =====')
        d=out/program/suite; d.mkdir(parents=True)
        selected=set(mapping.values()) if suite=='Combined' else {mapping[suite]}
        pit_filter=(package+('QuadraticTests.Quadratic*Test' if program=='Quadratic' else 'DataHelperTests.DateHelper*Test*')) if suite=='Combined' else mapping[suite]
        # Explicit JUnit selections; same three classes in the combined PIT wildcard.
        test_args=list(itertools.chain.from_iterable(('--tests',x) for x in sorted(selected)))
        group=[]
        for i in range(1,repetitions+1):
            rdir=d/f'run{i}'; (rdir/'junit').mkdir(parents=True)
            for p in ('build/test-results/test','build/jacocoHtml','build/customJacocoReportDir','build/jacoco/test.exec'): remove(root/p)
            rc=run(['cleanTest','test']+test_args,rdir/'gradle.log')
            paths=sorted((root/'build/test-results/test').glob('TEST-*.xml'))
            if not paths: sys.exit(f'No fresh JUnit XML: {rdir}/gradle.log')
            counts,seconds=read_junit(paths,selected,program,suite,i)
            if rc and not (counts['failures'] or counts['errors']):
                sys.exit(f'Gradle failed for a reason other than recorded test failures: {rdir}/gradle.log')
            for p in paths:
                dest=rdir/'junit'/p.name; shutil.copy2(p,dest); ziplog(dest)
            xml=root/'build/customJacocoReportDir/test/jacocoTestReport.xml'
            if not xml.exists() and (root/'build/jacoco/test.exec').exists():
                run(['jacocoTestReport','-x','test'],rdir/'jacoco.log')
            if not xml.exists(): sys.exit(f'No fresh JaCoCo XML: {rdir}/gradle.log')
            mc,mt,fc,ft,lines=coverage(xml,program)
            shutil.copy2(xml,rdir/'jacoco.xml')
            if i==repetitions:
                if (root/'build/jacocoHtml').exists(): shutil.copytree(root/'build/jacocoHtml',d/'jacoco-html')
                c=root/'build/customJacocoReportDir/test/jacocoTestReport.csv'
                if c.exists(): shutil.copy2(c,d/'jacoco.csv')
            for sf,line,cb,mb in lines: missed.append(dict(program=program,technique=suite,run=i,source_file=sf,line=line,covered_branches=cb,missed_branches=mb))
            row=dict(program=program,technique=suite,run=i,gradle_exit=rc,tests=counts['tests'],passed=counts['tests']-counts['failures']-counts['errors']-counts['skipped'],failures=counts['failures'],errors=counts['errors'],skipped=counts['skipped'],junit_seconds=seconds,main_covered=mc,main_total=mt,family_covered=fc,family_total=ft)
            runs.append(row); group.append(row); checkpoint()
            say(f'Run {i}/5: {row["tests"]:,} tests, {row["failures"]} failures, {row["errors"]} errors, {row["skipped"]} skipped | {seconds:.3f} s | branches {fc}/{ft} ({percent(fc,ft):.2f}%) | Gradle exit {rc}')
            ziplog(rdir/'gradle.log')
        say(f'PIT: {program} / {suite} (one mutation experiment; log: {d.relative_to(root)}/pit.log)')
        # Never reuse a previous PIT report; keep targets identical to project settings.
        remove(root/'build/reports/pitest')
        rc=run(['pitest','--rerun-tasks','-PpitClass='+package+program,'-PpitFilter='+pit_filter],d/'pit.log')
        pit=root/'build/reports/pitest'; xml=pit/'mutations.xml'
        row=dict(program=program,technique=suite,runs=len(group),tests=range_value([r['tests'] for r in group]),failures=range_value([r['failures'] for r in group]),errors=range_value([r['errors'] for r in group]),skipped=range_value([r['skipped'] for r in group]),failed_gradle_runs=sum(bool(r['gradle_exit']) for r in group),main_branch_percent=range_value([percent(r['main_covered'],r['main_total']) for r in group],lambda x:f'{x:.2f}'),family_branch_percent=range_value([percent(r['family_covered'],r['family_total']) for r in group],lambda x:f'{x:.2f}'),mean_junit_seconds=f'{statistics.mean(r["junit_seconds"] for r in group):.6f}',sample_sd_seconds=f'{statistics.stdev(r["junit_seconds"] for r in group):.6f}',pit_exit=rc)
        if rc or not xml.exists():
            warnings.append(f'{program}/{suite}: PIT failed or report missing (exit {rc}); inspect pit.log. No mutation score reported.')
            say(warnings[-1])
        else:
            m=ET.parse(xml).getroot().findall('mutation')
            if not m or any(x.findtext('mutatedClass')!=package+program for x in m):
                warnings.append(f'{program}/{suite}: PIT target mismatch or no mutants; no mutation score reported.')
                say(warnings[-1]); row['pit_exit']='invalid report'
            else:
                shutil.copytree(pit,d/'pitest')
                status=Counter(x.get('status','UNKNOWN') for x in m)
                detected=sum(x.get('detected','false')=='true' for x in m)
                row.update(mutants_total=len(m),mutants_detected=detected,mutants_killed=status['KILLED'],mutants_no_coverage=status['NO_COVERAGE'],mutants_survived=status['SURVIVED'],mutants_timed_out=status['TIMED_OUT'],mutants_other=len(m)-sum(status[k] for k in ('KILLED','NO_COVERAGE','SURVIVED','TIMED_OUT')),mutation_score_percent=f'{percent(detected,len(m)):.2f}')
                for x in m:
                    s=x.get('status','UNKNOWN')
                    classification={'NO_COVERAGE':'Not reached','SURVIVED':'Reached but not detected; equivalence not assessed','KILLED':'Killed','TIMED_OUT':'Timed out'}.get(s,'Other PIT status; inspect')
                    mutants.append(dict(program=program,technique=suite,**{'class':x.findtext('mutatedClass','')},method=x.findtext('mutatedMethod',''),method_descriptor=x.findtext('methodDescription',''),line=x.findtext('lineNumber',''),mutator=x.findtext('mutator',''),indexes=';'.join(z.text or '' for z in x.findall('indexes/index')),status=s,detected=x.get('detected',''),description=x.findtext('description',''),killing_test=x.findtext('killingTest',''),classification=classification))
                say(f'PIT: {detected}/{len(m)} detected ({row["mutation_score_percent"]}%), {status["KILLED"]} explicitly killed, {status["NO_COVERAGE"]} not reached')
                if row['mutants_other']: warnings.append(f'{program}/{suite}: other PIT statuses present; inspect mutants.csv.')
            ziplog(d/'pit.log')
        if row['failed_gradle_runs']: warnings.append(f'{program}/{suite}: {row["failed_gradle_runs"]}/5 Gradle test runs failed; PIT may exclude failing tests under skipFailingTests.')
        results.append(row); checkpoint()

# One professor-facing report, plus detailed evidence; all pairwise comparisons.
lines=[f'# {phase.capitalize()} results: Quadratic and DateHelper','', 'Five JUnit runs and one PIT run per program/technique; combined runs select all three technique classes.','', '| Program | Technique | Tests/run | Failures/run | Main branch % | All class-family branch % | Mutation % | Mean ± sample SD (s) |', '|---|---|---:|---:|---:|---:|---:|---:|']
for r in results:
    lines.append(f'| {r["program"]} | {r["technique"]} | {r["tests"]} | {r["failures"]} | {r["main_branch_percent"]} | {r["family_branch_percent"]} | {r.get("mutation_score_percent","N/A")} | {float(r["mean_junit_seconds"]):.3f} ± {float(r["sample_sd_seconds"]):.3f} |')
lines+=['','## Numeric comparisons (second technique minus first)','', '| Program | Comparison | Test count Δ | Main branch Δ (pp) | Family branch Δ (pp) | Mutation Δ (pp) | Mean time Δ (s) |','|---|---|---:|---:|---:|---:|---:|']
def delta(a,b,k):
    try: return f'{float(b[k])-float(a[k]):+.2f}'
    except (KeyError,ValueError): return 'N/A'
for program in programs:
    for a,b in itertools.combinations([r for r in results if r['program']==program],2):
        lines.append(f'| {program} | {b["technique"]} − {a["technique"]} | {delta(a,b,"tests")} | {delta(a,b,"main_branch_percent")} | {delta(a,b,"family_branch_percent")} | {delta(a,b,"mutation_score_percent")} | {delta(a,b,"mean_junit_seconds")} |')
lines+=['','## Measurement definitions','', '- Tests are JUnit invocations, including failed, errored and skipped cases; counts and coverage are ranges if repetitions differ.', '- JUnit time sums XML suite durations, not Gradle or PIT wall-clock time. Sample SD uses n−1; five repetitions per suite.', '- Main-class branch coverage is JaCoCo covered/total branches of the named class. Family coverage includes its nested classes; report both consistently.', '- PIT targets the main class only (matching the existing experiment). Mutation score = detected=true / total mutants; KILLED, NO_COVERAGE, SURVIVED, TIMED_OUT and other statuses are also exported separately. The PIT log provides its displayed score.', '- The project may skip failing tests in PIT; mutation results then describe the passing subset, not all JUnit invocations. See environment.txt and warnings.', '- Clock-dependent inputs and JVM environment can affect reproducibility. No production code or assertions are changed by this script.', '', '## Evidence', '', '- `summary.csv` and `runs.csv`: results and all 40 timing runs.', '- `uncovered_branches.csv`: source lines with missed branch counts (not explanations).', '- `mutants.csv`: mutant identities and outcomes (equivalence requires manual analysis).', '- `test_invocations.csv`: JUnit invocation names and outcomes from run 1; not a full mapping to frames/combinations/relations.', '- Program/suite folders: raw JUnit XML and Gradle logs (gzip-compressed), JaCoCo XML, final HTML coverage report, PIT XML/HTML and logs.', '- `environment.txt`, `source-manifest.csv`, `source-changes.diff`: configuration and source provenance. Commit source separately to reproduce this phase.']
if warnings: lines+=['','## Warnings','']+['- '+w for w in warnings]
(out/'RESULTS.md').write_text('\n'.join(lines)+'\n',encoding='utf-8')
if phase=='after' and (root/'raw-data/baseline/summary.csv').exists():
    with (root/'raw-data/baseline/summary.csv').open(encoding='utf-8',newline='') as f: before={(r['program'],r['technique']):r for r in csv.DictReader(f)}
    fields=['program','technique','metric','before','after','delta']; rows=[]
    for r in results:
        a=before.get((r['program'],r['technique']))
        if not a: continue
        for key in ('tests','main_branch_percent','family_branch_percent','mutation_score_percent','mean_junit_seconds','sample_sd_seconds'):
            rows.append(dict(program=r['program'],technique=r['technique'],metric=key,before=a.get(key,''),after=r.get(key,''),delta=delta(a,r,key)))
    write_csv(out/'before_after.csv',fields,rows)
    with (out/'RESULTS.md').open('a',encoding='utf-8') as f:
        f.write('\n## Before/after comparison (after minus baseline)\n\n| Program | Technique | Metric | Before | After | Change |\n|---|---|---|---:|---:|---:|\n')
        for r in rows: f.write('| '+' | '.join(str(r[k]) for k in fields)+' |\n')
say('\n'+(out/'RESULTS.md').read_text(encoding='utf-8'))
say(f'\nSaved: {out.relative_to(root)}/RESULTS.md')
# A nonzero exit alerts the replicator to failed tests or invalid PIT runs; results are preserved.
sys.exit(1 if warnings else 0)
PY
