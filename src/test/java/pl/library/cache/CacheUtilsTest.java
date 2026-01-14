//package pl.library.cache;
//
//import org.bson.types.ObjectId;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.AfterAll;
//import org.testcontainers.containers.GenericContainer;
//import org.testcontainers.utility.DockerImageName;
//import pl.library.entity.*;
//import redis.clients.jedis.JedisPool;
//
//import java.time.Duration;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class CacheUtilsTest {
//
//    private static GenericContainer<?> redisContainer;
//    private static CacheUtils cacheUtils;
//    BorrowerType student = new Student();
//    BorrowerType professor = new Professor();
//
//    @BeforeAll
//    static void setUp() {
//        // Uruchomienie Redis w Dockerze
//        redisContainer = new GenericContainer<>(DockerImageName.parse("redis:7.0"))
//                .withExposedPorts(6379);
//        redisContainer.start();
//
//        // Połączenie JedisPool do RedisContainer
//        String address = redisContainer.getHost();
//        Integer port = redisContainer.getMappedPort(6379);
//        JedisPool pool = new JedisPool(address, port);
//
//        cacheUtils = new CacheUtils(pool);
//    }
//
//    @AfterAll
//    static void tearDown() {
//        if (redisContainer != null) {
//            redisContainer.stop();
//        }
//    }
//
//    static class TestObject {
//        public String name;
//        public int value;
//
//        public TestObject() {}
//
//        public TestObject(String name, int value) {
//            this.name = name;
//            this.value = value;
//        }
//    }
//
//    @Test
//    void testPutAndGet() {
//        String key = "test:key";
//        TestObject obj = new TestObject("hello", 42);
//
//        cacheUtils.put(key, obj, Duration.ofSeconds(5));
//
//        Optional<TestObject> retrieved = cacheUtils.get(key, TestObject.class);
//
//        assertTrue(retrieved.isPresent());
//        assertEquals("hello", retrieved.get().name);
//        assertEquals(42, retrieved.get().value);
//    }
//
//    @Test
//    void testInvalidate() {
//        String key = "test:del";
//        TestObject obj = new TestObject("bye", 99);
//
//        cacheUtils.put(key, obj, Duration.ofSeconds(5));
//        cacheUtils.invalidate(key);
//
//        Optional<TestObject> retrieved = cacheUtils.get(key, TestObject.class);
//        assertFalse(retrieved.isPresent());
//    }
//    @Test
//    void testBookPutAndGet() {
//        Book book = new Book("Wiedźmin: Ostatnie życzenie", 0);
//        String key = "book:" + book.getId().toString();
//
//        cacheUtils.put(key, book, Duration.ofSeconds(10));
//        Optional<Book> retrieved = cacheUtils.get(key, Book.class);
//
//        assertTrue(retrieved.isPresent());
//        assertEquals(book.getTitle(), retrieved.get().getTitle());
//        assertEquals(book.isAvailable(), retrieved.get().isAvailable());
//    }
//
//    @Test
//    void testBorrowerPutAndGet() {
//        Borrower borrowerS = new Borrower("Jan", "Kowalski", student);
//        String key1 = "borrower:" + borrowerS.getId().toHexString();
//
//        cacheUtils.put(key1, borrowerS, Duration.ofSeconds(10));
//        Optional<Borrower> retrieved = cacheUtils.get(key1, Borrower.class);
//
//        assertTrue(retrieved.isPresent());
//        assertEquals(borrowerS.getFirstname(), retrieved.get().getFirstname());
//        assertEquals(borrowerS.getLastname(), retrieved.get().getLastname());
//        assertEquals(borrowerS.getBorrowerType().getClass(), retrieved.get().getBorrowerType().getClass());
//
//        Borrower borrowerP = new Borrower("Jan", "Kowalski", professor);
//        String key2 = "borrower:" + borrowerP.getId().toHexString();
//
//        cacheUtils.put(key2, borrowerP, Duration.ofSeconds(10));
//        retrieved = cacheUtils.get(key2, Borrower.class);
//
//        assertTrue(retrieved.isPresent());
//        assertEquals(borrowerP.getFirstname(), retrieved.get().getFirstname());
//        assertEquals(borrowerP.getLastname(), retrieved.get().getLastname());
//        assertEquals(borrowerP.getBorrowerType().getClass(), retrieved.get().getBorrowerType().getClass());
//    }
//
//    @Test
//    void testInvalidateBook() {
//        String key = "book:" + new ObjectId().toHexString();
//        Book book = new Book("Hobbit", 3);
//
//        cacheUtils.put(key, book, Duration.ofSeconds(10));
//        cacheUtils.invalidate(key);
//
//        Optional<Book> retrieved = cacheUtils.get(key, Book.class);
//        assertFalse(retrieved.isPresent());
//    }
//
//    @Test
//    void testInvalidateBorrower() {
//        String key1 = "borrower:" + new ObjectId().toHexString();
//        Borrower borrowerS = new Borrower("Anna", "Nowak", student);
//
//        cacheUtils.put(key1, borrowerS, Duration.ofSeconds(10));
//        cacheUtils.invalidate(key1);
//
//        Optional<Borrower> retrieved = cacheUtils.get(key1, Borrower.class);
//        assertFalse(retrieved.isPresent());
//
//        String key2 = "borrower:" + new ObjectId().toHexString();
//        Borrower borrowerP = new Borrower("Anna", "Nowak", professor);
//
//        cacheUtils.put(key2, borrowerP, Duration.ofSeconds(10));
//        cacheUtils.invalidate(key2);
//
//        retrieved = cacheUtils.get(key2, Borrower.class);
//        assertFalse(retrieved.isPresent());
//    }
//
//}
