import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class App9 
{
	public static void main(String[] args) 
	{
		Collection<String> c1=new ArrayList<String>();
		c1.add("Amit");
		c1.add("Manoj");
		c1.add("Rakesh");
		Iterator<String> itr=c1.iterator();
		
		while(itr.hasNext())
		{
			String str=itr.next();
			//System.out.println(str);
			itr.remove();
		}
		System.out.println(c1.isEmpty());
	}
}
