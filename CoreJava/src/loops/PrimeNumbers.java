package loops;

import java.util.Scanner;

public class PrimeNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		
		System.out.println("Prime number upto" +num);
		int count = 0;
		int no = 0;
		
		for(int j =1; j<=num; j++)
		{
			count=0;
			for(int i=1; i<=j; i++)
			{
				if(j%i==0)
				{
					count++;
					no=i;
				}
			}
			if(count==2)
			{
				System.out.println(no+" ");
			}
		}

	}

}
