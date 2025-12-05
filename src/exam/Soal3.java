package exam;

// class mahasiswa
class Mahasiswa {
	String nama;
	String nim;
	String nilai;
	
	public void setNama(String nama) {
		this.nama = nama;
	}
	public void setNim(String nim) {
		this.nim = nim;
	}
	public void setNilai(String nilai) {
		this.nilai = nilai;
	}
	
	// fungsi hitung nilai lebih dari 70 dinyatakan lulus
	public void cetak(int nilai) {
		String status = nilai > 70 ? "lulus":"tidak lulus";
		System.out.println("CETAK "+status);
	}
}

public class Soal3 {

}
