public class MyList 
{
	private String[] arr;
	private int ptr; 
	public MyList()
	{
		arr=new String[3];
		ptr=-1;
	}
	public void add(String str)
	{
		if(ptr>=arr.length-1)
			growArray();
		arr[++ptr]=str;
	}
	private void growArray() 
	{
		System.out.println("Resizing array.");
		String[] narr=new String[arr.length*2];
		for(int i=0;i<arr.length;i++)
		{
			narr[i]=arr[i];
		}
		arr=narr;
	}
	public void showElements()
	{
		for(int i=0;i<=ptr;i++)
		{
			System.out.println(arr[i]);
		}
	}
}
