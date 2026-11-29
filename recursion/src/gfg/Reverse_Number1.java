package gfg;

import java.util.Scanner;

public class Reverse_Number1 {
    static int rev = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int num = sc.nextInt();
         reverser(num,0);

    }
    public static void reverser(int n,int r){
           if (n==0){
               System.out.println(r);
               return;
           }
           reverser(n/10,r*10+n%10);
    }
}
