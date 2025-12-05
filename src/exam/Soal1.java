package exam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Soal1 {

	public static List<String> hitungFrekuensiKataByK(String[] kata, int k) {
		Map<String, Integer> freq = new HashMap<>();

		// Hitung frekuensi
		for (String K : kata) {
			freq.put(K, freq.getOrDefault(K, 0) + 1);
		}

		// PriorityQueue dengan comparator:
		// 1. frekuensi menurun
		// 2. alfabetis naik
		PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {
			int fa = freq.get(a);
			int fb = freq.get(b);
			if (fa != fb)
				return fb - fa; // frekuensi besar dulu
			return a.compareTo(b); // alfabetis
		});

		pq.addAll(freq.keySet());

		List<String> result = new ArrayList<>();
		for (int i = 0; i < k; i++) {
			result.add(pq.poll());
		}

		return result;
	}

	public static void main(String[] args) {
		String[] kata = {"java", "python", "java", "golang", "java", "python"};
		int k = 2;
		System.out.println(hitungFrekuensiKataByK(kata, k));
	}
}
