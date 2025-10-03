package EX1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class InitFiles {

    public static void createInputFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("input.txt"))) {
            bw.write("Bonjour");
            bw.newLine();
            bw.write("Ceci est un test");
            bw.newLine();
            bw.write("Java TP Files");
        } catch (IOException e) {
            System.err.println("Erreur création input.txt : " + e.getMessage());
        }
    }

    public static void createDataCsv() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("data.csv"))) {
            bw.write("id,name,score");
            bw.newLine();
            bw.write("1,Ali,45");
            bw.newLine();
            bw.write("2,Sara,75");
            bw.newLine();
            bw.write("3,Youssef,60");
        } catch (IOException e) {
            System.err.println("Erreur création data.csv : " + e.getMessage());
        }
    }

    public static void createFiles() {
        createInputFile();
        createDataCsv();
        System.out.println("Fichiers input.txt et data.csv créés avec succès !");
    }
}
