import java.util.Scanner;

/**
ReverseWord Class does the following:
 * 1) takes input for a list of words with "quit" at the end
 * 2) takes the first letter of the word and reverses it, putting the first letter to the front of the new word
 * 3) checks if the new and original words are the same
 * 4) tells the user which words from the list pass this rule
 * 5) allows the option for the user to submit another list of words
 *
 * @author Adam Shaheen, adamhshaheen@gmail.com
 * @version v1.0
 * @since 3/8/2026
 */

public class ReverseWord{
    public static void main (String[] args){
        ////vars section
        String word, remaining, combined, flipped, confirm;
        char firstLetter;
        int letter;
        boolean quit, yes;
        Scanner keyboard = new Scanner(System.in);
        
        do{  ////optional do while.  Get main program up and running and then the do while
            ////this program allows for adding all words with quit as last word
            ////you can get the first word using .next() and forcing .toLowerCase();
            ////Since we don't know how many words, best to use a while. Create while loop (pit) looking
            ////for the word quit, since we don't want "quit' to work, think ! here
        quit = false;
            System.out.println("Enter words separated by a space ending with the word quit:");
            while(quit != true){
                flipped = "";
                word = keyboard.next(); 
                word = word.toLowerCase();
                quit = word.equals("quit");
                if(quit != true){
                    firstLetter = word.charAt(0);
                    remaining = word.substring(1);
                    combined = remaining + firstLetter;
                    for(int i= word.length(); i>=1; i--){
                        flipped += combined.charAt(i-1);
                    }
                    if (flipped.equals(word)){
                        System.out.println(word + " works");
                    }
                    else{
                        System.out.println(word + " does not work");
                    }
                }
            }

            ////Print out <word> works
            ////Print out <word> does not work
            ////end while
            ////Optional do while, print msg to process another line (ie type yes)

            System.out.println("Enter yes to process another line?");
            confirm = keyboard.next();
            confirm.toLowerCase();

        }while(confirm.equals("yes"));
    }
}////end main ()
////end class