import java.util.ArrayList;


public class Perceptron {
    int dim = 26;
    double[] weights = new double[dim];
   double threshold;
    double learningRate;
    String lang; // klasa

    public Perceptron(double threshold, double learningRate, String lang) {
        for (int i = 0; i < weights.length; i++) {
            weights[i] = Math.random();
        }
        this.threshold = threshold;
        this.learningRate = learningRate;
        this.lang = lang;
    }

    public static double scalarProductVecs(double[] v1, double[] v2) {
        if (v1.length != v2.length) {
            throw new IllegalArgumentException("Dimensions don't match");
        }

        double result = 0;
        for (int i = 0; i < 26; i++) {
            result += v1[i] * v2[i];
        }
        return result;
    }

    private int compute(double[] vec) {
        if (vec.length != dim) throw new IllegalArgumentException("Input array length does not match required dimension");
        double product = scalarProductVecs(vec, weights) - threshold; // wyjście perceptronu x^T*w
        return product >= 0 ? 1 : 0;
    }

    public void learn(ArrayList<Vec> vectors) {
        for (Vec vector : vectors) {
            int expected;
            if (vector.lang.equalsIgnoreCase(this.lang)) {
                expected = 1;
            } else {
                expected = 0;
            }

            int prediction = compute(vector.points);
            int dminy = expected - prediction;
            if (dminy == 0) continue;

            for (int i = 0; i < weights.length; i++) {
                weights[i] += dminy * vector.points[i] * learningRate;
            }
            threshold -= dminy * learningRate;
        }
    }
}
