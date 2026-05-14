package util;

import data.VectorPoint;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVLoader {


    public static List<VectorPoint> loadVectors(String filePath, int limit) {
        List<VectorPoint> points = new ArrayList<>();
        String line = "";
        int idCounter = 0;

        System.out.println("Loading vectors from: " + filePath + "...");
        long startTime = System.currentTimeMillis();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            while ((line = br.readLine()) != null && idCounter < limit) {


                String[] strValues = line.split(",");


                float[] vector = new float[strValues.length];


                for (int i = 0; i < strValues.length; i++) {
                    try {
                        vector[i] = Float.parseFloat(strValues[i]);
                    } catch (NumberFormatException e) {
                        System.err.println("Skipping invalid value at line " + idCounter);
                        vector[i] = 0.0f;
                    }
                }


                points.add(new VectorPoint(idCounter, vector));
                idCounter++;
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Successfully loaded " + points.size() + " vectors in " + (endTime - startTime) + "ms.");

        return points;
    }
}