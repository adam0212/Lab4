import java.util.Random;

/**
BarChart Class does the following:
 * 1) makes 3 random numbers between 0 and 999
 * 2) converts every hundred into an asterisk
 * 3) displays the numbers with the appropriate number of asterisks like a bar chart 
 * 4) numbers below 100 get the message: "<100 no stars"
 * 
 * @author Adam Shaheen, adamhshaheen@gmail.com
 * @version v1.0
 * @since 3/8/2026
 */

public class BarChart{
    public static void main (String[] args) {
        ////vars section
        int first, second, third;
        //int vars for first, second, third
        ////generate and assign random numbers section
        Random generator = new Random();
        //Create a Random object (ie generator)
        //Use generator to create a random number btw 0 and 999 and assign to first. Do the same for second and third
        first = generator.nextInt(999);
        second = generator.nextInt(999);
        third = generator.nextInt(999);

        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);
        System.out.println(" ");
        System.out.println("NUMBER BAR CHART");
        System.out.print("Number 1: ");
        if(first<100){
            System.out.print("<100 no stars  ");
        }
        else
        {
            for(int f = first/100; f>=1; f--){
                System.out.print("*");
            }
        }
        System.out.println("");
        System.out.print("Number 2: ");
        if(second<100){
            System.out.print("<100 no stars  ");
        }
        else
        {
            for(int s = second/100; s>=1; s--){
                System.out.print("*");
            }
        }
        System.out.println("");
        System.out.print("Number 3: ");
        if(third<100){
            System.out.print("<100 no stars  ");
        }
        else
        {
            for(int t = third/100; t>=1; t--){
                System.out.print("*");
            }
        }
        ////Print out numbers
        //Message to print out something like, Number 1 is: XXX. Do the same for Number 2 and 3
        //Print blank line
        ////Bar Chart Section
        //Print out NUMBER BAR CHART as a header
        ////first stars
        //Print out "Number 1: " without a line break
        //if (first<100)
        //Print out "<100 no stars"
        //else
        //for loop that prints out stars for each 100 (ie 356 prints out 3 stars). Take advantage of integer division here (first/100)
        //Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
        //Print line to get to a new line
        ////second stars
        //Print out "Number 2: " without a line break
        //if (second<100)
        //Print out "<100 no stars"
        //else
        //for loop that prints out stars for each 100 (ie 356 prints out 3 stars). Take advantage of integer division here (second/100)
        //Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
        //Print line to get to a new line
        ////third stars
        //Print out "Number 3: " without a line break
        //if (third<100)
        //Print out "<100 no stars"
        //else
        //for loop that prints out stars for each 100 (ie 356 prints out 3 stars). Take advantage of integer division here (third/100)
        //Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
        //Print line to get to a new line
    }////end main ()
}////end class