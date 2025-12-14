package scanner.ex;

import java.util.Scanner;

public class ScannerEx3 {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("음식의 이름을 입력해주세요");
        String foodName = scanner.nextLine();
        System.out.println("음식의 가격을 입력해주세요");
        int foodPrice = scanner.nextInt();
        System.out.println("수량을 입력해주세요");
        int foodQuantity = scanner.nextInt();

        System.out.println("음식 :" + foodName);
        System.out.println("가격 :" + foodPrice);
        System.out.println("수량 :" + foodQuantity);
        System.out.println(foodName + "를" + foodQuantity+"개 주문하셨습니다.");
        System.out.println("총 가격은" + foodPrice * foodQuantity + "입니다." );

    }
}
