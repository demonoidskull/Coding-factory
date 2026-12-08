package gr.aueb.cf.ch9;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class FileReadersJavaIo {

    public static void main(String[] args) {

        File file = new File("C:\\tmp\\file.txt");

        try {
            fileReader(file);
        }catch (IOException e){
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }


    }

    public static void fileReader(File file) throws IOException {
        try (FileReader fr = new FileReader(file, StandardCharsets.UTF_8)) {
            int ord = 0;
            while ((ord = fr.read()) != -1) {  // oso den exoume vrei to end of file dld to -1
                System.out.print((char) ord);
            }
        } catch (Exception e) {
            System.err.println("an error occurred while reading the file" + e.getMessage());
            throw e ;
        }
    }

    public static void bufferedReader(File file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file , StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception e) {
            System.err.println("an error occurred while reading the file" + e.getMessage());
        }
    }
    public static void scannerReader(File file) {
        try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)) {
            while (scanner.hasNext()) {
                String token = scanner.nextLine();
                System.out.println(token);
            }
        }catch (Exception e) {
            System.err.println("an error occurred while reading the file" + e.getMessage());
        }

    }
}
