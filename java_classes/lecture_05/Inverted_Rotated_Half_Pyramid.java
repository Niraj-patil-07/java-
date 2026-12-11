package lecture_05;
import java.util.*;

public class Inverted_Rotated_Half_Pyramid{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1 ; i <= n;i++){
            for(int j = 1 ;j<=n-i;j++){  //-- mat lagana
                System.out.print(" ");
            }
            for(int j= 1 ;j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    
}
