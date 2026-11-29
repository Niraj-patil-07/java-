package java_classes.lecture_03;
import java.util.*;

public class problem_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();
        switch(button){
            case 1 : System.out.println("hello");
            break;
            case 2 : System.out.println("namaste");
            break;
            case 3 : System.out.println("bonjour");
            break;
            default : System.out.println("invalid button");
        }
    }
}
