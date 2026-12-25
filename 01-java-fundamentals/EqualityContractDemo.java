import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Demonstrates the equals/hashCode contract with a value object.
 *
 * Run:
 *   javac --release 17 01-java-fundamentals/EqualityContractDemo.java
 *   java -ea -cp 01-java-fundamentals EqualityContractDemo
 *
 * The assertions are intentionally dependency-free so the example can be
 * compiled and executed with a standard JDK 17 installation.
 */
public class EqualityContractDemo {

    /**
     * A small immutable key: equality is based on both studentId and courseCode.
     * Immutable fields prevent a key's hash from changing while it is in a map.
     */
    static final class EnrollmentKey {
        private final String studentId;
        private final String courseCode;

        EnrollmentKey(String studentId, String courseCode) {
            this.studentId = Objects.requireNonNull(studentId, "studentId");
            this.courseCode = Objects.requireNonNull(courseCode, "courseCode");
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnrollmentKey that)) {
                return false;
            }
            return studentId.equals(that.studentId)
                    && courseCode.equals(that.courseCode);
        }

        @Override
        public int hashCode() {
            return Objects.hash(studentId, courseCode);
        }
    }

    public static void main(String[] args) {
        EnrollmentKey first = new EnrollmentKey("2026001", "CS101");
        EnrollmentKey sameValue = new EnrollmentKey("2026001", "CS101");
        EnrollmentKey differentCourse = new EnrollmentKey("2026001", "CS102");

        // Equal objects must have equal hash codes.
        assert first != sameValue;
        assert first.equals(sameValue);
        assert first.hashCode() == sameValue.hashCode();

        // A difference in any identity field makes the values unequal.
        assert !first.equals(differentCourse);
        assert !first.equals(null);
        assert first.equals(first); // reflexivity

        // HashSet uses equals + hashCode to identify duplicate values.
        Set<EnrollmentKey> enrollments = new HashSet<>();
        enrollments.add(first);
        enrollments.add(sameValue);
        enrollments.add(differentCourse);
        assert enrollments.size() == 2 : "equal keys should collapse to one entry";

        // HashMap can retrieve a value using a distinct but equal key instance.
        Map<EnrollmentKey, Integer> grades = new HashMap<>();
        grades.put(first, 95);
        assert grades.get(sameValue) == 95;

        System.out.println("All equals/hashCode assertions passed.");
    }
}
