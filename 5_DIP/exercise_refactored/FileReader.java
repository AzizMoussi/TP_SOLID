package exercise_refactored;

import java.io.BufferedReader;
import java.io.IOException;

public class FileReader implements IReader {
    private final String _filePath;

    public FileReader(String filePath) {
        _filePath = filePath;
    }

    @Override
    public String read() {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new java.io.FileReader(_filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content.toString();
    }
}
