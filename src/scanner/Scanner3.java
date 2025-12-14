package scanner;

import java.util.Scanner;

public class Scanner3 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("숫자1");
        int num1 = scanner.nextInt();

        System.out.println("숫자2");
        int num2 = scanner.nextInt();

        if(num1 > num2){
            System.out.println("더 큰 숫자는" + num1 +"입니다.");
        } else if(num1<num2){
            System.out.println("더 큰 숫자는" + num2 +"입니다.");
        }else {
            System.out.println("둘의 숫자는 같습니다.");
        }
    }
}
