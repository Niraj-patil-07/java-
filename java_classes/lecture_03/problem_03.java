package java_classes.lecture_03;
import java.util.*;

public class problem_03 {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        int button = sc.nextInt();

        if(button == 1){
            System.out.println("hello");
        }
        else if (button == 2 ){
            System.out.println("namaste");
        }
        else if (button == 3 ){
            System.out.println("boujour");
        }
        else{
            System.out.println("invalid button");
        }
    }
}
