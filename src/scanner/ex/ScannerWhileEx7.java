package scanner.ex;

import java.util.Scanner;

public class ScannerWhileEx7 {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while(true){
                System.out.println("상품의 가격을 입력하세요.(-1을 입력하면 종료)");
                int itemPrice = input.nextInt();

                if(itemPrice == -1){
                    System.out.println("프로그램을 종료합니다.");
                    break;
                }

                System.out.println("구매 수량을 입력하세요.(-1을 입력하면 종료)");
                int itemQuantity = input.nextInt();

                int totalCost = itemPrice * itemQuantity;

                System.out.println("총 비용 : " +  totalCost);

        }
    }
}
