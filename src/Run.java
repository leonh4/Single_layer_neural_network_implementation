import java.io.IOException;
import java.util.Scanner;

public class Run {
    public static void main(String[] args) throws IOException {
        Siec s = new Siec(100, 0.5, 0.2, 3);
        s.loadData();
        s.perceptronsLearn();
        s.test();
        s.printPrecision();

        Scanner sc = new Scanner(System.in);
        System.out.print("Type 'enter' to enter text to classify and 'exit' to end the program> ");
        String response = sc.nextLine();
        if (response.equals("exit")) System.exit(0);

        System.out.print("Enter text on one line> ");
        String text = sc.nextLine();
        s.testText(text);
        while (true) {
            System.out.print("Enter text on one line> ");
            text = sc.nextLine();
            if (text.equals("exit")) System.exit(0);
            s.testText(text);
        }
    }
}
