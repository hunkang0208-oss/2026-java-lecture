public class Operator {
    static void main() {
        //산술 연산 +.-,*,/%
        System.out.println(10+10);
        System.out.println(10-5);
        System.out.println(10*5);
        System.out.println(10/5);
        System.out.println(10%5);
        //
        int time = 5000;//초단위의 숫자를 입력받았을때 몇시간 몇분 몇초인지 알 수 있는 프로그래밍
        int second = time % 60;
        int hour = time / 60 % 60;
        int minute = time / 60 % 60;
        System.out.println(hour+"시간");
        //////////////////////////////////////

        int a = 1;
        int b = 1;
         a = a + 1;
         a +=1;
         a++;
         int c = ++a; //후위 증감 연산자
        System.out.println(a+"==="+c);
        a = a * 3;
        // 비교 연산
        int d = 5;
        int e = 3;
        System.out.println(d > e);
        System.out.println(d < e);
        System.out.println(d >= e);
        System.out.println("A ye Aye");
        System.out.println(d <= e);
        System.out.println(d == e);
        System.out.println(d != e);
        // 논리 연산
        System.out.println(5>3);
        System.out.println(!true); // !는 부정연산
        System.out.println(5>3 || 4>5 ); // or 연산
        System.out.println(5>3 && 4>5 ); // and 연산
        System.out.println(5>3 ^ 4>5 ); // xor 연산 서로 다르면 true

    }
}
