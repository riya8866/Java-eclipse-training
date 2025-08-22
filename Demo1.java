import java.util.Scanner;
import java.io.*;

//file handling using stream --->byte stream
//write mode

public class Demo1 {

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the filename:");
        String fileName=scanner.next();

        try{
           // OutputStream os =new FileOutputStream("demo.txt");
           // OutputStream os =new FileOutputStream("demo.txt"); can use absolute path with double backword slash
           // OutputStream os =new FileOutputStream("demo.txt");   can use absolute path with single forward slash
           OutputStream os = new FileOutputStream(fileName);
           System.out.println("Enter Data");
           String data=scanner.nextLine();
           data=scanner.nextLine();
           byte arr[]=data.getBytes();
           os.write(arr);
           os.close();
           System.out.println("save data");
        }
        catch(FileNotFoundException e){
            System.err.println(e);
        }
        catch(IOException e){
            System.err.println(e);
        }


    }
}
