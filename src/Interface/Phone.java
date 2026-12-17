package Interface;

interface camera{
	void capture();
}

interface message{
	void message1(long num,String msg);
}
interface call{
	void calling(long num);
}
public class Phone implements camera,message,call{


@Override
public void calling(long num) {
	System.out.println("Enter number :"+num);
	System.out.println("Calling the person");
	
}

@Override
public void message1(long num,String msg) {
	System.out.println("Enter number :"+num);
	System.out.println("message :"+msg);
	System.out.println("message sent successfully");
	
	
}

@Override
public void capture() {
	System.out.println("capturing pictures by clicking button");
	
}


	public static void main(String[] args) {
		Phone p=new Phone();
		System.out.println("----calling-------");
		p.calling(904847782);
		System.out.println("------take photos------");
		p.capture();
		System.out.println("-------sending message-----");
		p.message1(768987933,"Hii");
		
		
	       



}
}
