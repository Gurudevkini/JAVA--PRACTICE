package Assingments;

import java.util.Scanner;

public class thirtyeight {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter the Number:");
        int num = sc.nextInt();

        boolean isPalindrome = isPalindrome(num);

        if (isPalindrome) {
            System.out.println("Your number is a palindrome");
        } else {
            System.out.println("Your number is not a palindrome");
        }

        sc.close();
    }

    public static boolean isPalindrome(int num) {
        if (num < 0) return false;   // negative numbers not palindrome
        return num == reverse(num);
    }

    public static int reverse(int num) {
        int newNum = 0;

        while (num > 0) {
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num /= 10;
        }

        return newNum;
    }
}
