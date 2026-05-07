import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

//Basic Input taking program.
public class CliBase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List <String> tasks = new ArrayList<>();
        System.out.println("What you will perform?(Enter 'exit' to quit)");
        //loop runs continously until the statement not becomes true
        while(true){
            System.out.print(">");
             String s = sc.next();
              //statement to become true to break the loop
            if(s.equalsIgnoreCase("exit")){
                System.out.println("Exiting Program....");
                break;
            }else{
                switch (s) {
            case "add-task":
                System.out.print(">Enter a task : ");
                String skip = sc.nextLine();
                String add = sc.nextLine();
                tasks.add(add);
                System.out.println(">Task added successfully...");
                break;
            case "update-task":
                System.out.print(">Enter task number you want to update : ");
                int upnum = sc.nextInt();
                System.out.print(">Enter the updated task : ");
                String skip1 = sc.nextLine();
                String update = sc.nextLine();
                System.out.println(">Task updated successfully...");
                break;
            case "delete-task":
                System.out.print(">Enter task number you want to delete : ");
                int delnum = sc.nextInt();
                System.out.println(">Task deleted successfully...");
                break;
            case "list-task":
                System.out.println(">List of all the task : ");
                for(String show : tasks){
                    System.out.println(show);
                }
                break;
            default:
                break;
            }
            break;
          }
       }
    }
}