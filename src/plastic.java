import java.util.*;
class TwoD_sheet{
    double length, breadth;
    TwoD_sheet (double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    double costofsheet() {
        double area = length*breadth;
        return area * 40;
    }
}
class ThreeD_box extends TwoD_sheet {
    double height;
    ThreeD_box (double length, double breadth, double height) {
        super(length, breadth);
        this.height=height;
    }
    double costofbox() {
        double volume = length * breadth * height;
        return volume * 60;
    }
}
public class plastic {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter Dimensions: ");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();
        double height = sc.nextDouble();

        TwoD_sheet t2 = new TwoD_sheet(length,breadth);
        ThreeD_box t3 = new ThreeD_box (length,breadth,height);

        System.out.println("The cost of plastic sheet is: "+ t2.costofsheet());
        System.out.println("The cost of plastic Box is: " +t3.costofbox());

    }


}
