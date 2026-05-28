import java.util.ArrayList;
import java.util.List;

public class sortMethod {
    public List<Long> t3;
    public long t1; long t2; 
    public int move=0;

    public void runtime() {
        int[] words = {100,200,500};
        for (int x = 0; x < t3.size(); x++) {
            System.out.println("Time taken to sort "+words[x]+" words: "+t3.get(x)/1000+" microsecond(s)");
        }
    }

    public void movePrint(){
        System.out.println("Number of move: "+ move);
    }
}

