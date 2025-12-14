package scanner.ex;

import java.util.Scanner;

public class ScannerEx2 {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("숫자를 입력하세요3");
        int number = scanner.nextInt();

        if(number % 2  == 0){
            System.out.println("입력한 숫자는" + number +"은 짝수 입니다.");
        }else{
            System.out.println("입력한 숫자는" + number +"은 홀수 입니다.");
        }
    }
}
