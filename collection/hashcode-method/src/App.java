public class App 
{
	public static void main(String[] args) 
	{
		MyString s1=new MyString("CETPA");
		MyString s2=new MyString("CETPA");
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		String s3=new String("CETPA");
		String s4=new String("CETPA");
		System.out.println(s3.hashCode());
		System.out.println(s4.hashCode());
	}
}
