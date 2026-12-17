package Exceptions;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			int arr[]=new int[4];
			   arr[3]=89;
			   int val=90/10;
		}
		catch(ArithmeticException e) {
			System.out.println("dont enter denominator as zero");
			
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("array is out of bound");
		} catch(Exception e) {
			System.out.println("error :"+e.getMessage());
		}
		finally {
			System.out.println("to closed connections");
		}
		System.out.println("remaining 1000 lines of code..");

	}

}
