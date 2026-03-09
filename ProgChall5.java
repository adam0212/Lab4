import java.util.Scanner;

/**
ProgChall5 Class does the following:
 * 1) takes input for a string and a character from the user
 * 2) checks how many times that character occurs in the string
 * 3) outputs this number
 * 
 * @author Adam Shaheen, adamhshaheen@gmail.com
 * @version v1.0
 * @since 3/8/2026
 */

public class ProgChall5
{
    public static void main (String args[]){
        String message, character, newMessage, messageLower, characterLower, trimmedChar;
        int i, counter;
        char letter;
        Scanner keyboard = new Scanner(System.in);

        System.out.println( "Enter a String: ");
        message = keyboard.nextLine();
        messageLower = message.toLowerCase();

        System.out.println( "Enter the char to be assessed: ");
        character = keyboard.nextLine();
        trimmedChar = character.trim();
        characterLower = trimmedChar.toLowerCase();
        letter = characterLower.charAt(0);
        counter = 0;
        for(i=0; i < messageLower.length(); i++){
            if(messageLower.charAt(i) == letter){
                counter++;
            }
        }
        System.out.print("There are " + counter + " " + letter + "'s");
    }
}