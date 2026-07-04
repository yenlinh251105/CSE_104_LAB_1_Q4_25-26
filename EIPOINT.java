package week1;

import java.util.Scanner;

public class EIPOINT {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] point = {90, 85, 80, 75, 70, 65, 60, 55, 53, 52, 50, 0};
        String[] grade = {"A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "F"};
        int score = sc.nextInt();
        for (int i = 0; i < point.length; i++){
            if (score >= point[i]){
                System.out.println(grade[i]);
                break;
            }
        }
}
}
