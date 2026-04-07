package ch02;

import java.util.Scanner;

public class ItTest001 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("학년을 입력하세요.");
        int score = 75;
        switch (score/10) {
            case  10:
            case  9:
                System.out.println("Aa");
                break;
            case 8 :
                System.out.println("B");
                break;
            case 7 :
                System.out.println("C");
                break;
            case 6 :
                System.out.println("D");
                break;
            default:
                System.out.println("F");
                break;
        }
        int month = 3;
        String name = "month";
        switch (month) {
            case 12:
            case 1:
            case 2:
                System.out.println("겨울");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("봄");
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                System.out.println("여름");
                break;
            case 10:
            case 11:
                System.out.println("가을");
                break;
        }
    }
}
