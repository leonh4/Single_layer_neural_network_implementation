import java.util.Arrays;

public class Vec {
    double[] points;
    String lang;

    public Vec(String lang, double[] points) {
        this.points = points;
        this.lang = lang;
    }

    @Override
    public String toString() {
        return "Vec " + Arrays.toString(points) + " | lang: " + lang;
    }
}
