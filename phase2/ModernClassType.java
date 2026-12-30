// sealed 
sealed class Shape permits Circle, Rectangle {}
final class Circle extends Shape {}
final class Rectangle extends Shape {}


record Point(int x, int y) {}
public class ModernClassType {
    public static void main(String[] args) {
        Point p1 = new Point(10, 20);
        Point p2 = new Point(10, 20);

        System.out.println(p1.x());           // 10
        System.out.println(p1);             // Point[x=10, y=20]
        System.out.println(p1.equals(p2));    // true
    }
}
// hear 