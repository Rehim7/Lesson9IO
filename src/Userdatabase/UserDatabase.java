package Userdatabase;

import java.io.*;
import java.util.Scanner;

public class UserDatabase {

    public static void main(String[] args)  {
        String path =  "C:/Users/User/OneDrive/Desktop/Logs/user.csv";
        File file = new File(path);
        if (!file.exists()){
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Fayl movcuddur");
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Adinizi daxil edin");
        String ad = sc.nextLine();
        System.out.println("Soyadinizi daxil edin");
        String soyad = sc.nextLine();
        System.out.println("Yasinizi daxil edin");
        int yas = sc.nextInt();
        String CSV = ad + "," + soyad + "," + yas ;
        System.out.println(CSV);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write(CSV);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            bufferedReader.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


}
