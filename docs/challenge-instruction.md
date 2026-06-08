# Spring Basic Coding Challenge
## Topic: Config Properties, Resource Loader, YAML, dan Message Source

## Objective

Peserta memahami cara Spring Boot membaca konfigurasi aplikasi dari file YAML, mengambil resource dari folder resources, dan menggunakan MessageSource untuk membuat pesan dinamis.

---

# Challenge: Mini Store Configuration App

## Scenario

Kamu diminta membuat aplikasi Spring Boot sederhana untuk membaca konfigurasi toko dari application.yml, membaca file banner dari resources, dan menampilkan pesan menggunakan MessageSource.

Aplikasi tidak perlu database dan tidak perlu REST API.

Output cukup ditampilkan melalui CommandLineRunner.

---

# Requirement

Buat aplikasi Spring Boot dengan fitur:

1. Membaca konfigurasi toko dari application.yml
2. Membaca file teks dari folder resources
3. Menampilkan message berdasarkan file messages.properties
4. Menjalankan semua output saat aplikasi startup

---

# Project Structure

text src/main/java/com/example/configchallenge ├── ConfigChallengeApplication.java ├── config │   └── StoreProperties.java ├── service │   ├── StoreInfoService.java │   ├── ResourceReaderService.java │   └── GreetingMessageService.java └── runner     └── AppRunner.java  src/main/resources ├── application.yml ├── banner-store.txt ├── messages.properties └── messages_id.properties

---

# Part 1 - Application Properties menggunakan YAML

## Task

Buat file:

text src/main/resources/application.yml

Isi:

yaml store:   name: "Indivara Mini Store"   city: "Jakarta"   currency: "IDR"   max-daily-order: 100   active: true

Buat class:

java @ConfigurationProperties(prefix = "store") @Component public class StoreProperties {      private String name;     private String city;     private String currency;     private Integer maxDailyOrder;     private Boolean active;      // getter setter }

## Expected Output

text Store Name      : Indivara Mini Store Store City      : Jakarta Currency        : IDR Max Daily Order : 100 Active          : true

## Learning Point

Peserta memahami:

- application.yml
- @ConfigurationProperties
- Binding YAML ke Java class
- Struktur konfigurasi yang rapi

---

# Part 2 - Resource Loader

## Task

Buat file:

text src/main/resources/banner-store.txt

Isi:

text ==========================    INDIVARA MINI STORE ==========================

Buat service:

java @Service public class ResourceReaderService {      private final ResourceLoader resourceLoader;      public ResourceReaderService(ResourceLoader resourceLoader) {         this.resourceLoader = resourceLoader;     }      public String readBanner() {         // TODO:         // 1. Load file classpath:banner-store.txt         // 2. Baca isi file         // 3. Return sebagai String     } }

## Expected Output

text ==========================    INDIVARA MINI STORE ==========================

## Learning Point

Peserta memahami:

- ResourceLoader
- classpath:
- Membaca file dari src/main/resources

---

# Part 3 - Message Source

## Task

Buat file:

text src/main/resources/messages.properties

Isi:

properties store.greeting=Welcome to {0} located in {1} store.status.active=Store is currently active store.status.inactive=Store is currently inactive

Buat file:

text src/main/resources/messages_id.properties

Isi:

properties store.greeting=Selamat datang di {0} yang berlokasi di {1} store.status.active=Toko sedang aktif store.status.inactive=Toko sedang tidak aktif

Buat service:

java @Service public class GreetingMessageService {      private final MessageSource messageSource;     private final StoreProperties storeProperties;      public GreetingMessageService(             MessageSource messageSource,             StoreProperties storeProperties     ) {         this.messageSource = messageSource;         this.storeProperties = storeProperties;     }      public String getGreeting(Locale locale) {         // TODO:         // return message store.greeting     }      public String getStatus(Locale locale) {         // TODO:         // return store.status.active / inactive     } }

## Expected Output English

text Welcome to Indivara Mini Store located in Jakarta Store is currently active

## Expected Output Indonesian

text Selamat datang di Indivara Mini Store yang berlokasi di Jakarta Toko sedang aktif

## Learning Point

Peserta memahami:

- MessageSource
- messages.properties
- Locale
- Dynamic message parameter {0}, {1}

---

# Part 4 - Runner

## Task

Buat CommandLineRunner:

java @Component public class AppRunner implements CommandLineRunner {      private final StoreInfoService storeInfoService;     private final ResourceReaderService resourceReaderService;     private final GreetingMessageService greetingMessageService;      public AppRunner(             StoreInfoService storeInfoService,             ResourceReaderService resourceReaderService,             GreetingMessageService greetingMessageService     ) {         this.storeInfoService = storeInfoService;         this.resourceReaderService = resourceReaderService;         this.greetingMessageService = greetingMessageService;     }      @Override     public void run(String... args) {         // TODO:         // 1. Print banner         // 2. Print store info         // 3. Print greeting EN         // 4. Print greeting ID     } }

## Expected Final Output

text ==========================    INDIVARA MINI STORE ==========================  Store Name      : Indivara Mini Store Store City      : Jakarta Currency        : IDR Max Daily Order : 100 Active          : true  [EN] Welcome to Indivara Mini Store located in Jakarta Store is currently active  [ID] Selamat datang di Indivara Mini Store yang berlokasi di Jakarta Toko sedang aktif

---

# Bonus Challenge

## Bonus 1 - Profile Based Configuration

Tambahkan:

text application-dev.yml application-prod.yml

Dev:

yaml store:   name: "Indivara Mini Store DEV"   city: "Jakarta DEV"

Prod:

yaml store:   name: "Indivara Mini Store PROD"   city: "Jakarta PROD"

Jalankan dengan profile:

bash mvn spring-boot:run -Dspring-boot.run.profiles=dev

## Bonus 2 - Validation

Tambahkan dependency validation dan beri validasi:

java @NotBlank private String name;  @NotBlank private String city;  @Min(1) private Integer maxDailyOrder;

Jika konfigurasi salah, aplikasi harus gagal startup.

---

# Evaluation Criteria

| Criteria | Score |
|---|---:|
| YAML configuration berhasil dibaca | 25 |
| @ConfigurationProperties digunakan dengan benar | 20 |
| ResourceLoader berhasil membaca file | 20 |
| MessageSource berhasil menampilkan EN dan ID | 25 |
| Code rapi dan menggunakan Constructor Injection | 10 |

Total: 100

---

# Submission

Peserta wajib mengumpulkan:

1. Source code project
2. Screenshot output terminal
3. Penjelasan singkat:
   - Apa fungsi @ConfigurationProperties
   - Apa fungsi ResourceLoader
   - Apa fungsi MessageSource

