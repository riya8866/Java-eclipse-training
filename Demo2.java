import java.util.Scanner;
import java.io.*;

//file handling using stream --->character stream
//write mode

public class Demo2 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the filename:");
        String fileName=scanner.next();

        try{
           Writer w = new FileWriter(fileName);
           System.out.println("Enter Data");
           String data=scanner.nextLine();
           data=scanner.nextLine();
           w.write(data);
           w.close();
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
