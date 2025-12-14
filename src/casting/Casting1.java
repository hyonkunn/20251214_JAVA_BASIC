package casting;

public class Casting1 {
    static void main() {

        int intValue = 10;
        long longValue;
        double doubleValue;

        longValue = intValue;
        System.out.println("intValue =" + longValue);

        doubleValue = intValue;
        System.out.println("doubleValue1 =" + doubleValue);

        doubleValue =  20L;
        System.out.println("doubleValue2 =" + doubleValue);
    }
}
