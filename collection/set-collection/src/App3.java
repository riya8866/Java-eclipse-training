import java.util.HashSet;

public class App3 
{
	public static void main(String[] args) 
	{
		Product p1=new Product("AAA",300);
		Product p2=new Product("BBB",1200);
		Product p3=new Product("CCC",700);
		HashSet<Product> set=new HashSet<Product>();
		set.add(p1);
		set.add(p2);
		set.add(p1);
		set.add(p2);
		set.add(p3);
		for(Product p:set)
		{
			System.out.println(p);
		}
	}
}
