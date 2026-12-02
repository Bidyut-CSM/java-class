public class Javaclass43 {
    public static void main(String[] args) {
        System.out.println("Java Class 43. Method Overloading in JAVA");
        System.out.println(add(10, 20));
        System.out.println(add(10, 20, 30));
    }
    // Method 1
    static int add(int a, int b) {
        return a + b;
    }

    // Method 2: Different number of parameters
    static int add(int a, int b, int c) {
        return a + b + c;
    }
}