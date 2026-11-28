
/**
 * Represents a student with a name, age, and grade.
 */
public class Student {

    private static final int MAX_NAME_LENGTH = 100;

    private final String name;
    private final int age;
    private final double grade;

    /**
     * Creates a student after validating the provided information.
     *
     * @param name the student's name
     * @param age the student's age
     * @param grade the student's grade
     * @throws IllegalArgumentException if any information is invalid
     */
    public Student(String name, int age, double grade) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        name = name.trim();

        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                "Name cannot exceed " + MAX_NAME_LENGTH + " characters."
            );
        }

        if (name.chars().anyMatch(Character::isISOControl)) {
            throw new IllegalArgumentException(
                "Name cannot contain control characters."
            );
        }

        if (age < 1 || age > 120) {
            throw new IllegalArgumentException(
                "Age must be between 1 and 120."
            );
        }

        if (!Double.isFinite(grade) || grade < 0 || grade > 100) {
            throw new IllegalArgumentException(
                "Grade must be between 0 and 100."
            );
        }

        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    /**
     * Returns the student's information in a readable format.
     */
    @Override
    public String toString() {
        return "Name: " + name
            + "\nAge: " + age
            + "\nGrade: " + grade;
    }
}
