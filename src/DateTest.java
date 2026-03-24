public class DateTest {
    public static void main(String[] args) {

        Date myDate = new Date(3, 23, 2026);

        System.out.print("The initial date is: ");
        myDate.displayDate();

        // Demonstrate the capabilities of set and get methods
        myDate.setMonth(12);
        myDate.setDay(25);
        myDate.setYear(2025);

        System.out.print("The updated date (after using setters) is: ");
        myDate.displayDate();


        System.out.println("The specific year retrieved via getter is: " + myDate.getYear());
    }
}