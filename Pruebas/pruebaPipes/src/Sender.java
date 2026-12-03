import java.io.IOException;
import java.io.PipedOutputStream;

public class Sender extends Thread {

    private PipedOutputStream output;

    public Sender(PipedOutputStream output) {
        this.output = output;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 10; i++) {

                int num = (int) (Math.random() * 50) + 1;

                output.write(num);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                output.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}
