import java.util.ArrayList;
import java.util.Collection;

public class App4 
{
	public static void main(String[] args) 
	{
		Collection<String> c1=new ArrayList<String>();
		c1.add("Amit");
		c1.add("Manoj");
		c1.add("Rakesh");
		System.out.println(c1.isEmpty());
		c1.clear();
		System.out.println(c1.isEmpty());
	}
}
