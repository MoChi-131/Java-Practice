public class Assignment1Test {
    public static void main(String[] args) {
        /*1a */
        SimpleDate td = new SimpleDate(2003, 1, 28);
         String dayOfWeek = Assignment1.dayOfWeek(td);
         System.out.println(dayOfWeek);

        /*1b */
        SimpleDate[] idk = new SimpleDate[31];
        int d=1;
        int m =3;
        for (int i = 0 ; i<idk.length ; i++){
            idk[i] = new SimpleDate(2023, m, d);
            d++;
        }

        int count = Assignment1.countDatesOnDay(idk, "Mon");
        System.out.println(count);
        String max = Assignment1.mostFrequentDayOfWeek(idk);
        System.out.println(max);

    }
    
}
