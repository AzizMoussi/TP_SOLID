package exercise_refactored;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

public class NetworkReader implements IReader {
    private final String _host;
    private final String _path;

    public NetworkReader(String host, String path) {
        _host = host;
        _path = path;
    }

    @Override
    public String read() {
        StringBuilder content = new StringBuilder();
        try {
            URL url = new URL("http", _host, _path);
            InputStream in = url.openStream();
            InputStreamReader reader = new InputStreamReader(in);
            int c;
            while ((c = reader.read()) != -1) {
                content.append((char) c);
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content.toString();
    }
}
