/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.viva2question2;

/**
 *
 * @author nivee
 */
import java.util.Scanner;

public class VIVA2QUESTION1{

    public static void sortDimensions(int[] dimensions) {
        int temp;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < i; j++) {
                if (dimensions[j] > dimensions[i]) {
                    temp = dimensions[i];
                    dimensions[i] = dimensions[j];
                    dimensions[j] = temp;
                }
            }
        }
    }

    public static boolean canFit(int[] parcel, int[] locker) {
        for (int i = 0; i < 3; i++) {
            if (parcel[i] > locker[i]) {
                return false;

            }

        }

        return true;
    }

    public static int assignLocker(int[] parcel, int[] available) {
        boolean fit;
        int fit_in_alllockers = 0;

        int[][] locker = {{10, 20, 30}, {20, 30, 40}, {30, 40, 50}};

        for (int i = 0; i < 3; i++) {
            //
            fit = canFit(parcel, locker[i]);

            if (fit == true && available[i] > 0) {
                available[i]--;
                return i;
            }
            if (fit == false) {
                fit_in_alllockers++;
            }

            if (fit_in_alllockers == 3) {
                return -1;
            }

        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num_parcel, repeat = 1, dimension_counter = 0, counter = 0, availability = 0, checker = 0, skip = 0, dimension_validity = 0, locker_vacancy = 0, m = 0, n = 0;
        String Dimension;
        String num_lockers;
        int locker_count = 0;
        boolean t = true, condition = true, large = true;

        int[] dimensions = {-5, -5, -5};
        int[][] parcel;
        int[] available = {1, 1, 1};
        int[] assigned;

        while (condition) {
            available[0] = 1;
            available[1] = 1;
            available[2] = 1;
            System.out.print("Enter available lockers (Small Medium Large): ");
            num_lockers = input.nextLine();
            num_lockers = num_lockers.trim() + " ";
            locker_count = 0;
            m = 0;

            for (int i = 0; i < num_lockers.length(); i++) {

                if (num_lockers.charAt(i) == ' ') {
                    if (m >= 3) {
                        System.out.println("Please enter exactly three locker quantities.");
                        condition = true;
                        break;
                    }
                    if (locker_count == 0) {
                        System.out.println("Please use one space between values.");
                        condition = true;
                        break;

                    }

                    if (locker_count == 1) {
                        available[m++] = num_lockers.charAt(i - 1) - '0';
                        condition = false;
                    }

                    if (locker_count == 2) {
                        available[m++] = (num_lockers.charAt(i - 2) - '0') * 10 + (num_lockers.charAt(i - 1) - '0');
                        condition = false;
                    }

                    locker_count = 0;
                } else {
                    locker_count++;
                }
                if (m > 3) {
                    System.out.println("Please enter exactly three locker quantities: Small, Medium, and Large.");
                    condition = true;
                    break;

                }
                if (m > 0) {
                    n = m - 1;
                }
                if (available[n] <= 20 && num_lockers.charAt(i) != '-') {

                } else {
                    System.out.println("Locker quantities must be between 0 and 20.");
                    condition = true;
                    break;
                }

            }
            if (!condition && m != 3) {
                System.out.println("Please enter exactly three locker quantities.");
                condition = true;
            }

        }
        m = 0;

        do {
            System.out.print("Enter number of parcels: ");
            num_parcel = input.nextInt();
            input.nextLine();

            if (num_parcel >= 1 && num_parcel <= 20) {

            } else {
                System.out.println("Invalid number. Please enter a value from 1 to 20.");
            }

        } while (num_parcel < 1 || num_parcel > 20);

        parcel = new int[num_parcel][3];
        assigned = new int[num_parcel];
        boolean[] fitsLarge = new boolean[num_parcel];

        for (int i = 0; i < num_parcel; i++) {
            assigned[i] = -2;
        }

        redo:
        while (repeat <= num_parcel) {
            m = 0;
            counter = 0;

            dimensions[0] = -5;
            dimensions[1] = -5;
            dimensions[2] = -5;

            System.out.print("Parcel " + repeat + " dimensions: ");
            Dimension = input.nextLine() + " ";
            if (Dimension.trim().length() == 0) {
                System.out.println("Dimensions cannot be empty.");
                continue redo;
            }

            Dimension = Dimension.trim() + " ";
            if (Dimension.length() == 0) {
                break redo;
            }
            for (int i = 0; i < Dimension.length(); i++) {

                if (Dimension.charAt(i) == ' ') {
                    if (m >= 3) {
                        System.out.println("Please enter exactly three dimensions.");
                        continue redo;
                    }
                    if (counter == 0) {
                        System.out.println("Please use one space between values.");
                        continue redo;
                    }

                    if (counter == 1) {
                        dimensions[m++] = Dimension.charAt(i - 1) - '0';
                    }

                    if (counter == 2) {
                        dimensions[m++] = (Dimension.charAt(i - 2) - '0') * 10 + (Dimension.charAt(i - 1) - '0');

                    }

                    if (counter == 3) {
                        dimensions[m++] = (Dimension.charAt(i - 3) - '0') * 100 + (Dimension.charAt(i - 2) - '0') * 10 + (Dimension.charAt(i - 1) - '0');

                    }
                    counter = 0;
                } else {
                    counter++;
                }
                if (m > 3) {
                    System.out.println("Please enter exactly three dimensions.");
                    continue redo;
                }
            }

            if (m != 3) {
                System.out.println("Enter exactly three dimensions.");
                continue redo;
            }

            for (int check = 0; check < 3; check++) {
                if (dimensions[check] < 1
                        || dimensions[check] > 100) {
                    System.out.println(
                            "Dimensions must be between 1 and 100.");
                    continue redo;
                }
            }

            

            sortDimensions(dimensions);
            
            large = dimensions[0] <= 30
                    && dimensions[1] <= 40
                    && dimensions[2] <= 50;

            fitsLarge[repeat - 1] = large;

            parcel[repeat - 1] = dimensions;

            assigned[repeat - 1] = assignLocker(parcel[repeat - 1], available);
            repeat++;
        }

        for (int i = 0; i < num_parcel; i++) {
            if (assigned[i] == 0) {
                System.out.print("Parcel " + (i + 1) + ": Small locker assigned.\n");
            }
            if (assigned[i] == 1) {
                System.out.print("Parcel " + (i + 1) + ": Medium locker assigned.\n");
            }
            if (assigned[i] == 2) {
                System.out.print("Parcel " + (i + 1) + ": Large locker assigned.\n");
            }
            if (assigned[i] == -1) {
                if (fitsLarge[i]) {
                    System.out.print("Parcel " + (i + 1) + ": No suitable locker available.\n");
                } else {
                    System.out.print("Parcel " + (i + 1) + ": Parcel exceeds all locker sizes.\n");
                }
            }
        }
        System.out.print("\nRemaining lockers:\n");

        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                System.out.println("Small: " + available[i]);
            }
            if (i == 1) {
                System.out.println("Medium: " + available[i]);
            }
            if (i == 2) {
                System.out.println("Large: " + available[i]);
            }

        }

    }

}

