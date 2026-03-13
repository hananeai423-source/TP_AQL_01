package TP1;

public class QuadraticEquationCorrection {

    public static double[] solve(double a, double b, double c) {

        if (a == 0) {
            throw new IllegalArgumentException("a must not be zero");
        }

        double delta = (b * b) - (4 * a * c);
        double epsilon = 1e-9;

        if (delta < 0) {
            return null;
        }

        if (Math.abs(delta) < epsilon) {
            return new double[]{-b / (2 * a)};
        }

        return new double[]{
                (-b + Math.sqrt(delta)) / (2 * a),
                (-b - Math.sqrt(delta)) / (2 * a)
        };
    }
}