package pl.library.cache;

import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.HostAndPort;

import java.util.Objects;

public class RedisClientProvider {
    private final JedisPool pool;

    public RedisClientProvider(String host, int port) {
        JedisPoolConfig cfg = new JedisPoolConfig();
        cfg.setMaxTotal(50);
        cfg.setMaxIdle(10);
        cfg.setMinIdle(1);
        this.pool = new JedisPool(cfg, host, port);
    }

    public JedisPool getPool() {
        return pool;
    }

    public void close() {
        if (pool != null) pool.close();
    }
}
