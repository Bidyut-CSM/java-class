class Client {
    Client getAnimal() {
        System.out.println("Client call");
        return new Client();
    }
}
class Empl extends Client {
    @Override
    Empl getAnimal() {
        System.out.println("Empl call");
        return new Empl();
    }
}
public class Javaclass46 {
    public static void main(String[] args) {
        System.out.println("Java Class 46. Covariant in Java");
        Empl emp = new Empl();
        Client result = emp.getAnimal();
        System.out.println(result);
    }
}
