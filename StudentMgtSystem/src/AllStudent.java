
public class AllStudent {
	public static void main(String[] args) {
		College v = new College();
		System.out.println("---SINGLE STUDENT DETAIL---" + "\n");
		Student s = v.studentDetail();
		System.out.println(
				"-->Roll no. = " + s.sid + "\n" + "-->Name = " + s.Name + "\n" + "-->Address = " + s.Address + "\n");
		System.out.println("---All STUDENT'S DETAILS" + "\n");
		University u = v.getAllData();
		System.out.println("-->Roll no. = " + u.Aditya.sid + "\n" + "-->Name = " + u.Aditya.Name + "\n"
				+ "-->Address = " + u.Aditya.Address + "\n");
		System.out.println("-->Roll no. = " + u.Aniket.sid + "\n" + "-->Name = " + u.Aniket.Name + "\n"
				+ "-->Address = " + u.Aniket.Address + "\n");
		System.out.println("-->Roll no. = " + u.Tejas.sid + "\n" + "-->Name = " + u.Tejas.Name + "\n" + "-->Address = "
				+ u.Tejas.Address + "\n");
	}

}
