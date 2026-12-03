import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Program {
    public static void main(String[] args) throws Exception {
        
        try {
            PipedOutputStream output = new PipedOutputStream();
            PipedInputStream input = new PipedInputStream(output);

            Sender sender = new Sender(output);
            Receiver receiver = new Receiver(input);

            sender.start();
            receiver.start();

            sender.join();
            receiver.join();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}