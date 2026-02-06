package Encapulation;

import java.util.Scanner;

public class bank 
{
	private double balance;
	
	public void setbalance(double balance)
	{
		if(balance>0)
		{
			this.balance=balance;
		}
		else
		{
			System.out.println("negative balance");
		}
	}
	
	public double getbalance()
	{
		return balance;
	}

	public static void main(String[] args) {
		
		bank b=new bank();
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the balance : ");
		double amount = sc.nextDouble();
		b.setbalance(amount);
		System.out.println("current balance:"+b.getbalance());
	}

}
