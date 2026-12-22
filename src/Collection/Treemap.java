package Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class Treemap {

			public static void main(String[] args) {
				// TODO Auto-generated method stub
				HashMap<Integer,String> hm=new HashMap<>();
				hm.put(123,"keerthi");
				hm.put(473,"suresh");
				hm.put(123,"ramesh");
				hm.put(472,"avengers");
				hm.put(838,"wrongturn");
				
//				hm.put("ramesh", 123);
//				hm.put("keeerthi",123);
//				hm.put("ramesh",473);
				hm.put(null, null);
				hm.put(null, "soma");
				System.out.println(hm);
				System.out.println(hm.containsKey(473));
				System.out.println(hm.getOrDefault(472,"sathya"));
				System.out.println(hm.size());

				Set<Entry<Integer,String>> set=hm.entrySet();
				Iterator<Entry<Integer,String>> itr=set.iterator();
				while(itr.hasNext())
				{
					 Entry<Integer, String> finalResult = itr.next();
					 System.out.println(finalResult.getKey() + " = " + finalResult.getValue());
				}
			}

	}