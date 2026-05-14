package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import data.VectorPoint;
import index.KDTree;
import util.CSVLoader;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        int DATASET_SIZE = 3;
        int DIMENSIONS = 3780;
        String FILE_PATH ="C:\\Users\\sansk\\IdeaProjects\\VectorSearchEngine\\Dataset\\real_images_features.csv";


        System.out.println("--- STEP 1: INITIALIZATION ---");
        List<VectorPoint> dataset = CSVLoader.loadVectors(FILE_PATH, DATASET_SIZE);

        if (dataset.isEmpty()) {
            System.err.println("Error: No data loaded. Please check your CSV file path.");
            return;
        }


        VectorPoint queryImage = dataset.get(0);
        System.out.println("Searching for matches similar to Image ID: " + queryImage.getId());


        System.out.println("\n--- STEP 2: BUILDING KD-TREE ---");
        long buildStart = System.nanoTime();

        KDTree tree = new KDTree(dataset, DIMENSIONS);

        long buildEnd = System.nanoTime();
        System.out.println("Tree built in: " + (buildEnd - buildStart) / 1_000_000.0 + " ms");


        System.out.println("\n--- STEP 3: RUNNING BRUTE FORCE SEARCH ---");
        long linearStart = System.nanoTime();

        VectorPoint linearBest = null;
        double minDistance = Double.MAX_VALUE;


        for (VectorPoint p : dataset) {


            double dist = p.distanceSquared(queryImage);
            if (dist < minDistance) {
                minDistance = dist;
                linearBest = p;
            }
        }

        long linearEnd = System.nanoTime();
        System.out.println("Brute Force Best Match: Image ID " + linearBest.getId() + " (Distance: " + minDistance + ")");
        System.out.println("Brute Force Time: " + (linearEnd - linearStart) / 1_000_000.0 + " ms");


        System.out.println("\n--- STEP 4: RUNNING KD-TREE SEARCH ---");
        long kdStart = System.nanoTime();


        VectorPoint kdBest = tree.findNearest(queryImage);

        long kdEnd = System.nanoTime();
        System.out.println("KD-Tree Best Match: Image ID " + kdBest.getId() + " (Distance: " + kdBest.distanceSquared(queryImage) + ")");
        System.out.println("KD-Tree Time: " + (kdEnd - kdStart) / 1_000_000.0 + " ms");


        System.out.println("\n--- RESULTS ---");
        System.out.println("If both IDs match, your tree is perfectly accurate!");
        System.out.println("Compare the times to see the efficiency of Branch and Bound.");
    }
}