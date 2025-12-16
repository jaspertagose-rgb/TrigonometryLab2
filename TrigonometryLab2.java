/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trigonometrylab2;
import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author LENOVO
 */
public class TrigonometryLab2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Lab Activity 2 ---");
            System.out.println("1. Problem 1: Trig Calculator");
            System.out.println("2. Problem 2: Quadrant Detector");
            System.out.println("3. Problem 3: Right Triangle Solver");
            System.out.println("4. Problem 4: Identity Verifier");
            System.out.println("5. Problem 5: Wave Analyzer");
            System.out.println("0. Exit");
            System.out.print("Select a problem: ");

            int choice = input.nextInt();

            if (choice == 1) {
                
                System.out.print("Enter angle in degrees: ");
                double deg = input.nextDouble();
                double rad = toRadians(deg);

                System.out.println("1. Sine");
                System.out.println("2. Cosine");
                System.out.println("3. Tangent");
                System.out.println("4. All");
                int func = input.nextInt();

                if (func == 1) {
                    System.out.println("Sin: " + sin(rad));
                } else if (func == 2) {
                    System.out.println("Cos: " + cos(rad));
                } else if (func == 3) {
                    double check = deg % 360;
                    if (check < 0) check += 360;
                    
                    if (abs(check - 90) < 1 || abs(check - 270) < 1) {
                        System.out.println("Warning: Tangent is undefined near 90 or 270.");
                    } else {
                        System.out.println("Tan: " + tan(rad));
                    }
                } else if (func == 4) {
                    System.out.println("Sin: " + sin(rad));
                    System.out.println("Cos: " + cos(rad));
                    
                    double check = deg % 360;
                    if (check < 0) check += 360;
                    
                    if (abs(check - 90) < 1 || abs(check - 270) < 1) {
                        System.out.println("Tan: Undefined/Error");
                    } else {
                        System.out.println("Tan: " + tan(rad));
                    }
                }

            } else if (choice == 2) {
                
                System.out.print("Enter angle: ");
                double angle = input.nextDouble();
                double norm = angle % 360;
                if (norm < 0) norm += 360;

                System.out.println("Angle is: " + norm);

                if (norm == 0 || norm == 360) {
                    System.out.println("Positive X-Axis");
                } else if (norm == 90) {
                    System.out.println("Positive Y-Axis");
                } else if (norm == 180) {
                    System.out.println("Negative X-Axis");
                } else if (norm == 270) {
                    System.out.println("Negative Y-Axis");
                } else if (norm > 0 && norm < 90) {
                    System.out.println("Quadrant I (All +)");
                } else if (norm > 90 && norm < 180) {
                    System.out.println("Quadrant II (Sin +)");
                } else if (norm > 180 && norm < 270) {
                    System.out.println("Quadrant III (Tan +)");
                } else {
                    System.out.println("Quadrant IV (Cos +)");
                }

            } else if (choice == 3) {
                
                System.out.println("1. Two Sides");
                System.out.println("2. One Side and Angle");
                int type = input.nextInt();

                if (type == 1) {
                    System.out.print("Side 1: ");
                    double s1 = input.nextDouble();
                    System.out.print("Side 2: ");
                    double s2 = input.nextDouble();
                    System.out.print("1. Both legs OR 2. Leg and Hypotenuse? ");
                    int sides = input.nextInt();

                    double a, b, c, A, B;

                    if (sides == 1) {
                        a = s1;
                        b = s2;
                        c = sqrt(a*a + b*b);
                        A = toDegrees(atan(a/b));
                        B = 90 - A;
                    } else {
                        double hyp = max(s1, s2);
                        double leg = min(s1, s2);
                        a = leg;
                        c = hyp;
                        b = sqrt(c*c - a*a);
                        A = toDegrees(asin(a/c));
                        B = 90 - A;
                    }
                    System.out.println("Sides: " + a + ", " + b + ", " + c);
                    System.out.println("Angles: " + A + ", " + B + ", 90.0");
                    System.out.println("Area: " + (0.5 * a * b));

                } else if (type == 2) {
                    System.out.print("Side: ");
                    double s = input.nextDouble();
                    System.out.print("Angle: ");
                    double ang = input.nextDouble();

                    if (ang >= 90) {
                        System.out.println("Angle must be < 90");
                    } else {
                        System.out.print("Side is 1.Adj 2.Opp 3.Hyp? ");
                        int rel = input.nextInt();
                        double a = 0, b = 0, c = 0;
                        
                        if (rel == 1) { 
                            b = s; 
                            a = b * tan(toRadians(ang)); 
                            c = b / cos(toRadians(ang)); 
                        } else if (rel == 2) { 
                            a = s; 
                            b = a / tan(toRadians(ang)); 
                            c = a / sin(toRadians(ang)); 
                        } else if (rel == 3) { 
                            c = s; 
                            a = c * sin(toRadians(ang)); 
                            b = c * cos(toRadians(ang)); 
                        }
                        System.out.println("Sides: " + a + ", " + b + ", " + c);
                        System.out.println("Angles: " + ang + ", " + (90-ang) + ", 90.0");
                        System.out.println("Area: " + (0.5 * a * b));
                    }
                }

            } else if (choice == 4) {
                
                System.out.print("Enter angle: ");
                double d = input.nextDouble();
                double r = toRadians(d);
                double tol = 0.00001;

                double eq1 = pow(sin(r), 2) + pow(cos(r), 2);
                if (abs(eq1 - 1.0) < tol) {
                    System.out.println("sin^2 + cos^2 = 1 : Correct");
                } else {
                    System.out.println("sin^2 + cos^2 = 1 : Incorrect");
                }

                if (abs(cos(r)) > tol) {
                    double check1 = 1 + pow(tan(r), 2);
                    double check2 = pow(1/cos(r), 2);
                    if (abs(check1 - check2) < tol) {
                        System.out.println("1 + tan^2 = sec^2 : Correct");
                    } else {
                        System.out.println("1 + tan^2 = sec^2 : Incorrect");
                    }
                } else {
                    System.out.println("1 + tan^2 = sec^2 : Undefined (cos is 0)");
                }

                double left = sin(2*r);
                double right = 2 * sin(r) * cos(r);
                if (abs(left - right) < tol) {
                    System.out.println("sin(2x) = 2sinx*cosx : Correct");
                } else {
                    System.out.println("sin(2x) = 2sinx*cosx : Incorrect");
                }

            } else if (choice == 5) {
                
                System.out.print("Amplitude: ");
                double A = input.nextDouble();
                System.out.print("Frequency: ");
                double f = input.nextDouble();
                System.out.print("Phase: ");
                double p = input.nextDouble();
                System.out.print("Time: ");
                double t = input.nextDouble();

                double omega = 2 * PI * f;
                double val = A * sin(omega * t + toRadians(p));
                
                System.out.println("Value at time t: " + val);

                double normVal = val / A;
                
                if (abs(normVal - 1) < 0.01) {
                    System.out.println("Wave is at PEAK");
                } else if (abs(normVal + 1) < 0.01) {
                    System.out.println("Wave is at TROUGH");
                } else if (abs(normVal) < 0.01) {
                    System.out.println("Wave is at ZERO");
                } else {
                    System.out.println("Wave is in between");
                }

                double T = 1.0/f;
                System.out.println("Next peak is roughly in " + T + " seconds range");

            } else if (choice == 0) {
                running = false;
            } else {
                System.out.println("Invalid input");
            }
        }
        input.close();
    }
}