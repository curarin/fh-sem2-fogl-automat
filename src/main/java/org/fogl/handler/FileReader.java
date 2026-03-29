package org.fogl.handler;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

/**
 * File Reader which reads input for our DEA from a .txt file.
 */
public class FileReader {
    public ArrayList<String> readInput(String fileName) {
        ArrayList<String> inputStrings = new ArrayList<String>();

        try (BufferedReader reader = Files.newBufferedReader(Paths.get("src", "main", "resources", fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    inputStrings.add(line);
                } catch (Exception e) {
                    System.out.println("Fehler beim Parsen der Zeile: " + line);
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return inputStrings;
    }
}
