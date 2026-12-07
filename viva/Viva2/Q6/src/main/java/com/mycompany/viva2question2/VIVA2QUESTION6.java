/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.viva2question2;

/**
 *
 * @author nivee
 */
import java.util.Scanner;

public class VIVA2QUESTION6 {

   public static int findClosingBracket(String encoded, int openindex) {
        int final_index = 0;
        String repeat = "";

        for (int i = openindex; i < encoded.length(); i++) {
            if (encoded.charAt(i) == ']') {
                final_index = i;
                break;
            }
        }

        return final_index;

    }

    public static String expandRoute(String encoded) {

        int deepestOpenIndex = 300, depth = 0, previous = 0, closingIndex = 0, repeatCount = 0, remainingBracketCount = 1, expandedGroupIndex = 0, k = 0;
        String expandedGroup = "", originalExpandedGroup = "", rebuiltCommand = "";
        boolean hasBracket = false;

       

        for (int i = 0; i < encoded.length(); i++) {
            boolean letter = encoded.charAt(i) != 'U' && encoded.charAt(i) != 'D' && encoded.charAt(i) != 'R' && encoded.charAt(i) != 'L';
            boolean characters = encoded.charAt(i) != ']' && encoded.charAt(i) != '[' && (encoded.charAt(i) - '0') < 0 && (encoded.charAt(i) - '0') > 9;
            if (letter && characters) {
                return "Invalid command";
            }
            if (encoded.charAt(i) == '[') {
                hasBracket = true;
                break;

            }

        }
        if (!hasBracket) {
            return encoded;
        }

        for (int i = 0; i < encoded.length(); i++) {
            if (encoded.charAt(i) == '[') {
                depth++;
                if (depth > previous) {
                    deepestOpenIndex = i;
                    previous = depth;
                }

            }
            if (encoded.charAt(i) == ']') {
                depth--;
            }
            if (depth > 5) {
                return "Invalid nesting depth!";
            }
            if (depth == 0 && i > deepestOpenIndex) {
                break;
            }
        }

        closingIndex = findClosingBracket(encoded, deepestOpenIndex);

        for (int j = (deepestOpenIndex + 1); j < closingIndex; j++) {
            expandedGroup = expandedGroup + encoded.charAt(j);
        }

        repeatCount = encoded.charAt(deepestOpenIndex - 1) - '0';
        originalExpandedGroup = expandedGroup;
        while (remainingBracketCount < repeatCount) {
            expandedGroup = expandedGroup + originalExpandedGroup;
            remainingBracketCount++;
        }
        int previous_index = closingIndex;
        for (int i = 0; i < ((deepestOpenIndex - 1) + expandedGroup.length() + (encoded.length() - closingIndex - 1)); i++) {
            if (i < (deepestOpenIndex - 1)) {
                rebuiltCommand = rebuiltCommand + encoded.charAt(i);

            } else if (i < ((deepestOpenIndex - 1) + expandedGroup.length())) {
                rebuiltCommand = rebuiltCommand + expandedGroup.charAt(k++);
            } else {
                rebuiltCommand = rebuiltCommand + encoded.charAt(++previous_index);
            }
        }

        for (int i = 0; i < rebuiltCommand.length(); i++) {
            if (rebuiltCommand.charAt(i) == '[') {
                expandedGroupIndex++;
            }

        }

        if (rebuiltCommand.length() > 1000) {
            return "Invalid extended command length";
        }

        if (expandedGroupIndex > 0) {
            return expandRoute(rebuiltCommand);
        } else {
            return rebuiltCommand;
        }

    }

    public static int[] simulateRoute(String route) {
        int finalX = 0, finalY = 0, returnCount = 0;

        for (int i = 0; i < route.length(); i++) {
            if (route.charAt(i) == 'U') {
                finalY++;
            }
            if (route.charAt(i) == 'D') {
                finalY--;
            }
            if (route.charAt(i) == 'L') {
                finalX--;
            }
            if (route.charAt(i) == 'R') {
                finalX++;
            }

            if (finalX == 0 && finalY == 0) {
                returnCount++;
            }
        }

        return new int[]{finalX, finalY, returnCount};

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String command="", instruction;
        boolean breaker=true;
        int[] array = new int[3];

        while(breaker)
        {
        System.out.print("Enter encoded route: ");
        command = input.nextLine();
        if(command.length()>100||command.length()==0)
        {   System.out.print("Enter encoded route (1–100 characters): ");
            breaker=true;
        }
        else
            breaker=false;
        }
        instruction = expandRoute(command);
        System.out.println("\nExpanded route: " + instruction);
        if(instruction.equals("Invalid extended command length"))
            return;
        System.out.println("Total movements: " + instruction.length());
        array = simulateRoute(instruction);

        System.out.println("Final position: (" + array[0] + "," + array[1] + ")");
        System.out.println("Returns to origin: " + array[2]);

    }
}

