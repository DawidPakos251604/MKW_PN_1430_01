package pl.library.cache;

import org.bson.types.ObjectId;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.utility.DockerImageName;
import pl.library.cache.CacheUtils;
import pl.library.entity.Book;
import redis.clients.jedis.JedisPool;
import pl.library.repository.*;

import java.time.Duration;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CachedRepositoryFallbackTest {

    private GenericContainer<?> redisContainer;
    private CachedBookRepository cachedBookRepo;
    private BookRepositoryImpl mongoRepo;
    private CacheUtils cacheUtils;

    private Book testBook;

    @BeforeAll
    void setUpAll() {
        // Uruchomienie Redis w Dockerze
        redisContainer = new GenericContainer<>(DockerImageName.parse("redis:7.0"))
                .withExposedPorts(6379);
        redisContainer.start();

        String address = redisContainer.getHost();
        Integer port = redisContainer.getMappedPort(6379);
        JedisPool pool = new JedisPool(address, port);
        cacheUtils = new CacheUtils(pool);

        mongoRepo = new BookRepositoryImpl();
        cachedBookRepo = new CachedBookRepository(mongoRepo, cacheUtils, Duration.ofMinutes(5));

        // Dodanie testowej książki do Mongo
        testBook = new Book("Fallback Test Book", 1);
        mongoRepo.add(testBook);

        // Pierwsze odczytanie zapisuje do cache
        cachedBookRepo.findById(testBook.getId());
    }

    @AfterAll
    void tearDownAll() {
        if (redisContainer != null) {
            redisContainer.stop();
        }
    }

    @Test
    void testFindByIdFallbackWhenRedisDown() {
        // Zamknięcie Redis – symulacja awarii
        redisContainer.stop();

        // Wywołanie metody – powinna pobrać dane z Mongo
        Book result = cachedBookRepo.findById(testBook.getId());

        assertNotNull(result);
        assertEquals(testBook.getTitle(), result.getTitle());
        assertEquals(testBook.isAvailable(), result.isAvailable());
    }
}
