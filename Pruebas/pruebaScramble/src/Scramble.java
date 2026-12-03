import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;

public class Scramble {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.out.println("pon el origen y el destino");
            return;
        }

        int[] table = new int[256];

        Random rm = new Random(77777);

        for (int i = 0; i < 256; i++) {
            table[i] = i;
        }

        for (int i = 255; i > 0; i--) {
            int j = rm.nextInt(i + 1);

            int temp = table[i];
            table[i] = table[j];
            table[j] = temp;
        }

        try (
                FileInputStream input = new FileInputStream(args[0]);
                ScrambledOutputStream output = new ScrambledOutputStream(new FileOutputStream(args[1]), table)) {

            int value;

            // Leer byte a byte hasta llegar al final
            while ((value = input.read()) != -1) {
                output.write(value);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
