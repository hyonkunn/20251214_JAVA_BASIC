package scanner.ex;

import java.util.Scanner;

public class ScannerEx4 {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("구구단의 단 수를 입력해주세요");

        int num = input.nextInt();

        for(int i =1; i < 10; i++){
            System.out.println(num + "x" + i + "=" + num*i);
        }
    }
}
