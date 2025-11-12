import java.util.*;//bring arrays comparator, list,set hascode and linking the hashcode
import java.util.stream.Collectors; // to gather results in list

public class comparison {

    // --- Student class implementing equality and comparison
    static final class Student implements Comparable<Student> { //implements equality and comparision
        private final int studentID; //data encapsulation and setting the final value
        private final String name;
        private final double grade;

        public Student(int studentID, String name, double grade) { // a constructor to assign values in all three fields
            this.studentID = studentID;
            this.name = name;
            this.grade = grade;
        }
// Read-only access to the private fields.
        public int getStudentID() { return studentID; }
        public String getName() { return name; }
        public double getGrade() { return grade; }

        // equals and hashCode based on unique ID
        @Override //This checks if both references point to the exact same object in memory.

        public boolean equals(Object o) {
            if (this == o) return true;
            // instanceof checks type
            if (!(o instanceof Student)) return false;
            Student s = (Student) o;
            return this.studentID == s.studentID;
        }
//Student a = new Student(1001, "Alice", 90);
//Student b = a; // here a and b are the same object and condition return zrue immediately



// creates the unique integer based on the studentID

        @Override
        public int hashCode() {
            return Integer.hashCode(studentID);
        }

        // Natural ordering: grade DESC → name ASC → ID ASC
        //defines how to sort or compare two students
        @Override
        public int compareTo(Student other) {
            int byGrade = Double.compare(other.grade, this.grade);
            if (byGrade != 0) return byGrade; // if grade is not equal sorting is decided
            int byName = this.name.compareToIgnoreCase(other.name);
            if (byName != 0) return byName;
            return Integer.compare(this.studentID, other.studentID); // grade and name are same it returns the final result
        }

        @Override // method to control the output of student
        public String toString() {
            return String.format("Student{id=%d, name='%s', grade=%.2f}", studentID, name, grade);
        }

        // Custom comparators
        //creating two comparator object by name
        public static final Comparator<Student> BY_NAME =
                Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER)
                        .thenComparingInt(Student::getStudentID);
        //creating two comparator object by id
        public static final Comparator<Student> BY_ID =
                Comparator.comparingInt(Student::getStudentID);
    }

    // ---  to find the  duplicate students in the array (same ID)
    //hashcode part which stores unique values no duplicates
    static List<Student> findDuplicates(Student[] students) {
        Set<Student> seen = new HashSet<>();
        Set<Student> dups = new LinkedHashSet<>();
        for (Student s : students) {
            if (!seen.add(s)) dups.add(s); // if false
        }
        return new ArrayList<>(dups); //then return the new list
    }

    // --- Search by ID ---
    static Optional<Student> searchById(Student[] students, int id) {
        for (Student s : students) { // looping through every student in the array
            if (s.getStudentID() == id) return Optional.of(s);
        }
        return Optional.empty(); // if not found then return empty
    }

    // --- Search by name (case-insensitive) ---
    static List<Student> searchByName(Student[] students, String name) {
        String query = name.trim().toLowerCase();
        return Arrays.stream(students)
                .filter(s -> s.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }

    // --- Demonstration of the main method
    public static void main(String[] args) { // created and array for student
        Student[] students = {
                new Student(1001, "Alice", 87.5),
                new Student(1002, "Bob", 91.0),
                new Student(1003, "Charlie", 79.0),
                new Student(1004, "Diana", 91.0),
                new Student(1002, "Robert (duplicate ID)", 70.0), // duplicate ID with Bob
                new Student(1005, "alice", 88.0) // case-insensitive name duplicate
        };

        System.out.println("Original list:");
        print(students);

        // testing the equal method
        System.out.println("\nEquality demo (same ID = equal):");
        Student bob = students[1];
        Student test = new Student(1002, "Bobby", 60.0);
        System.out.println("Bob equals test? " + bob.equals(test));

        // Sort by grade (natural) descending order
        Student[] byGrade = Arrays.copyOf(students, students.length); // makes a copz of the original array
        Arrays.sort(byGrade);
        System.out.println("\nSorted by grade (DESC):");
        print(byGrade); // return the grade by descending order

        // Sort by name (custom comparator)
        //get the student by name with  alphabatical order
        Student[] byName = Arrays.copyOf(students, students.length);
        Arrays.sort(byName, Student.BY_NAME);
        System.out.println("\nSorted by name (A–Z):");
        print(byName);

        // displazs the srtudent with duplicates id
        List<Student> duplicates = findDuplicates(students); // find duplicate
        System.out.println("\nDuplicates (same ID):");
        if (duplicates.isEmpty()) System.out.println("None"); //if no duplicates then print none
        else duplicates.forEach(System.out::println);

        // Search by ID and name
        System.out.println("\nSearch by ID (1003):");
        System.out.println(searchById(students, 1003).orElse(null));

        System.out.println("\nSearch by name contains 'ali':");
        searchByName(students, "ali").forEach(System.out::println);
    }

    private static void print(Student[] arr) {
        for (Student s : arr) System.out.println(s);
    }
}
