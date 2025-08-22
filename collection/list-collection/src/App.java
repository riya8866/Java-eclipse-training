import java.util.LinkedList;

public class App 
{
	public static void main(String[] args) 
	{
		LinkedList<String> list=new LinkedList<String>();
		list.add("Amit");
		list.add("Manoj");
		list.add("Amit");
		list.add(null);
		list.add(null);
		list.add(1,"Rakesh");
		list.add("David");
		System.out.println(list);
	}
}
