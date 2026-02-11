package List;

import java.util.List;
import java.util.Iterator;

public class Main {
	public static void main(String[] args) {
		WorldDetails wd = new WorldDetails();
		List<List<List<String>>> world = wd.getDetails();
		Iterator<List<List<String>>> itr = world.iterator();

		while (itr.hasNext()) {
			List<List<String>> countryData = itr.next();
			System.out.println(countryData);

			Iterator<List<String>> itr2 = countryData.iterator();
			while (itr2.hasNext()) {
				List<String> stateData = itr2.next();

				Iterator<String> itr3 = stateData.iterator();
				while (itr3.hasNext()) {
					System.out.println(itr3.next());
				}
			}
		}

	}
}
