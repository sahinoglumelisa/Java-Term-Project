# Çarpım Tablosu Uygulaması (Donem Projesi)

Bu bir Java masaüstü uygulaması — ebeveynlerin çocuklar için çarpım tablosu egzersizleri hazırlayıp skor/istatistik tutabildiği bir prototip.

Kısa açıklama
- GUI: Swing tabanlı arayüz (`GUI.java`).
- Uygulama mantığı: `App.java` (kullanıcı yönetimi, egzersiz üretimi, CSV kaydı/okuma).
- Giriş noktası: `donemProjesi.Main`.
- Veri dosyaları (çalışma sırasında oluşturulur veya okunur): `data.ser`, `highscores.csv`, `parameters.csv`, `statistics.csv`.

Dosya yapısı (özet)
- `src/donemProjesi/` : Kaynak sınıflar (`App.java`, `GUI.java`, `Main.java`, `User.java`, `Exercise.java`, vb.).
- `bin/` : (Derleme çıktısı veya paketleme için mevcut). 

Hızlı başlatma (komut satırından)
1) Derleme
PowerShell'de proje kök dizinindeyken çalıştırın:

```powershell
javac -d out src/donemProjesi/*.java
```

2) Çalıştırma
```powershell
java -cp out donemProjesi.Main
```

Notlar
- Proje Swing kullanır; çalıştırmak için sadece JDK yeterlidir (ek bağımlılık yok).
- `parameters.csv`, `highscores.csv`, `statistics.csv` ve `data.ser` çalışma esnasında oluşturulur/güncellenir
- Eğer tek bir jar dosyası olarak paketlemek isterseniz, aşağıdaki adımları uygulayabilirsiniz:
  1. Derleme: `javac -d out src/donemProjesi/*.java`
  2. Paketleme: `jar cfe app.jar donemProjesi.Main -C out .`
  3. Çalıştırma: `java -jar app.jar`