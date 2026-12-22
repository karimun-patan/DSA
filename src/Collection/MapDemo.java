package Collection;

import java.util.HashMap;

public class MapDemo {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			HashMap hm=new HashMap<>();
			hm.put(123,"keerthi");
			hm.put(473,"suresh");
			hm.put(123,"ramesh");
			hm.put("ramesh", 123);
			hm.put("keeerthi",123);
			hm.put("ramesh",473);
			hm.put(null, null);
			hm.put(null, 56);
			hm.put("ramesh", null);
			System.out.println(hm);

		}

	}
