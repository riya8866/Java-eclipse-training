public class Product implements Comparable<Product>
{
	private String name;
	private int price;
	public Product(String name, int price) {
		super();
		this.name = name;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product [name=" + name + ", price=" + price + "]";
	}
	public int compareTo(Product o) 
	{
		//return this.name.compareTo(o.name);
		//return this.price-o.price;
		return o.price-this.price;
	}
	
}
