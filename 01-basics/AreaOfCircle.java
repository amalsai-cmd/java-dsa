import java.util.Scanner;
public class areaofcircle {

    public static void main(String[]args){
        double r;
        double area;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius of the circle :");
        r = sc.nextDouble();
       

        area = 3.14*r*r;
        System.out.println(area);
sc.close();
        
    }
    
}
