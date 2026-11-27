/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

public class RabbitProblem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of months: ");
        int months = input.nextInt();

        if (months <= 0) {
            System.out.println("Enter a positive number of months.");
        } else {

            int first = 1;
            int second = 1;
            int total = 1;

            for (int i = 3; i <= months; i++) {

                total = first + second;

                first = second;
                second = total;
            }

            System.out.println("Number of rabbit pairs: " + total);
        }

        input.close();
    }
}

