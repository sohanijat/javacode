import java.util.*;
public class pracc{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        
        if(n <= -1){
            System.out.println("negative");
        }else if(n == 0){
            System.out.println("zero");
        }else if(n >= 1){
            System.out.println("positive");
        }else{
            System.out.println("invalid");
            sc.close();
        }
    }
}