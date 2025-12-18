# CepteBütçe - Mobil Programlama Projesi

Bu proje, Mobil Programlama dersi için **10 teknik kuralın tamamını** içeren örnek bir Android uygulamasıdır.

## 🚀 Kurulum ve Çalıştırma

1.  **Android Studio**'yu açın.
2.  **File > Open** menüsüne tıklayın.
3.  `......\CepteButceApp` klasörünü seçip "OK" deyin.
4.  Android Studio'nun projeyi indekslemesini ve Gradle senkronizasyonunu bitirmesini bekleyin (İnternet bağlantısı gereklidir).
5.  Emülatör veya USB ile bağlı telefonunuzu seçin ve **Run (Yeşil Üçgen)** butonuna basın.

## 📱 İçerdiği Özellikler (10/10)

| No | Özellik | Kullanım | Kod Konumu |
|----|---------|----------|------------|
| 1 | **Storage** | Ayarlar (DataStore) | `data/local/SettingsManager.kt` |
| 2 | **Database** | Harcamalar Tablosu (Room) | `data/local/ExpenseEntity.kt` |
| 3 | **API** | Dolar Kuru (Retrofit) | `data/remote/CurrencyApi.kt` |
| 4 | **UI** | Modern Arayüz (Compose) | `feature/home/HomeScreen.kt` |
| 5 | **Background** | Günlük Bildirim (WorkManager) | `feature/notification/ReminderWorker.kt` |
| 6 | **Broadcast** | Pil Takibi | `feature/power/BatteryLevelReceiver.kt` |
| 7 | **Sensor** | Sallayarak Gizleme | `util/ShakeDetector.kt` |
| 8 | **Connectivity** | İnternet Kontrolü | `util/NetworkMonitor.kt` |
| 9 | **Auth** | Giriş Ekranı | `feature/auth/LoginScreen.kt` |
| 10 | **AI Service** | Kategori Tahmini | `util/CategoryPredictor.kt` |

## 🧪 Nasıl Test Edilir?

*   **Login:** Rastgele bir email/şifre girip "Giriş Yap"a basın.
*   **API:** Ana sayfada Dolar kurunu görün.
*   **Sensor:** Telefonu (veya emülatörü) sallayın. Bakiyenin gizlendiğini ("****") göreceksiniz.
*   **AI:** "Ekle" butonuna basın. "Market alışverişi" yazın. Kategori otomatik "Gıda" olacaktır.
*   **Database:** Harcamayı kaydedin. Listeye eklendiğini görün. Uygulamayı kapatıp açsanız da veri silinmez.
*   **Broadcast:** Emülatörde pil seviyesini %15 yapın. "Güç Tasarrufu" uyarısını görün.
