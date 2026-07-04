package week1;

import java.util.Scanner;

public class EISNAIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int day = sc.nextInt();
        int night = sc.nextInt();
        int height = sc.nextInt();
        
        int days = (int) Math.ceil((double)(height - day) / (day - night)) + 1;
        System.out.println(days);
        
    }

}
