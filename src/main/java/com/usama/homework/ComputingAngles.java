/*Computing Angles of a Triangle*/

package com.usama.homework;

import java.util.Scanner;

public class ComputingAngles {

    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.println("Enter Values!: ");

        System.out.print("x1: ");
        int x1 = Scanner.nextInt();
        System.out.print("Y1: ");
        int y1 = Scanner.nextInt();

        System.out.print("x2: ");
        int x2 = Scanner.nextInt();
        System.out.print("Y2: ");
        int y2 = Scanner.nextByte();

        System.out.print("x3: ");
        int x3 = Scanner.nextInt();
        System.out.print("Y3: ");
        int y3 = Scanner.nextInt();

        double a = Math.sqrt(Math.pow((x2 - x3), 2) + Math.pow((y2 - y3), 2));
        double b = Math.sqrt(Math.pow((x1 - x3), 2) + Math.pow((y1 - y3), 2));
        double c = Math.sqrt(Math.pow((x1 - x2), 2) + Math.pow((y1 - y2), 2));

        double A = Math.acos((Math.pow(b, 2) + Math.pow(c, 2) - Math.pow(a, 2)) / (2 * b * c));
        double B = Math.acos((Math.pow(a, 2) + Math.pow(c, 2) - Math.pow(b, 2)) / (2 * a * c));
        double C = Math.acos((Math.pow(a, 2) + Math.pow(b, 2) - Math.pow(c, 2)) / (2 * a * b));
        
        System.out.println("The three angles are:");
        System.out.println("Angle A: " + Math.round(Math.toDegrees(A))+" Degrees");
        System.out.println("Angle B: " + Math.round(Math.toDegrees(B))+" Degrees");
        System.out.println("Angle C: " + Math.round(Math.toDegrees(C))+" Degrees");

    }
}
/*Too Much Logic!*/