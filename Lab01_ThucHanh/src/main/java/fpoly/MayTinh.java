package fpoly;

/** Lop may tinh don gian dung de luyen viet unit test. */
public class MayTinh {

    /** Cong hai so nguyen. */
    public int cong(int a, int b) {
        return a + b;
    }

    /** Tru hai so nguyen. */
    public int tru(int a, int b) {
        return a - b;
    }

    /** Nhan hai so nguyen. */
    public int nhan(int a, int b) {
        return a * b;
    }

    /** Kiem tra so duong (lon hon 0). */
    public boolean laSoDuong(int n) {
        return n > 0;
    }
}