import java.util.*;

// Assessment 1: Core Java practice combining OOP, exceptions, and collections

class CoreJavaAssessment {

    // Custom exceptions
    static class DuplicateIdException extends Exception {
        DuplicateIdException(String msg) { super(msg); }
    }

    static class NotFoundException extends RuntimeException {
        NotFoundException(String msg) { super(msg); }
    }

    // Student class with encapsulation and Comparable
    static class StudentInfo implements Comparable<StudentInfo> {
        private int id;
        private String name;
        private double gpa;

        StudentInfo(int id, String name, double gpa) {
            if (gpa < 0 || gpa > 10) {
                throw new IllegalArgumentException("GPA must be between 0 and 10");
            }
            this.id = id;
            this.name = name;
            this.gpa = gpa;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public double getGpa() { return gpa; }

        @Override
        public int compareTo(StudentInfo other) {
            return Integer.compare(this.id, other.id);
        }

        @Override
        public String toString() {
            return id + ": " + name + " (GPA " + gpa + ")";
        }
    }

    // Manager class using HashMap to store and sort students
    static class StudentManager {
        private Map<Integer, StudentInfo> students = new HashMap<>();

        void addStudent(StudentInfo s) throws DuplicateIdException {
            if (students.containsKey(s.getId())) {
                throw new DuplicateIdException("Student ID " + s.getId() + " already exists");
            }
            students.put(s.getId(), s);
        }

        StudentInfo getStudent(int id) {
            StudentInfo s = students.get(id);
            if (s == null) {
                throw new NotFoundException("Student not found for ID: " + id);
            }
            return s;
        }

        List<StudentInfo> getTopStudents() {
            List<StudentInfo> list = new ArrayList<>(students.values());
            list.sort((a, b) -> Double.compare(b.getGpa(), a.getGpa()));
            return list;
        }
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        try {
            manager.addStudent(new StudentInfo(101, "Aarav", 8.6));
            manager.addStudent(new StudentInfo(102, "Diya", 9.4));
            manager.addStudent(new StudentInfo(103, "Vikram", 8.1));
            manager.addStudent(new StudentInfo(101, "Copy", 7.0)); // triggers duplicate error
        } catch (DuplicateIdException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        System.out.println("Lookup ID 102: " + manager.getStudent(102));

        try {
            manager.getStudent(999);
        } catch (NotFoundException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        System.out.println("Students sorted by GPA:");
        for (StudentInfo s : manager.getTopStudents()) {
            System.out.println(" - " + s);
        }
    }
}
