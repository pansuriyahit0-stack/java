// package phase2;

class Car {
    // Fields (state)
    String brand;
    int speed;

    // Method (behavior)
    void drive() {
        System.out.println(brand + " is driving at " + speed + " km/h");
    }
}
public class ClassAndObject {
    public static void main(String[] args) {
        // Creating an object using the 'new' keyword
        Car myCar1 = new Car();
        myCar1.brand = "Toyota";
        myCar1.speed = 80;
        myCar1.drive(); // Output: Toyota is driving at 80 km/h

        Car myCar2 = new Car();
        myCar2.brand = "Toyota";
        myCar2.speed = 80;
        myCar1.drive(); // Output: Toyota is driving at 80 km/h

        // both are store in heap memory but buth has diff area i mean that not like String
    }
}
