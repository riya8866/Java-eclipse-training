import java.util.*;

public class App3 
{
	public static void main(String[] args) 
	{
		Stack<String> list=new Stack<String>();
		list.push("AAA");
		list.push("BBB");
		list.push("CCC");
		list.push("DDD");
		list.push("EEE");
		int x=list.size();
		for(int i=0;i<x;i++)
		{
			list.pop();
		}
		System.out.println(list);
	}
}


