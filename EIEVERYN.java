package week1;

import java.util.Arrays;
import java.util.Scanner;

public class EIEVERYN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int t = sc.nextInt();
        while (t-- > 0) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int[] a = new int[m];
            boolean[] seen = new boolean[n + 1];
            for (int i = 0; i < a.length; i++) {
                int x = sc.nextInt();
                if (x <= n) {
                    seen[x] = true;
                }
            }
            boolean found = true;
            for (int i = 1; i < seen.length; i++) {
                if (!seen[i]) {
                    found = false;
                }
            }
            if (found)
                sb.append("Yes\n");
            else
                sb.append("No\n");
        }
        System.out.println(sb);
    }
}
