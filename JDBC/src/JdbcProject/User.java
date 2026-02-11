package JdbcProject;

public class User {
	private int uid;
	private String uName;
	private String uAddress;
	private int uSalary;
	private int uAge;

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getuName() {
		return uName;
	}

	public void setuName(String uName) {
		this.uName = uName;
	}

	public String getuAddress() {
		return uAddress;
	}

	public void setuAddress(String uAddress) {
		this.uAddress = uAddress;
	}

	public int getuSalary() {
		return uSalary;
	}

	public void setuSalary(int uSalary) {
		this.uSalary = uSalary;
	}

	public int getuAge() {
		return uAge;
	}

	public void setuAge(int uAge) {
		this.uAge = uAge;
	}

	@Override
	public String toString() {
		return "User [uid=" + uid + ", uName=" + uName + ", uAddress=" + uAddress + ", uSalary=" + uSalary + ", uAge="
				+ uAge + "]";
	}

}
