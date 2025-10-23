package exercise_refactored;

public class EncodingModuleClient {
    public static void main(String[] args) {
        // Example 1: Read from file, write to another file
        IReader fileReader = new FileReader("beforeEncryption.txt");
        IWriter fileWriter = new FileWriterImpl("afterEncryption.txt");
        IEncoder base64Encoder = new Base64Encoder();

        EncodingModule fileEncodingModule = new EncodingModule(fileReader, fileWriter, base64Encoder);
        fileEncodingModule.encode();

        // Example 2: Read from network, write to database
        IReader networkReader = new NetworkReader("myfirstappwith.appspot.com", "/index.html");
        IWriter databaseWriter = new MyDatabase();

        EncodingModule networkEncodingModule = new EncodingModule(networkReader, databaseWriter, base64Encoder);
        networkEncodingModule.encode();
    }
}
