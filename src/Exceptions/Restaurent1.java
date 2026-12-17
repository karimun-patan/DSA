package Exceptions;

class InvalidDistanceException  extends Exception{
	public InvalidDistanceException(String message) {
		super(message);
	}
}

class Order{
	
	public static void orderItem(int distance) throws InvalidDistanceException {
		if(distance>5) {
			throw new InvalidDistanceException("Service is unavailable");
		}else {
			System.out.println("Service is available");
		}
	}
}
public class Restaurent1 {

	public static void main(String[] args) {
	  Order obj=new Order();
	  
	  try {
		  System.out.println("Restaurent Name : Universal");
		  obj.orderItem(7);
	  }
	  catch(InvalidDistanceException e) {
		  System.out.println("Order failed "+e.getMessage());
	  }
	  

	}

}
