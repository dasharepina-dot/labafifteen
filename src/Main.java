import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите строку, где есть ip-адрес");
        String input = sc.nextLine();

        Pattern p = Pattern.compile(
                "(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\." +
                        "(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\." +
                        "(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\." +
                        "(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])"
        );
        Matcher m = p.matcher(input);

        String result;
        if (m.find()) {
            result = "Найден IP-адрес: " + m.group();
            System.out.println(result);
        } else {
            result = "IP-адрес не найден";
            System.out.println(result);
        }
        writeToFile(result);
    }

    public static void writeToFile(String text) {
        try (FileWriter writer = new FileWriter("ip.txt")) {
            writer.write(text);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }
    }
}