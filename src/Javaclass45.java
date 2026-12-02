class Company {
    Company() {
        System.out.println("Campany constructor");
    }
    String name = "Amazon";
    void total() {
        System.out.println("total shop 100");
    }
}
class Emp extends Company {
    Emp() {
        super();
        System.out.println("employee constructor");
    }
    String name = "bidyut";
    @Override
    void total() {
        System.out.println("total employee 1000");
    }
    void display() {
        System.out.println("Campany name: "+super.name);
        super.total();
        System.out.println("Employee name: "+name);
        total();
    }
}
public class Javaclass45 {
    public static void main(String[] args) {
        System.out.println("Java Class 45. Super keyword in Java");
        Emp d = new Emp();
        d.display();
    }
}
