package week1;

import java.util.Arrays;
import java.util.Scanner;

public class EIUTRIGLE {
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int n = sc.nextInt();
    int[] a = new int[n];
    for (int i = 0; i < a.length; i++) {
        a[i] = sc.nextInt();
    }
    Arrays.sort(a);
    int k = 0;

    for (int i = 0; i < a.length-2; i++) {
        for (int j = i+1; j < a.length-1; j++) {
            for (int j2 = j+1; j2 < a.length; j2++) {
                if(a[i] + a[j] > a[j2]){
                    k++;
                }
            }
        }
    }
    System.out.println(k);
}
}
