public class Certification {

    int id;
    String name;
    String date;

    Certification(int id, String name, String date) {
        this.id = id;
        this.name = name;
        this.date = date;
    }

    void display() {
        System.out.println("Certification: " + id + " " + name + " " + date);
    }
}