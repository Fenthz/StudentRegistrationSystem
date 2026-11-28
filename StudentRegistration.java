import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * Registers and displays students with basic validation.
 */
public class StudentRegistration {
    public static final int MIN_AGE = 1;
    public static final int MAX_AGE = 120;
    public static final int MAX_NAME_LENGTH = 100;
    public static final double MIN_GRADE = 0.0;
    public static final double MAX_GRADE = 100.0;

    private static final List<Student> students = new ArrayList<>();

    /**
     * Validates and adds a student.
     *
     * @param name  the student's name
     * @param age   the student's age
     * @param grade the student's grade
     * @return true when the student is added
     * @throws IllegalArgumentException when any value is invalid or the name is duplicated
     */
    public static boolean addStudent(String name, int age, double grade) {
        validateName(name);
        validateAge(age);
        validateGrade(grade);

        String normalizedName = name.trim().toLowerCase(Locale.ROOT);
        for (Student existing : students) {
            if (existing.getName().toLowerCase(Locale.ROOT).equals(normalizedName)) {
                throw new IllegalArgumentException("A student named \"" + name.trim()
                        + "\" is already registered.");
            }
        }

        students.add(new Student(name.trim(), age, grade));
        return true;
    }

    /**
     * Displays all registered students, or a message when the list is empty.
     */
    public static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    /**
     * Returns an unmodifiable snapshot of the registered students.
     *
     * @return a snapshot of registered students
     */
    public static List<Student> getStudents() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }

    /**
     * Removes all registered students.
     */
    public static void clearStudents() {
        students.clear();
    }

    /**
     * Backward-compatible name for {@link #addStudent(String, int, double)}.
     */
    public static void add(String name, int age, double grade) {
        addStudent(name, age, grade);
    }

    /**
     * Backward-compatible name for {@link #displayStudents()}.
     */
    public static void display() {
        displayStudents();
    }

    private static void validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null.");
        }

        String trimmedName = name.trim();
        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (trimmedName.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    "Name cannot exceed " + MAX_NAME_LENGTH + " characters.");
        }
        for (int index = 0; index < trimmedName.length(); index++) {
            char character = trimmedName.charAt(index);
            byte characterType = (byte) Character.getType(character);
            if (Character.isISOControl(character)
                    || characterType == Character.LINE_SEPARATOR
                    || characterType == Character.PARAGRAPH_SEPARATOR
                    || characterType == Character.FORMAT
                    || characterType == Character.SURROGATE) {
                throw new IllegalArgumentException("Name cannot contain control characters.");
            }
        }
    }

    private static void validateAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException(
                    "Age must be between " + MIN_AGE + " and " + MAX_AGE + ".");
        }
    }

    private static void validateGrade(double grade) {
        if (!Double.isFinite(grade) || grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException(
                    "Grade must be a finite value between " + MIN_GRADE
                            + " and " + MAX_GRADE + ".");
        }
    }

    public static void main(String[] args) {
        try {
            if (addStudent("Josh", 76, 91)) {
                System.out.println("Student Added!");
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Registration failed: " + exception.getMessage());
        }

        try {
            addStudent("Joshua", 15, 79);
        } catch (IllegalArgumentException exception) {
            System.out.println("Registration failed: " + exception.getMessage());
        }

        displayStudents();
    }
}
