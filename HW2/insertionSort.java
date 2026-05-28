import java.util.ArrayList;
import java.util.List;

public class insertionSort extends sortMethod {

    public List<String> insertionSort(List<String> listofWords) {

        t3 = new ArrayList<Long>();
        move = 0;
        int i; int j;
        String item;

        t1 = System.nanoTime();

        int len = listofWords.size();

        for (i = 1; i < len; i++) {
            item = listofWords.get(i);
            j = i - 1;
            while (j >= 0 && listofWords.get(j).compareTo(item) > 0) {
                listofWords.set(j + 1, listofWords.get(j));
                move++;
                j--;
            }
            listofWords.set(j + 1, item);

            if (i == 100 || i == 200 || i == 500 || (i== len-1 && t3.size()<3)) {
                t2 = System.nanoTime();
                t3.add(t2 - t1);
            }
        }
        return listofWords;
    }

    public void runtime() {
        super.runtime();
    }

    public void movePrint() {
        super.movePrint();
    }
}

