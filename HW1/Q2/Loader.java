import java.util.Scanner;
import java.io.File;
import java.util.Vector;

public class Loader {
    public static Vector<SimpleDate> LoadText(String fileName)throws Exception {
        File fileIn = new File (fileName);
        try{
            Scanner in = new Scanner(fileIn);
            Vector<SimpleDate> text = new Vector<SimpleDate>();

            while(in.hasNextLine()){ /*store each line from text file into Vector text */
                String line;
                line=in.nextLine(); /*store next line in line */
                SimpleDate date = Format.Identify(line);
                if (date != null){
                    text.add(date) ; /*store line into Vector text */
                }else{
                    System.out.println("Invalid date format in file: " + line);
                }
            }
            in.close();
            return text;

        }
        catch (Exception e){
            throw e;
        }
    }
    public static void printDates(Vector<SimpleDate> text){
        for ( SimpleDate date : text){ /*loop for printing Vector text (text file content) */
            System.out.println(date); 
        }
        SimpleDate[] temp = text.toArray(new SimpleDate[text.size()]); /*convert text from vector to array */
        String max = Assignment1.mostFrequentDayOfWeek(temp); /*find the most frequent day and store in max */
        System.out.println("Most frequent day of week: " +max);
}
    
    }

