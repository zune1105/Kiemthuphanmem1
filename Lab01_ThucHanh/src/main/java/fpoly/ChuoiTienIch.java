package fpoly;
/** Cac ham xu ly chuoi. */
public class ChuoiTienIch {

    /** Dao nguoc chuoi: "abc" -> "cba". */
    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    /** Chuoi doi xung (doc xuoi = doc nguoc), khong phan biet hoa thuong. */
    public boolean laDoiXung(String s) {
        String thuong = s.toLowerCase();
        return thuong.equals(daoNguoc(thuong));
    }

    /** Dem so nguyen am a, e, i, o, u, y trong chuoi. */
    public int demNguyenAm(String s) {
        int dem = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiouy".indexOf(c) >= 0) {
                dem++;
            }
        }
        return dem;
    }
}