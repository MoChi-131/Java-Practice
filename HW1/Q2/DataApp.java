import java.util.Vector;

public class DataApp{
    public static void main(String[] args) {
        String in = args[0];
        if (in.endsWith(".txt")){ /*text file condition */
            try{
                Vector<SimpleDate> text = Loader.LoadText(in); /*store read text from in(txt) into text */
                Loader.printDates(text); /*print text */
            }
            catch(Exception e){
                System.out.println("File NOT FOUND!"); /*error exit */
            }

        }else{ /*date input directly conditon */
            SimpleDate date = Format.Identify(in);
            if (date == null){
                System.out.print("Invaild input"); /*error exit */
            }else{
            System.out.print(date); /*print date */
            }
        }
    }
}