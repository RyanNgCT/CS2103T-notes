import java.io.FileWriter;
import java.io.IOException;

public class FileWritingDemo {
	private static void writeToFile(String filePath, String textToAdd) throws IOException {
		FileWriter fw = new FileWriter(filePath);
		fw.write(textToAdd);
		fw.close();
	}
	
	private static void appendToFile(String filePath, String textToAppend) throws IOException {
	    FileWriter fw = new FileWriter(filePath, true); // create a FileWriter in append mode
	    fw.write(textToAppend);
	    fw.close();
	}
	
	public static void main(String[] args) {
		String f = "temp/lines.txt";
		
		try {
			writeToFile(f, "first line" + System.lineSeparator() + "second line\n");
			appendToFile(f, "third line" + System.lineSeparator() + "fourth line\n");
		}
		catch (IOException e) {
			System.out.println("Something went wrong: " + e.getMessage());
		}
	}
}
