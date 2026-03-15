public class Main5 {

    public static void main(String[] args) {

        Certification c = new Certification(1, "Java Course", "2024");

        StudentAuto s = new StudentAuto(101, "Harsha", "Male", c);

        s.display();
    }
}