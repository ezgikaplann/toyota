# Hastane Yönetim Sistemi

Spring Framework ile geliştirilmiş modern hastane yönetim sistemi.

## Özellikler

### Ana Sayfa
- İki farklı giriş seçeneği: Doktor ve Hasta
- Modern ve kullanıcı dostu arayüz

### Doktor Modülü
- ✅ Doktor kaydı (İsim, Soyisim, Branş)
- ✅ Doktor bilgilerini güncelleme
- ✅ Doktor silme
- ✅ Müsaitlik tarihleri ekleme ve görüntüleme
- ✅ Takvim entegrasyonu

### Hasta Modülü
- ✅ Doktor listesini görüntüleme
- ✅ Doktor arama (isim, soyisim, branş)
- ✅ Seçilen doktorun müsaitlik takvimini görüntüleme
- ✅ Randevu için uygun tarihleri görme

## Teknoloji Stack

- **Backend:** Spring Boot 3.2.0
- **Database:** Microsoft SQL Server
- **Frontend:** Thymeleaf, Bootstrap 5, HTML5, CSS3, JavaScript
- **ORM:** Spring Data JPA / Hibernate
- **Build Tool:** Maven

## Kurulum ve Çalıştırma

### Gereksinimler
- Java 17 veya üzeri
- Maven 3.6 veya üzeri
- Microsoft SQL Server
- IDE (IntelliJ IDEA, Eclipse, VS Code)

### Veritabanı Kurulumu

1. Microsoft SQL Server'da `hastane` adında bir veritabanı oluşturun
2. Kullanıcı adı: `ezgi`, Şifre: `1234` ile bağlantı sağlayın
3. Uygulama ilk çalıştırıldığında gerekli tablolar otomatik oluşturulacaktır

### Uygulamayı Çalıştırma

1. **Proje klasörüne gidin:**
   ```bash
   cd hastane-yonetim-sistemi
   ```

2. **Maven bağımlılıklarını indirin:**
   ```bash
   mvn clean install
   ```

3. **Uygulamayı başlatın:**
   ```bash
   mvn spring-boot:run
   ```

4. **Tarayıcıda açın:**
   ```
   http://localhost:8080
   ```

### IDE ile Çalıştırma

1. Projeyi IDE'nize import edin
2. Maven dependencies'leri yenileyin
3. `HastaneYonetimSistemiApplication.java` dosyasını çalıştırın

## Kullanım

### Doktor Girişi
1. Ana sayfadan "Doktor Girişi" butonuna tıklayın
2. Yeni doktor eklemek için "Yeni Doktor Ekle" butonunu kullanın
3. Mevcut doktorları düzenlemek için düzenleme butonunu kullanın
4. Müsaitlik takvimini görüntülemek için takvim butonunu kullanın
5. Yeni müsaitlik tarihleri ekleyebilirsiniz

### Hasta Girişi
1. Ana sayfadan "Hasta Girişi" butonuna tıklayın
2. Sol panelden doktor listesini görüntüleyin
3. Arama kutusunu kullanarak doktor arayın
4. Doktor seçtiğinizde sağ panelde müsaitlik takvimi görüntülenir

## Veritabanı Şeması

### Tablolar

**doktor**
- id (bigint, primary key, auto increment)
- isim (nvarchar(255), not null)
- soyisim (nvarchar(255), not null)
- branş (nvarchar(255))

**musaitlik_tarihi**
- id (bigint, primary key, auto increment)
- doktor_id (bigint, foreign key)
- tarih (date, not null)
- baslangic_saati (time, not null)
- bitis_saati (time, not null)
- musait (bit, not null, default 1)

## API Endpoints

### Doktor API
- `GET /doktor/api/all` - Tüm doktorları listele
- `GET /doktor/api/{id}` - Doktor detayını getir
- `GET /doktor/api/{id}/musaitlik` - Doktorun müsaitlik tarihlerini getir
- `POST /doktor/api/{id}/musaitlik` - Yeni müsaitlik tarihi ekle
- `GET /doktor/api/ara?q={searchTerm}` - Doktor ara

### Web Sayfaları
- `GET /` - Ana sayfa
- `GET /doktor-giris` - Doktor giriş sayfası
- `GET /hasta-giris` - Hasta giriş sayfası

## Proje Yapısı

```
src/
├── main/
│   ├── java/com/hastane/
│   │   ├── HastaneYonetimSistemiApplication.java
│   │   ├── controller/
│   │   │   ├── HomeController.java
│   │   │   └── DoktorController.java
│   │   ├── entity/
│   │   │   ├── Doktor.java
│   │   │   └── MusaitlikTarihi.java
│   │   ├── repository/
│   │   │   ├── DoktorRepository.java
│   │   │   └── MusaitlikTarihiRepository.java
│   │   └── service/
│   │       └── DoktorService.java
│   └── resources/
│       ├── application.properties
│       └── templates/
│           ├── index.html
│           ├── doktor-giris.html
│           └── hasta-giris.html
└── pom.xml
```

## Katkıda Bulunma

1. Projeyi fork edin
2. Feature branch oluşturun (`git checkout -b feature/yeni-ozellik`)
3. Değişikliklerinizi commit edin (`git commit -am 'Yeni özellik eklendi'`)
4. Branch'inizi push edin (`git push origin feature/yeni-ozellik`)
5. Pull Request oluşturun

## Lisans

Bu proje eğitim amaçlı geliştirilmiştir.

## İletişim

Proje ile ilgili sorularınız için issue oluşturabilirsiniz.
