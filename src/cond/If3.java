package cond;

public class If3 {
    static void main(String[] args) {
        int age = 14;
        if (age >= 0 && age <= 7) {
            System.out.println("유치원생입니다.");
        } else if (age >= 8 && age <= 13) {
            System.out.println("초등학생 입니다.");
        }
    }
}
