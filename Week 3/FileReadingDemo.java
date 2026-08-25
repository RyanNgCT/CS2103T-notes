import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReadingDemo {
	private static void printFileContents(String filePath) throws FileNotFoundException {
		File f = new File(filePath);
		Scanner s = new Scanner(f);
		while(s.hasNext()) {
			System.out.println(s.nextLine());
		}
	}
	
	public static void main(String[] args) {
		try {
			printFileContents("../README.md");
		}
		catch (FileNotFoundException e) {
			System.out.println("File not found!");
		}
	}
}
