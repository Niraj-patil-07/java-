package java_classes.lecture_03;

import java.util.Scanner;

public class problem_02 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();

    if(a==b){
        System.out.println("equal");
    }
    else if(a>b){
            System.out.println("a is greater than b");
        }
        else{
            System.out.print("b is greater than a");
        }
    }
}

