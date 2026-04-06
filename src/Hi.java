public class Hi {
    public static int sum(int x,int y) {
        //강타입 언어 / 약타입 언어
        //여러줄 주석은 다음과 같이 쓴다.
        //
        /*

         */
        return x+y;
    }

    static void main() {
        System.out.println(sum(12,32));
        int num=10; // 정수 리터럴
        //string name = "장성호"; //문자열 리터럴
        char c = 'a'; // 문자 리터럴
        System.out.println(num*2);

    }
}
