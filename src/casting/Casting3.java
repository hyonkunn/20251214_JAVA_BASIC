package casting;

public class Casting3 {
    static void main(String[] args) {

        long maxIntValue = 2147483647; //인트 최고값
        long maxIntOver = 2147483647L; //int 최가값 + 1(초과)
        int intValue = 0;

        intValue = (int)2147483647; //형변환
        System.out.println("maxIntValue casting =" + intValue);

        intValue = (int) 2147483649L;
        System.out.println("maxIntOver casting = " + intValue);
    }
}
