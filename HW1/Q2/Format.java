import java.time.Month;

public class Format{
    private static SimpleDate Slash(String date){
        String[]split = date.split("/"); /* split it by "/" */
        int d = Integer.parseInt(split[0]); 
        int m = Integer.parseInt(split[1]);
        int y = Integer.parseInt(split[2]);
        SimpleDate temp = new SimpleDate(y, m, d);

        return temp;
    }

    private static SimpleDate Hyphen(String date){
        String[]split = date.split("-"); /* split it by "-" */
        int d = Integer.parseInt(split[0]);
        int m = Integer.parseInt(split[1]);
        int y = Integer.parseInt(split[2]);
        SimpleDate temp = new SimpleDate(y, m, d);

        return temp;
    }

    private static SimpleDate Word(String date){
        String[]split = date.split(" "); /* split by space */
        int d = Integer.parseInt(split[0].replaceAll("[^\\d]","")); /*remove "th"(char), store numeric value only (day) */
        int m = Month.valueOf(split[1].toUpperCase()).getValue(); /*use method from class Month to convert month in word to numeric */
        int y = Integer.parseInt(split[2]);
        SimpleDate temp = new SimpleDate(y, m, d);

        return temp;
    }

    public static SimpleDate Identify(String date){
        if (date.matches("\\d{2}+/+\\d{2}+/+\\d{4}")){ /*call Slash() if match dd/mm/yyyy */
            SimpleDate temp = Slash(date);
            return temp;
        }else if (date.matches("\\d{2}+-+\\d{2}+-+\\d{4}")){ /*call Hyphen() if match dd-mm-yyyy */
            SimpleDate temp = Hyphen(date);
            return temp;
        }else if (date.matches("\\d{1,2}[a-z]{2}\\s[a-zA-Z]+\\s\\d{4}")){ /*call Word() if match  */
            SimpleDate temp = Word(date);
            return temp;
        }else{
            return null; /*return null for invaild format  */
        }
    
    }
}