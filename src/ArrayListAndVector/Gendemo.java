package ArrayListAndVector;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Gendemo {

	public static void main(String[] args) {
	    
	ArrayList<Integer> al=new ArrayList();
	al.add(64);
	al.add(04);
	al.add(34);
	al.add(74);
	al.add(94);
	Iterator<Integer> itr=al.iterator();
	System.out.println("After removing ");
	while(itr.hasNext()) {
		
	//	System.out.println(itr.next());
		Integer num=itr.next();
		if(num.equals(34)) {
		  itr.remove();	
		}
	}
	for(Integer in:al) {
		System.out.println(in);
	}
 //ListIterator<Integer> ltr=al.listIterator();
	//while(ltr.hasNext()) {
		//if(ltr.next().equals(64)) {
		//	ltr.set(56);
		//}
	//}
	//for(Integer in:al) {
		//System.out.println(in);
	//}
	System.out.println("Reversing order");
	 ListIterator<Integer> ltr=al.listIterator(al.size());
	while(ltr.hasPrevious()) {
		System.out.println(ltr.previous());
	}
	
	

	}

}
