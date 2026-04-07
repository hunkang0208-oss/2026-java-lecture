package ch02;

import java.util.Scanner;

public class IfTest02 {
    static void main() {
        //변수 2개 year score 둘다 int로 한다.
        // socre가 60점 이상이면 pass
        // 이때 4학년 이상은 70점 이상히면 합격
        Scanner scanner = new Scanner(System.in);
        System.out.println("학년을 입력하세요.");
        int year = scanner.nextInt();
        int score = 50;
        if (year >= 4) {
            if (score>=70) {
                System.out.println("pass");
            } else {
                System.out.println("fail");
            }
        } else {
            if (score>=60) {
                System.out.println("pass");
            } else {
                System.out.println("fail");
            }
        }

        }

    }