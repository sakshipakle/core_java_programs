package inheritance;

class User
{
	String name;
	public void login()
	{
		System.out.println(name+" logged in.");
	}
}
interface videoPlayer
{
	public void playVideo(String courseName);
}

class Student extends User implements videoPlayer
{
	public void playVideo(String courseName)
	{
		System.out.println("student is watching : "+courseName);
	}
}

class Teacher extends User implements videoPlayer
{
	public void playVideo(String courseName)
	{
		System.out.println("teacher is reviewing viedio :"+courseName);
	}
}
public class DemoHybrid {

	public static void main(String[] args) {
		Student s= new Student();
		s.name = "Prathamesh";
		s.login();
		s.playVideo("Java oops concept");
		
		Teacher t=new Teacher();
		t.name="Sakshi";
		t.login();
		t.playVideo("Java oops concept review");
		

	}

}
