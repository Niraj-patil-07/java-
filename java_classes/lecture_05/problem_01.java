package lecture_05;
import java.util.*;
public class problem_01 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
          int m = sc.nextInt();
        //outter loop   
        for(int i = 0; i <=n; i++){
            // inner loop  (*****) yesa print hoga 
            for(int j=0; j<=m; j++){
                System.out.print("*");
            }
            System.out.println("*");
        }
    }
}