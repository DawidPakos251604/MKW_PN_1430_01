package pl.library.repository;

import com.datastax.oss.driver.api.core.CqlIdentifier;
import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import com.datastax.oss.driver.api.querybuilder.schema.CreateKeyspace;

import java.net.InetSocketAddress;

import static com.datastax.oss.driver.api.querybuilder.SchemaBuilder.createKeyspace;

public abstract class AbstractCassandraRepository implements AutoCloseable {

    protected static int closedCounter = 0;

    public AbstractCassandraRepository() {
    }

    private static CqlSession session;

//    public static CqlSession getDatabase() {
//        closedCounter++;
//        if (session == null) {
//            try {
//                // Najpierw próbujemy połączyć się z istniejącym keyspace
//                session = CqlSession.builder()
//                        .addContactPoint(new InetSocketAddress("cassandra1", 9042))
//                        .addContactPoint(new InetSocketAddress("cassandra2", 9043))
//                        .withLocalDatacenter("dc1")
//                        .withAuthCredentials("admin", "admin")
//                        .withKeyspace("library")
//                        .build();
//            } catch (Exception e) {
//                // Jeśli Keyspace nie istnieje, łączymy się bez keyspace
//                session = CqlSession.builder()
//                        .addContactPoint(new InetSocketAddress("cassandra1", 9042))
//                        .addContactPoint(new InetSocketAddress("cassandra2", 9043))
//                        .withLocalDatacenter("dc1")
//                        .withAuthCredentials("admin", "admin")
//                        .build();
//
//                // Tworzymy keyspace jeśli go nie ma
//                session.execute(
//                        createKeyspace("library")
//                                .ifNotExists()
//                                .withSimpleStrategy(1)
//                                .withDurableWrites(true)
//                                .build()
//                );
//
//                // Zamykamy starą sesję i tworzymy nową z Keyspace
//                session.close();
//                session = CqlSession.builder()
//                        .addContactPoint(new InetSocketAddress("cassandra1", 9042))
//                        .addContactPoint(new InetSocketAddress("cassandra2", 9043))
//                        .withLocalDatacenter("dc1")
//                        .withAuthCredentials("admin", "admin")
//                        .withKeyspace("library")
//                        .build();
//            }
//        }
//        return session;
//    }

    public static CqlSession getDatabase() {
        closedCounter++;
        if (session == null) {
            int retries = 5;
            while (retries-- > 0) {
                try {
                    // Połączenie tymczasowe z oboma węzłami bez keyspace
                    CqlSession tempSession = CqlSession.builder()
                            .addContactPoint(new InetSocketAddress("cassandra1", 9042))
                            .addContactPoint(new InetSocketAddress("cassandra2", 9043))
                            .withLocalDatacenter("dc1")
                            .withAuthCredentials("admin", "admin")
                            .build();

                    // Tworzymy keyspace jeśli nie istnieje
                    tempSession.execute(
                            "CREATE KEYSPACE IF NOT EXISTS library " +
                                    "WITH replication = {'class':'SimpleStrategy','replication_factor':2} " +
                                    "AND durable_writes = true;"
                    );
                    tempSession.close();

                    // Połączenie docelowe z keyspace
                    session = CqlSession.builder()
                            .addContactPoint(new InetSocketAddress("127.0.0.1", 9042))
                            .addContactPoint(new InetSocketAddress("127.0.0.1", 9043))
                            .withLocalDatacenter("dc1")
                            .withAuthCredentials("admin", "admin")
                            .withKeyspace("library")
                            .build();

                    return session;
                } catch (Exception e) {
                    System.out.println("Cassandra nie gotowa, retry...");
                    try { Thread.sleep(10000); } catch (InterruptedException ignored) {}
                }
            }
            throw new RuntimeException("Nie udało się połączyć z Cassandra po kilku próbach.");
        }
        return session;
    }

    public static void decrementCounter() {
        closedCounter--;
        if (closedCounter == 0 && session != null) {
            session.close();
            session = null;
        }
    }

    @Override
    public void close() throws Exception {
        decrementCounter();
    }

}