import java.util.List;

public class main{

    public static void main (String args[]){
    
        List<String> removedList = RemoveWords.RemoveWords("input.txt", "stopwords.txt");
        System.out.println("Removed list:");
        System.out.println(removedList);

        insertionSort listofInsertWords =  new insertionSort();
        System.out.println("Insertion sort:");
        System.out.println(listofInsertWords.insertionSort(removedList));
        listofInsertWords.runtime();
        listofInsertWords.movePrint();
    
        mergeSort listofMergeWords =  new mergeSort();
        System.out.println("Merge sort:");
        System.out.println(listofMergeWords.mergeSort(removedList));
        listofMergeWords.runtime();
        listofMergeWords.movePrint();
    
    }
}