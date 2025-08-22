import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

//to transfer the data with a tray-->bufferedwriter-->character stream

public class Test {
    public static void main(String[] args) throws FileNotFoundException, IOException{
        String data="hello how are you?";

        Writer writer = new FileWriter("demo.txt");

        BufferedWriter bw=new BufferedWriter(writer);//ensuring the data is completely written in bufferwriter
        bw.write(data);
        bw.flush();

        bw.close();
    }
}
