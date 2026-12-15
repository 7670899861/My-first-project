// import java.util.Scanner;

// public class Areaandperimeter {
//     public static void main(String[] args) {
//         Scanner Sc = new Scanner(System.in);
//         int l,b;
//         System.out.println("Enter the length of the rectangle");
//         l = Sc.nextInt();
//         System.out.println("Enter the bredth of the rectangle");
//         b = Sc.nextInt();
//         int area = l*b;
        
//         int perimeter = 2*(l+b);
//     }
    
// }


import java.util.Scanner;

public class Areaandperimeter {
    public static void main(String[] args) {

        Scanner Sc = new Scanner(System.in);

        int l, b;

        System.out.println("Enter the length of the rectangle:");
        l = Sc.nextInt();

        System.out.println("Enter the breadth of the rectangle:");
        b = Sc.nextInt();

        int area = l * b;
        int perimeter = 2 * (l + b);

        System.out.println("Area of rectangle = " + area);
        System.out.println("Perimeter of rectangle = " + perimeter);
    }
}