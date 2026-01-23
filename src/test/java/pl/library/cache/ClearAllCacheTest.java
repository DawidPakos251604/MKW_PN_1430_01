//package pl.library.cache;
//
//import org.bson.types.ObjectId;
//import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import org.testcontainers.containers.GenericContainer;
//import org.testcontainers.utility.DockerImageName;
//import pl.library.entity.*;
//import pl.library.repository.*;
//import redis.clients.jedis.JedisPool;
//
//import java.time.Duration;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//public class ClearAllCacheTest {
//
//    private static GenericContainer<?> redisContainer;
//    private static CacheUtils cacheUtils;
//    BorrowerType student = new Student();
//    BorrowerType professor = new Professor();
//    static BookRepositoryImpl bookRepo;
//    static BorrowerRepository borrowerRepo;
//    static Duration ttl;
//    static CachedBookRepository cachedBookRepo;
//    static CachedBorrowerRepository cachedBorrowerRepo;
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
//        bookRepo = new BookRepositoryImpl();
//        borrowerRepo = new BorrowerRepositoryImpl();
//        ttl = Duration.ofMinutes(5);
//        cachedBookRepo =
//                new CachedBookRepository(bookRepo, cacheUtils, ttl);
//
//        cachedBorrowerRepo =
//                new CachedBorrowerRepository(borrowerRepo, cacheUtils, ttl);
//    }
//
//    @AfterAll
//    static void tearDown() {
//        if (redisContainer != null) {
//            redisContainer.stop();
//        }
//    }
//
//    @Test
//    void testClearAllCache() {
//        Book book1 = new Book("Test Book 1", 0);
//        Book book2 = new Book("Test Book 2", 0);
//        Borrower borrowerS = new Borrower("Jan", "Kowalski", student);
//        Borrower borrowerP = new Borrower("Jan", "Kowalski", professor);
//        cachedBookRepo.add(book1);
//        cachedBookRepo.add(book2);
//        cachedBookRepo.findById(book1.getId());
//        cachedBookRepo.findById(book2.getId());
//
//        cachedBorrowerRepo.add(borrowerS);
//        cachedBorrowerRepo.add(borrowerP);
//        cachedBorrowerRepo.findById(borrowerS.getId());
//        cachedBorrowerRepo.findById(borrowerP.getId());
//
//
//        // --- Wczytaj z cache ---
//        Optional<Book> cached1 = cacheUtils.get("book:" + book1.getId().toHexString(), Book.class);
//        Optional<Book> cached2 = cacheUtils.get("book:" + book2.getId().toHexString(), Book.class);
//        Optional<Borrower> cached3 = cacheUtils.get("borrower:" + borrowerS.getId().toHexString(), Borrower.class);
//        Optional<Borrower> cached4 = cacheUtils.get("borrower:" + borrowerP.getId().toHexString(), Borrower.class);
//        assertTrue(cached1.isPresent());
//        assertTrue(cached2.isPresent());
//        assertTrue(cached3.isPresent());
//        assertTrue(cached4.isPresent());
//
//        // --- Wywołaj clearAllCache ---
//        cachedBookRepo.clearAllCache();
//        cachedBorrowerRepo.clearAllCache();
//
//        // --- Sprawdź, że cache jest pusty ---
//        cached1 = cacheUtils.get("book:" + book1.getId().toHexString(), Book.class);
//        cached2 = cacheUtils.get("book:" + book2.getId().toHexString(), Book.class);
//        cached3 = cacheUtils.get("borrower:" + borrowerS.getId().toHexString(), Borrower.class);
//        cached4 = cacheUtils.get("borrower:" + borrowerP.getId().toHexString(), Borrower.class);
//        assertTrue(cached1.isEmpty());
//        assertTrue(cached2.isEmpty());
//        assertTrue(cached3.isEmpty());
//        assertTrue(cached4.isEmpty());
//    }
//
//}
