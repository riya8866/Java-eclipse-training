import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

//bufferreader-->character stream-->reading through tray called bufferreader in one go
//still it is reading character by character
public class BufferR {
    public static void main(String[] args) throws FileNotFoundException, IOException{
        Reader r=new FileReader("Test.java");
        BufferedReader br=new BufferedReader(r);
        int count=0;
        int data=br.read();
        while(data!= -1)
        {
            count++;
            System.out.println((char)data);
            data=br.read();
        }

        br.close();

    }
}
