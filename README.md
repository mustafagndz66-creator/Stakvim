# Fold Takvim — Android uygulaması

Samsung Galaxy Z Fold 7 için Türkçe takvim. Resmî tatiller, Ramazan ve Kurban Bayramı (arife dahil),
etkinlik ekleme ve **telefon bildirimi olarak gelen hatırlatmalar**.

## APK'yı telefondan oluşturma (bilgisayar gerekmez)

1. github.com'da ücretsiz hesap açın ve **New repository** ile boş bir depo oluşturun (ör. `FoldTakvim`).
2. Depoda **Add file → Upload files** ile bu zip'in içindeki **tüm dosya ve klasörleri** yükleyin
   (`.github` klasörü dahil), sonra **Commit changes**.
3. **Actions** sekmesine gidin. "APK derle" işi otomatik başlar (3–5 dakika sürer).
4. İş yeşil tik alınca işe dokunun, en alttaki **Artifacts** bölümünden `FoldTakvim-apk` dosyasını indirin.
5. İndirilen zip'i açın, içindeki `.apk` dosyasına dokunun. Telefon "bilinmeyen kaynak" izni isterse
   tarayıcınıza/Dosyalarım uygulamasına izin verin ve **Yükle**'ye dokunun.
6. İlk açılışta **bildirim iznine izin verin**; hatırlatmalar bu sayede kilit ekranında görünür.

> `.github` klasörü telefonda gizli görünebilir. Yükleyemezseniz depoda **Add file → Create new file**
> ile `.github/workflows/apk.yml` adında dosya oluşturup bu zip'teki aynı dosyanın içeriğini yapıştırın.

## Android Studio ile

Klasörü Android Studio'da açın (**File → Open**), Gradle eşitlemesi bitince **Build → Build APK(s)**.

## Özellikler

- Dış ekranda tek sütun, iç ekranda ay görünümü + günün yaprağı yan yana; katlayıp açınca sayfa yenilenmez.
- Etkinlik ekleme/düzenleme/silme (geri al), tüm gün, tekrar (günlük/haftalık/aylık/yıllık), renk, not, arama.
- Hatırlatmalar sistem alarmıyla kurulur: uygulama kapalıyken ve telefon yeniden başlasa da çalışır.
  Önümüzdeki 120 güne ait hatırlatmalar kurulur; uygulamayı her açışınızda süre yenilenir.
- Etkinliği düzenlerken **Samsung Takvim'e ekle** ile telefonun takvimine de aktarabilirsiniz.
- Geri tuşu önce açık formu kapatır.
- Etkinlikler yalnızca bu telefonda saklanır; uygulamayı silmek verileri de siler.

Bayram tarihleri Diyanet takvimine göredir; 2028 tarihleri tahminidir.
Yeni yılların tarihleri `app/src/main/assets/index.html` içindeki `REL` satırına eklenir.
