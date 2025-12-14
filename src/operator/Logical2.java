package operator;

public class Logical2 {
    static void main(String[] args) {
        int a = 15;
        //a는 10 보다 크고 20 보다 작다
        boolean result = a > 10 && a < 20; //(a > 10) && (a < 20)
        System.out.println("result = " + result);

    }

}
