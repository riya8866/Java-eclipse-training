import java.util.HashSet;

public class App2 
{
	public static void main(String[] args) 
	{
		HashSet<Product> set=new HashSet<Product>();
		set.add(new Product("AAA",300));
		set.add(new Product("BBB",1200));
		set.add(new Product("AAA",300));
		set.add(new Product("BBB",1200));
		set.add(new Product("CCC",700));
		for(Product p:set)
		{
			System.out.println(p);
		}
	}
}
