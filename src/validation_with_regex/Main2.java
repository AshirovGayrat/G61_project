package validation_with_regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main2 {

    public static void main(String[] args) {

        /*String phone = "+998934445566";
        Pattern pattern = Pattern.compile("^(\\+998)(90|91|93|94)(\\d{7})$");
        Matcher matcher = pattern.matcher(phone);
        System.out.println( matcher.matches() );*/

        String email = "ali34@gmail.com";

        Pattern pattern = Pattern.compile("^([a-z]{1})([a-z0-9]{2,30})(@)([a-z]{4,5})(.)([a-z]{2,3})$");
        Matcher matcher = pattern.matcher(email);
        System.out.println(matcher.matches());

    }

}
