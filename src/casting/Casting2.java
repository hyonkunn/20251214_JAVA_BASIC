package casting;

public class Casting2 {
    static void main(String[] args) {

        double doubleValue = 1.5;
        int intvalue = 0;

        //intvalue = doubleValue;
        intvalue = (int)doubleValue;//형변환
        System.out.println(intvalue);
        System.out.println((int)10.5);

        System.out.println("doubleValue =" + doubleValue);
    }
}
