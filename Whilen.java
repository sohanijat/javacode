import java.util.*;
public class Whilen{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int range = sc.nextInt();
        int n = 1;
        while(n<=range){
            System.out.print(n + " ");
            n++;
        }
        System.out.println();
        sc.close();
    }
}