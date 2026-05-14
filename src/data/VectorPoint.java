package data;

import java.util.Arrays;

public class VectorPoint {


    private final int id;
    private final float[] vector;


    public VectorPoint(int id, float[] vector) {
        this.id = id;
        this.vector = vector;
    }


    public float get(int dimension) {
        if (dimension >= vector.length) {
            throw new IllegalArgumentException("Dimension " + dimension + " out of bounds!");
        }
        return vector[dimension];
    }


    public double distanceSquared(VectorPoint other) {
        double sum = 0;
        for (int i = 0; i < vector.length; i++) {
            float diff = this.vector[i] - other.vector[i];
            sum += diff * diff;
        }
        return sum;
    }


    public double distance(VectorPoint other) {
        return Math.sqrt(distanceSquared(other));
    }

    public int getId() {
        return id;
    }

    public int getDimension() {
        return vector.length;
    }

    public float[] getVector() {
        return vector;
    }

    @Override
    public String toString() {

        return "ID:" + id + " " + Arrays.toString(Arrays.copyOf(vector, Math.min(vector.length, 5))) + "...";
    }
}