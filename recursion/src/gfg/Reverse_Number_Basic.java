package gfg;

import java.util.Scanner;

public class Reverse_Number_Basic{
    static int rev = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int num = sc.nextInt();
        int result = reverser(num);
        System.out.println(result);
    }
    public static int reverser(int num){
        if (num == 0){
            return rev;
        }
        int digit = num%10;
        rev = rev * 10 +digit;
        int res = num/10;
        return reverser(res);
    }
}
