import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;

public class Siec {
    private Perceptron[] perceptrons;
    private final int epochs;
    private static final String[] LANGS = {"polski", "niemiecki", "francuski"};
    private static final int LAT_ALPHABET_SIZE = 26;
    private ArrayList<Vec> trainSet;
    private ArrayList<Vec> testSet;
    private double precision;

    public Siec(int epochs, double alpha, double theta, int classes) throws IOException {
        this.epochs = epochs;
        perceptrons = new Perceptron[classes];
        for (int i = 0; i < classes; i++) {
            perceptrons[i] = new Perceptron(theta, alpha, LANGS[i]);
        }
        trainSet = new ArrayList<>();
        testSet = new ArrayList<>();
        this.precision = 0;
    }

    private void loaData(String path, ArrayList<Vec> collection) throws IOException {
        String lang = path.split("_")[0];
        Files.walkFileTree(Path.of(path), new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                double[] letters = getLettersFromFile(file);
                collection.add(new Vec(lang, letters));
                return FileVisitResult.CONTINUE;
            }
        });
    }

    public void loadData() throws IOException {
        loaData("polski", trainSet);
        loaData("niemiecki", trainSet);
        loaData("francuski", trainSet);
        Collections.shuffle(trainSet);

        loaData("polski_test", testSet);
        loaData("niemiecki_test", testSet);
        loaData("francuski_test", testSet);
    }


    private double[] getLettersFromFile(Path file) throws IOException {
        double[] letters = new double[LAT_ALPHABET_SIZE];

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            int character;
            while ((character = reader.read()) != -1) {
                char c = Character.toLowerCase((char) character);
                if (c >= 'a' && c <= 'z') {
                    letters[c - 'a']++;
                }
            }
        }
        return normalizeVector(letters);
    }

    private double[] getLettersFromString(String text) {
        double[] letters = new double[LAT_ALPHABET_SIZE];

        for (char c : text.toCharArray()) {
            c = Character.toLowerCase(c);
            if (c >= 'a' && c <= 'z') {
                letters[c - 'a']++;
            }
        }
        return normalizeVector(letters);
    }

    private static double[] normalizeVector(double[] vector) {
        if (vector.length == 0) throw new IllegalArgumentException("Vector is empty");

        double x = Arrays.stream(vector).map(el -> Math.pow(el, 2)).sum();
        x = Math.sqrt(x);

        double[] normalizedVector = new double[vector.length];
        for (int i = 0; i < vector.length; i++) {
            normalizedVector[i] = vector[i] / x;
        }

        return normalizedVector;
    }

    public void perceptronsLearn(){
        for (int i = 0; i < epochs; i++) {
            for (Perceptron perceptron : perceptrons) {
                perceptron.learn(trainSet);
            }
        }
    }

    private String predict(double[] letters) {
        double maxNet = Double.NEGATIVE_INFINITY;
        String predictedLang = "";
        for (Perceptron perceptron : perceptrons) {
            double tmpNet = Perceptron.scalarProductVecs(letters, perceptron.weights) - perceptron.threshold;
            if (tmpNet > maxNet) {
                maxNet = tmpNet;
                predictedLang = perceptron.lang;
            }
        }
        return predictedLang;
    }

    public void test() {
        for (Vec testVec : testSet) {
            String predictedLang = predict(testVec.points);
            if (predictedLang.equals(testVec.lang)) precision++;
            System.out.println(testVec.toString() + " classified as: " + predictedLang);
        }
        precision = precision / testSet.size() * 100;
    }

    public void testText(String text) {
        double[] letters = getLettersFromString(text);
        System.out.println("Predicted language based on entered text: " + predict(letters));
    }

    public void printPrecision() {
        System.out.println("Network's precision: " + precision + "%.");
    }


}
