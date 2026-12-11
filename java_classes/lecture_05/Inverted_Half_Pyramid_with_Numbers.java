package lecture_05;
import java.util.*;


public class Inverted_Half_Pyramid_with_Numbers {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int n = sc.nextInt();


        for(int i=1;i<=n;i++){
            for(int j = 1; j<=i;j++){
                System.out.print(number + " ");
                number++;
            }
            System.out.println();

        }

    }
    
}
