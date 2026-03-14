import java.util.*;

class SinhVien {
    String maSV;
    String hoTen;
    int namSinh;
    double diemTB;

    void nhap(Scanner sc) {
        maSV = sc.nextLine();
        hoTen = sc.nextLine();
        namSinh = Integer.parseInt(sc.nextLine());
        diemTB = Double.parseDouble(sc.nextLine());
    }

    String xepLoai() {
        if (diemTB >= 8)
            return "Gioi";
        else if (diemTB >= 6.5)
            return "Kha";
        else if (diemTB >= 5)
            return "Trung binh";
        else
            return "Yeu";
    }

    @Override
    public String toString() {
        return maSV + " " + hoTen + " " + namSinh + " " + diemTB + " " + xepLoai();
    }
}

public class qlsv {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        ArrayList<SinhVien> ds = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            SinhVien sv = new SinhVien();
            sv.nhap(sc);
            ds.add(sv);
        }

        for (SinhVien sv : ds) {
            System.out.println(sv);
        }
    }
}