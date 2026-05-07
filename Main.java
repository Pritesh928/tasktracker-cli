import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print(">Enter what you want to perform : "); 
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        switch (s) {
            case "add-task":
                System.out.print(">Enter a task : ");
                String add = sc.next();
                System.out.print(">Task added successfully...");
                break;
            case "update-task":
                System.out.print(">Enter task number you want to update : ");
                int upnum = sc.nextInt();
                System.out.print(">Enter the updated task : ");
                String update = sc.next();
                System.out.print(">Task updated successfully...");
                break;
            case "delete-task":
                System.out.print(">Enter task number you want to delete : ");
                int delnum = sc.nextInt();
                System.out.println(">Task deleted successfully...");
                break;
            case "list-task":
                System.out.println(">List of all the task : ");
                break;
            default:
                throw new AssertionError();
        }
    }
}
