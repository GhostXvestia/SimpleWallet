class LayananCuaca1 {
int idLayananCuaca;
String namaLayanan;
String kunciApi;
String url;

public LayananCuaca1(int idLayananCuaca, String namaLayanan, String kunciApi, String url) {
this.idLayananCuaca = idLayananCuaca;
this.namaLayanan = namaLayanan;
this.kunciApi = kunciApi;
this.url = url;
}

public void infoDasar() {
System.out.println("ID Layanan: " + this.idLayananCuaca);
System.out.println("Nama Layanan: " + this.namaLayanan);
}

public static void main(String[] args) {
LayananPremium premium1 = new LayananPremium(
2, 
"AccuWeather Pro", 
"premium_secret_key", 
"https://api.accuweather.com", 
150000.0, 
"Radar Real-time & Tanpa Iklan"
);

premium1.tampilkanFullDetail();
}
}

class LayananPremium extends LayananCuaca1 {
double hargaLangganan;
String fiturEksklusif;

public LayananPremium(int id, String nama, String key, String url, double harga, String fitur) {
super(id, nama, key, url);
this.hargaLangganan = harga;
this.fiturEksklusif = fitur;
}

public void tampilkanFullDetail() {
System.out.println("=== DETAIL LAYANAN PREMIUM ===");
super.infoDasar(); 
System.out.println("Harga: Rp" + this.hargaLangganan);
System.out.println("Fitur Utama: " + this.fiturEksklusif);
System.out.println("URL Endpoint : " + this.url);
System.out.println("API Key: " + this.kunciApi);
System.out.println("==============================");
}
}