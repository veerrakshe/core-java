
public class College {
	public void addStudentdetails() {
		Student s=  new Student();
       s.sid = 10;
       s.sname = "Veer";
       s.address = "PIMPRI-CHINCHWAD";
       University u = new University();
        u.displaySingleDetail(s);
	}
	public void allStudentDetails() {
		AllStudent all = new AllStudent();
		all.Aditya.sid = 11;
		all.Aditya.sname = "Aditya";
		all.Aditya.address = "Pantanagar";

		all.Aniket.sid = 12;
		all.Aniket.sname = "Aniket";
		all.Aniket.address = "Pusad";

		all.Tejas.sid = 13;
		all.Tejas.sname = "Tejas";
		all.Tejas.address = "Nagpur";
		University u = new University();
		u.displayAllDetails(all);
	}
}
