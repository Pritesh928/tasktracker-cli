import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

//Basic Input taking program.
public class CliBase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        HashMap <Integer , String > tasks = new HashMap<>();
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
                System.out.print(">Enter the number of task : ");
                int id = sc.nextInt();
                String skip = sc.nextLine();
                System.out.print(">Enter the task : ");
                String task = sc.nextLine();
                tasks.put(id, task);
                System.out.println(">Task added successfully...");
                for(Map.Entry<Integer , String> entry : tasks.entrySet()){
                    System.out.println(entry.getKey() + "." + entry.getValue());
                }
                break;
            // case "update-task":
            //     System.out.print(">Enter task number you want to update : ");
            //     int upnum = sc.nextInt();
            //     System.out.print(">Enter the updated task : ");
            //     String skip1 = sc.nextLine();
            //     String update = sc.nextLine();
            //     System.out.println(">Task updated successfully...");
            //     break;
            // case "delete-task":
            //     System.out.print(">Enter task number you want to delete : ");
            //     int delnum = sc.nextInt();
            //     System.out.println(">Task deleted successfully...");
            //     break;
            case "list-task":
                System.out.println(">List of all the task : ");
                  // Iterating through the Hashmap
                  for(Map.Entry<Integer , String> entry : tasks.entrySet()){
                    System.out.println(entry.getKey() + "." + entry.getValue());
                }
                break;
            default:
                break;
            }
          }
       }
    }
}