//package pl.library;
//
//import com.datastax.oss.driver.api.core.CqlSession;
//import pl.library.repository.AbstractCassandraRepository;
//
//public class Main {
//    public static void main(String[] args) {
//        try {
//            CqlSession session = AbstractCassandraRepository.getDatabase();
//            long count = session.execute("SELECT COUNT(*) FROM system_schema.keyspaces").one().getLong(0);
//            System.out.println("Połączenie OK, keyspaces: " + count);
//            session.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
