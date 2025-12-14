package cond;

public class CondEx3 {
    static void main(String[] args) {

        int dollor = 10;

        if(dollor<0){
            System.out.println("잘못된 금액입니다.");
        }else if (dollor == 0){
            System.out.println("환전할 금액이 없습니다.");
        }else if (dollor > 0){
            int Exch = dollor * 1300;
            System.out.println("환전 금액은" + Exch + "입니다.");
        }

    }
}
