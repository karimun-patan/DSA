package ArrayListAndVector;

import java.util.ArrayList;

public class ArrList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        	ArrayList al=new ArrayList();
		//	Vector al=new Vector();
			System.out.println("Intital size:"+al.size());
	//		System.out.println("Inital capacity :"+al.capacity());
			al.add(new Integer(89));
			al.add(null);
			al.add("keerthi");
			al.add("keerthi");
			al.add("keerthi");
			al.add('h');
			al.add(true);
			al.add(345.89);
			
		//	System.out.println(al);
			al.add("keerthi");
			al.add('h');
			System.out.println(al.size());
			al.add(true);
		    al.add(345.89);
		    
			System.out.println(al.size());
		    System.out.println(al.contains("keerthi suresh"));
		    System.out.println(al.isEmpty());
		//    System.out.println(al.remove('h'));
		    System.out.println(al);
		    System.out.println(al.set(2, "karimun"));
		    System.out.println(al);
		    
		    ArrayList al1=new ArrayList();
		    al.add(null);
			al.add("keerthi");
			al.add("keerthi");
			al.add("keerthi");
			al.add('h');
			al.add(56);
			al.add("Hii");
			al.add(true);
			al.add(al1);
			System.out.println();
			al.addAll(al1);
			System.out.println(al);
			al.retainAll(al1);
			System.out.println(al);
			//al.removeAll(al1);
			System.out.println(al);
			
		
		  ArrayList al2=new ArrayList();
		  for(int i=1;i<10;i++) {
			  al2.add(i);
		  }
		 System.out.println("even Numbers");
		 for(int j=0;j<al2.size();j++) {
			 if((int)al2.get(j)%2==0) {
				 System.out.println(al2.get(j));
			 }
			 }
		 System.out.println("Odd Number");
		 for(int i=0;i<al2.size();i++) {
			 if((int)al2.get(i)%2!=0) {
				 System.out.println(al2.get(i));
			 }
		 }
		// for(Object num:al2) {
			 
		//	 Integer a=(Integer)num;
			// if(a%2==0) {
				// System.out.println(a);
			// }
		// }
		  }
		    

	}


