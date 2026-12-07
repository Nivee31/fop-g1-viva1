/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.viva2question2;

/**
 *
 * @author nivee
 */import java.util.Scanner;
public class VIVA2QUESTION3 {

    public static void main(String[] args) {
         int n = brightness.length;
        int[] scores = new int[n];
        for (int i = 0; i < n; i++) {
            int previous = (i - 1 + n) % n;
            int next = (i + 1) % n;
            scores[i] = brightness[previous]
                      + brightness[i]
                      + brightness[next];
        }
        return scores;
    }
 
    // Method 2: Find the darkest light
    public static int findDarkestLight(int[] scores) {
        int minIndex = 0;
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] < scores[minIndex]) {
                minIndex = i;
            }
        }
        return minIndex;
    }
 
    // Method 3: Find the longest faulty sequence
    public static int longestFaultyRun(int[] brightness) {
        int n = brightness.length;
        int currentRun = 0;
        int maxRun = 0;
        for (int i = 0; i < 2 * n; i++) {
            int index = i % n;
            if (brightness[index] == 0) {
                currentRun++;
                if (currentRun > maxRun) {
                    maxRun = currentRun;
                }
                if (maxRun == n) {
                    break;
                }
            } else {
                currentRun = 0;
            }
        }
        return maxRun;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 1. Input number of lights
        System.out.print("Enter number of lights: ");
        int n = sc.nextInt();
        while (n < 3 || n > 20) {
            System.out.print("Invalid number. Enter again: ");
            n = sc.nextInt();
        }
        // 2. Input brightness readings
        int[] brightness = new int[n];
        System.out.print("Enter brightness readings: ");
        for (int i = 0; i < n; i++) {
            brightness[i] = sc.nextInt();
            while (brightness[i] < 0 || brightness[i] > 100) {
                System.out.print("Invalid brightness for Light "
                                 + (i + 1) + ". Enter again: ");
                brightness[i] = sc.nextInt();
            }
        }
        // 3. Call the three methods
        int[] scores = calculateScores(brightness);
        int minIndex = findDarkestLight(scores);
        int longestRun = longestFaultyRun(brightness);
        // 4. Display results
        System.out.print("Neighbourhood scores: ");
        for (int i = 0; i < n; i++) {
            System.out.print(scores[i] + " ");
        }
        System.out.println();
        System.out.println("Darkest neighbourhood: Light "
                           + (minIndex + 1));
        System.out.println("Lowest score: " + scores[minIndex]);
        System.out.println("Longest faulty sequence: " + longestRun);
        sc.close();
    }
}


