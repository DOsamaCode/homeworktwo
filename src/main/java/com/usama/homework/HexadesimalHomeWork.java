/*Problem One Hex!*/

package com.usama.homework;

import java.util.Scanner;


public class HexadesimalHomeWork {

    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        
        System.out.println("Enter a HexaDesimal Value:");
        String Hex= Scanner.next();
        
        int Desimal=Integer.parseInt(Hex, 16);
        System.out.println(Desimal);
             
    }
}
