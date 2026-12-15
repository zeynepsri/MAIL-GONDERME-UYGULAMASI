# Mail Gönderme Uygulaması

Java ile yazılmış, konsol üzerinden çalışan basit bir mail gönderme uygulamasıdır. Üyeler elit ve genel olarak iki listeye eklenir ve Gmail hesabı üzerinden bu listelere toplu mail gönderilebilir. Proje, 1. sınıf Java dersi kapsamında final ödevi olarak hazırlanmıştır.

## Fonksiyonlar

**Main sınıfı**
- `main`: Program buradan başlıyor. Kullanıcı bilgilerini aldıktan sonra menüyü gösteriyor, kullanıcı çıkmak isteyene kadar seçilen işlemi yapıyor.
- `sayi_al`: Kullanıcıdan sayı alıyor. Sayı yerine harf girilirse tekrar istiyor.

**Uye_bilgi_girisi sınıfı**
- `kullanici_bilgileri`: Mailin gönderileceği Gmail adresini ve Google uygulama şifresini alıyor.
- `bilgi_giris1`: Elit üye ekliyor.
- `bilgi_giris2`: Genel üye ekliyor.
- `uye_ekle`: Yukarıdaki iki fonksiyonun ortak kısmı. İsim, soyisim ve email alıp listeye ekliyor, bilgileri `elit_uye` veya `genel_uye` dosyasına yazıyor.

**Mail sınıfı**
- `mail_gonder`: Listelerdeki üyeleri gösteriyor, kime gönderileceğini, konuyu ve içeriği alıp mailleri tek tek gönderiyor.
- `mail_bilgileri`: Gönderen, alıcı, konu ve içerikten mail mesajını hazırlıyor.

## Çalıştırma

`lib` klasöründeki iki jar dosyasının classpath'e eklenmesi gerekiyor. Normal Gmail şifresi çalışmıyor, Google hesabından alınan uygulama şifresi kullanılmalı (myaccount.google.com/apppasswords).

```
javac -encoding UTF-8 -cp "lib/*" -d out src/Main.java
java -cp "out;lib/*" Main
```
