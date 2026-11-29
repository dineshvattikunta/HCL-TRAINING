// Control Flow: if-else, switch, while, do-while, for, enhanced for, break, continue

class ControlFlow {
    public static void main(String[] args) {
        // if / else if / else
        int marks = 84;
        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 80) {
            System.out.println("Grade: A");
        } else {
            System.out.println("Grade: B");
        }

        // switch case
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Other day");
        }

        // while loop
        int i = 1;
        System.out.print("While loop: ");
        while (i <= 3) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        // do-while loop (runs at least once)
        int x = 10;
        do {
            System.out.println("Do-while ran once with x = " + x);
        } while (x < 5);

        // for loop
        System.out.print("For loop: ");
        for (int j = 1; j <= 5; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        // enhanced for loop (for-each)
        String[] skills = {"Java", "SQL", "Spring"};
        System.out.print("Skills: ");
        for (String skill : skills) {
            System.out.print(skill + " ");
        }
        System.out.println();

        // break and continue
        System.out.print("Skip 3 and stop at 6: ");
        for (int k = 1; k <= 10; k++) {
            if (k == 3) continue; // skips 3
            if (k == 6) break;    // exits loop
            System.out.print(k + " ");
        }
        System.out.println();
    }
}
