import java.util.Scanner;

/**
Stars Class does the following:
 * 1) User inputs the maximum width of a diamond made from asterisks
 * 2) a diamond made from asterisks is printed with an even number input being rounded up to become odd
 * 3)
 * 4)
 * 
 * @author Adam Shaheen, adamhshaheen@gmail.com
 * @version v1.0
 * @since 3/8/2026
 */

public class Stars{
    public static void main (String args[]){
        ////vars section
        int width, line, spaces, stars;
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Input the max width of stars for the diamond (if the width is even,it will be increased by 1)");
        width = keyboard.nextInt();

        if( width%2 == 0){
            width += 1;
        }
        spaces = (width - 1)/2;

        ////top half section
        for (line= 1; line<= (width + 1)/2 ; line++){ ////how many lines should be based on width
            stars = (line + 1)/2;
            for (int i=spaces ;i>=0; i--){  
                System.out.print(" ");
            }
            for (int a=0, star = 2*line-2; a <= star; a++){
                System.out.print("*");
            }
            System.out.println(""); 
            spaces--;
            stars+= 2;
        }

        for (line= 1; line<= (width - 1)/2 ; line++){ ////how many lines should be based on width
            for (int i=line ;i>=0; i--){
                System.out.print(" ");

            }
            for (int a=width-2*line; a >= 1; a--){
                System.out.print("*");
            }
            System.out.println("");

        }

    }
}

////bottom half

////end main()
////end class
