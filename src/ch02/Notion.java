package ch02;

import java.util.Scanner;

public class Notion {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("원화를 입력하세요.");
        int won = scanner.nextInt();
        double dollar = won / 1500.0;
        //Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int ten = number / 10;
        int one = number % 10;
        if (ten == one) {
            System.out.println("Yes! 10의 자리와 1의 자리가 같습니다.");
        } else {
            System.out.println("No! 10의 자리와 1의 자리가 다릅니다.");
        }
        System.out.print("금액을 입력하시오 >> ");
        int money = scanner.nextInt();
        System.out.println("오만 원권 " + (money / 50000) + "매");
        money %= 50000;
        System.out.println("만 원권 " + (money / 10000) + "매");
        money %= 10000;
        System.out.println("천 원권 " + (money / 1000) + "매");
        money %= 1000;
        System.out.println("500원 동전 " + (money / 500) + "개");
        money %= 500;
        System.out.println("100원 동전 " + (money / 100) + "개");
        money %= 100;
        System.out.println("50원 동전 " + (money / 50) + "개");
        money %= 50;
        System.out.println("10원 동전 " + (money / 10) + "개");
        money %= 10;
        System.out.println("1원 동전 " + money + "개");

    }

}