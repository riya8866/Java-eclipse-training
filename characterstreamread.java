import java.util.Scanner;
import java.io.*;
//read mode   -->character stream

public class characterstreamread {
    public static void main(String[] args)throws FileNotFoundException, IOException
    {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter fileName");
        String fileName=scanner.next();

        Reader is = new FileReader(fileName);
        int data=is.read();

        while (data!=-1) {
            System.out.print((char)data);
            data=is.read();
        }
        is.close();
    }
    
}
