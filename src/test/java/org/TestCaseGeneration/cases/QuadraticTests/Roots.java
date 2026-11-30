package org.TestCaseGeneration.cases.QuadraticTests;

/**
 * @author Ali El-Khatib
 * @author Hasan Al-Hasoo
 *
 */
public class Roots {
    Double root1Real;
    Double root1Imaginary;
    Double root2Real;
    Double root2Imaginary;

    public Roots(Double root1Real, Double root1Imaginary, Double root2Real, Double root2Imaginary) {
        this.root1Real = root1Real;
        this.root1Imaginary = root1Imaginary;
        this.root2Real = root2Real;
        this.root2Imaginary = root2Imaginary;
    }


    public Double getRoot1Real() {
        return root1Real;
    }

    public Double getRoot1Imaginary() {
        return root1Imaginary;
    }

    public Double getRoot2Real() {
        return root2Real;
    }

    public Double getRoot2Imaginary() {
        return root2Imaginary;
    }

    public boolean equalsWithTolerance(Roots a) {
        double tolerance = 0.001;

        if (Math.abs(a.getRoot1Real() - this.getRoot1Real()) <= tolerance &&
                Math.abs(a.getRoot1Imaginary() - this.getRoot1Imaginary()) <= tolerance &&
                Math.abs(a.getRoot2Real() - this.getRoot2Real()) <= tolerance &&
                Math.abs(a.getRoot2Imaginary() - this.getRoot2Imaginary()) <= tolerance
        ) {
            return true;
        }

        if (Math.abs(a.getRoot2Real() - this.getRoot1Real()) <= tolerance &&
                Math.abs(a.getRoot2Imaginary() - this.getRoot1Imaginary()) <= tolerance &&
                Math.abs(a.getRoot1Real() - this.getRoot2Real()) <= tolerance &&
                Math.abs(a.getRoot1Imaginary() - this.getRoot2Imaginary()) <= tolerance
        ) {
            return true;
        }

        return false;

    }

    @Override
    public String toString() {
        String val = "\nRoot1: " + root1Real + " " + root1Imaginary +
                "\nRoot2: " + root2Real + " " + root2Imaginary;
        return val;
    }
}
