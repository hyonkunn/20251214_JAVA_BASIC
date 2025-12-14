package cond;

public class CondEx4 {
    static void main(String[] args) {

        double rating = 7.2;

        if(rating<=9){
            System.out.println("어바웃타임을 추천합니다");
        }
        if(rating<=8){
            System.out.println("토이 스토리를 추천합니다");
        }
        if(rating<=7){
            System.out.println("고질라를 추천합니다.");
        }
    }
}
