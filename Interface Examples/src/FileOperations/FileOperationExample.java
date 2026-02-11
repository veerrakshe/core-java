package FileOperations;

public class FileOperationExample {
	public static void main(String[] args) {
		WriteFile wf = new WriteFile();
		wf.fileOperation();
		DeleteFile df = new DeleteFile();
		df.fileOperation();
		ReadFile rf = new ReadFile();
		rf.fileOperation();
	}

}
