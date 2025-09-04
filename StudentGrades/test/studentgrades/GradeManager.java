package studentgrades;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeManagerTest {

    @Test
    public void testAddAndFindStudent() {
        GradeManager manager = new GradeManager();
        Student student = new Student("David", 5);

        manager.addStudent(student);

        Student found = manager.findStudent("David");
        assertNotNull(found);
        assertEquals("David", found.getName());
    }

    @Test
    public void testFindStudentNotFound() {
        GradeManager manager = new GradeManager();

        Student found = manager.findStudent("Eve");
        assertNull(found);
    }
}
