package java;
public class LayananCuaca {

    int idLayananCuaca;
    String namaLayanan;
    String kunciApi;
    String url;

    public LayananCuaca(int idLayananCuaca, String namaLayanan, String kunciApi, String url) {
        this.idLayananCuaca = idLayananCuaca;
        this.namaLayanan = namaLayanan;
        this.kunciApi = kunciApi;
        this.url = url;
    }

    public static void main(String[] args) {

        LayananCuaca layanan1 = new LayananCuaca(
                1,
                "OpenWeather",
                "abc123xyz",
                "https://api.openweathermap.org"
        );

        System.out.println("ID: " + layanan1.idLayananCuaca);
        System.out.println("Nama Layanan: " + layanan1.namaLayanan);
        System.out.println("Kunci API: " + layanan1.kunciApi);
        System.out.println("URL: " + layanan1.url);
    }
}