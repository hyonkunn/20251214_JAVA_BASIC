package array;

public class ArrayRef1 {
    static void main(String[] args) {

       int[]  students;
       students = new int[5];

        //변수 값 대입
        students[0] = 90;
        students[1] = 90;
        students[2] = 90;
        students[3] = 90;
        students[4] = 90;


        //변수 값 사용
        System.out.println("학샏1 점수 : " + students[0]);
        System.out.println("학샏2 점수 : " +  students[1]);
        System.out.println("학샏3 점수 : " + students[2]);
        System.out.println("학샏4 점수 : " + students[3]);
        System.out.println("학샏5 점수 : " + students[4]);

    }
}
