package loops;

public class FibonacciSeries {

	public static void main(String[] args) {
		int no1=0, no2=1, sum=0;
		for(int i=2; i<=10; i++)
		{
			sum =no1+no2;
			no1=no2;
			no2=sum;
			System.out.println(sum+" ");
		}
	}

}
