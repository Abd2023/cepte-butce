# Projeyi GitHub'a Yükleme Rehberi

Projenizi ekibinizle paylaşmak için GitHub'a yüklemek için aşağıdaki adımları izleyin.

## 1. GitHub'da Depo (Repository) Oluşturun
1.  [github.com](https://github.com) adresine gidin ve giriş yapın.
2.  Sağ üstteki **+** ikonuna tıklayıp **New repository** seçin.
3.  **Repository name** kısmına `cepte-butce` yazın.
4.  Public veya Private seçin.
5.  **Initialize with a README** veya **.gitignore** seçeneklerini **İŞARETLEMEYİN** (Zaten biz oluşturduk).
6.  **Create repository** butonuna basın.

## 2. Projeyi Bilgisayarınızdan Gönderin
Aşağıdaki komutları Android Studio'nun altındaki **Terminal** sekmesinde sırasıyla çalıştırın:

```bas
git init
git add .
git commit -m "ilk proje kurulumu: 10 ozellik tamamlandi"
git branch -M main
git remote add origin https://github.com/KULLANICI_ADINIZ/cepte-butce.git
git push -u origin main
```

> **Önemli Not:** `git remote add` komutundaki `KULLANICI_ADINIZ` yerine kendi GitHub kullanıcı adınızı yazmalısınız. GitHub sayfasında size verilen linki kopyalayıp kullanmanız en doğrusudur.

## 3. Ekip Arkadaşlarınız Nasıl İndirecek?
Arkadaşlarınız şu adımları yapmalı:
1.  Android Studio'yu açıp **Get from VCS** (veya File > New > Project from Version Control) seçmeli.
2.  Sizin repo adresinizi (URL) yapıştırmalı.
3.  **Clone** demeli.
4.  Proje açıldıktan sonra otomatik olarak kütüphaneler iner ve çalışmaya hazır olur.
