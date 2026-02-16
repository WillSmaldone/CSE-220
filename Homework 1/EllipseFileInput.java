import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class EllipseFileInput
{
    private double axisA;
    private double axisB;
    private double area;
    private double perimeter;
    
    public static void main(){
        Scanner scan = null;
        try {
            scan = new Scanner(new File("EllipseAxes.txt"));
        } catch (Exception ex) {
            System.out.println("Can not open file.");
            System.exit(0);
        }
        double axisA = scan.nextDouble();
        double axisB = scan.nextDouble();
        
        double area = Math.PI * axisA * axisB;
        System.out.println("The ellipse has an area of " + area + ".");
        
        double perimeter = Math.PI * (axisA + axisB);
        System.out.println("A crude aproximation of its perimeter is "
        + perimeter + ".");
    }
}