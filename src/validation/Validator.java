package validation;

import java.util.ArrayList;
import java.util.List;

public class Validator {


    public static boolean checkPhoneNumber( String phone ) {

        if ( phone.length() != 13 ) return false;
        if ( !phone.startsWith("+998") ) {
            return false;
        }

        for (int i = 1; i < phone.length(); i++) {
            if ( !Character.isDigit( phone.charAt(i) ) ) {
                return false;
            }
        }

        List<String> list = List.of("90", "91", "93","94", "77","88","95","99","33");

        if ( !list.contains(  phone.substring(4, 6)  ) ) {
            return false;
        }

        return true;
    }



    //                                       0123456789ABCD
    //                                      "ali_bek@gmail.com"
    public static boolean checkEmail( String email ) {

        int index = email.indexOf("@"); // 7

        if ( index == -1 ) return false;

        if ( index < 3 ) return false;

        if ( Character.isDigit( email.charAt(0) ) ) return false;

        for (int i = 0; i < email.length(); i++) {
            if ( Character.isUpperCase( email.charAt(i) ) ) {
                return false;
            }
        }

        int index2 = email.lastIndexOf('.'); // 13

        int len = index2-index-1;

        if ( len < 2 || len > 5 ) return false;

        len = email.length()-index2-1;

        if ( len < 2 || len > 3 ) return false;

        return true;
    }





}
