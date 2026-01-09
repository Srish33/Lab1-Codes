import java.util.*;
class Plate {
    double length, width;
    Plate (double length, double width) {
        this.length = length;
        this.width = width;
    }
    void display() {
        System.out.println("The length of the Plate: " +length);
        System.out.println("The Width of the Plate: " +width);
    }
}
class Box extends Plate {
    double height;
    Box (double length, double width, double height) {
        super (length, width);
        this.height = height;
    }
    void display() {
        System.out.println("The length of the Plate: " +length);
        System.out.println("The Width of the Plate: " +width);
        System.out.println("The Height of the Plate: " +height);
    }
}
class Woodbox extends Box {
    double thick;
    Woodbox (double length, double width, double height, double thick) {
        super (length, width, height);
        this.thick = thick;
    }

    void display() {
        System.out.println("The length of the Plate: " +length);
        System.out.println("The Width of the Plate: " +width);
        System.out.println("The Height of the Plate: " +height);
        System.out.println("The Thickness of the Plate: " +thick);
    }
}
public class dimension {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the Dimensions: ");
        double length = sc.nextDouble();
        double width = sc.nextDouble();
        double height = sc.nextDouble();
        double thick = sc.nextDouble();

        Plate p = new Plate(length, width);
        Box b = new Box(length, width, height);
        Woodbox wb = new Woodbox(length, width, height, thick);

        System.out.println("The dimension of Plate: ");
        p.display();
        System.out.println("\nThe dimension of Box: ");
        b.display();
        System.out.println("\nThe dimension of WoodBox: ");
        wb.display();



    }

}
