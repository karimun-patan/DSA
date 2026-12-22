package Collection;


import java.util.ArrayList;
import java.util.HashSet;

public class convert1 {
public static void main(String[] args) {
	ArrayList<Integer> ar=new ArrayList<>();
	for(int i=0;i<=10;i++) {
		ar.add(i);
	}
	ar.add(-1);
	ar.add(-4);
	ar.add(-10);
	System.out.println(ar);
	HashSet<Integer> hs=new HashSet<>(ar);
	System.out.println(hs);
}
}