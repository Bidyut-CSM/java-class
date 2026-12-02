interface Calculatorfunctionality{
    float divide(float a, float b);
    int divide(int a, int b) throws Exception;
}
class Calculator implements Calculatorfunctionality {
    public float divide(float a, float b) throws ArithmeticException {
        return a/b;
    }
    public int divide(int a, int b) throws Exception {
        try {
            return a/b;
        }catch (Exception e){
            throw new Exception(e.getMessage());
        }
    }
}
public class Javaclass47 {
    public static void main(String[] args) {
        System.out.println("Java Class 47. try catch in Java");
        Calculator claculator = new Calculator();
        int v1 =10;
        int v2=5;
        float value=0;
        try {
            value = claculator.divide(v1,v2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally{
            System.out.println("finally");
        }
        System.out.println("value is :"+value);
    }
}
