package exercise_refactored;

public class EncodingModule {
    private final IReader _reader;
    private final IWriter _writer;
    private final IEncoder _encoder;

    public EncodingModule(IReader reader, IWriter writer, IEncoder encoder) {
        _reader = reader;
        _writer = writer;
        _encoder = encoder;
    }

    public void encode() {
        String data = _reader.read();
        String encodedData = _encoder.encode(data);
        _writer.write(encodedData);
    }
}
