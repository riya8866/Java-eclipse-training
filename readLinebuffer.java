import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

//bufferreader-->character stream-->reading through tray called bufferreader in one go
//reading line by line

public class readLinebuffer {
    public static void main(String[] args) throws FileNotFoundException, IOException{
        Reader r=new FileReader("Test.java");
        BufferedReader br=new BufferedReader(r);
        int count=0;
       
        String data=br.readLine();   //-->read line by line

        while(data!= null)
        {
            count++;
            System.out.println(data);
            data=br.readLine();
        }
        System.out.println(count);
        br.close();

    }
}
