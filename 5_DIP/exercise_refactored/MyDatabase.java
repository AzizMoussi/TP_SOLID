package exercise_refactored;

import java.util.HashMap;
import java.util.Map;

public class MyDatabase implements IWriter {
    private static Map<Integer, String> _data = new HashMap<>();
    private static int _count = 0;

    @Override
    public void write(String encodedLine) {
        _data.put(++_count, encodedLine);
        System.out.println("Written to database with ID: " + _count);
    }
}
