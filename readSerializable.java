import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;

public class readSerializable {
    public static void main(String[] args) throws FileNotFoundException, IOException{
        Employee=emp =new Employee();
        emp.setEmpNo(101);
        emp.setEmpName("Amit");
        emp.setEmpSal(1500.66);

        InputStream is=new FileInputStream("employee.txt");

        ObjectInputStream ois = new ObjectInputStream(os);
        Employee e=(Employee)ois.readObject();
        System.out.println("No is:"+e.getEmpNo());
        System.out.println("Name is:"+e.getEmpName());
        System.out.println("Sal is:"+e.getEmpSal());
        oos.close();
        System.out.println("Save");
    }
}
