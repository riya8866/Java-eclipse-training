import java.util.HashSet;

public class App 
{
	public static void main(String[] args) 
	{
		HashSet<String> set=new HashSet<String>();
		set.add("Amit");
		set.add("Manoj");
		set.add("Amit");
		set.add(null);
		set.add(null);
		set.add("Rakesh");
		set.add("David");
		System.out.println(set);
	}
}
