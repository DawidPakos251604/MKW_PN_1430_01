package pl.library.cache;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.time.Duration;
import java.util.Optional;

public class CacheUtils {
    private final JedisPool pool;
    private final ObjectMapper mapper = new ObjectMapper();

    public CacheUtils(JedisPool pool) {
        this.pool = pool;
    }

    public <T> Optional<T> get(String key, Class<T> clazz) {
        try (Jedis jedis = pool.getResource()) {
            String val = jedis.get(key);
            if (val == null) return Optional.empty();
            T obj = mapper.readValue(val, clazz);
            return Optional.ofNullable(obj);
        } catch (JedisConnectionException e) {
            // Redis down -> caller should fallback to DB
            return Optional.empty();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public <T> void put(String key, T value, Duration ttl) {
        try (Jedis jedis = pool.getResource()) {
            String s = mapper.writeValueAsString(value);
            if (ttl != null && !ttl.isZero() && !ttl.isNegative()) {
                jedis.setex(key, (int) ttl.getSeconds(), s);
            } else {
                jedis.set(key, s);
            }
        } catch (JedisConnectionException e) {
            // swallow, allow application to continue without cache
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public void invalidate(String key) {
        try (Jedis jedis = pool.getResource()) {
            jedis.del(key);
        } catch (JedisConnectionException e) {
            // ignore
        }
    }
}