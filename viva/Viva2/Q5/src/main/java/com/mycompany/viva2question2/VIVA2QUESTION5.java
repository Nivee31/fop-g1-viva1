/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.viva2question2;

/**
 *
 * @author nivee
 */
import java.util.Scanner;
public class VIVA2QUESTION5 {

    public static void main(String[] args) {
           Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter rows and seats per row: ");
        
        int rows;
        do {
            if (scan.hasNextInt()){
                rows = scan.nextInt();
            } else {
                rows = 0;
                scan.next();
            }
            if (rows < 1 || rows > 5){
                System.out.println("Error: Rows must be between 1-5. Re-enter: ");
            }
        } while (rows < 1 || rows > 5);
        
        int columns;
        do {
            if (scan.hasNextInt()){
                columns = scan.nextInt();
            } else {
                columns = 0;
                scan.next();
            }
            if (columns < 3 || columns > 10){
                System.out.println("Error: Columns must be between 3-10. Re-enter: ");
            }
        } while (columns < 3 || columns > 10);
        
        int[][] seats = new int [rows][columns];
        
        for (int r = 0; r < rows; r++){
            System.out.print("Enter row " + (r + 1) + ": ");
            
            for (int c = 0; c < columns; c++){
                int seating;
                do{
                    if (scan.hasNextInt()){
                        seating = scan.nextInt();
                    } else {
                        seating = -1;
                        scan.next();
                    }
                    if (seating < 0 || seating > 1){
                        System.out.println("Error: Seats must be 0 or 1. Re-enter seat " + (c + 1) + ": ");
                    }
                } while (seating < 0 || seating > 1);
                seats[r][c] = seating;
            }
        }
        
        System.out.print("Enter number of booking requests: ");
        int requests;
        do {
            if (scan.hasNextInt()){
                requests = scan.nextInt();
            } else {
                requests = 0;
                scan.next();
            }
            if (requests < 1 || requests > 10){
                System.out.println("Error: Number of requests must be between 1-10. Re-enter: ");
            }
        } while (requests < 1 || requests > 10);
        
        int[] groupSize = new int [requests];
        for (int i = 0; i < requests; i++){
            System.out.print("Request " + (i + 1) + " group size: ");
            int size;
            do{
                if (scan.hasNextInt()){
                    size = scan.nextInt();
                } else {
                    size = 0;
                    scan.next();
                }
                if (size < 1 || size > columns){
                    System.out.println("Error: Group size must be between 1-" + columns + ". Re-enter: ");
                }
            } while (size < 1 || size > columns);
            groupSize[i] = size;
        }
        
        System.out.println();
        
        for (int i = 0; i < requests; i++){
            System.out.println("Request " + (i + 1) + ": ");
            
            if (!bookGroup(seats, groupSize[i])){
                System.out.println("Booking was unsuccessful.");
            }
            displaySeats(seats);
            System.out.println();
        }
        
            }
    
    public static int findConsecutiveSeats(int[]row, int groupSize){
        
        int run = 0;
        for (int i = 0; i < row.length; i++){
            if (row[i] == 0){
                run++;
                if (run == groupSize){
                    return i - groupSize + 1;
                }
            } else {
                run = 0;
            }
        }
        return -1;
    }
    
    public static boolean bookGroup(int[][] seats, int groupSize){
        
        for (int r = 0; r < seats.length; r++){
            int startIndex = findConsecutiveSeats(seats[r], groupSize);
            
            if (startIndex != -1){
                for (int c = startIndex; c < startIndex + groupSize; c++){
                    seats[r][c] = 1;
                }
                System.out.println("Booked Row " + (r + 1) + ", Seats " + (startIndex + 1) + "-" + (startIndex + groupSize) + ".");
                return true;
            }
        }
        return false;
    }
    
    public static void displaySeats(int[][]seats){
        for (int r = 0; r < seats.length; r++){
            String displayRow = "";
            
            for (int c = 0; c < seats[r].length; c++){
                displayRow += seats[r][c];
                if (c < seats[r].length - 1){
                    displayRow += " ";
                }
            }
            System.out.println(displayRow);
        }
    }
        }

