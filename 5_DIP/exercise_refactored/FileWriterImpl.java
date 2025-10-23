package exercise_refactored;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterImpl implements IWriter {
    private final String _filePath;

    public FileWriterImpl(String filePath) {
        _filePath = filePath;
    }

    @Override
    public void write(String encodedLine) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(_filePath))) {
            writer.write(encodedLine);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
