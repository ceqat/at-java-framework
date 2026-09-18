import org.junit.jupiter.api.*;

public class FirstTest {

    @BeforeEach
    public void beforeEach() {
        System.out.println("New test starts");
    }

    @AfterEach
    public void afterEach() {
        System.out.println("test ends");
    }

    @BeforeAll
    public static void beforeAll() {
        System.out.println("All tests starts");
    }

    @AfterAll
    public static void afterAll() {
        System.out.println("All tests ends");
    }

    @DisplayName("Count sum")
    @Test
    public void calculate() {
        Assertions.assertEquals(4, 2 + 2);
        Assertions.assertNotEquals(5, 2 + 2);
    }

    @Disabled("Отключил тест чтобы аннотация была")
    @Test
    public void disabled() {
        System.out.println("Тут я просто отключил тест");
    }
}
