package lecture_05;

import java.util.*;

public class Half_Pyramid_with_Numbers {
        public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = n;i>=1;i-- ){
            // outer loop
            for(int j = 1 ; j<=i;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
        }
    }