package exam;

import java.util.HashMap;
import java.util.Map;

public class Soal4 {
	public static Map<String, Integer> hitungFrekuensiKata(String kalimat) {
        Map<String, Integer> frekuensi = new HashMap<>();

        if (kalimat == null || kalimat.trim().isEmpty()) {
            return frekuensi;
        }

        // Normalisasi: huruf kecil & hapus tanda baca
        String[] kata = kalimat.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", "") // hilangkan tanda baca
                .trim()
                .split("\\s+"); // pisah berdasarkan spasi

        for (String k : kata) {
            frekuensi.put(k, frekuensi.getOrDefault(k, 0) + 1);
        }

        return frekuensi;
    }
	
	public static void main(String[] args) {
		String kalimat = "Ini adalah contoh kalimat dan ini adalah contoh";

        Map<String, Integer> hasil = hitungFrekuensiKata(kalimat);

        System.out.println("Input : "+kalimat);
        // Frekuensi kata
        System.out.println("Output :");
        for (Map.Entry<String, Integer> e : hasil.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }
	}
}
