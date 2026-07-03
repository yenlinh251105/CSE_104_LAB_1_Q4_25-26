package week1;

import java.util.Scanner;

public class EIUTHU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();
        int maxOverLap = Math.min(a.length(), b.length());
        int trung = 0;
        for (int i = maxOverLap; i > 0; i--) {
            String suffixA = a.substring(a.length() - i, a.length());
            String preffixB = b.substring(0, i);
            if (suffixA.equals(preffixB)) {
                trung = i;
                break;
            }

        }
        int result = a.length() + b.length() - trung;
        System.out.println(result);
    }
}
