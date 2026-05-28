import java.util.Arrays;

/*
 * Name: Pui Chi Angie Wong
 * Student number: C22087025
 */

public class Assignment1 {

    /*
     * A method to find the day-of-week for a date.
     *
     * Arguments:
     * `date` -- the SimpleDate for which the day-of-week is to be found.
     *
     * Return value:
     * A String representing the day of week. The day of week should be
     * expressed as a three-letter abbreviation; in other words, this method
     * returns one of:
     *   "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"
     */
     static String[] dayOfWeekList = {"Sat", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri"};

    public static String dayOfWeek( SimpleDate date ) {

        int d = date.getDay();
        int m = date.getMonth();
        int y = date.getYear();

        if (m < 3){
            m = m + 12;
            y--;
        }

        int C = y % 100 ;
        int D = (y - C)/100; 
        int W = (13*(m+1))/5;
        int X = C/4;
        int Y = D/4;
        int Z = W + X + Y + d + C - (2 * D);
        int day = Z % 7;

        if (day < 0){
            day = day + 7;
        }

        return dayOfWeekList[day];



    }

    /*
     * Given a set of dates, this method will count the number of dates in the
     * set that fall on a particular day-of-week.
     *
     * Arguments:
     * `dates` -- an array of SimpleDate objects
     * `dayOfWeek` -- a String representing the day of week ("Mon" to "Sun")
     *
     * Return value:
     * An integer giving the number of dates that fell on `dayOfWeek`.
     */
    public static int countDatesOnDay( SimpleDate[] dates, String dayOfWeek ) {
        int count = 0 ;
        for (int i = 0; i<dates.length; i++ ){  
            if(dayOfWeek(dates[i])==dayOfWeek){  /*loop dates check dayOfWeek */
                count++;
            }
        }

        return count;
    }





    /*
     * A method to find the most frequent day-of-week among a collection of
     * dates.
     *
     * Arguments:
     * `dates` -- an array of SimpleDate objects
     *
     * Return value:
     * If the array `dates` is empty, then this method should return the null
     * reference. Otherwise, the method should return the three-letter
     * abbreviation ("Mon", "Tue", etc.) of the day-of-week that was most
     * frequent.
     * In the case that there is a tie for the most-frequent day-of-week,
     * priority should be given to the day-of-week that comes earliest in the
     * week. (For this method, "Mon" is assumed to be the first day of the
     * week.)
     * For example, if there were a tie between Tuesday, Wednesday, and Sunday,
     * the method should return "Tue".
     */
    public static String mostFrequentDayOfWeek( SimpleDate[] dates ) {
        // TO BE COMPLETED
        if (dates.length == 0){ 
            return null;
        }

        int[]countList = new int[7]; /*for storing no. of dayOfWeek */

        for ( int i = 0 ; i < dayOfWeekList.length ; i++ ){  /*store no. of datOfWeek from dates into countList */
            countList[i] = countDatesOnDay(dates, dayOfWeekList[i]);
         }

         int max = Arrays.stream(countList).max().getAsInt(); /* get the max no. of dateOfWeek */

         for ( int i = 2; i < dayOfWeekList.length + 2 ; i++){ /*matching the no. of max and countList to find String dayOfWeek, loop strat from "Mon" */
            if (countList[i] == max ){
                return dayOfWeekList[i%7];
            }
         }

         return null;


    }

    
}