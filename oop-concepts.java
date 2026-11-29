// OOP Concepts: classes, fields, methods, constructors, this, super, access modifiers

class OOPConcepts {

    // Base class with private fields (encapsulation)
    static class Person {
        private String name;
        private int age;

        // Default constructor calling parameterized constructor with 'this()'
        public Person() {
            this("Unknown", 0);
        }

        // Parameterized constructor using 'this' to refer to current object fields
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }

        public void showInfo() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    // Child class using 'super' to call parent constructor and method
    static class Student extends Person {
        private String course;

        public Student(String name, int age, String course) {
            super(name, age); // calls Person constructor
            this.course = course;
        }

        @Override
        public void showInfo() {
            super.showInfo(); // calls Person showInfo
            System.out.println("Course: " + course);
        }
    }

    public static void main(String[] args) {
        // Using default constructor and setters
        Person p = new Person();
        p.setName("Rahul");
        p.setAge(23);
        p.showInfo();

        // Using child class with super
        Student s = new Student("Ananya", 21, "Java Full Stack");
        s.showInfo();
    }
}
