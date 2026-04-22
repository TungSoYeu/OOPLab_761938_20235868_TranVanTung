package hust.soict.dsai.lab01;

import java.util.Scanner;

public class DaysOfMonth {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        boolean validInput = false;
        
        while (!validInput) {
            System.out.print("Enter a month (name, abbreviation, or number): ");
            String monthInput = keyboard.next();
            
            System.out.print("Enter a full year (e.g. 1999): ");
            int year = keyboard.nextInt();
            
            if (year < 0) {
                System.out.println("Invalid year. Try again.\n");
                continue;
            }
            
            int days = 0;
            boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            
            switch (monthInput) {
                case "1": case "Jan": case "Jan.": case "January":
                case "3": case "Mar": case "Mar.": case "March":
                case "5": case "May": 
                case "7": case "Jul": case "July":
                case "8": case "Aug": case "Aug.": case "August":
                case "10": case "Oct": case "Oct.": case "October":
                case "12": case "Dec": case "Dec.": case "December":
                    days = 31;
                    validInput = true;
                    break;
                case "4": case "Apr": case "Apr.": case "April":
                case "6": case "Jun": case "June":
                case "9": case "Sep": case "Sept.": case "September":
                case "11": case "Nov": case "Nov.": case "November":
                    days = 30;
                    validInput = true;
                    break;
                case "2": case "Feb": case "Feb.": case "February":
                    if (isLeapYear) {
                        days = 29;
                    } else {
                        days = 28;
                    }
                    validInput = true;
                    break;
                default:
                    System.out.println("Invalid month. Try again.\n");
                    break;
            }
            
            if (validInput) {
                System.out.println("Number of days: " + days);
            }
        }
        
        keyboard.close();
    }
}
