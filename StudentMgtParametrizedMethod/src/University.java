
public class University {
	public void displaySingleDetail(Student s) {
		System.out.println("---SINGLE STUDENT DETAIL---" + "\n");
		System.out.println(
				"-->Roll no. = " + s.sid + "\n" + "-->Name = " + s.sname + "\n" + "-->Address = " + s.address + "\n");

	}

	public void displayAllDetails(AllStudent all) {
		System.out.println("---All STUDENT'S DETAILS" + "\n");
		System.out.println("-->Roll no. = " + all.Aditya.sid + "\n" + "-->Name = " + all.Aditya.sname + "\n"
				+ "-->Address = " + all.Aditya.address + "\n");
		System.out.println("-->Roll no. = " + all.Aniket.sid + "\n" + "-->Name = " + all.Aniket.sname + "\n"
				+ "-->Address = " + all.Aniket.address + "\n");
		System.out.println("-->Roll no. = " + all.Tejas.sid + "\n" + "-->Name = " + all.Tejas.sname + "\n"
				+ "-->Address = " + all.Tejas.address + "\n");

	}

	public static void main(String[] args) {

		College college = new College();
		college.addStudentdetails();
		college.allStudentDetails();
	}

}
