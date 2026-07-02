import redis.clients.jedis.Jedis;
import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        // Cloud VM'deki Redis'e bağlan
        try (Jedis jedis = new Jedis("34.88.251.160", 6379)) {
            System.out.println("Cloud Redis Bağlantısı Başarılı!");

            // 10.000 dummy Person nesnesi oluşturma ve Redis'e ekleme
            for (int i = 1; i <= 10000; i++) {
                Person person = new Person(i, "Kullanici" + i, (i % 50) + 20);

                // Redis'e kaydetmek için nesneyi Map formatına çeviriyoruz
                Map<String, String> personMap = new HashMap<>();
                personMap.put("id", String.valueOf(person.getId()));
                personMap.put("name", person.getName());
                personMap.put("age", String.valueOf(person.getAge()));

                // Veriyi Redis'e Hash formatında ekliyoruz
                jedis.hset("person:" + i, personMap);
            }
            System.out.println("10.000 Person nesnesi Redis'e eklendi.");

            // Doğrulama için kayıtları geri çekme
            for (int i = 1; i <= 10000; i++) {
                Map<String, String> retrievedPerson = jedis.hgetAll("person:" + i);

                // Dokümanda istendiği gibi doğrulama için sadece birkaç tanesini (ilk 5 kayıt) konsola yazdırıyoruz
                if (i <= 5) {
                    System.out.println("Çekilen Kayıt " + i + ": " + retrievedPerson);
                }
            }
        } catch (Exception e) {
            System.err.println("Bağlantı Hatası: " + e.getMessage());
        }
    }
}