# i2i-Academy-Redis-1
# Operation Redis: High-Volume Caching with Java

Bu proje, İstanbul Gedik Üniversitesi Yazılım Mühendisliği bölümündeki akademik gelişimim ve In-Memory (Bellek İçi) veri tabanlarının çalışma mantığını anlamak amacıyla geliştirilmiş bir performans ve stres testi uygulamasıdır. 

Geleneksel disk tabanlı veri tabanlarının yüksek yük altındaki darboğazlarını (latency) aşmak için Redis'in nasıl kullanılabileceği simüle edilmiştir.

## 🚀 Proje Amacı ve Kapsamı
Projenin temel amacı, Docker üzerinden izole bir Redis ortamı kurmak ve bir Java istemcisi (client) aracılığıyla yüksek hacimli veri yazma/okuma işlemlerini test etmektir. Proje, gerçek dünya senaryolarına uygun olması adına yerel makine yerine **Google Cloud Compute Engine (Sanal Makine)** üzerinde canlıya alınmıştır (deployed).

### Gerçekleştirilen Görevler:
* **Konteynerizasyon:** Resmi `redis:latest` ve `redisinsight:latest` imajları Docker kullanılarak Google Cloud VM üzerinde ayağa kaldırılmıştır.
* **Ağ ve Güvenlik:** Google Cloud VPC üzerinden dış bağlantılar (Ingress) için gerekli Firewall kuralları (Port 6379 ve 5540) yapılandırılmıştır.
* **Görsel Yönetim:** Veri tabanının canlı takibi ve yönetimi için RedisInsight GUI sisteme entegre edilmiştir.
* **Java Entegrasyonu ve Stres Testi:** Jedis kütüphanesi kullanılarak Redis sunucusuna TCP üzerinden bağlantı sağlanmış; 10.000 adet örnek `Person` (Kişi) nesnesi döngüsel olarak belleğe yazılmış ve başarıyla geri çekilerek doğrulanmıştır.

## 🛠️ Kullanılan Teknolojiler
* **Programlama Dili:** Java (JDK 17)
* **Bağımlılık Yönetimi:** Maven
* **Veri Tabanı / Önbellek:** Redis
* **Veri Tabanı Yönetim Aracı:** RedisInsight
* **Altyapı & Sanallaştırma:** Docker, Google Cloud Platform (GCP - Compute Engine)
* **Kütüphaneler:** Jedis (Redis Java Client)

## 📂 Proje Yapısı
* `src/main/java/org/example/Main.java`: Redis sunucusuna bağlanan ve 10.000 verilik stres testini yürüten ana sınıf.
* `src/main/java/org/example/Person.java`: Belleğe eklenecek kullanıcıların (id, name, age) özelliklerini barındıran veri modeli.
* `pom.xml`: Jedis ve proje yapılandırmalarını içeren Maven yapılandırma dosyası.

## ⚙️ Nasıl Çalıştırılır?
1. Repoyu yerel makinenize klonlayın:
   ```bash
   git clone [https://github.com/KULLANICI_ADIN/i2i-Academy-Redis-1.git](https://github.com/KULLANICI_ADIN/i2i-Academy-Redis-1.git)
