# Code Review: StudentRegistration.java
## Findings
1. **Naming conventions**
   - **Severity:** Low
   - **Location:** add, display
   - **Issue:** Parameters n, a, g and loop variable s are not descriptive.
   - **Recommendation:** Use name, age, grade and student.

2. **Naming conventions**
   - **Severity:** Low
   - **Location:** add, display
   - **Issue:** Method names do not say what is added or displayed.
   - **Recommendation:** Rename to addStudent and displayStudents.

3. **Logical errors**
   - **Severity:** High
   - **Location:** add
   - **Issue:** Only the name is stored. Age and grade are printed once and then lost.
   - **Recommendation:** Store all three values, for example in a Student object.

4. **Logical errors**
   - **Severity:** High
   - **Location:** add, main
   - **Issue:** Duplicates are accepted, so "John" is registered twice.
   - **Recommendation:** Check for an existing student before adding. A unique student ID is more reliable than a name, since two people can share one.

5. **Input validation**
   - **Severity:** High
   - **Location:** add
   - **Issue:** Empty, blank or null names are accepted.
   - **Recommendation:** Reject names that are null or blank after trimming.

6. **Input validation**
   - **Severity:** High
   - **Location:** add
   - **Issue:** Invalid ages such as -5 are accepted.
   - **Recommendation:** Define and enforce a minimum and maximum age.

7. **Input validation**
   - **Severity:** High
   - **Location:** add
   - **Issue:** Invalid grades such as 150 are accepted. Negative values and NaN would also pass.
   - **Recommendation:** Accept only finite values from 0 to 100.

8. **Logical errors**
   - **Severity:** Medium
   - **Location:** add
   - **Issue:** "Student Added!" always prints, and the caller has no way to detect a rejected registration.
   - **Recommendation:** Report success only after validation passes. Return a result or throw an exception on failure.

9. **Exception handling**
   - **Severity:** Medium
   - **Location:** add, main
   - **Issue:** Invalid data raises no error, and there is no error handling or error message.
   - **Recommendation:** Throw IllegalArgumentException for invalid data, catch it in the caller and show a clear message.

10. **Logical errors**
    - **Severity:** Low
    - **Location:** display
    - **Issue:** An empty list produces no output, which can look like a failure.
    - **Recommendation:** Print a message such as "No students registered."

11. **Duplicate code**
    - **Severity:** Low
    - **Location:** add, display
    - **Issue:** Student details are printed field by field in add, while display formats output separately.
    - **Recommendation:** Define the format once, for example in Student.toString().

12. **Security**
    - **Severity:** Medium
    - **Location:** add, display
    - **Issue:** Names are stored and printed without checks on length or control characters. A name containing line breaks could fake extra output lines.
    - **Recommendation:** Limit the length and reject control characters.

13. **Security / Maintainability**
    - **Severity:** Medium
    - **Location:** students field
    - **Issue:** The list is neither private nor final, so other classes in the same package can modify or replace it and bypass any checks.
    - **Recommendation:** Declare it private static final List<String> (or List<Student>) and change it only through methods.

14. **Maintainability**
    - **Severity:** Medium
    - **Location:** Whole class
    - **Issue:** There is no Student model, so adding a field means changing method signatures and output code.
    - **Recommendation:** Create a Student class.

15. **Code formatting / Maintainability**
    - **Severity:** Medium
    - **Location:** Whole class
    - **Issue:** Data storage, registration, output and program startup are all in one class, and add both stores and prints.
    - **Recommendation:** Separate the model, registration logic and display code.

16. **Maintainability**
    - **Severity:** Low
    - **Location:** main, validation rules
    - **Issue:** Sample data is hard-coded in main, and there is nowhere to define validation limits.
    - **Recommendation:** Move sample data into tests and define limits as named constants.

17. **Code formatting**
    - **Severity:** Low
    - **Location:** Whole class
    - **Issue:** Indentation is consistent, but there are no comments or Javadoc explaining the methods or their rules.
    - **Recommendation:** Add brief Javadoc to the class and public methods.

## Suggested fixes
1. Validation and error handling (findings 5 to 9)
2. Data storage and duplicates (findings 3, 4, 13, 14)
3. Naming, structure and remaining items
