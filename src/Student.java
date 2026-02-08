// Student კლასი – მემკვიდრეობით იღებს Person კლასს
public class Student extends Person {
    String courseName;

    // Student კონსტრუქტორი
    public Student(String name, int age, String courseName) {
        super(name, age); // Person კონსტრუქტორის გამოძახება
        this.courseName = courseName;
    }

    // სტუდენტის სრული ინფორმაციის დაბეჭდვა
    public void printStudentInfo() {
        printInfo(); // Person კლასის მეთოდი
        System.out.println("კურსი: " + courseName);
    }

    // main მეთოდი
    public static void main(String[] args) {
        Student student = new Student("გიორგი", 22, "Java");

        student.printStudentInfo();
        student.printStudentInfo();
        student.printStudentInfo();
    }
}

