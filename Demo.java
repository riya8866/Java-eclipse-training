import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
       
int arr[]={101,102,103,104,105};
Scanner scanner = new Scanner(System.in);
System.out.println("enter the index no:");
int index= scanner.nextInt();
try{
    System.out.println("Value is:"+arr[index]);
}catch(ArrayIndexOutOfBoundsException e){
    System.out.println(e);
}

System.out.println("all is well");

    }
}
//Exception in thread "main"