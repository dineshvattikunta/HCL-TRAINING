// Inheritance & Polymorphism: interfaces, abstract classes, overloading, overriding

class InheritancePolymorphism {

    // Interface defines a contract
    interface Payment {
        void pay(double amount);
    }

    // Abstract class can have both normal methods and abstract methods
    static abstract class Vehicle {
        String brand;

        Vehicle(String brand) {
            this.brand = brand;
        }

        abstract void start();

        void stop() {
            System.out.println(brand + " stopped.");
        }
    }

    // Subclass extending abstract class and implementing interface
    static class Car extends Vehicle implements Payment {
        Car(String brand) {
            super(brand);
        }

        // Method overriding (runtime polymorphism)
        @Override
        void start() {
            System.out.println(brand + " car started.");
        }

        @Override
        public void pay(double amount) {
            System.out.println("Paid " + amount + " for " + brand + " service.");
        }
    }

    // Method overloading (compile-time polymorphism)
    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }

        double add(double a, double b) {
            return a + b;
        }
    }

    public static void main(String[] args) {
        // Overloading demo
        Calculator calc = new Calculator();
        System.out.println("Sum of 2 ints: " + calc.add(5, 10));
        System.out.println("Sum of 3 ints: " + calc.add(5, 10, 15));
        System.out.println("Sum of doubles: " + calc.add(2.5, 3.5));

        // Overriding and dynamic dispatch (Parent reference, Child object)
        Vehicle myCar = new Car("Honda");
        myCar.start();
        myCar.stop();

        // Interface usage
        Payment p = new Car("Honda");
        p.pay(1500.0);
    }
}
