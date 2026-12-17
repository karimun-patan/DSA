package Exceptions;

class DeliveryServiceUnavailableException extends Exception{
	public DeliveryServiceUnavailableException(String msg) {
		super(msg);
	}
}

class Restaurent{
	String restaurentName;
	double deliveryRadius;
	
	public Restaurent(String restaurentName,double deliveryRadius) {
		super();
		this.restaurentName=restaurentName;
		this.deliveryRadius=deliveryRadius;
	
}

public String getRestaurentName() {
		return restaurentName;
	}

	public double getDeliveryRadius() {
		return deliveryRadius;
	}

public void setRestaurentName(String restaurentName) {
		this.restaurentName = restaurentName;
	}

	public void setDeliveryRadius(double deliveryRadius) {
		this.deliveryRadius = deliveryRadius;
	}
}

class Delivery{
	
	public void placeOrder(Restaurent rest,int customerDistance) throws DeliveryServiceUnavailableException {
		System.out.println("Restaurent Name :+"+rest.getRestaurentName());
		System.out.println("customer distance :"+customerDistance +"km");
		System.out.println("Max deliver radius :"+rest.getDeliveryRadius()+"");
		if(customerDistance>rest.getDeliveryRadius()) {
			throw new DeliveryServiceUnavailableException("sorry service is unavailable ");
		}else {
			System.out.println("food delivered successfully");
		}
	}
}

public class FoodApp {

	public static void main(String[] args) {
	   Restaurent obj=new Restaurent("Universal",5.0);
	   Delivery obj1=new Delivery();
	   try {
		   obj1.placeOrder(obj,10);
	   }catch(DeliveryServiceUnavailableException e) {
		   System.out.println("delivery failed "+e.getMessage());
	   }
	   finally {
		   System.out.println("Thank you visit again...");
	   }
	   System.out.println("Application is continues");

	}

}
