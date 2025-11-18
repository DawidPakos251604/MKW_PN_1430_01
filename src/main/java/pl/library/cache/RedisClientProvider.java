package pl.library.cache;

import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class RedisClientProvider implements AutoCloseable {

    private String connectionString;
    private JedisPool pool;

    public RedisClientProvider() {
        this.connectionString = "redis://localhost:6379";
        initPool();
    }

    public RedisClientProvider(String configFile) {
        Properties props = new Properties();

        try (InputStream input = getClass().getClassLoader().getResourceAsStream(configFile)) {
            if (input == null) {
                throw new RuntimeException("Nie znaleziono pliku konfiguracyjnego: " + configFile);
            }
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Błąd podczas ładowania konfiguracji Redis", e);
        }

        this.connectionString = props.getProperty("redis.connectionstring");
        if (this.connectionString == null) {
            throw new RuntimeException("Brak klucza redis.connectionstring w konfiguracji");
        }

        initPool();
    }

    private void initPool() {
        // connectionstring parsowany automatycznie przez Jedis
        JedisPoolConfig cfg = new JedisPoolConfig();
        cfg.setMaxTotal(50);
        cfg.setMaxIdle(10);
        cfg.setMinIdle(1);

        this.pool = new JedisPool(connectionString);
    }

    public JedisPool getPool() {
        return pool;
    }

    @Override
    public void close() {
        if (pool != null) {
            pool.close();
        }
    }
}
