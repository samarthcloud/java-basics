public class Emp {
    byte a = 127; // Instance variable

    void get() {
        System.out.println("Inside get() method");
    }

    public static void main(String[] args) {
        float f = 20100.10203f;
        double d = 20100.102030;
        char ch = 'A';
        boolean b = true;

        Emp e = new Emp(); // 'Emp' class ka object
        System.out.println("value of f box.." + f);
        System.out.println("value of D box..." + d);
        System.out.println("value of ch box..." + ch);
        System.out.println("value of a box..." + e.a); 
        System.out.println("value of b box..." + b);

        e.get();
    }
}