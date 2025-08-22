
import java.util.*;

public class TreeSetDemo2 
{
	public static void main(String[] args) 
	{
		TreeSet<Product> set=new TreeSet<Product>();
		set.add(new Product("BBB",400));
		set.add(new Product("AAA",700));
		set.add(new Product("DDD",1200));
		set.add(new Product("EEE",200));
		set.add(new Product("CCC",900));
		for(Product p:set)
		{
			System.out.println(p);
		}
	}
}
