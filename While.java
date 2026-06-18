import java.util.Scanner;
public class While{
     public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int n= sc.nextInt();
        int i = 0;
     while(i<n){
         System.out.print("hello world");
         i++;
        sc.close();
     }
    }
}