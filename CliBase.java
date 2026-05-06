
import java.util.Scanner;

//Basic Input taking program.
public class CliBase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String input;
        System.out.println("Enter a task or (Enter 'exit' to quit)");
        //loop runs continously until the statement not becomes true
        while(true){
            System.out.print(">");
            input = sc.nextLine();
            //statement to become true to break the loop
            if(input.equalsIgnoreCase("exit")){
                System.out.println("Exiting Program....");
                break;
            }
        }
    }
}