package pl.library.benchmark;

import org.openjdk.jmh.annotations.*;
import pl.library.cache.CacheUtils;
import pl.library.cache.RedisClientProvider;
import pl.library.entity.Borrower;
import pl.library.entity.BorrowerType;
import pl.library.entity.Student;
import pl.library.repository.BorrowerRepositoryImpl;
import pl.library.repository.CachedBorrowerRepository;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)            // średni czas wywołania
@OutputTimeUnit(TimeUnit.MILLISECONDS)     // jednostki ms
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(2)
@State(Scope.Benchmark)
public class BorrowerReadBenchmark {

    private BorrowerRepositoryImpl mongoBorrowerRepo;
    private CachedBorrowerRepository cachedBorrowerRepo;
    private Borrower testBorrower;

    @Setup(Level.Iteration)
    public void setup() {
        // --- MongoDB ---
        mongoBorrowerRepo = new BorrowerRepositoryImpl();

        // --- Redis ---
        RedisClientProvider redisProvider = new RedisClientProvider("redis.properties");
        CacheUtils cacheUtils = new CacheUtils(redisProvider.getPool());
        cachedBorrowerRepo = new CachedBorrowerRepository(mongoBorrowerRepo, cacheUtils, Duration.ofMinutes(5));

        // --- Dodanie testowego Borrower ---
        BorrowerType student = new Student();
        testBorrower = new Borrower("Benchmark", "User", student);
        mongoBorrowerRepo.add(testBorrower);

        // --- Dodanie do cache (przygotowanie cache hit) ---
        cachedBorrowerRepo.findById(testBorrower.getId());
    }

    @Benchmark
    public Borrower readFromMongoWithoutCache() {
        // wymuszenie cache miss
        cachedBorrowerRepo.invalidateCache(testBorrower.getId());
        return cachedBorrowerRepo.findById(testBorrower.getId());
    }

    @Benchmark
    public Borrower readFromCacheHit() {
        // cache już zawiera testBorrower → trafienie
        return cachedBorrowerRepo.findById(testBorrower.getId());
    }
}
