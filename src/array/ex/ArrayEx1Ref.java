package array.ex;

public class ArrayEx1Ref {
    public static void main(String[] args) {

        int[] students = {50,60,70,80,90};

        int total = 0;
        for(int i  = 0; i < students.length; i++ ){
            total += students[i];
        }

        double average = (double) total / 5;
        System.out.println("점수 총합: " + total);
        System.out.println("점수 평균: " + average);
    }
}