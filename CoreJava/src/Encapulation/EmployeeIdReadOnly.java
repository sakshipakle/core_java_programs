package Encapulation;

public class EmployeeIdReadOnly 
{
	String userName;
	int Id;
	
	EmployeeIdReadOnly(String userName, int id)
	{
		this.userName=userName;
		this.Id=Id;
	}
	
	public String getUserName()
	{
		return userName;
	}
	private int getID()
	{
		return Id;
	}

	public static void main(String[] args) {
		EmployeeIdReadOnly e1 = new EmployeeIdReadOnly("Sakshi", 1326);
		System.out.println("User Name is : "+e1.getUserName());
		System.out.println("User Id is : "+e1.getID());

	}

}
