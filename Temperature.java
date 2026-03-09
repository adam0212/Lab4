import java.util.Scanner;

/**
Temperature Class does the following:
 * 1) Takes temperature input from user in either celsius or fahrenheit 
 * 2) Checks if temperature is valid
 * 3) Returns the temperature converted from C to F or vice versa
 * 4) Asks the user if they want to input another temperature to convert
 * 
 * @author Adam Shaheen, adamhshaheen@gmail.com
 * @version v1.0
 * @since 3/6/2026
 */

public class Temperature{
    public static void main (String[] args){
        double output, inputTemp;
        String inputUnit, condition;
        char unit, cond;
        Scanner keyboard = new Scanner(System.in);

        do{  ////create working program and then put in do-while
            System.out.println("Enter a whole number, a space, and C or F (ie 100 F converts to Celsius):");
            inputTemp = keyboard.nextInt();
            inputUnit = keyboard.nextLine();
            inputUnit = inputUnit.toUpperCase();
            unit = inputUnit.charAt(1);
            ////while loop pit.  You want a 'C' OR 'F', if a user enters this
            ////you want to keep them out.  So how do you do the opposite?
            ////How about using !
            ////If a user is in the while pit, tell them want you want to get
            ////them out by entering 'C' OR 'F'.  Grab the char, just like above
            ////before the while pit.
            while (unit != 'C' && unit != 'F')
            {
                System.out.println("that unit is invalid");
                System.out.println("please enter C to convert to F or vice versa:");
                inputUnit = keyboard.nextLine();
                inputUnit = inputUnit.toUpperCase();
                unit = inputUnit.charAt(0);
            }

            if (unit == 'F')
            {
                output = (inputTemp-32)/1.8;
                System.out.printf( inputTemp + " " + inputUnit + " converted to C is: %.1f", output);
                System.out.println("");
            }
            ////compute output (F->C).  Assuming you collected an int from the user, you will need
            ////to cast part of the equation as a double or using a double in the equation (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            else
            {
                output = (inputTemp*1.8) + 32;
                System.out.printf( inputTemp + " " + inputUnit + " converted to F is: %.1f", output);
                System.out.println("");
            }
            ////You will need to cast part of the equation as a double or use a double (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double

            System.out.println("Do you want to calculate another temp? If so, enter yes otherwise no:");
            condition = keyboard.nextLine();
            condition = condition.toUpperCase();
            cond = condition.charAt(0);
        }while(cond == 'Y');
    }//// end main ()
}//// end class