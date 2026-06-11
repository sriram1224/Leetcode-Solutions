package DSACodes;

import java.util.Scanner;

class BinaryToDecimal{
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int power = 1;
        int ans = 0;
        while(n!= 0){
            ans = ans+ ((n%10)*power);
            power *= 2;
            n /= 10;
        }
        System.out.println("Decimal is "+ans);
    }
}