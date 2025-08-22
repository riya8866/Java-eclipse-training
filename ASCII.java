import java.util.Scanner;
import java.io.*;
//read mode   -->byte stream

public class ASCII {
    public static void main(String[] args) throws FileNotFoundException, IOException
    {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter fileName");
        String fileName=scanner.next();

        InputStream is = new FileInputStream(fileName);
        int data=is.read();

        while (data!=-1) {
            System.out.print((char)data);
            data=is.read();
        }
        is.close();
    }
}
