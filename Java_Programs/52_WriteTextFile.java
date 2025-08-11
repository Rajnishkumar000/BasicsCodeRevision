import java.nio.file.*;
import java.io.IOException;
public class WriteTextFile {
    public static void main(String[] args) throws IOException {
        Files.writeString(Paths.get("/mnt/data/output.txt"), "Hello from Java\n");
        System.out.println("Wrote /mnt/data/output.txt");
    }
}
