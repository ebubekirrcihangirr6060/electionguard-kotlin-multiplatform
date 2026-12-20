# ElectionGuard Kotlin Multiplatform — Sürüm Yükseltme Genel Planı

Bu belge, hocamızın verdiği 3 haftalık **`electionguard-kotlin-multiplatform`** (`https://github.com/ebubekirrcihangirr6060/electionguard-kotlin-multiplatform` ekip reposu) yükseltme ödevi için ekip içi iş bölümü, hedef sürümler ve çalışma kurallarını özetler. Amacımız projeyi en güncel kararlı Kotlin, Gradle ve kütüphane sürümlerine (Maven Central, **2026-12-06** itibarıyla doğrulanmış) sorunsuz şekilde taşımak.

## Proje Özeti

- **Yapı:** Gradle multi-module proje, **JDK 17** toolchain.
- **Modüller:**
  - `egklib`: Kotlin Multiplatform (sadece `jvm` hedefi aktif; `nativeMain` / `nativeTest` mevcut ama devre dışı).
  - `egkliball`: Kotlin JVM, fat JAR üretimi.
  - `hacllib`: `settings.gradle.kts` içinde dahil değil (dokunmuyoruz).
- **Kaynak kod dağılımı:** `egklib/src/commonMain` (98 `.kt`), `commonTest` (82 `.kt`), `jvmMain` (26 `.kt`), `jvmTest` (35 `.kt`).

## Ekip ve İş Bölümü

| Bölüm | Sorumlu | Branch | Kapsam | Bağımlılık | Tarih Aralığı |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Bölüm A** | Ebubekir (Lider) | `main` (tamamlandı) | Gradle 9.9.3, Kotlin 2.5.0, version catalog güncellemesi (kod değişikliği gerektirmeyenler), build script DSL göçü, `gradle.properties` temizliği, K2 ile derleme — **Durum: Tamamlandı (`main` üzerinde: `e361152`, `9bbf88e`, `adaf171`; 405 geçti, 1 atlandı, 0 hata)** | Yok | 2026-12-06 – 2026-12-13 |
| **Bölüm B** | Ebubekir | `main` (tamamlandı) | `kotlin-result` 1.1.18 -> 2.3.1 göçü (66 dosya, 148 import, 82 `unwrap()`, `is Ok`/`is Err`, `getError()`) — **Durum: Tamamlandı (`main` üzerinde; 405 geçti, 1 atlandı, 0 hata)** | Bölüm A | 2026-12-13 – 2026-12-20 |
| **Bölüm C** | Gazi Demir (`@GaziFe`) | `upgrade/part-c-main-libs` (tamamlandı) | Ana kod kütüphaneleri: `kotlinx-datetime`, `kotlin-logging` + `logback`, `kotlinx-cli` kontrolü, enum `.entries`, `@OptIn` & K2 uyarıları, `progressbar`, `coroutines` | Bölüm A ve B `main`'de hazır; hemen başlayabilirsin | 2026-12-14 – 2026-12-24 |
| **Bölüm D** | Abdullah Kadir Çelik (`@Kadircelik-stack`) | `upgrade/part-d-tests-ci` (tamamlandı) | Test altyapısı, CI ve dokümantasyon: JUnit 6, `kotest-property` 6, `coroutines-test`, `mockk`, GitHub Actions, `README.md` / `dependencies.txt` / `UPGRADE` notları | Bölüm A ve B `main`'de hazır; hemen başlayabilirsin | 2026-12-14 – 2026-12-24 |
| **Final** | Tüm Ekip | `main` (tamamlandı) | Son entegrasyon, tam `./gradlew build` ve `./gradlew :egklib:jvmTest` doğrulaması, teslim kontrolü | A, B, C, D | 2026-12-25 – 2026-12-27 |

> **Durum:** Bölüm A, B, C ve D tamamlandı ve `main` dalında birleştirildi. Bölüm C PR #3, Bölüm D PR #4 ile `main`'e merge edildi. Bölüm C: `kotlinx-datetime` 0.8.0, enum `.entries`, K2 uyarı temizliği. Bölüm D: JUnit 6, Kotest 6, MockK, CI iş akışları, dokümantasyon.

### Bölüm A ve Bölüm B Özeti (Ebubekir)

- **Bölüm A (`main` üzerinde tamamlandı) — derleme ve testler doğrulandı (405 geçti, 1 atlandı, 0 hata):** Gradle wrapper `9.9.3`, Kotlin `2.5.0`'ın tamamen `gradle/libs.versions.toml` üzerinden yönetilmesi (`settings.gradle.kts` içindeki sabit `1.9.20` kaldırılır), `foojay-resolver-convention` `1.0.0`, **kod değişikliği gerektirmeden derlenen** katalog ve build script güncellemeleri, build script DSL göçü, `gradle.properties` temizliği ve K2 ile `./gradlew :egklib:compileKotlinJvm`, `./gradlew :egklib:compileTestKotlinJvm` ve `egkliball` derlemelerinin 0 hata ile yeşil olması.
- **Bölüm B (`main` üzerinde tamamlandı) — 38 dosya, testler 405 geçti / 1 atlandı / 0 hata:** `kotlin-result` `1.1.18` -> `2.3.1` kırıcı API değişikliklerinin tüm projede (66 dosya, 148 import, 82 `unwrap()`, `is Ok`/`is Err` kontrolleri ve `getError()` çağrıları) güncellenmesi.

## Hedef Sürüm Tablosu (Eski -> Yeni)

Tüm sürümler **2026-12-06** tarihinde Maven Central üzerinden doğrulanmış en güncel kararlı sürümlerdir:

| Bileşen / Kütüphane | Eski Sürüm | Yeni Sürüm | Hangi Bölümde Yükseltilir | Not |
| :--- | :--- | :--- | :--- | :--- |
| Kotlin | `1.9.22` (`settings`: `1.9.20`) | `2.5.0` | **Bölüm A (yükseltildi)** | Tek kaynak: `gradle/libs.versions.toml` |
| Gradle | `8.6` | `9.9.3` | **Bölüm A (yükseltildi)** | Fallback: `9.8.1` |
| `foojay-resolver-convention` | `0.5.0` | `1.0.0` | **Bölüm A (yükseltildi)** | `settings.gradle.kts` |
| `kotlinx-coroutines` | `1.8.0-RC2` | `1.11.0` | **Bölüm A (yükseltildi)** | Ana kod + `coroutines-test` |
| `kotlinx-serialization-json` | `1.6.2` | `1.13.0` | **Bölüm A (yükseltildi)** | Katalog güncellemesi |
| `kotlinx-datetime` | `0.5.0` | `0.8.0` | **Bölüm C (yükseltildi)** | `Instant` ve `Clock` -> `kotlin.time` |
| `kotlinx-cli` | `0.3.6` | `0.3.6` | **Sabit** | Yeni sürüm yok, sabit kalır |
| `kotlin-result` | `1.1.18` | `2.3.1` | **Bölüm B (yükseltildi)** | `main` üzerinde göç tamamlandı |
| `kotlin-logging` | `6.0.3` | `8.0.7` | **Bölüm A (yükseltildi)** | Bölüm C'de runtime log ve deprecation kontrolü |
| `logback-classic` | `1.4.14` | `1.6.8` | **Bölüm A (yükseltildi)** | Bölüm C'de runtime log ve `logback.xml` kontrolü |
| `ktor` | `2.3.4` | `3.6.2` | **Bölüm A (yükseltildi)** | Kodda yok, sadece katalog (`ktor-server-tests-jvm` 3.x'te kalktı; `ktor-server-test-host` `kotlin-version` bug'ı düzeltilir) |
| `xmlutil` | `0.86.3` | `1.0.2.1` | **Bölüm A (yükseltildi)** | Sadece katalog |
| `pbandk` | `0.14.2` | `0.16.0` | **Bölüm A (yükseltildi)** | Sadece devre dışı `nativeMain` içinde |
| `junit-jupiter` | `5.10.0` | `6.1.3` | **Bölüm A (yükseltildi)** | `junit-platform-launcher` eklendi; Bölüm D'de test doğrulaması tamamlandı |
| `kotest-property` | `5.7.2` | `6.2.7` | **Bölüm A (yükseltildi)** | 29 dosya / 88 eşleşme; Bölüm D'de test doğrulaması tamamlandı (kalan `Arb.single()` kullanımları giderildi) |
| `mockk` | `1.13.7` | `1.14.13` | **Bölüm A (yükseltildi)** | 1 test dosyası; Bölüm D'de test doğrulaması tamamlandı |
| `progressbar` | `0.9.3` | `0.10.2` | **Bölüm A (yükseltildi)** | `egklib/build.gradle.kts` içinde hardcoded |

## Merge Sırası

```text
Bölüm A (main'de tamamlandı)
  -> Bölüm B (main'de tamamlandı)
    -> Gazi (upgrade/part-c-main-libs)
      -> Abdullah (upgrade/part-d-tests-ci)
```

- Herkes PR açmadan önce kendi branch'ini güncel `main` üzerine **rebase** eder (`git fetch origin && git rebase origin/main`).
- PR'lar ekip reposunun (`https://github.com/ebubekirrcihangirr6060/electionguard-kotlin-multiplatform`) `main` dalına açılır.
- Büyük çakışma çıkarsa tek başına zorlamadan grup sohbetine yazıp beraber çözelim.

## Çakışma Kuralı (Herkes İçin Geçerli)

- **Gazi**, `egklib/src/commonTest/kotlin/electionguard/input/KotestBallotGenerators.kt` dosyasındaki `datetime` düzeltmesi dışında `src/*Test*` dosyalarına **dokunmaz**.
- **Abdullah**, `commonMain` ve `jvmMain` dosyalarına **dokunmaz**.
- Kimse `gradle/libs.versions.toml` dosyasını **kendi kütüphanesinin satırı dışında** düzenlemez; kendi satırında bir değişiklik yapması gerekirse önce grup sohbetinde duyurur.
- `.gitattributes` test verilerini bayt düzeyinde birebir korur; bu dosyayı değiştirmeyin.
- **Merge sırası:** `A -> B -> Gazi -> Abdullah`. PR açmadan önce `main` üzerine rebase şarttır.

## İletişim Kuralı

- Her gün akşam (1-2 cümle de olsa) grup sohbetine kısa durum güncellemesi yazıyoruz: *bugün ne bitti, yarın ne var, takıldığın bir yer var mı?*
- Katalog dosyasında veya ortak bir build dosyasında değişiklik gerekirse commit atmadan önce gruba yazıyoruz.
- Bir sorunda 45 dakikadan fazla takılırsan beklemeden gruba hata çıktısını at, birlikte bakalım.

## Görev Dosyaları

- Gazi rehberi: `ekm/docs/upgrade/gazi-ana-kod-kutuphaneleri.md`
- Abdullah rehberi: `ekm/docs/upgrade/abdullah-test-ci-dokuman.md`
