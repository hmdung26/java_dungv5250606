import com.mycompany.dungv5250606.Circle;
import com.mycompany.dungv5250606.Line;
import com.mycompany.dungv5250606.Point;
import com.mycompany.dungv5250606.Rectangle;
import com.mycompany.dungv5250606.Shape;
import com.mycompany.dungv5250606.Triangle;
import java.util.*;

public class Main {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Shape> list = new ArrayList<>();

        System.out.print("Nhap so luong hinh: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nChon loai hinh:");
            System.out.println("1. Circle");
            System.out.println("2. Line");
            System.out.println("3. Triangle");
            System.out.println("4. Rectangle");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // Circle
                    System.out.print("Nhap tam (x y): ");
                    double x = sc.nextDouble();
                    double y = sc.nextDouble();
                    System.out.print("Nhap ban kinh: ");
                    double r = sc.nextDouble();
                    list.add(new Circle(new Point(x, y), r));
                    break;

                case 2: // Line
                    System.out.print("Nhap diem A (x y): ");
                    Point a = new Point(sc.nextDouble(), sc.nextDouble());
                    System.out.print("Nhap diem B (x y): ");
                    Point b = new Point(sc.nextDouble(), sc.nextDouble());
                    list.add(new Line(a, b));
                    break;

                case 3: // Triangle
                    System.out.print("Nhap A (x y): ");
                    Point t1 = new Point(sc.nextDouble(), sc.nextDouble());
                    System.out.print("Nhap B (x y): ");
                    Point t2 = new Point(sc.nextDouble(), sc.nextDouble());
                    System.out.print("Nhap C (x y): ");
                    Point t3 = new Point(sc.nextDouble(), sc.nextDouble());
                    list.add(new Triangle(t1, t2, t3));
                    break;

                case 4: // Rectangle
                    System.out.print("Nhap A (x y): ");
                    Point r1 = new Point(sc.nextDouble(), sc.nextDouble());
                    System.out.print("Nhap B (x y): ");
                    Point r2 = new Point(sc.nextDouble(), sc.nextDouble());
                    System.out.print("Nhap C (x y): ");
                    Point r3 = new Point(sc.nextDouble(), sc.nextDouble());
                    System.out.print("Nhap D (x y): ");
                    Point r4 = new Point(sc.nextDouble(), sc.nextDouble());
                    list.add(new Rectangle(r1, r2, r3, r4));
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
                    i--;
            }
        }

        // hiển thị
        System.out.println("\nDanh sach hinh:");
        list.forEach(System.out::println);

        // tổng diện tích
        double totalArea = 0;
        for (Shape s : list) totalArea += s.area();
        System.out.println("Tong dien tich: " + totalArea);

        // max/min
        Shape max = list.get(0);
        Shape min = list.get(0);

        for (Shape s : list) {
            if (s.area() > max.area()) max = s;
            if (s.area() < min.area()) min = s;
        }

        System.out.println("Max area: " + max);
        System.out.println("Min area: " + min);

        // zoom
        System.out.print("\nNhap ti le zoom: ");
        double ratio = sc.nextDouble();

        for (Shape s : list) {
            s.zoom(ratio);
        }

        System.out.println("Sau khi zoom:");
        list.forEach(System.out::println);
    }
}