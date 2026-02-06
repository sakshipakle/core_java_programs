package inheritance;

class SearchService
{
	public void search(String name)
	{
		System.out.println("searching by name : " +name);
	}
	public void search(int id)
	{
		System.out.println("searching by ID : " +id);
	}
	public void search(String name, String city)
	{
		System.out.println("searching by name and city : " +name +" "+city);
	}
}

public class ExampleMethodOverLoading {

	public static void main(String[] args) {
		SearchService s =new SearchService();
		s.search("T-shirt");
		s.search(1000);
		s.search("Tab", "Pune");

	}

}
