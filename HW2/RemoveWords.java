import java.util.ArrayList;
import java.util.Vector;
import java.io.File;
import java.util.Collections;
import java.util.Scanner;
import java.util.List;

public class RemoveWords {

        //read files and remove words included in stopwords list and return as arrayList,removedList//
        public static List<String> RemoveWords(String inputTXT, String stopListTXT){

            //read the two files//
            Vector<String> input=readFile(inputTXT);
            Vector<String> stopList=readFile(stopListTXT);
    
            //removing words//
            input.removeAll(stopList);
    
            //put all filtered words into Arraylist//
            List<String> removedList = new ArrayList<>();
            removedList.addAll(input);
    
            return removedList;
        }
    

    //read file methods//
    private static Vector<String> readFile(String txt){
        Vector<String> words = new Vector<>();
        try{
            Scanner in = new Scanner(new File(txt));
            while (in.hasNextLine()){
                String line = in.nextLine();
                if (line != ""){
                    String[] temp = line.split(" ");
                    //store word into words//
                    for(String word : temp){
                        words.add(word);
                    }
                }
            }
        in.close();
        }
        catch(Exception e){
            System.out.println( e );
        }

        return words;
    }

}