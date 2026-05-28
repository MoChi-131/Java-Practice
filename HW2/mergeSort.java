import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class  mergeSort extends sortMethod{
    private List<String> listofWords;
    private boolean first = true;

  	private void merge(String[] left_arr, String[] right_arr, String[] arr, int left_size, int right_size)
	{
        int x = 0 ; int y = 0 ; int i = 0;
        while ( x < left_size & y < right_size){
            if (left_arr[x].compareTo(right_arr[y])<=0){
                arr[i] = left_arr[x];
                i++; x++;
                if (first){
                    move++;
                }
          }else{
                arr[i] = right_arr[y];
                i++; y++;
                if (first){
                    move++;
                }
            }
        }
        while (x < left_size){
            arr[i++] = left_arr[x++];
        }
        while ( y < right_size){
            arr[i++] = right_arr[y++];
        }

	}

	private String[] merge_Sort(String [] arr, int len)
	{
        if (len<2){
            return null;
        }
        int p = 0; int r = len;
        if (p<r){
            int q = len/2;
            String[]left=new String[q];String[]right = new String[len-q]; 
            for (int x = 0; x<q; x++){
                left[x] = arr[x];
            }
            for (int x = q; x<r; x++){
                right[x-q] = arr[x];
            }
            merge_Sort(left, left.length);
            merge_Sort(right, right.length);
            merge(left,right,arr,left.length,right.length);

        }
        return arr;
  	}


      public List<String> mergeSort(List<String> listofWords) {
        this.listofWords = listofWords;

        String[] arr = new String[listofWords.size()];
        arr = listofWords.toArray(arr);


        arr = merge_Sort(arr, listofWords.size());
        List<String> list = new ArrayList<>(Arrays.asList(arr));

        return list;
    }

    private void getTime() {
        t3 = new ArrayList<Long>(); 
        first = false;

        List<String> words100 = new ArrayList<String>();
        for (int i = 0; i < 100 && i < listofWords.size(); i++) {
            words100.add(listofWords.get(i));
        }

        List<String> words200 = new ArrayList<String>();
        for (int i = 0; i < 200 && i < listofWords.size(); i++) {
            words200.add(listofWords.get(i));
        }

        List<String> words500 = new ArrayList<String>();
        for (int i = 0; i < 500 && i < listofWords.size(); i++) {
            words500.add(listofWords.get(i));
        }

        List<List<String>> words = new ArrayList<List<String>>();
        words.add(words100);
        words.add(words200);
        words.add(words500);

        for (List<String> x : words){
            t1 = System.nanoTime();
            mergeSort(x);
            t2 = System.nanoTime();
            t3.add(t2-t1);
            }
    }



    public void runtime() {
        getTime();
        super.runtime();
    }

    public void movePrint(){
        super.movePrint();
    }


}