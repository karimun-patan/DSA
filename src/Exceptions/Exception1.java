package Exceptions;
import java.util.Scanner;

public class Exception1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int fnum=sc.nextInt();
		System.out.println("Enter Second number");
		int sum=sc.nextInt();
		try {
		int result=fnum/sum;
		System.out.println("result is :"+result);
		}catch(ArithmeticException e) {
			System.out.println("divisible by 0");
		}
		finally {
			System.out.println("");
		}
		System.out.println("remaining 1000 lines of code...");

	}

}
