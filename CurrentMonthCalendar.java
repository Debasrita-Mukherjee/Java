
import java.util.GregorianCalendar;

public class CurrentMonthCalendar {
    public static void main(String[] args) {

        GregorianCalendar calendar = new GregorianCalendar();

        // Get current month, year and date
        int month = calendar.get(GregorianCalendar.MONTH);
        int year = calendar.get(GregorianCalendar.YEAR);
        int today = calendar.get(GregorianCalendar.DATE);

        // Get the first day of the month
        calendar.set(GregorianCalendar.DAY_OF_MONTH, 1);
        int startDay = calendar.get(GregorianCalendar.DAY_OF_WEEK);

        // Get total number of days in the month
        int totalDays = calendar.getActualMaximum(
                GregorianCalendar.DAY_OF_MONTH);

        // Display month and year
        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        System.out.println("\n      " + months[month] + " " + year);
        System.out.println("---------------------------------------------");
        System.out.println(" Sun  Mon  Tue  Wed  Thu  Fri  Sat");

        // Print spaces before the first day
        for (int i = 1; i < startDay; i++) {
            System.out.print("     ");
        }

        // Print all dates
        for (int day = 1; day <= totalDays; day++) {

            if (day == today) {
                System.out.printf("%3d* ", day);
            } else {
                System.out.printf("%3d  ", day);
            }

            // Move to the next line after Saturday
            if ((day + startDay - 1) % 7 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }
}
