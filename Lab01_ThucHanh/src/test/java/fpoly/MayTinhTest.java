package fpoly;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MayTinhTest {

    MayTinh mt = new MayTinh();

    @Test
    public void testCong() {
        int ketQua = mt.cong(2, 3);
        assertEquals(5, ketQua);
    }

    @Test
    public void testTru() {
        assertEquals(-1, mt.tru(2, 3));
    }

    @Test
    public void testNhan() {
        assertEquals(0, mt.nhan(7, 0));
    }

    @Test
    public void testLaSoDuong() {
        assertTrue(mt.laSoDuong(10));
        assertFalse(mt.laSoDuong(0));
        assertFalse(mt.laSoDuong(-4));
    }
}