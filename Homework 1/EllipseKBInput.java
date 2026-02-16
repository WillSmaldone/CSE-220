import java.util.Scanner;

public class EllipseKBInput
{
    private double axisA;
    private double axisB;
    private double area;
    private double perimeter;
    
    public static void main(){
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter ellipse axis 1: ");
        double axisA = scan.nextDouble();
        
        System.out.print("Enter ellipse axis 2: ");
        double axisB = scan.nextDouble();
        
        double area = Math.PI * axisA * axisB;
        System.out.println("The ellipse has an area of " + area + ".");
        
        double perimeter = Math.PI * (axisA + axisB);
        System.out.print("A crude aproximation of its perimeter is "
        + perimeter + ".");
    }
}
