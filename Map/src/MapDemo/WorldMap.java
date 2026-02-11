package MapDemo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WorldMap {
	public static Map<String, List<String>> getCountry1() {
		List<String> mh = new ArrayList<String>();
		mh.add("pune");
		mh.add("mumbai");

		List<String> karnataka = new ArrayList<String>();
		karnataka.add("bangluru");
		karnataka.add("udupi");

		Map<String, List<String>> india = new HashMap<String, List<String>>();
		india.put("Maharashtra", mh);
		india.put("Karnataka", karnataka);
		return india;
	}

	public static Map<String, List<String>> getCountry2() {
		List<String> california = new ArrayList<String>();
		california.add("Los Angeles");
		california.add("San Francisco");

		List<String> texas = new ArrayList<String>();
		texas.add("Austin");
		texas.add("Houston");

		Map<String, List<String>> usa = new HashMap<String, List<String>>();
		usa.put("California", california);
		usa.put("Texas", texas);
		return usa;
	}

}
