package notepad;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Notepadd {
    public static void main(String[] args) {
        String fullPath = "C:/Users/User/OneDrive/Desktop/Logs/note.txt";
        File file = new File(fullPath);

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Fayl yaradıla bilmədi: " + e.getMessage());
                return;
            }
        }

        System.out.println("Qeyd daxil etmeye baslaya bilersiniz. Bitirmek ucun 'exit' yazin.");
        try (Scanner scanner = new Scanner(System.in);
             BufferedWriter bw = new BufferedWriter(new FileWriter(fullPath, true))) {

            String line;
            while (true) {
                System.out.print("Qeyd: ");
                line = scanner.nextLine();
                if (line.equalsIgnoreCase("exit")) {
                    break;
                }
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Xeta bas verdi " + e.getMessage());
        }

        System.out.println("\n--- Butun qeydler ---");
        try (BufferedReader br = new BufferedReader(new FileReader(fullPath))) {
            String readLine;
            while ((readLine = br.readLine()) != null) {
                System.out.println(readLine);
            }
        } catch (IOException e) {
            System.err.println("Xeta bas verdi" + e.getMessage());
        }
    }
}