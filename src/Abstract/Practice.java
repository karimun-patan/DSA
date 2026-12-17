package Abstract;

abstract class Hospital{
	int pid;
	String pname;
	String disease;
	public Hospital(int pid, String pname, String disease) {
		this.pid = pid;
		this.pname = pname;
		this.disease = disease;
	}
	public void display() {
		System.out.println("Patient Id:"+pid);
		System.out.println("Patient Name:"+pname);
		System.out.println("Patient disease :"+disease);
		System.out.println("Patient bill :"+bill());
	}
	
	public abstract double bill();
	
	
}
class Inpatient extends Hospital{
	public Inpatient(int pid,String pname,String disease) {
		super(pid,pname,disease);
	}

	@Override
	public double bill() {
		// TODO Auto-generated method stub
		return 30000.0;
	}
}
class Outpatient extends Hospital{
	public Outpatient(int pid,String pname,String disease) {
		super(pid,pname,disease);
	}

	@Override
	public double bill() {
		// TODO Auto-generated method stub
		double othercharges=2000.0;
		double op=300.0;
		return othercharges+op;
	}
}

public class Practice {


	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		
		Hospital h=new Inpatient(1,"ram","fever");
		Hospital h1=new Outpatient(2,"sairam","cold");
		System.out.println("====InPatient====");
		h.display();
		System.out.println("======OutPatient====");
		h1.display();

	}

}
