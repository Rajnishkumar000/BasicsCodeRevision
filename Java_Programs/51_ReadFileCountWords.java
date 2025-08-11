import java.nio.file.*;
import java.io.IOException;
import java.util.*;
public class ReadFileCountWords {
    public static void main(String[] args) throws IOException {
        String text = Files.readString(Paths.get("/mnt/data/sample.txt")); // create sample.txt to test
        String[] parts = text.split("\\s+");
        System.out.println("Word count: " + parts.length);
    }
}
