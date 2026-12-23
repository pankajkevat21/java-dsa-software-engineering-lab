//import  java.util.ArrayList;
//import java.util.Scanner;
//static ArrayList<String> tasks  = new ArrayList<>();
//static Scanner sc = new Scanner(System.in);
//public class todo {
//     void addTask(){
//         System.out.println("Enter your task:");
//         String ans = sc.nextLine();
//        tasks.add(ans);
//         System.out.println("task added..");
//    }
//     void viewTask(){
//         System.out.println("**********************************************************");
//        System.out.println("your task below here:");
//        System.out.println(tasks);
//         System.out.println("**********************************************************");
//
//    }
//     void markDone(){
//        System.out.println("Enter the task number to mark as done:");
//        int k = sc.nextInt() - 1;
//        sc.nextLine();
//
//        if (k >= 0 && k < tasks.size()) {
//            String task = tasks.get(k);
//            if (!task.startsWith("[DONE]")) {
//                tasks.set(k, "[DONE] " + task);
//                System.out.println("Task marked as done.");
//            } else {
//                System.out.println("Task is already done.");
//            }
//        } else {
//            System.out.println("Invalid task number.");
//        }
//    }
//     void deleteTask(){
//        int k;
//        System.out.println("Enter what task do you want to delete");
//        k = sc.nextInt()-1;
//        sc.nextLine();
//        tasks.remove(k);
//        System.out.println("Deleting...");
//    }
//}
//
//void main() {
//    todo obj1 = new todo();
//
//    while (true)
//    {System.out.println("Your todo App:\n1.Add Task\n2.View Task\n3.Mark Done\n4.Delete Task\n5.Exit");
//        System.out.println("What do you want to perfrom(Enter a number between 1-4):");
//        int choice = sc.nextInt();
//        sc.nextLine();
//        switch (choice){
//            case 1: obj1.addTask();
//                break;
//            case 2:obj1.viewTask();
//                break;
//            case 3:
//                obj1.markDone();
//                break;
//            case 4:
//                obj1.deleteTask();
//                break;
//            case 5:
//                System.exit(0);
//            default:
//
//                System.out.println("plz enter valid choice");
//
//        }
//    }
//
//}
