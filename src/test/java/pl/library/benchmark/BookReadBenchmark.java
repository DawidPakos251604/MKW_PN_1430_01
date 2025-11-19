package pl.library.benchmark;

import org.openjdk.jmh.annotations.*;
import pl.library.cache.CacheUtils;
import pl.library.cache.RedisClientProvider;
import pl.library.entity.Book;
import pl.library.repository.BookRepositoryImpl;
import pl.library.repository.CachedBookRepository;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)           // średni czas wywołania
@OutputTimeUnit(TimeUnit.MILLISECONDS)    // jednostki ms
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(2)                                  // jedna instancja JVM
@State(Scope.Benchmark)
public class BookReadBenchmark {

    private BookRepositoryImpl mongoBookRepo;
    private CachedBookRepository cachedBookRepo;
    private Book testBook;

    @Setup(Level.Iteration)
    public void setup() {
        // --- MongoDB ---
        mongoBookRepo = new BookRepositoryImpl();

        // --- Redis ---
        RedisClientProvider redisProvider = new RedisClientProvider("redis.properties");
        CacheUtils cacheUtils = new CacheUtils(redisProvider.getPool());
        cachedBookRepo = new CachedBookRepository(mongoBookRepo, cacheUtils, Duration.ofMinutes(5));

        // --- Dodanie testowej książki ---
        testBook = new Book("Benchmark Book", 0);
        mongoBookRepo.add(testBook);

        // --- Dodanie testBook do cache ---
        cachedBookRepo.findById(testBook.getId());  // cache już zawiera książkę
    }

    @Benchmark
    public Book readFromMongoWithoutCache() {
        // wymuszenie cache miss
        cachedBookRepo.invalidateCache(testBook.getId());
        return cachedBookRepo.findById(testBook.getId());
    }

    @Benchmark
    public Book readFromCacheHit() {
        // teraz cache już zawiera testBook, więc trafienie
        return cachedBookRepo.findById(testBook.getId());
    }
}
