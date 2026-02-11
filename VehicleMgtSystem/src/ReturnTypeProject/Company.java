package ReturnTypeProject;

public class Company {
	public Vehicle addDetails() {
		Vehicle v = new Vehicle();
		v.registrationNumber = 6111;
		v.modelName = "Zest";
		v.colour = "White";
		return v;

	}

	public AllCarDetails getAllDetails() {
		AllCarDetails all = new AllCarDetails();
		all.Aditya.registrationNumber = 0677;
		all.Aditya.modelName = "Nexon";
		all.Aditya.colour = "White";

		all.Sarde.registrationNumber = 872;
		all.Sarde.modelName = "Hunter";
		all.Sarde.colour = "Daper Grey";

		all.Vivek.registrationNumber = 1211;
		all.Vivek.modelName = "Creta";
		all.Vivek.colour = "White";

		return all;
	}
}
