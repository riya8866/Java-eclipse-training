import java.util.ArrayList;
import java.util.Collection;

public class App7 
{
	public static void main(String[] args) 
	{
		Collection<String> c1=new ArrayList<String>();
		c1.add("Amit");
		c1.add("Manoj");
		c1.add("Rakesh");
		Collection<String> c2=new ArrayList<String>();
		c2.add("Suman");
		c2.add("Imran");
		c2.add("Kapil");
		c2.add("David");
		Collection<String> c3=new ArrayList<String>();
		c3.addAll(c1);
		c3.addAll(c2);
		c3.add("AAA");
		c3.add("BBB");
		System.out.println(c3);
		System.out.println(c3.retainAll(c2));
		System.out.println(c3);
	}
}
