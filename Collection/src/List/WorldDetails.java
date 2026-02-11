package List;

import java.util.ArrayList;
import java.util.List;

public class WorldDetails {
	public List<List<List<String>>> getDetails() {

		List<String> maharashtra = new ArrayList<String>();
		maharashtra.add("Pune");
		maharashtra.add("Mumbai");

		List<String> gujrat = new ArrayList<String>();
		gujrat.add("Vapi");
		gujrat.add("Surat");

		List<List<String>> india = new ArrayList<List<String>>();
		india.add(gujrat);
		india.add(maharashtra);

		List<String> state1 = new ArrayList<String>();
		state1.add("state1city1");
		state1.add("state1city2");

		List<String> state2 = new ArrayList<String>();
		state2.add("state2city1");
		state2.add("state2city2");

		List<List<String>> usa = new ArrayList<List<String>>();
		usa.add(state1);
		usa.add(state2);

		List<List<List<String>>> world = new ArrayList<List<List<String>>>();
		world.add(india);
		world.add(usa);
		return world;

	}

}
