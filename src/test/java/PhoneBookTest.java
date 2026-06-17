import org.junit.jupiter.api.Test;
import ru.netology.PhoneBook;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void testPrintAllNames() {
        PhoneBook pb = new PhoneBook();
        pb.add("Charlie", "11111");
        pb.add("Alice", "22222");
        pb.add("Bob", "33333");

        // Перехватываем вывод в консоль
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));

        pb.printAllNames();

        String output = out.toString();
        assertTrue(output.contains("Alice"));
        assertTrue(output.contains("Bob"));
        assertTrue(output.contains("Charlie"));
        assertTrue(output.indexOf("Alice") < output.indexOf("Bob"));
        assertTrue(output.indexOf("Bob") < output.indexOf("Charlie"));

        System.setOut(System.out); // возвращаем обратно
    }
}
