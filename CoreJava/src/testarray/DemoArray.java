package testarray;

class Product
{
	int id;
	String name;
	float price;
	public Product(int id, String name, float price)
	{
		this.id=id;
		this.name=name;
		this.price=price;
	}
	
	public void show()
	{
		System.out.println("Product id : "+id);
		System.out.println("Product name : "+name);
		System.out.println("Product price : "+price);
		System.out.println();
	}
}

public class DemoArray {

	public static void main(String[] args) {
		/*Product p = new Product(111, "watch", 5000);
		p.show();*/

		// datatype varname[] ={};
		
		// datatype varname[] = new datatype[size];
		// inta[]= new int[3];
		// a[0]=12;
		// a[1]=10;
		
		Product p[]	= new Product[5];
		p[0] = new Product(111, "watch", 5000);
		p[1] = new Product(222, "Smart watch", 3000);
		p[2] = new Product(333, "Laptop", 5000);
		p[3] = new Product(444, "iPhone", 50000);
		p[4] = new Product(555, "tab", 10000);
		
		p[0].show();
		p[3].show();
		
		for(Product pr :p)
		{
			pr.show();
		}
	}

}
