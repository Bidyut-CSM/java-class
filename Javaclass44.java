class Animalss {
    void sound() {
        System.out.println("Animals makes a sound");
    }
}
class Dogs extends Animalss {
    @Override
    void sound() {
        System.out.println("Dog is barking");
    }
}
public class Javaclass44 {
    public static void main(String[] args) {
        System.out.println("Java Class 44. Method overriding in Java");
        Animalss animal = new Animalss();
        animal.sound();

        Dogs dog = new Dogs();
        dog.sound();
    }
}
