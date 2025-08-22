import java.util.ArrayList;
import java.util.Collection;

public class App 
{
	public static void main(String[] args) 
	{
		Collection<String> c1=new ArrayList<String>();
		Collection<Integer> c2=new ArrayList<Integer>();
		c1.add("Amit");
		c1.add("Manoj");
		c2.add(90);
		c2.add(50);
		System.out.println(c1);
		System.out.println(c2);
		
	}
}
