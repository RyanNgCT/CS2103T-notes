import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FilesClassDemo {
	public static void main(String[] args) throws IOException {
		Files.copy(Paths.get("temp/lines.txt"), Paths.get("lines.txt"));
		Files.delete(Paths.get("temp/lines.txt"));
	}
}
