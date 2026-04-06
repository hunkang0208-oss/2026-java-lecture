public class CircleArea {
    static double circleArea(double radius){
        final double PI = 3.14;
        //double radius = 3;
        double result = radius * radius * PI;
        return result;
    }
    static void main(String[] args) {
    //circleArea(); //28.26
    System.out.println(circleArea(10));
    }
}
