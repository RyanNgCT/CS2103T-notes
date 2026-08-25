import java.io.File;

public class FileClassDemo {
	public static void main(String[] args) {
		File f = new File("../README.md");
		System.out.println("Full path: " + f.getAbsolutePath());
		System.out.println("File exists: " + f.exists());
		System.out.println("Is Directory: " + f.isDirectory());
	}
}
