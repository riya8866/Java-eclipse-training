public class Employee {
    public static void main(String[] args) {
        byte a=34;
        byte b=127;
        byte c=(byte)(a+b);
        System.out.println(c);

        char ch = (char)(65535 + 1); // Wraps to 0
        System.out.println((int)ch); // Output: 0
        
        char ch1 = (char)(65535 + 1); 
        System.out.println(ch1);         //character not present on machine

        char ch2 = (char)(65535 + 67); 
        System.out.println(ch2); 

        short x = 32000;
        short y = 1000;
        short z = (short)(x + y); // 33000 exceeds short range
        System.out.println(z);    // Output: -32536
        // System.out.println("Hello from Employee!");
        // String employeeName="Riya Jain";
    }
}