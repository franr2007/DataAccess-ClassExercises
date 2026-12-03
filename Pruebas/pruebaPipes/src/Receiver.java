import java.io.IOException;
import java.io.PipedInputStream;

public class Receiver extends Thread {

    private PipedInputStream input;

    public Receiver(PipedInputStream input) {
        this.input = input;
    }

    @Override
    public void run() {
        try {
            int num;

            while ((num = input.read()) != -1) {
                System.out.println("Received: " + num);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                input.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}