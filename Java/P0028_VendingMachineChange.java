/*
A vending machine receives the price P of a product and an amount of money M as a payment (Both are integers)
Write a program with these conditions:
- if M < P print "Insufficient payment"
- else if M = P print "No change"
- else show the change M - P using as few coins as possible (10, 5, 2, 1)
  print only the coins used from highest to lowest value, each coin's value and how many were used

Example:

Input: P = 37, M = 100
Output:

10 x 6
2 x 1
1 x 1
Total coins: 8

(The change is 63: six of 10, none of 5, one of 2 and one of 1.)

Restrictions:
1 ≤ P ≤ 1000
0 ≤ M ≤ 2000
*/


import java.util.Scanner;

public class P0028_VendingMachineChange
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int[] coins = {10, 5, 2, 1};

        int P = sc.nextInt();
        int M = sc.nextInt();

        if (M < P)
        {System.out.println("Insufficient payment");}
        else if (M == P)
        {System.out.println("No change");}
        else 
        {
            int res = M - P;
            int ncoins = 0;
            int[] quantity = new int[coins.length];
            for (int i = 0; i < coins.length; i++)
            {
                if (res >= coins[i])
                {
                    quantity[i] = res / coins[i];
                    ncoins += quantity[i];
                    res = res % coins[i];
                }
            }
            
            for (int j = 0; j < coins.length; j++)
            {
                if (quantity[j] != 0)
                {
                    System.out.println(coins[j] + " x " + quantity[j]);
                }

            }
            System.out.println("Total coins: " + ncoins);
        }

        sc.close();
        
    }
}