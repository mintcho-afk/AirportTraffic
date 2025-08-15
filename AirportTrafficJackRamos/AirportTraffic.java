package AirportTrafficJackRamos;


/**
* AirportTraffic is a class that manages airport traffic data for a year.
* It calculates the total flights for the year, average flights per month,
* the month with the most flights, and the month with the least flights.
*
* @author Jack Ramos
* @version 2/28/2024
*/
import java.util.Arrays;
import javax.swing.JOptionPane;

public class AirportTraffic /**

    * The main method demonstrates how to create an AirportTraffic object,

    * initialize it with flights per month, and display the total flights

    * for the year, average flights per month, the month with the most

    * flights, and the month with the least flights.

    *

    * @param args command-line arguments (not used)

    */{
    public static void main(String[] args) {
        int[] flightsPerMonth = new int[12];

        for (int i = 0; i < 12; i++) {
            String input = JOptionPane.showInputDialog(null, "Enter the number of flights for month " + (i + 1) + ":");
            flightsPerMonth[i] = Integer.parseInt(input);
        }

        AirportTraffic traffic = new AirportTraffic(flightsPerMonth);

        JOptionPane.showMessageDialog(null, "Total flights for the year: " + traffic.getTotalFlightsForYear());
        JOptionPane.showMessageDialog(null, "Average flights per month: " + traffic.getAverageFlightsPerMonth());
        JOptionPane.showMessageDialog(null, "Month with the most flights: " + traffic.getMonthWithMostFlights());
        JOptionPane.showMessageDialog(null, "Month with the least flights: " + traffic.getMonthWithLeastFlights());
    }

    private final int[] flightsPerMonth;
/**

    * The constructor initializes the flights per month array with the

    * provided data. It checks if the array has exactly 12 months and

    * no negative flights.

    *

    * @param flightsPerMonth the flights per month array

    * @throws IllegalArgumentException if the array has an incorrect size

    *                                  or contains negative flights

    */
    public AirportTraffic(int[] flightsPerMonth) {
        if (flightsPerMonth.length != 12) {
            throw new IllegalArgumentException("There must be exactly 12 months of data.");
        }

        for (int flights : flightsPerMonth) {
            if (flights < 0) {
                throw new IllegalArgumentException("No negative flights are allowed.");
            }
        }

        this.flightsPerMonth = flightsPerMonth;
    }
 /**

    * Returns the total number of flights for the year.

    *

    * @return the total flights for the year

    */
    public int getTotalFlightsForYear() {
        return Arrays.stream(flightsPerMonth).sum();
    }
/**

    * Returns the average number of flights per month.

    *

    * @return the average flights per month

    */
    public double getAverageFlightsPerMonth() {
        return (double) getTotalFlightsForYear() / 12;
    }
/**

    * Returns the name of the month with the most flights.

    *

    * @return the name of the month with the most flights

    */
    public String getMonthWithMostFlights() {
        int maxIndex = 0;
        int maxValue = flightsPerMonth[0];

        for (int i = 1; i < flightsPerMonth.length; i++) {
            if (flightsPerMonth[i] > maxValue) {
                maxIndex = i;
                maxValue = flightsPerMonth[i];
            }
        }

        return Month.values()[maxIndex].name();
    }
/**

    * Returns the name of the month with the least flights.

    *

    * @return the name of the month with the least flights

    */
    public String getMonthWithLeastFlights() {
        int minIndex = 0;
        int minValue = flightsPerMonth[0];

        for (int i = 1; i < flightsPerMonth.length; i++) {
            if (flightsPerMonth[i] < minValue) {
                minIndex = i;
                minValue = flightsPerMonth[i];
            }
        }

        return Month.values()[minIndex].name();
    }

    private enum Month {
        JANUARY,
        FEBRUARY,
        MARCH,
        APRIL,
        MAY,
        JUNE,
        JULY,
        AUGUST,
        SEPTEMBER,
        OCTOBER,
        NOVEMBER,
        DECEMBER
    }
}
