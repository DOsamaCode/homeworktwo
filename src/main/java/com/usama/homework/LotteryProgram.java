/*Lottery Program two!*//*Lottery Program two!*/

package com.usama.homework;


import java.util.Scanner;

import java.text.NumberFormat;

public class LotteryProgram {

    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        
        System.out.println("Enter Lottery Pick Two Digits:");
        byte Pick = Scanner.nextByte();
        
        double Digits = Math.random() * 100;
        String Currency = NumberFormat.getCurrencyInstance().format(3_000);
        
        if (Pick == Digits) {
            System.out.println("You Win" + Currency);
        } else {
            System.out.println("Sorry, no Match!");
        }
    }
}
