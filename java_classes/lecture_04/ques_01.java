package lecture_04;
import java.util.*;


public class ques_01 {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    
        int sum = 0;
        for(int i = 1; i <= n ; i++ ){
            sum = sum + i;
        }
        System.out.print(sum);
    }
}
