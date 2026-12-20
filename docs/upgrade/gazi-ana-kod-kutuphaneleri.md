# Gazi Demir (`@GaziFe`) — Ana Kod Kütüphaneleri ve K2 Uyumluluğu

Bu liste GitHub issue'su olarak da sana atandı; ilerledikçe kutuları orada işaretle.

## Ne yapıyoruz ve neden

Projedeki `egklib` modülünün ana kodunda (`commonMain` ve `jvmMain`) kullanılan kütüphaneleri en güncel kararlı sürümlere geçiriyor ve kodu Kotlin 2.5.0 (K2 derleyicisi) ile tamamen temiz derlenecek hale getiriyoruz. Bu bölüm tamamlandı. Görev kapsamı `kotlinx-datetime`, `kotlin-logging`, `logback`, `kotlinx-cli`, `progressbar` ve `kotlinx-coroutines` uyumluluklarını sağlamak, enum `.entries` göçünü yapmak ve K2 uyarılarını temizlemek olacak.

## Başlamadan önce

- **Gereksinimler:** JDK 17 (kurulu ve `JAVA_HOME` ayarlı), güncel IntelliJ IDEA, `git`.
- **Durum:** Tamamlandı. Bölüm A, B, C ve D birleştirildi (`final/teslim`).
- **GitHub daveti ve kurulum:**
  1. GitHub collaborator davetini kabul et (e-posta veya `github.com/notifications` üzerinden gelir).
  2. Ekip reposunu klonla:
     ```bash
     git clone https://github.com/ebubekirrcihangirr6060/electionguard-kotlin-multiplatform.git
     ```
  3. Windows'ta dosya yolları hata verirse klonlama öncesi veya sonrası şunu çalıştır:
     ```bash
     git config core.longpaths true
     ```
  4. Kendi branch'ini oluştur:
     ```bash
     git checkout -b upgrade/part-c-main-libs
     ```
  - **Not:** `.gitattributes` test verilerini bayt düzeyinde birebir korur; bu dosyayı değiştirme.
- **Ortam doğrulaması:** `./gradlew --version` çalıştır; çıktıda **Gradle 9.9.3** ve **Kotlin 2.5.0** görünmeli.

## Çakışma kuralı

- `egklib/src/commonTest/kotlin/electionguard/input/KotestBallotGenerators.kt` içindeki `datetime` düzeltmesi dışında `src/*Test*` dosyalarına **dokunma**.
- `gradle/libs.versions.toml` dosyasında sadece kendi kütüphanelerinin satırına gerekirse dokun ve değiştirmeden önce grup sohbetinde duyur.
- Merge sırası `A -> B -> Gazi -> Abdullah`; PR açmadan önce `main` üzerine rebase yap ve PR'ı ekip reposunun `main` dalına aç.

## Görev listesi

- [x] **1. Güncel `main`'i çek ve mevcut derlemeyi doğrula**
  - **Dosyalar:** Proje geneli (değişiklik yok)
  - **Ne yapılacak:** `main`'i çek, `upgrade/part-c-main-libs` branch'ini oluştur ve temiz bir derleme al.
  - **Doğrulama:** `./gradlew --version` ve `./gradlew :egklib:compileKotlinJvm`
  - **Tahmini süre:** 30 dk

- [x] **2. `kotlinx-datetime` `0.8.0` göçü (`kotlin.time` geçişi)**
  - **Dosyalar:** `gradle/libs.versions.toml`, `egklib/src/commonMain/kotlin/electionguard/core/Utils.kt`, `egklib/src/commonTest/kotlin/electionguard/input/KotestBallotGenerators.kt`
  - **Ne yapılacak:** `gradle/libs.versions.toml` içinde `kotlinx-datetime` satırını `0.8.0` yap. (`0.8.0`'a yükseltildiğinde derleme şu an `Utils.kt` ~124. satırdaki `Clock.System` kullanımında hata verir.) `kotlinx-datetime` 0.8.0 ile `Instant` ve `Clock` standart kütüphaneye taşındığı için `Clock` ve `Instant` importlarını `kotlin.time.Clock` ve `kotlin.time.Instant` yap; gerekirse `@OptIn(ExperimentalTime::class)` ekle. `TimeZone` ve `LocalDateTime` importları `kotlinx.datetime` içinde kalacak.
  - **Doğrulama:** `./gradlew :egklib:compileKotlinJvm :egklib:compileTestKotlinJvm`
  - **Tahmini süre:** 1-2 saat

- [x] **3. `kotlin-logging` `8.0.7` ve `logback-classic` `1.6.8` kontrolü**
  - **Dosyalar:** `KotlinLogging.logger` geçen tüm `commonMain`/`jvmMain` dosyaları ve `src/*/resources` altındaki `logback.xml` dosyaları
  - **Ne yapılacak:** Sürümler Bölüm A'da zaten yükseltildi ve kod derleniyor. Senin görevin loglama içeren bir CLI çalıştırarak runtime log çıktısının sorunsuz çalıştığını doğrulamak, `logback.xml` uyarılarını kontrol etmek ve varsa deprecation uyarılarını düzeltmek.
  - **Doğrulama:** `./gradlew :egklib:compileKotlinJvm` ve bir CLI komutu çalıştırarak log çıktısında logback hatası olmadığını gör.
  - **Tahmini süre:** 1-2 saat

- [x] **4. `kotlinx-cli` `0.3.6` (sürüm sabit) çalışma doğrulaması**
  - **Dosyalar:** `ArgParser` kullanan 13 CLI dosyası (`egklib/src/commonMain` ve `jvmMain`)
  - **Ne yapılacak:** `kotlinx-cli` için daha yeni kararlı sürüm olmadığından `0.3.6` kalıyor. 13 CLI dosyasının Kotlin 2.5.0 ile sorunsuz derlendiğini doğrula ve en az iki farklı CLI `main` programını `--help` parametresiyle çalıştırıp çıktı aldığını kontrol et.
  - **Doğrulama:** `./gradlew :egklib:jvmJar` ve iki CLI sınıfını `java -cp ... <MainClassKt> --help` ile çalıştırma
  - **Tahmini süre:** 1 saat

- [x] **5. Enum `.values()` -> `.entries` dönüşümü**
  - **Dosyalar:** `commonMain` / `jvmMain` içindeki 5 dosya (toplam 14 eşleşme)
  - **Ne yapılacak:** Kotlin 2.x standartlarına uygun olarak tüm `.values()` enum çağrılarını `.entries` ile değiştir (dönüş tipi `EnumEntries<T>` / `List<T>` olduğu için `Array` bekleyen yerleri kontrol et).
  - **Doğrulama:** `./gradlew :egklib:compileKotlinJvm` (ve projede `.values()` araması ile ana kodda kalan olmadığını doğrulama)
  - **Tahmini süre:** 1 saat

- [x] **6. `@OptIn` kullanımları ve K2 derleyici uyarılarını temizleme**
  - **Dosyalar:** `commonMain` / `jvmMain` içindeki 5 `@OptIn` kullanımı ve derleyici uyarısı veren dosyalar
  - **Ne yapılacak:** Mevcut 5 `@OptIn` etiketinin hâlâ gerekli olup olmadığını kontrol et. Başlangıçta derleme çıktısı 33 derleyici uyarısı basıyordu (tamamlandıktan sonra `compileTestKotlinJvm` çıktısında uyarı kalmadı) (`./gradlew :egklib:compileTestKotlinJvm` çıktısında `w:` ile başlayan satırlar görünüyor); hedefin `commonMain`/`jvmMain` içindeki bu K2 uyarılarını azaltmak ve özellikle yeni **unused-return-value checker** uyarılarını düzeltmek.
  - **Doğrulama:** `./gradlew :egklib:compileKotlinJvm --rerun-tasks` (uyarısız veya gerekçeli minimum uyarı)
  - **Tahmini süre:** 2-3 saat

- [x] **7. `progressbar` `0.10.2` uyumluluk kontrolü**
  - **Dosyalar:** `egklib/build.gradle.kts` ve `progressbar` kullanan `jvmMain` dosyaları
  - **Ne yapılacak:** `0.9.3` -> `0.10.2` geçişinde (hardcoded bağımlılık) API kırılması veya deprecation olup olmadığını kontrol et, gerekirse güncelle.
  - **Doğrulama:** `./gradlew :egklib:compileKotlinJvm`
  - **Tahmini süre:** 30 dk

- [x] **8. `kotlinx-coroutines` `1.11.0` deprecation taraması**
  - **Dosyalar:** `commonMain` / `jvmMain` içindeki coroutine kullanan dosyalar
  - **Ne yapılacak:** `1.8.0-RC2` -> `1.11.0` yükseltmesi sonrası ana kodda çıkan coroutine deprecation uyarılarını bul ve güncel karşılıklarına taşı.
  - **Doğrulama:** `./gradlew :egklib:compileKotlinJvm --rerun-tasks`
  - **Tahmini süre:** 1 saat

- [x] **9. `jvmTest` çalıştırma ve kendi alanındaki hataları not etme**
  - **Dosyalar:** Çalışma sonucu notları (test dosyalarına dokunulmaz)
  - **Ne yapılacak:** `./gradlew :egklib:jvmTest` çalıştır. Kendi yaptığın değişikliklerden kaynaklanan bir hata varsa ana kodda düzelt; test kütüphaneleri (Abdullah) kaynaklı hataları sadece not al.
  - **Doğrulama:** `./gradlew :egklib:jvmTest`
  - **Tahmini süre:** 1 saat

- [x] **10. Rebase yap ve ekip reposuna PR aç**
  - **Dosyalar:** Tüm commit'lerin
  - **Ne yapılacak:** `git fetch origin && git rebase origin/main` ile branch'ini güncelle, yaptığın değişiklikleri ve çalıştırdığın `--help` CLI doğrulamalarını PR açıklamasına yazıp ekip reposunun `main` dalına PR aç.
  - **Doğrulama:** `./gradlew :egklib:compileKotlinJvm` ve GitHub'da çakışmasız PR
  - **Tahmini süre:** 30 dk

## Takılırsan

- Kotlin 2.5 uyumluluk rehberi: https://kotlinlang.org/docs/compatibility-guide-25.html
- `kotlinx-datetime` README & göç notları: https://github.com/Kotlin/kotlinx-datetime#readme
- Kotest sürüm notları: https://kotest.io
- JUnit 6 sürüm notları: https://docs.junit.org/current/release-notes/
- Gradle 9 yükseltme rehberi: https://docs.gradle.org/current/userguide/upgrading_major_version_9.html

## Teslim

- `./gradlew :egklib:compileKotlinJvm --rerun-tasks` temiz derleniyor.
- `KotestBallotGenerators.kt` dışındaki test dosyalarına dokunulmadı.
- En az 2 CLI programı `--help` ile çalıştırılıp doğrulandı.
- PR açıklaması: değiştirilen kütüphaneler, çözülen K2 uyarıları ve varsa Bölüm D'ye ait gözlenen test notlarını içeriyor.
- PR, ekip reposunun `main` dalı üzerine rebase edilmiş ve Ebubekir'in review'ına hazır.

**Teslim takvimi:** Bugün **2026-12-06 (Pazar)** | Bölüm A ve B `main`'de hazır | Senin teslimin: **2026-12-24** | Final entegrasyon ve test: **2026-12-27**.
