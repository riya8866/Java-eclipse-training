public class MyString 
{
	private char[] value;
	public MyString(String str)
	{
		value=str.toCharArray();
	}
	@Override
	public int hashCode()
	{
		System.out.println("Hash code called.");
		return new String(value).hashCode();
	}
	public boolean equals(Object obj)
	{
		System.out.println("Equals method called.");
		MyString ms=(MyString)obj;
		return this.value!=ms.value;
	}
	public String toString()
	{
		return new String(value);
	}
}
