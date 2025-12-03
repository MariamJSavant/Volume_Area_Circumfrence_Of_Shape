import java.util.Scanner;

public class Formula {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double radius;
        int acceptedInput;

        System.out.print("Enter the radius: ");
        radius = scanner.nextDouble();
        System.out.print("Enter \n 1 For Area of a Circle. \n 2 Circumfrence of a Circle \n 3 Volume of a Sphere \n 4 Volume of a Cylinder: ");
        acceptedInput = scanner.nextInt();
          if (acceptedInput == 1){
              double area = Math.PI*Math.pow(2,radius);
              System.out.printf("Area of the Circle is : %.2f",area);
          } else if (acceptedInput ==2 ) {
              double circumfrence = 2*(Math.PI*radius);
              System.out.printf("Circumfrence of the Circle is : %.2f",circumfrence);
          } else if (acceptedInput == 3) {
             double volumeSphere=1.3*(Math.PI*Math.pow(3,radius));

             System.out.printf("Volume of the Sphere is : %.2f",volumeSphere);
          } else if (acceptedInput==4) {
              System.out.print("Enter the height of the Cylinder: ");
              double height =scanner.nextDouble();
              double volumeCylinder=(Math.pow(radius,2)*height)*Math.PI;
              System.out.printf("Volume of the Cylinder is : %.2f",volumeCylinder);
          }
    }
}

