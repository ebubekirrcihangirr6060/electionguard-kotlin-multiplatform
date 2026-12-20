# Abdullah Kadir Çelik (`@Kadircelik-stack`) — Test Altyapısı, CI ve Dokümantasyon

Bu liste GitHub issue'su olarak da sana atandı; ilerledikçe kutuları orada işaretle.

## Ne yapıyoruz ve neden

Projenin tüm test katmanını (JUnit 6, Kotest 6, Coroutines Test 1.11, MockK 1.14), GitHub Actions CI iş akışlarını ve proje dokümantasyonunu (`README.md`, `dependencies.txt`, `UPGRADE` notları) güncel sürümlere taşıyoruz. Bu bölüm tamamlandı. Böylece yükseltme bittiğinde hem yerel testler hem CI otomatik olarak yeşil dönecek hem de hocaya teslim edeceğimiz dokümantasyon tüm sürüm değişikliklerini net biçimde gösterecek.

## Başlamadan önce

- **Gereksinimler:** JDK 17 (kurulu ve `JAVA_HOME` ayarlı), güncel IntelliJ IDEA, `git`.
- **Durum:** Tamamlandı. Bölüm A, B, C ve D `main` dalında birleştirildi.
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
     git checkout -b upgrade/part-d-tests-ci
     ```
  - **Not:** `.gitattributes` test verilerini bayt düzeyinde birebir korur; bu dosyayı değiştirme.
- **Ortam doğrulaması:** `./gradlew --version` çalıştır; çıktıda **Gradle 9.9.3** ve **Kotlin 2.5.0** görünmeli.

## Çakışma kuralı

- `commonMain` ve `jvmMain` dosyalarına **dokunma**.
- `gradle/libs.versions.toml` dosyasında sadece kendi kütüphanelerinin satırına gerekirse dokun ve değiştirmeden önce grup sohbetinde duyur.
- Merge sırası `A -> B -> Gazi -> Abdullah`; PR açmadan önce `main` üzerine rebase yap ve PR'ı ekip reposunun `main` dalına aç.

## Görev listesi

- [x] **1. Güncel `main`'i çek ve mevcut derlemeyi doğrula**
  - **Dosyalar:** Proje geneli (değişiklik yok)
  - **Ne yapılacak:** `main`'i çek, `upgrade/part-d-tests-ci` branch'ini oluştur ve mevcut build durumunu gör.
  - **Doğrulama:** `./gradlew --version` ve `./gradlew :egklib:compileKotlinJvm`
  - **Tahmini süre:** 30 dk

- [x] **2. JUnit `6.1.3` ve Gradle 9 test çalıştırıcı uyumu**
  - **Dosyalar:** `egklib/build.gradle.kts`, `gradle/libs.versions.toml` (gerekirse duyurarak), `jvmTest` dosyaları
  - **Ne yapılacak:** JUnit `6.1.3` ve `junit-platform-launcher` Bölüm A'da build'e eklendi ve testler derleniyor. Testleri çalıştır, bu kütüphanelerden kaynaklanan hata ve uyarıları incele ve düzelt.
  - **Doğrulama:** `./gradlew :egklib:compileTestKotlinJvm` ve `./gradlew :egklib:jvmTest`
  - **Tahmini süre:** 1-2 saat

- [x] **3. `kotest-property` `6.2.7` test doğrulaması**
  - **Dosyalar:** `io.kotest` kullanan 29 test dosyası (toplam 88 eşleşme, `commonTest` / `jvmTest`)
  - **Ne yapılacak:** `kotest` `6.2.7` Bölüm A'da build'e eklendi ve testler derleniyor. Testleri çalıştır, bu kütüphaneden kaynaklanan hata ve uyarıları incele ve düzelt.
  - **Doğrulama:** `./gradlew :egklib:compileTestKotlinJvm` ve `./gradlew :egklib:jvmTest --tests "*Kotest*"`
  - **Tahmini süre:** 3-4 saat

- [x] **4. `kotlinx-coroutines-test` `1.11.0` göçü**
  - **Dosyalar:** `runTest` kullanan 34 test dosyası (`commonTest` / `jvmTest`)
  - **Ne yapılacak:** `egklib/src/commonTest/kotlin/electionguard/core/TestHelpers.kt` içindeki `runTest(dispatchTimeoutMs)` deprecation hatası Bölüm A'da zaten düzeltildi (artık `timeout = 101_000.milliseconds` kullanıyor). Diğer `runTest` kullanımlarını ve kalan deprecation'ları gözden geçir.
  - **Doğrulama:** `./gradlew :egklib:compileTestKotlinJvm`
  - **Tahmini süre:** 1-2 saat

- [x] **5. `mockk` `1.14.13` kontrolü**
  - **Dosyalar:** `mockk` kullanan 1 test dosyası
  - **Ne yapılacak:** `mockk` `1.14.13` Bölüm A'da build'e eklendi ve testler derleniyor. Testleri çalıştır, bu kütüphaneden kaynaklanan hata ve uyarıları incele ve düzelt.
  - **Doğrulama:** `./gradlew :egklib:jvmTest --tests "<IlgiliTestSinifi>"`
  - **Tahmini süre:** 30 dk

- [x] **6. `kotlin-test-common` kalıntılarını temizleme**
  - **Dosyalar:** `commonTest` / `jvmTest` ve build dosyaları
  - **Ne yapılacak:** `kotlin-test-common` veya `kotlin-test-annotations-common` kalıntısı varsa hepsini standart `kotlin-test` ile değiştir.
  - **Doğrulama:** `./gradlew :egklib:compileTestKotlinJvm`
  - **Tahmini süre:** 30 dk

- [x] **7. GitHub Actions CI iş akışlarını güncelleme**
  - **Dosyalar:** `.github/workflows/unit-tests.yml`, `.github/workflows/codeql.yml`
  - **Ne yapılacak:** Workflow'ları `actions/checkout@v4`, `actions/setup-java@v4` (Java 17, `distribution: temurin`) ve `gradle/actions/setup-gradle` kullanacak şekilde güncelle; test adımının `./gradlew :egklib:jvmTest` çalıştırdığını doğrula.
  - **Doğrulama:** YAML sözdizimi kontrolü ve PR açıldığında GitHub Actions çalışmasının yeşil olması
  - **Tahmini süre:** 1 saat

- [x] **8. Dokümantasyon ve bağımlılık listesini güncelleme**
  - **Dosyalar:** `README.md`, `dependencies.txt`, `CHANGELOG.md` veya `README.md` içinde `UPGRADE` bölümü
  - **Ne yapılacak:** `README.md` içindeki Kotlin/Gradle/JDK sürüm bilgilerini güncelle. `dependencies.txt` dosyasını yeniden üret. Tüm eski -> yeni sürüm değişikliklerini listeleyen bir `CHANGELOG` / `UPGRADE` notları bölümü ekle.
  - **Doğrulama:** `./gradlew :egklib:dependencies --configuration jvmRuntimeClasspath > dependencies.txt`
  - **Tahmini süre:** 1-2 saat

- [x] **9. Tam build + test doğrulaması ve rapor özeti**
  - **Dosyalar:** Test raporu (`egklib/build/reports/tests/jvmTest/index.html`)
  - **Ne yapılacak:** Gazi merge edildikten sonra `main` üzerine rebase yap, `./gradlew build` ve `./gradlew :egklib:jvmTest` çalıştırıp hepsinin yeşil olduğunu doğrula. Toplam test, başarısız (failed) ve atlanan (skipped) sayılarını PR özetine ekle.
  - **Doğrulama:** `./gradlew build` ve `./gradlew :egklib:jvmTest`
  - **Tahmini süre:** 1 saat

- [x] **10. PR aç ve teslim et**
  - **Dosyalar:** Tüm commit'lerin
  - **Ne yapılacak:** Rebase sonrası ekip reposunun `main` dalına temiz bir PR aç; test özetini, CI değişikliklerini ve güncellenen dokümanları listele.
  - **Doğrulama:** GitHub PR üzerinde tüm CI check'lerinin yeşil olması
  - **Tahmini süre:** 30 dk
  - **Durum:** PR #4 (`upgrade/part-d-tests-ci`) CI check'leri yeşil olarak `main`'e merge edildi.

## Takılırsan

- Kotlin 2.5 uyumluluk rehberi: https://kotlinlang.org/docs/compatibility-guide-25.html
- `kotlinx-datetime` README: https://github.com/Kotlin/kotlinx-datetime#readme
- Kotest 6 sürüm & göç notları: https://kotest.io
- JUnit 6 sürüm notları: https://docs.junit.org/current/release-notes/
- Gradle 9 yükseltme rehberi: https://docs.gradle.org/current/userguide/upgrading_major_version_9.html

## Teslim

- `./gradlew build` ve `./gradlew :egklib:jvmTest` tamamen yeşil.
- `commonMain` ve `jvmMain` dosyalarına dokunulmadı.
- `.github/workflows/unit-tests.yml` ve `codeql.yml` güncel action sürümleriyle çalışıyor.
- `README.md`, `dependencies.txt` ve `CHANGELOG`/`UPGRADE` sürüm tablosu güncel.
- PR açıklamasında test raporu özeti (toplam / failed / skipped) yer alıyor ve branch ekip reposunun `main` dalı üzerine rebase edilmiş.

**Teslim takvimi:** Bugün **2026-12-06 (Pazar)** | Bölüm A ve B `main`'de hazır | Senin teslimin: **2026-12-24** | Final entegrasyon ve test: **2026-12-27**.
