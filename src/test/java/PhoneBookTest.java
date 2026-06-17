import org.junit.jupiter.api.Test;
import ru.netology.PhoneBook;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PhoneBookTest {
    @Test
    public void testAdd() {
        PhoneBook pb = new PhoneBook();
        int count = pb.add("Alice", "12345");
        assertEquals(1, count);
    }

    @Test
    public void testFindByNumber() {
        PhoneBook pb = new PhoneBook();
        pb.add("Alice", "12345");
        pb.add("Bob", "67890");

        assertEquals("Alice", pb.findByNumber("12345"));
        assertEquals("Bob", pb.findByNumber("67890"));
        assertNull(pb.findByNumber("00000"));
    }

    @Test
    public void testFindByName() {
        PhoneBook pb = new PhoneBook();
        pb.add("Alice", "12345");
        pb.add("Bob", "67890");

        assertEquals("12345", pb.findByName("Alice"));
        assertEquals("67890", pb.findByName("Bob"));
        assertNull(pb.findByName("Charlie"));
    }
}
