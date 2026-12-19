package demos;

import java.util.Scanner;
public class NameInputDemo {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        switch (1){
            case 1:
                System.out.println("Enter Your name:");
                String name = scan.nextLine();
                System.out.println(name);
//                break;
        }
        System.out.println("exit");
    }
}
