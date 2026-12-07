/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.viva2question2;

/**
 *
 * @author nivee
 */import java.util.Scanner;
public class VIVA2QUESTION2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("1. Compress");
            System.out.println("2. Decompress");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            
            if (scan.hasNextInt()){
                choice = scan.nextInt();
            }  else {
                 choice = 3;
            }
              scan.nextLine();
              
              switch (choice) {
                case 1 -> {
                    System.out.print("Enter message: ");
                    String message = scan.nextLine();
                    if (isValidMessage(message)) {
                        System.out.println("Compressed message: " + compress(message));
                    } else {
                        System.out.println("Invalid message.");
                    }
                }
                case 2 -> {
                    System.out.println("Enter the encoded message: ");
                    String encoded = scan.nextLine();
                    if (isValidEncoded(encoded)) {
                        System.out.println("Decompressed message: " + decompress(encoded));
                    } else {
                        System.out.println("Invalid encoded message.");
                    }
                }
                case 0 -> System.out.println("Program ended.");
                default -> System.out.println("Invalid choice. Please enter 0, 1 or 2.");
            }

            System.out.println();
        } while (choice != 0);
      }
    
    public static String compress(String message){
        String result = "";
        int count = 1;
        int i;
                
        for(i = 1; i <= message.length(); i++){
            if(i < message.length() && message.charAt(i) == message.charAt(i-1)){
                count++;
            }else{
                result += message.charAt(i-1)+ "" + count;
                count = 1;
               }
            }
        return result;
    }
    

    public static boolean isValidEncoded(String encoded) {
       if (encoded.length() < 1 || encoded.length()>100){
           return false;
       } 
        int i = 0;
        while (i < encoded.length()){
            char letter = encoded.charAt(i);
            if (letter < 'A' || letter > 'Z'){
                return false;
            }
            i++;
            
            int digits = 0;
            while (i < encoded.length() && encoded.charAt(i)>= '0' && encoded.charAt(i) <= '9'){
                if (digits == 0 && encoded.charAt(i) == '0'){
                    return false;
            }
                digits++;
                i++;
        }
            if (digits < 1 || digits > 2){
                return false;
            }
        }
        return true;
    }
    
    public static String decompress(String encoded){
        String result = "";
        int i = 0;
        
        while (i < encoded.length()){
            char letter = encoded.charAt(i);
            i++;
            
            int count = 0;
            while(i < encoded.length() && encoded.charAt(i) >= '0' && encoded.charAt(i) <= '9'){
                count = count * 10 + Character.getNumericValue(encoded.charAt(i));
                i++; 
            }
            
            for (int j = 0; j < count; j++){
                result += letter;
            }   
        }
        return result;
    }
    
    public static boolean isValidMessage(String message) {
        if (message.length() < 1 || message.length() > 99) {
            return false;
        }
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            if (!(Character.isUpperCase(c) && c >= 'A' && c <= 'Z')) {
                return false;
            }
        }
        return true;
    }
    }
