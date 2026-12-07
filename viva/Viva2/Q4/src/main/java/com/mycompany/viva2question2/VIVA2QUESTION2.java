/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.viva2question2;

/**
 *
 * @author nivee
 */import java.util.Scanner;
public class VIVA2QUESTION4 {

   // Method 1: Calculate workshop averages
    public static double[] calculateWorkshopAverages(int[][] ratings) {
        int participants = ratings.length;
        int workshops = ratings[0].length;
        double[] averages = new double[workshops];
        for (int j = 0; j < workshops; j++) {
            int sum = 0;
            for (int i = 0; i < participants; i++) {
                sum += ratings[i][j];
            }
            averages[j] = (double) sum / participants;
        }
        return averages;
    }
 
    // Method 2: Calculate positive percentage
    public static double calculatePositivePercentage(int[][] a, int b) {
        int participants = a.length;
        int count = 0;
        for (int i = 0; i < participants; i++) {
            if (a[i][b] >= 4) {
                count++;
            }
        }
        double percentage = (double) count / participants * 100;
        return percentage;
    }
 
    // Method 3: Find the best workshop
    public static int findBestWorkshop(double[] averages) {
        int maxIndex = 0;
        for (int j = 1; j < averages.length; j++) {
            if (averages[j] > averages[maxIndex]) {
                maxIndex = j;
            }
        }
        return maxIndex;
    }
 
    // Method 4: Find the most satisfied participant
    public static int findMostSatisfiedParticipant(int[][] ratings) {
        int participants = ratings.length;
        int workshops = ratings[0].length;
        double maxAverage = 0;
        int maxIndex = 0;
        for (int i = 0; i < participants; i++) {
            int sum = 0;
            for (int j = 0; j < workshops; j++) {
                sum += ratings[i][j];
            }
            double average = (double) sum / workshops;
            if (average > maxAverage) {
                maxAverage = average;
                maxIndex = i;
            }
        }
        return maxIndex;
    }


    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
        // 1. Input number of participants
        System.out.print("Enter number of participants: ");
        int participants = sc.nextInt();
        while (participants < 2 || participants > 10) {
            System.out.print("Invalid number. Enter again: ");
            participants = sc.nextInt();
        }
        // 2. Input number of workshops
        System.out.print("Enter number of workshops: ");
        int workshops = sc.nextInt();
        while (workshops < 2 || workshops > 5) {
            System.out.print("Invalid number. Enter again: ");
            workshops = sc.nextInt();
        }
        // 3. Create and fill the ratings array
        int[][] ratings = new int[participants][workshops];
        for (int i = 0; i < participants; i++) {
            System.out.print("Participant " + (i + 1) + " ratings: ");
            for (int j = 0; j < workshops; j++) {
                ratings[i][j] = sc.nextInt();
                while (ratings[i][j] < 1 || ratings[i][j] > 5) {
                    System.out.print("Invalid rating. Enter again: ");
                    ratings[i][j] = sc.nextInt();
                }
            }
        }
        // 4. Call methods
        double[] averages = calculateWorkshopAverages(ratings);
        int bestWorkshop = findBestWorkshop(averages);
        int bestParticipant = findMostSatisfiedParticipant(ratings);
        // 5. Display results
        System.out.printf("%-10s%-9s%-14s%s%n",
                "Workshop", "Average", "Positive (%)", "Target");
        for (int j = 0; j < workshops; j++) {
            double percentage = calculatePositivePercentage(ratings, j);
            String target;
            if (percentage >= 75) {
                target = "Achieved";
            } else {
                target = "Not Achieved";
            }
            System.out.printf("%-10d%-9.2f%-14.2f%s%n",
                    j + 1, averages[j], percentage, target);
        }
        System.out.println();
        System.out.println("Best workshop: Workshop "
                + (bestWorkshop + 1));
        System.out.println("Most satisfied participant: Participant "
                + (bestParticipant + 1));
        sc.close();
    }
}
