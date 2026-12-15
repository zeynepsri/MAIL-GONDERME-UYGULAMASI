import java.io.*;
import java.util.Properties;
import java.util.Scanner;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Main{
    //Tum program tek bir Scanner kullanir. Birden fazla Scanner ayni anda System.in'i okuyunca
    //girilen veriler kayboluyor ve Enter'a birden cok kez basmak gerekiyordu.
    static Scanner verial = new Scanner(System.in);

    //Kullanicidan sayi alir. Sayi yerine harf girilirse program cokmez, tekrar sayi ister.
    static int sayi_al(){
        while(true){
            String satir = verial.nextLine().trim();
            try{
                return Integer.parseInt(satir);
            }catch(NumberFormatException e){
                System.out.println("Lutfen bir sayi giriniz:");
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Uye_bilgi_girisi kisi = new Uye_bilgi_girisi();
        System.out.println("MERHABA :D");
        System.out.println("E-Mail Uygulamasına Giriş Yaptınız.");
        kisi.kullanici_bilgileri(); //fonksiyon cagrılarak kullanicinin bilgileri alindi.
        int i;
        for(i=1;i<2;) {
            System.out.println("Yapmak İstediginiz islemi seciniz: \n 1)EliT Uye Ekleme \n 2)Genel Uye Ekleme \n 3)Mail Gönderme ");
            int islem = sayi_al(); //Kullanıcıdan islem alındı.
            switch (islem) {
                case 1:
                    kisi.bilgi_giris1();
                    break;
                case 2:
                    kisi.bilgi_giris2();
                    break;
                case 3:
                    System.out.println("---MAIL GONDERME---");
                    Mail.mail_gonder(); //Mail classından mail_gonder fonksiyonu cagırıldı.
                    break;
                default:
                    System.out.println("Dogru islem secimi yapamadınız."); //Kullanıcının dogru islem secememe ihtimaline karsılık default eklendi.
            }
            System.out.println("Devam etmek istiyor musunuz? 1=EVET 2=HAYIR ");
            int devam = sayi_al();
            if(devam== 1){
                i=1; //Kullanıcı devam etmek istiyorsa i=1 sayesinde for döngüsü sağlandı.
            }
            else if(devam==2){
                i=2; //Kullanıcı devam etmek istemiyorsa i=2 kullanılarak for döngüsünden cıkıldı.
            }
            else{
                System.out.println("Yanlış veri girdiniz.");
                i=2; //kullanıcının 1 veya 2 seceneklerini secmemesine karsılık for döngüsünden cikmak icin i=2 kullanıldı.
            }
        }
        System.out.println("Uygulamadan cıkıs yaptınız. Yeniden Bekleriz. :D"); //kullaniciya uygulamadan cıkıs yaptıgı ekranda gosterildi.
    }
}
class Uye_bilgi_girisi {
    static String kullaniciemail;
    static String kullanicisifre;

    //Elit ve genel uyelerin email listeleri ayri tutulur. Bos dizi ile baslatildi,
    //boylece hic uye eklenmeden mail gonderilmeye calisilirsa program cokmez.
    static String[] email_elit = new String[0];
    static String[] email_genel = new String[0];

    public void kullanici_bilgileri(){//kullanici bilgileri alindi.
        System.out.println("Email adresinizi giriniz:");
        kullaniciemail= Main.verial.nextLine().trim();
        Console konsol = System.console();
        if(konsol != null){ //terminalde calisiyorsa sifre yazilirken ekranda gorunmez.
            System.out.println("Google tarafından tanımlanmış 2adımlı uygulama şifrenizi giriniz (yazarken ekranda görünmez):");
            kullanicisifre= new String(konsol.readPassword()).replace(" ", "");
        }
        else{ //IntelliJ gibi ortamlarda konsol olmadigi icin normal sekilde okunur.
            System.out.println("Google tarafından tanımlanmış 2adımlı uygulama şifrenizi giriniz:");
            kullanicisifre= Main.verial.nextLine().replace(" ", "");
        }
        //Google uygulama sifresi "abcd efgh ijkl mnop" seklinde gosterildigi icin bosluklar silindi.
    }
    public void bilgi_giris1() throws IOException {
        System.out.println("--- ELIT UYE EKLEME ---");
        email_elit = uye_ekle("elit_uye", email_elit);
    }
    public void bilgi_giris2() throws IOException {
        System.out.println("---GENEL UYE EKLEME---");
        email_genel = uye_ekle("genel_uye", email_genel);
    }

    //kullanıcıdan isim,soyisim,email bilgileri alindi ve dosyaya yazildi.
    //Onceden eklenen uyeler silinmez, yeni uyeler listenin sonuna eklenir.
    private String[] uye_ekle(String dosya_adi, String[] eski_emailler) throws IOException {
        System.out.println("Kaç kişi eklemek istiyorsunuz?");
        int L = Main.sayi_al();
        while(L <= 0){ //negatif veya 0 kisi sayisi girilirse tekrar istendi.
            System.out.println("0'dan buyuk bir sayi giriniz:");
            L = Main.sayi_al();
        }

        File dosya = new File(dosya_adi);
        boolean dosya_yeni = !dosya.exists();
        //true: dosyanin sonuna yazar, eski kayitlar silinmez. UTF-8: Turkce karakterler bozulmaz.
        BufferedWriter yazici = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(dosya, true), "UTF-8"));
        if(dosya_yeni){ //baslik sadece dosya ilk olusturuldugunda yazilir.
            yazici.write("ISIM \t SOYISIM \t EMAIL \n");
        }

        //eski uyeler + yeni uyeler kadar yer acildi ve eski uyeler yeni diziye kopyalandi.
        String[] yeni_emailler = new String[eski_emailler.length + L];
        for(int k=0;k<eski_emailler.length;k++){
            yeni_emailler[k] = eski_emailler[k];
        }

        for(int k=0;k<L;k++) {
            System.out.println("İsim giriniz: ");
            String isim = Main.verial.nextLine().trim();
            System.out.println("Soyisim giriniz: ");
            String soyisim = Main.verial.nextLine().trim();
            System.out.println("Email giriniz: ");
            String email = Main.verial.nextLine().trim();
            while(!email.contains("@") || !email.contains(".")){ //basit email kontrolu
                System.out.println("Gecersiz email. Tekrar giriniz: ");
                email = Main.verial.nextLine().trim();
            }
            yeni_emailler[eski_emailler.length + k] = email;
            yazici.write(isim + "\t \t" + soyisim + "\t \t" + email + "\n"); //uye bilgileri dosyaya yazdırıldı.
        }
        yazici.close(); //dosya yazdırma islemi kapatıldı.
        return yeni_emailler;
    }
}
class Mail extends Uye_bilgi_girisi{
    public static void mail_gonder() {
        Properties properties = new Properties();
        //gmail üzerinden mail yollamak icin gerekli SMTP Server bilgileri koda eklendi.
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        String gonderen = kullaniciemail;
        String sifre =kullanicisifre;

        //kullanici kime gonderecegini bilsin diye listelerdeki uyeler ekrana yazdirildi.
        System.out.println("Elit Uyeler (" + email_elit.length + " kisi):");
        for(int k=0;k<email_elit.length;k++){
            System.out.println("  - " + email_elit[k]);
        }
        System.out.println("Genel Uyeler (" + email_genel.length + " kisi):");
        for(int k=0;k<email_genel.length;k++){
            System.out.println("  - " + email_genel[k]);
        }
        System.out.println("Alici: 1)Elit Üyeler 2)Genelüyeler 3)Tüm üyeler"); //kullancıdan kime gönderecegini secmesi istendi.
        int secim = Main.sayi_al();
        String[] alicilar; //secilen gruptaki email adresleri
        switch(secim){
            case 1:
                alicilar = email_elit;
                break;
            case 2:
                alicilar = email_genel;
                break;
            case 3: //iki liste uzunluklari farkli olabilecegi icin tek bir dizide birlestirildi.
                alicilar = new String[email_elit.length + email_genel.length];
                for(int k=0;k<email_elit.length;k++){
                    alicilar[k] = email_elit[k];
                }
                for(int k=0;k<email_genel.length;k++){
                    alicilar[email_elit.length + k] = email_genel[k];
                }
                break;
            default:
                System.out.println("Dogru alici secimi yapamadınız.");
                return;
        }
        if(alicilar.length == 0){
            System.out.println("Sectiginiz grupta hic uye yok. Once uye ekleyiniz.");
            return;
        }

        System.out.println("Konu:");//kullanicidan mailin konusu istendi.
        String konu = Main.verial.nextLine();
        System.out.println("Mail Icerigi: "); //kullanicidan mailin icerigi istendi.
        String text = Main.verial.nextLine();
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(gonderen, sifre);
            }
        });

        int basarili = 0; //basariyla gonderilen mail sayisi
        for(int k=0;k<alicilar.length;k++) {
            try {
                Message mail = mail_bilgileri(session, gonderen, alicilar[k], konu, text);
                Transport.send(mail); //mail_bilgileri fonksiyonuna göre hazirlanmis maili gönderir.
                basarili++;
            } catch (AuthenticationFailedException e) { //yanlis email/sifre: diger alicilara da gonderilemez.
                System.out.println("Giris basarisiz. Email adresinizi ve uygulama sifrenizi kontrol ediniz.");
                return;
            } catch (MessagingException e) { //hata olursa program durmaz, sonraki aliciya gecilir.
                System.out.println(alicilar[k] + " adresine mail gonderilemedi: " + e.getMessage());
            }
        }
        System.out.println(basarili + "/" + alicilar.length + " mail basarıyla gönderildi");
    }
    private static Message mail_bilgileri (Session session, String gonderen, String alici , String konu, String text) throws MessagingException {
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(gonderen)); //maili gonderecek kisi tanimlandi.
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(alici));  //mailin gönderilecegi alici tanımlandi.
        message.setSubject(konu, "UTF-8"); //mailin konusu tanimlandi. UTF-8: Turkce karakterler bozulmaz.
        message.setText(text, "UTF-8"); //mailin icerigi tanimlandi.
        return message;
    }
}
