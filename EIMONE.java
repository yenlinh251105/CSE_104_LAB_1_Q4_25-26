package week1;

import java.util.Scanner;

public class EIMONE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 20, 10, 5, 1 };
        int n = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            int left = n / arr[i];
            if (left > 0) {
                System.out.println(arr[i] + " " + left);
            }
            n %= arr[i];

        }
    }
}
