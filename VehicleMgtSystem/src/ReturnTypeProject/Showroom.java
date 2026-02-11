package ReturnTypeProject;

public class Showroom {
	public static void main(String[] args) {
		System.out.println("--Single Car Detail");
		Company c = new Company();
		Vehicle cmp = c.addDetails();
		System.out.println("  Registration No. = " + cmp.registrationNumber + "\n" + "  Model Name = " + cmp.modelName
				+ "\n" + "  Colour = " + cmp.colour);
		System.out.println("---Multiple Car Details");
		AllCarDetails acd = c.getAllDetails();
		System.out.println("  Registration No. = " + acd.Aditya.registrationNumber + "\n" + "  Model Name = "
				+ acd.Aditya.modelName + "\n" + "  Colour = " + acd.Aditya.colour);
		System.out.println("  Registration No. = " + acd.Sarde.registrationNumber + "\n" + "  Model Name = "
				+ acd.Sarde.modelName + "\n" + "  Colour = " + acd.Sarde.colour);
		System.out.println("  Registration No. = " + acd.Vivek.registrationNumber + "\n" + "  Model Name = "
				+ acd.Vivek.modelName + "\n" + "  Colour = " + acd.Vivek.colour);

	}

}
