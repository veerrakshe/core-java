package Interface_Example1;

public class MainOperationFile {
	public static void main(String[] args) {

		System.out.println("---Type Of Operations---");
		FileOperation f1 = new ReadFile();
		f1.TypeOfOpertaion();
		FileOperation f2 = new WriteFile();
		f2.TypeOfOpertaion();
		FileOperation f3 = new DeleteFile();
		f3.TypeOfOpertaion();

	}

}
