package sudentsystem;
import java.util.ArrayList;
import java.util.Scanner;
public class APP {
    public static void main(String[] args) {
        ArrayList<user>list=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true){

            System.out.println("Welcome to student managing system!");
            System.out.println("Enter a number: ");
            System.out.println("1.sign in");
            System.out.println("2.sign up");
            System.out.println("3.forgive password");
            System.out.println("4.exit");
            String choice = sc.next();
            switch (choice) {
                case "1":
                    signIn(list) ;
                    break;
                case "2":
                    signUp(list) ;
                    break;
                case "3":
                    forgivePassword(list);
                    break;
                case "4": {
                    System.out.println("exit");
                    System.out.println("see you next time");
                    System.exit(0);
                }
                default:
                    System.out.println("Invalid choice");
            }
        }
    }



    private static void forgivePassword(ArrayList<user>list) {
        System.out.println("forgive password: ");
    }

    private static void signIn(ArrayList<user>list) {
        System.out.println("sign in");
        user u = new user();
        //放对象
        //1.键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
    }

    private static void signUp(ArrayList<user>list) {
        System.out.println("sign up");
    }

}
