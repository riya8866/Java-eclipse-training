
import java.util.*;

public class LinkedHashSetDemo 
{
	public static void main(String[] args) 
	{
		HashSet<String> set=new LinkedHashSet<String>();
		set.add("Manoj");
		set.add("Kapil");
		set.add("David");
		set.add("Hemant");
		set.add("Kuldeep");
		set.add("Rakesh");
		System.out.println(set);
	}
}
