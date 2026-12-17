package Interface;

interface NotificationService{
	
	public abstract void sendNotification(String cusname,String msg);
}
class smsNotification implements NotificationService{

	@Override
	public void sendNotification(String cusname, String msg) {
		System.out.println("send sms notification ...");
		System.out.println("customer name :"+cusname);
		System.out.println("msg :"+msg);
		System.out.println("sms notification sent successfully...");
		
	}
	
}
class EmailNotification implements NotificationService{

	@Override
		public void sendNotification(String cusname, String msg) {
			System.out.println("send Email notification ...");
			System.out.println("write subject mention cc,bcc");
			System.out.println("customer name :"+cusname);
			System.out.println("msg :"+msg);
			System.out.println("Email notification sent successfully...");
	
		
	}
	
}
class Whatsapp implements NotificationService{

	@Override
	public void sendNotification(String cusname, String msg) {
		System.out.println("send Whatsapp notification ...");
		System.out.println("selectiong contect number along with network");
		System.out.println("customer name :"+cusname);
		System.out.println("msg :"+msg);
		System.out.println("Whatsapp notification sent successfully...");
		
	}
	
}

public class Service {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NotificationService service;
		service=new smsNotification();
		service.sendNotification("keerthi","parcel completed ready to deliver");
		System.out.println("-----------------");
		service=new EmailNotification();
		service.sendNotification("suresh","on travelling transit....");
		System.out.println("-----------------");
		service=new Whatsapp();
		service.sendNotification("ramesh", "ordered delivered");
		
		

	}

}
