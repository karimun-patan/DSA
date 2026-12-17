package Exceptions;

public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		int arr[]=new int[5];
		arr[5]=90/0;
		String s=null;
		System.out.println(s.length());
		int val=Integer.parseInt(s);
		int index=s.charAt(14);
		Object obj="hell";
		Integer data=(Integer)obj;
		System.out.println("no errors:"+val+" "+index+" "+data+" "+s);
	}catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("array is out of bound");
	}catch(NumberFormatException e) {
		System.out.println("can not convert string to number");
	}catch(NullPointerException e) {
		System.out.println("can not find length of to null");
	
	}catch(ClassCastException e) {
		System.out.println("cant typecast the object");
	}
	catch(StringIndexOutOfBoundsException e) {
		System.out.println("String is out of bound exception");
	}
		catch(Exception e) {
			System.out.println("main Exception");
			System.out.println(e.getStackTrace());
		}
		System.out.println("remainf code");

	}

}
