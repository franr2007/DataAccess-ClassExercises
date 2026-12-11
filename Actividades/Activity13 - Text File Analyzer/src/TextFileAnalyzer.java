
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TextFileAnalyzer {

    public static void main(String[] args) throws Exception {

        try (
            Scanner sc = new Scanner(System.in);
            FileWriter writer = new FileWriter("message.txt");
            FileReader reader = new FileReader("mensaje.txt");
            FileWriter report = new FileWriter("report.txt");
            FileReader original = new FileReader("message.txt");
            FileWriter copy = new FileWriter("copy.txt");
        ){
                
            //escribir texto
            System.out.println("Enter the message: ");
            String mensaje = sc.nextLine();

            writer.write(mensaje);
            writer.close();

            //leer mensaje
            char[] caracteres = new char[1000];

            int numCaracteres = reader.read(caracteres, 0, 1000);
            reader.close();

            System.out.println("File content: ");
            System.out.println(new String(caracteres, 0, numCaracteres));

            //contar caracteres
            int total = numCaracteres;
            int espacios = 0;
            int vocales = 0;
            int mayusculas = 0;

            for (int i = 0; i < numCaracteres; i++) {
                char c = caracteres[i];

                if (c == ' ') {
                    espacios++;
                }

                if ("aeiouAEIOU".indexOf(c) != -1) {
                    vocales++;
                }

                if (Character.isUpperCase(c)) {
                    mayusculas++;
                }
            }

            System.out.println("\nTEXT ANALYSIS");
            System.out.println("Total characters: " + total);
            System.out.println("Spaces: " + espacios);
            System.out.println("Vowels: " + vocales);
            System.out.println("Uppercase letters: " + mayusculas);

            //crear report.txt
            report.write("TEXT FILE ANALYSIS\n");
            report.write("Original message:\n");
            report.write(new String(caracteres, 0, numCaracteres) + "\n");
            report.write("Total characters: " + total + "\n");
            report.write("Spaces: " + espacios + "\n");
            report.write("Vowels: " + vocales + "\n");
            report.write("Uppercase letters: " + mayusculas + "\n");

            //copiar message.txt a copy.txt
            char[] buffer = new char[1000];
            int leerCaracteres;

            while ((leerCaracteres = original.read(buffer, 0, 1000)) != -1) {
                copy.write(buffer, 0, leerCaracteres);
            }

            System.out.println("Files created");

        } catch (IOException e) {
            e.getMessage();
        }

    }
}
