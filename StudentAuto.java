public class StudentAuto {

    int id;
    String name;
    String gender;

    Certification cert;

    StudentAuto(int id, String name, String gender, Certification cert) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.cert = cert;
    }

    void display() {
        System.out.println("Student: " + id + " " + name + " " + gender);
        cert.display();
    }
}