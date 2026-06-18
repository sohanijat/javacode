import java.util.*;
public class Cost{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        
        System.out.println("enter pencil price: ");
        float pencil = sc.nextFloat();

        
        System.out.println("enter pen price: ");
        float pen = sc.nextFloat();

        
        System.out.println("enter eraser price: ");
        float eraser  =sc.nextFloat();

        float total = pencil + pen + eraser;
        
        float gst = total*0.18f;

        float finalbill = gst+total;

        System.out.println("Total cost : " + total);

        System.out.println("GST : " + gst);

        System.out.println("FinalBill : " + finalbill );

        sc.close();
        
        

    }
}