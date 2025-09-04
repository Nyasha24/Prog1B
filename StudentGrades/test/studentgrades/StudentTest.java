
package studentgrades;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    public void testAddMarkAndAverage() {
        Student student = new Student("Alice", 5);

        student.addMark(80);
        student.addMark(90);

        assertEquals(85.0, student.(), 0.01);
    }

    @Test
    public void testAverageWithNoMarks() {
        Student student = new Student("Bob", 5);

        assertEquals(0.0, student.getAverage(), 0.01);
    }

    @Test
    public void testAddMarkBeyondLimit() {
        Student student = new Student("Charlie", 2);

        student.addMark(50);
        student.addMark(60);
        student.addMark(70); 

        assertEquals(55.0, student.getAverage(), 0.01);
    }
}
