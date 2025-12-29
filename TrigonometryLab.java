package trigonometry;

import static java.lang.Math.*;
import java.util.Scanner;

public class TrigonometryLab {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(
            "1. Trigonometric Function Calculator\n" +
            "2. Angle Quadrant Detector\n" +
            "3. Right Triangle Solver\n" +
            "4. Trigonometric Identity Verifier\n" +
            "5. Wave Properties Analyzer\n\n" +
            "Choose a problem to run:"
        );

        int choice1 = sc.nextInt();

        switch (choice1) {
            case 1 -> trigonometricFunctionCalculator(sc);
            case 2 -> angleQuadrantDetector(sc);
            case 3 -> rightTriangleSolver(sc);
            case 4 -> trigonometricIdentityVerifier(sc);
            case 5 -> wavePropertiesAnalyzer(sc);
            default -> System.out.println("Invalid choice");
        }

        sc.close();
    }

    // Problem 1: Trigonometric Function Calculator
    static void trigonometricFunctionCalculator(Scanner sc) {
        System.out.println("Enter angle in degrees:");
        double angle = sc.nextDouble();
        double rad = toRadians(angle);

        System.out.println("Choose function: 1-Sin  2-Cos  3-Tan  4-All");
        int f = sc.nextInt();

        if (f == 1) {
            System.out.println("sin = " + sin(rad));
        } else if (f == 2) {
            System.out.println("cos = " + cos(rad));
        } else if (f == 3) {
            if (abs(cos(rad)) < 1e-10) {
                System.out.println("Tangent undefined at this angle");
            } else {
                System.out.println("tan = " + tan(rad));
            }
        } else if (f == 4) {
            System.out.println("sin = " + sin(rad));
            System.out.println("cos = " + cos(rad));
            if (abs(cos(rad)) < 1e-10) {
                System.out.println("Tangent undefined at this angle");
            } else {
                System.out.println("tan = " + tan(rad));
            }
        } else {
            System.out.println("Invalid function choice");
        }
    }

    // Problem 2: Angle Quadrant Detector
    static void angleQuadrantDetector(Scanner sc) {
        System.out.println("Enter angle in degrees:");
        double angle = sc.nextDouble();

        angle = angle % 360;
        if (angle < 0) angle += 360;

        if (angle == 0 || angle == 180 || angle == 360) {
            System.out.println("On x-axis: sin=0, cos=±1, tan=0");
        } else if (angle == 90 || angle == 270) {
            System.out.println("On y-axis: sin=±1, cos=0, tan undefined");
        } else if (angle > 0 && angle < 90) {
            System.out.println("Quadrant I: sin+, cos+, tan+");
        } else if (angle > 90 && angle < 180) {
            System.out.println("Quadrant II: sin+, cos-, tan-");
        } else if (angle > 180 && angle < 270) {
            System.out.println("Quadrant III: sin-, cos-, tan+");
        } else {
            System.out.println("Quadrant IV: sin-, cos+, tan-");
        }
    }

    // Problem 3: Right Triangle Solver
    static void rightTriangleSolver(Scanner sc) {
        System.out.println("1. Two sides\n2. One side + one angle\nChoose known elements:");
        int type = sc.nextInt();

        double a = 0, b = 0, c = 0, A = 0, B = 0, C = 90;

        if (type == 1) {
            System.out.println("Enter side a's value:");
            a = sc.nextDouble();
            System.out.println("Enter side b's value:");
            b = sc.nextDouble();

            c = sqrt(a * a + b * b);
            A = toDegrees(atan2(a, b));
            B = 90 - A;

        } else if (type == 2) {
            System.out.println("Enter side a's value:");
            a = sc.nextDouble();
            System.out.println("Enter angle A (<90):");
            A = sc.nextDouble();

            if (A <= 0 || A >= 90) {
                System.out.println("Angle A must be between 0 and 90 degrees.");
                return;
            }

            double radA = toRadians(A);
            c = a / sin(radA);
            b = c * cos(radA);
            B = 90 - A;

        } else {
            System.out.println("Invalid type selection");
            return;
        }

        double area = 0.5 * a * b;

        System.out.println("Sides: a=" + a + ", b=" + b + ", c=" + c);
        System.out.println("Angles: A=" + A + "°, B=" + B + "°, C=90°");
        System.out.println("Area = " + area);
    }

    // Problem 4: Trigonometric Identity Verifier
    static void trigonometricIdentityVerifier(Scanner sc) {
        System.out.println("Enter angle in degrees:");
        double angle = sc.nextDouble();
        double rad = toRadians(angle);

        double s = sin(rad), c = cos(rad), t = tan(rad);

        double lhs1 = s * s + c * c;
        double rhs1 = 1;
        System.out.println("sin² + cos² vs 1: " + lhs1 + " ? " + rhs1);

        if (abs(c) > 1e-10) {
            double lhs2 = 1 + t * t;
            double rhs2 = 1 / (c * c);
            System.out.println("1 + tan² vs sec²: " + lhs2 + " ? " + rhs2);
        } else {
            System.out.println("Identity 2 not valid (cos=0).");
        }

        double lhs3 = sin(2 * rad);
        double rhs3 = 2 * s * c;
        System.out.println("sin(2θ) vs 2sinθcosθ: " + lhs3 + " ? " + rhs3);
    }

    // Problem 5: Wave Properties Analyzer
    static void wavePropertiesAnalyzer(Scanner sc) {
        System.out.println("Enter amplitude:");
        double amplitude = sc.nextDouble();

        System.out.println("Enter frequency:");
        double freq = sc.nextDouble();

        System.out.println("Enter phase shift (degrees):");
        double phaseShift = sc.nextDouble();

        System.out.println("Enter time:");
        double time = sc.nextDouble();

        double radPhi = toRadians(phaseShift);
        double value = amplitude * sin(2 * PI * freq * time + radPhi);

        System.out.println("Wave value at time=" + time + " is " + value);

        if (abs(value - amplitude) < 1e-6) {
            System.out.println("At a peak.");
        } else if (abs(value + amplitude) < 1e-6) {
            System.out.println("At a trough.");
        } else if (abs(value) < 1e-6) {
            System.out.println("At a zero crossing.");
        } else {
            System.out.println("In between.");
        }

        double nextPeakT = (PI / 2 - radPhi) / (2 * PI * freq);
        if (nextPeakT < time) {
            nextPeakT += 1.0 / freq;
        }

        System.out.println("Next peak at t ≈ " + nextPeakT);
    }
}
