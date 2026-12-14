/*
Given two years a and b (a <= b), count how many leap years are between a and b (including them).
Use a function to decide if a year is leap to check

leap years rule:
A year is a leap year if it is divisible by 4, but not divisible by 100
except if it is divisible by 400.

Example:
a = 1896, b = 1904
The leap years between 1896 and 1904 are: 1896 and 1904 (1900 is not a leap year)
*/

import java.util.Scanner;

public class P0027leapyearcounter
{
    
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Getting years a and b
        System.out.print("First Year (a): "); int a = sc.nextInt();
        System.out.print("Second Year (b): "); int b = sc.nextInt();

        // validate leap years
        int leapCount = 0;
        for (int i = a; i <= b; i++)
        {
            if (isleap(i)) {leapCount++;}
        }

        System.out.println(leapCount); // it only requires to show the leap count
        sc.close();
    }

    public static boolean isleap(int i)
    {
        //is a leap year if it is divisible by 4 and not by 100 or else if it is divisible by 100 and by 400
        if ((i % 4 == 0 && i % 100 != 0) || i % 400 == 0) // using i % 100 == 0 again is redundant
            {return true;}
        else {return false;}
    }
} 

/*
In this problem the idea is to compare each year with leap years rules, is necessary to understand why the second part of the condition
we asume "if a year is divisible by 400, is divisible by 100" and use AND, OR conditionals properly.
*/