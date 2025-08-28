package lesson9io;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class LessonIO {


    public static void main(String[] args) {

        String path = "C:/Users/User/OneDrive/Desktop";
        File qovluq = new File(path,"Logs");
        if(!qovluq.exists()){
            qovluq.mkdir();
            System.out.println("Qovluq yaradildi");
        }else {
            System.out.println("Qovluq movcuddur");
        }

        String date = LocalDate.now().toString();
        String fileName = "logs_" + date + ".txt";
        File file = new File(qovluq,fileName);
        if (file.exists()) {
            System.out.println("Fayliniz movcuddur");

        } else {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.printf("Fayliniz yaradildi");
            System.out.println("\nFaylin adi" + " " + fileName);
            System.out.println("\nFayl yolu" + " " +  file.getAbsolutePath());
            System.out.println("\nFayl olcusu" + " " + file.length());


        }

        String[] names = {"Orxan","Aysu","Senan","Omer","Nuhbala","Ali","Mahammadali","Eljan"};
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file))) {
            bufferedWriter.write("Hello");
            bufferedWriter.newLine();
            bufferedWriter.write("Java Group Proteus!!!");
            bufferedWriter.write(Arrays.toString(names));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        try (BufferedReader br = new BufferedReader(new FileReader("logs_2025-08-27"))) {
            String line;
            while((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
