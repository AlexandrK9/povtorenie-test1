
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        String stringTest = "\\bдруг\\b";
        String text = "До свиданья, друг мой, до свиданья";
        String text = "До свиданья, друг мой, до свиданья";
        String text = "До свиданья, друг мой, до свиданья";
        String text = "До свиданья, друг мой, до свиданья";
        String text = "До свиданья, друг мой, до свиданья";
        String text = "До свиданья, друг мой, до свиданья";
        String text = "До свиданья, друг мой, до свиданья";
        Pattern pattern = Pattern.compile(stringTest);
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            System.out.println("выводи сука" + matcher.group());
        }
    }

}