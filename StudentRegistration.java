import java.util.ArrayList;
public class StudentRegistration {

    static ArrayList<String> students = new ArrayList<>();

    public static void add(String n, int a, double g) { //This method should be named better, studentAdd or something like that. The parameters should be named better too, name, age, grade

        students.add(n); //The .add method is confusing?

        System.out.println("Student Added!");
        System.out.println("Name: " + n);
        System.out.println("Age: " + a);
        System.out.println("Grade: " + g);
    }

    public static void display() { //For the display method, it would be better to display all the information about the students.
        for (String s : students) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) { //test more edge cases?
        add("", -5, 150);
        add("John", 20, 85);
        add("John", 20, 85);
        display();
    }
}
