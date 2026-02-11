package MapDemo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Map<String, Map<String, List<String>>> worldMap = new HashMap<String, Map<String, List<String>>>();
		worldMap.put("India", WorldMap.getCountry1());
		worldMap.put("Usa", WorldMap.getCountry2());

		Set<Entry<String, Map<String, List<String>>>> entrySet = worldMap.entrySet();
		Iterator<Entry<String, Map<String, List<String>>>> iterator = entrySet.iterator();
		while (iterator.hasNext()) {
			Entry<String, Map<String, List<String>>> next = iterator.next();
			System.out.println(next.getKey());
			Map<String, List<String>> value = next.getValue();
			Set<Entry<String, List<String>>> entrySet2 = value.entrySet();
			Iterator<Entry<String, List<String>>> iterator2 = entrySet2.iterator();
			while (iterator2.hasNext()) {
				System.out.println(iterator2.next());
			}

		}
	}

}
