import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        int[] result1 = new int[] { 80, 88, 90 };
        student1.setName("상민");
        student1.setScore(result1);

        Student student2 = new Student();
        int[] result2 = new int[] { 80, 80, 85 };
        student2.setName("수호");
        student2.setScore(result2);
        Student student3 = new Student();
        int[] result3 = new int[] { 40, 50, 45 };
        student3.setName("지호");
        student3.setScore(result3);

        ArrayList<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);


        students.stream()
                .filter(student -> student.getAverage() >= 80)
                .map(student -> student.getName())
                .forEach(name -> System.out.println(name));
    }

}
