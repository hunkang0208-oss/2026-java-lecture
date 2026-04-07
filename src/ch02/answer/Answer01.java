package ch02.answer;

import java.util.Scanner;

public class Answer01 {
    static void main() {
        System.out.println("원을 입력하면 달러로 바꿔줍니다");
        Scanner scanner = new Scanner(System.in);
        int won = scanner.nextInt();
        double dollar = won/(double)1500;
       // System.out.println(won + "원은 $" + dollar+"입니다.");
        System.out.printf("%d은 $ %f입니다.",won,dollar);
    }
}
