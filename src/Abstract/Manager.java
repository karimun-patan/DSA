package Abstract;

abstract class Employee{
	int empid;
	String empname;
	int empsal;
	
	public Employee(int empid,String empname, int empsal) {
		this.empid=empid;
		this.empname=empname;
		this.empsal=empsal;
	}
	
	public void display() {
		System.out.println("Employee id"+empid);
		System.out.println("Employee name :"+empname);
		System.out.println("Employee salary :"+empsal);
	}
	public abstract void work();
}

class Developer extends Employee{
	
	public Developer(int empid,String empname,int empsal) {
		super(empid,empname,empsal);
	}
	public void work() {
		System.out.println("develop program");
	}
}
class Trainer extends Employee{
	
	public Trainer(int empid,String empname,int empsal) {
		super(empid,empname,empsal);
}
	
	public void work() {
		System.out.println("Training");
	}
}
public class Manager extends Employee {
	
	public Manager(int empid,String empname,int empsal) {
		
		super(empid,empname,empsal);
	}
		
		public void work() {
			System.out.println("Managing");
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Employee emp=new Developer(1,"ram",20000);
		Employee emp1=new Trainer(2,"sairam",20000);
		Employee emp2=new Manager(3,"siva ram",20000);
		
		System.out.println("=======Developer======");
		emp.display();
		emp.work();
		System.out.println("=======Trainer=======");
		emp1.display();
		emp1.work();
		System.out.println("=======Manager=======");
		emp2.display();
		emp2.work();
		
		 

	}

}
