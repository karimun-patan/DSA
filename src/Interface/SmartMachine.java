package Interface;

interface Print{
	void printing();
}
interface scan{
	void scanning();
}
interface Fax{
	void sendMessage();
}
public class SmartMachine implements Print,scan,Fax {

	@Override
	public void sendMessage() {
		System.out.println("fax send message");
		
	}

	@Override
	public void scanning() {
	System.out.println("scanning");
		
	}

	@Override
	public void printing() {
		System.out.println("printing");
	}

	

	public static void main(String[] args) {
		SmartMachine s=new SmartMachine();
		s.scanning();
		s.sendMessage();
		s.printing();

	}

}
