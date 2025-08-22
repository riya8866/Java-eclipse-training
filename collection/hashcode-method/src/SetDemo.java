import java.util.HashSet;

public class SetDemo 
{
	public static void main(String[] args) 
	{
		HashSet<MyString> set1=new HashSet<MyString>();
		set1.add(new MyString("AAA"));
		set1.add(new MyString("BBB"));
		set1.add(new MyString("AAA"));
		HashSet<String> set2=new HashSet<String>();
		set2.add(new String("AAA"));
		set2.add(new String("BBB"));
		set2.add(new String("AAA"));
		System.out.println(set1);
		System.out.println(set2);
	}
}
