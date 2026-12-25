package G1;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p023b8.AbstractC1939w;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f6108d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f6109e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AbstractC1939w f6110f = AbstractC1939w.I(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f6111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6113c;

    public H() {
        this.f6111a = Y.f6145f;
    }

    private static int c(int i10, int i11, int i12, int i13) {
        byte b10 = (byte) i12;
        return p066e8.f.i((byte) 0, p066e8.i.a(((i10 & 7) << 2) | ((i11 & 48) >> 4)), p066e8.i.a(((((byte) i11) & 15) << 4) | ((b10 & 60) >> 2)), p066e8.i.a(((b10 & 3) << 6) | (((byte) i13) & 63)));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[SYNTHETIC] */
    private int e(Charset charset) {
        int i10;
        byte[] bArr;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            i10 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i10 = 2;
        }
        int i11 = this.f6112b;
        while (true) {
            int i12 = this.f6113c;
            if (i11 >= i12 - (i10 - 1)) {
                return i12;
            }
            if ((!charset.equals(StandardCharsets.UTF_8) && !charset.equals(StandardCharsets.US_ASCII)) || !Y.M0(this.f6111a[i11])) {
                if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                    byte[] bArr2 = this.f6111a;
                    if (bArr2[i11] != 0 || !Y.M0(bArr2[i11 + 1])) {
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr = this.f6111a;
                            if (bArr[i11 + 1] != 0 || !Y.M0(bArr[i11])) {
                            }
                        }
                        i11 += i10;
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        bArr = this.f6111a;
                        if (bArr[i11 + 1] != 0) {
                            continue;
                        }
                    }
                    i11 += i10;
                }
            }
            return i11;
        }
    }

    private void e0(Charset charset) {
        if (r(charset, f6108d) == '\r') {
            r(charset, f6109e);
        }
    }

    private static int h(Charset charset) {
        AbstractC0879a.b(f6110f.contains(charset), "Unsupported charset: " + charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    private static boolean i(byte b10) {
        return (b10 & 192) == 128;
    }

    private char k(ByteOrder byteOrder, int i10) {
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f6111a;
            int i11 = this.f6112b;
            return p066e8.b.c(bArr[i11 + i10], bArr[i11 + i10 + 1]);
        }
        byte[] bArr2 = this.f6111a;
        int i12 = this.f6112b;
        return p066e8.b.c(bArr2[i12 + i10 + 1], bArr2[i12 + i10]);
    }

    private int m(Charset charset) {
        int codePoint;
        int iB;
        AbstractC0879a.b(f6110f.contains(charset), "Unsupported charset: " + charset);
        if (a() < h(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f6112b + ", limit=" + this.f6113c);
        }
        byte b10 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b11 = this.f6111a[this.f6112b];
            if ((b11 & 128) != 0) {
                return 0;
            }
            codePoint = p066e8.i.b(b11);
        } else if (charset.equals(StandardCharsets.UTF_8)) {
            byte bO = o();
            if (bO == 1) {
                iB = p066e8.i.b(this.f6111a[this.f6112b]);
            } else if (bO == 2) {
                byte[] bArr = this.f6111a;
                int i10 = this.f6112b;
                iB = c(0, 0, bArr[i10], bArr[i10 + 1]);
            } else if (bO == 3) {
                byte[] bArr2 = this.f6111a;
                int i11 = this.f6112b;
                iB = c(0, bArr2[i11] & 15, bArr2[i11 + 1], bArr2[i11 + 2]);
            } else {
                if (bO != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f6111a;
                int i12 = this.f6112b;
                iB = c(bArr3[i12], bArr3[i12 + 1], bArr3[i12 + 2], bArr3[i12 + 3]);
            }
            b10 = bO;
            codePoint = iB;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cK = k(byteOrder, 0);
            if (!Character.isHighSurrogate(cK) || a() < 4) {
                codePoint = cK;
                b10 = 2;
            } else {
                codePoint = Character.toCodePoint(cK, k(byteOrder, 2));
                b10 = 4;
            }
        }
        return (codePoint << 8) | b10;
    }

    private byte o() {
        byte b10 = this.f6111a[this.f6112b];
        if ((b10 & 128) == 0) {
            return (byte) 1;
        }
        if ((b10 & 224) == 192 && a() >= 2 && i(this.f6111a[this.f6112b + 1])) {
            return (byte) 2;
        }
        if ((this.f6111a[this.f6112b] & 240) == 224 && a() >= 3 && i(this.f6111a[this.f6112b + 1]) && i(this.f6111a[this.f6112b + 2])) {
            return (byte) 3;
        }
        return ((this.f6111a[this.f6112b] & 248) == 240 && a() >= 4 && i(this.f6111a[this.f6112b + 1]) && i(this.f6111a[this.f6112b + 2]) && i(this.f6111a[this.f6112b + 3])) ? (byte) 4 : (byte) 0;
    }

    private char r(Charset charset, char[] cArr) {
        int iM;
        if (a() < h(charset) || (iM = m(charset)) == 0) {
            return (char) 0;
        }
        int iA = p066e8.j.a(iM >>> 8);
        if (Character.isSupplementaryCodePoint(iA)) {
            return (char) 0;
        }
        char cA = p066e8.b.a(iA);
        if (!p066e8.b.b(cArr, cA)) {
            return (char) 0;
        }
        this.f6112b += p066e8.f.e(iM & 255);
        return cA;
    }

    public long A() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f6112b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f6112b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f6112b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f6112b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f6112b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f6112b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f6112b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    public short B() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = bArr[i10] & 255;
        this.f6112b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public long C() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f6112b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f6112b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f6112b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    public int D() {
        int iZ = z();
        if (iZ >= 0) {
            return iZ;
        }
        throw new IllegalStateException("Top bit not zero: " + iZ);
    }

    public int E() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = bArr[i10] & 255;
        this.f6112b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public long F() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f6112b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f6112b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f6112b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f6112b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f6112b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f6112b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f6112b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    public String G() {
        return s((char) 0);
    }

    public String H(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f6112b;
        int i12 = (i11 + i10) - 1;
        String strL = Y.L(this.f6111a, i11, (i12 >= this.f6113c || this.f6111a[i12] != 0) ? i10 : i10 - 1);
        this.f6112b += i10;
        return strL;
    }

    public short I() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f6112b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public String J(int i10) {
        return K(i10, StandardCharsets.UTF_8);
    }

    public String K(int i10, Charset charset) {
        String str = new String(this.f6111a, this.f6112b, i10, charset);
        this.f6112b += i10;
        return str;
    }

    public int L() {
        return (M() << 21) | (M() << 14) | (M() << 7) | M();
    }

    public int M() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        this.f6112b = i10 + 1;
        return bArr[i10] & 255;
    }

    public int N() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f6112b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f6112b = i10 + 4;
        return i13;
    }

    public long O() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f6112b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f6112b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f6112b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    public int P() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f6112b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f6112b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    public int Q() {
        int iV = v();
        if (iV >= 0) {
            return iV;
        }
        throw new IllegalStateException("Top bit not zero: " + iV);
    }

    public int R() {
        return p066e8.f.e(S());
    }

    public long S() {
        long j10 = 0;
        for (int i10 = 0; i10 < 9; i10++) {
            if (this.f6112b == this.f6113c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jM = M();
            j10 |= (127 & jM) << (i10 * 7);
            if ((jM & 128) == 0) {
                return j10;
            }
        }
        return j10;
    }

    public long T() {
        long jF = F();
        if (jF >= 0) {
            return jF;
        }
        throw new IllegalStateException("Top bit not zero: " + jF);
    }

    public int U() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f6112b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    public long V() {
        int i10;
        int i11;
        long j10 = this.f6111a[this.f6112b];
        int i12 = 7;
        while (true) {
            if (i12 >= 0) {
                int i13 = 1 << i12;
                if ((((long) i13) & j10) == 0) {
                    if (i12 < 6) {
                        j10 &= (long) (i13 - 1);
                        i11 = 7 - i12;
                        break;
                    }
                    if (i12 == 7) {
                        i11 = 1;
                        break;
                    }
                } else {
                    i12--;
                }
            }
            i11 = 0;
            break;
        }
        if (i11 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j10);
        }
        for (i10 = 1; i10 < i11; i10++) {
            byte b10 = this.f6111a[this.f6112b + i10];
            if ((b10 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j10);
            }
            j10 = (j10 << 6) | ((long) (b10 & 63));
        }
        this.f6112b += i11;
        return j10;
    }

    public Charset W() {
        if (a() >= 3) {
            byte[] bArr = this.f6111a;
            int i10 = this.f6112b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f6112b = i10 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f6111a;
        int i11 = this.f6112b;
        byte b10 = bArr2[i11];
        if (b10 == -2 && bArr2[i11 + 1] == -1) {
            this.f6112b = i11 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b10 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f6112b = i11 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public void X(int i10) {
        Z(b() < i10 ? new byte[i10] : this.f6111a, i10);
    }

    public void Y(byte[] bArr) {
        Z(bArr, bArr.length);
    }

    public void Z(byte[] bArr, int i10) {
        this.f6111a = bArr;
        this.f6113c = i10;
        this.f6112b = 0;
    }

    public int a() {
        return Math.max(this.f6113c - this.f6112b, 0);
    }

    public void a0(int i10) {
        AbstractC0879a.a(i10 >= 0 && i10 <= this.f6111a.length);
        this.f6113c = i10;
    }

    public int b() {
        return this.f6111a.length;
    }

    public void b0(int i10) {
        AbstractC0879a.a(i10 >= 0 && i10 <= this.f6113c);
        this.f6112b = i10;
    }

    public void c0(int i10) {
        b0(this.f6112b + i10);
    }

    public void d(int i10) {
        if (i10 > b()) {
            this.f6111a = Arrays.copyOf(this.f6111a, i10);
        }
    }

    public void d0() {
        while ((M() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
        }
    }

    public byte[] f() {
        return this.f6111a;
    }

    public int g() {
        return this.f6112b;
    }

    public int j() {
        return this.f6113c;
    }

    public int l(Charset charset) {
        int iM = m(charset);
        if (iM != 0) {
            return p066e8.f.e(iM >>> 8);
        }
        return 1114112;
    }

    public int n() {
        return this.f6111a[this.f6112b] & 255;
    }

    public void p(G g10, int i10) {
        q(g10.f6104a, 0, i10);
        g10.p(0);
    }

    public void q(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f6111a, this.f6112b, bArr, i10, i11);
        this.f6112b += i11;
    }

    public String s(char c10) {
        if (a() == 0) {
            return null;
        }
        int i10 = this.f6112b;
        while (i10 < this.f6113c && this.f6111a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.f6111a;
        int i11 = this.f6112b;
        String strL = Y.L(bArr, i11, i10 - i11);
        this.f6112b = i10;
        if (i10 < this.f6113c) {
            this.f6112b = i10 + 1;
        }
        return strL;
    }

    public double t() {
        return Double.longBitsToDouble(F());
    }

    public float u() {
        return Float.intBitsToFloat(v());
    }

    public int v() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f6112b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f6112b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f6112b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    public int w() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = ((bArr[i10] & 255) << 24) >> 8;
        int i13 = i10 + 2;
        this.f6112b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f6112b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    public String x() {
        return y(StandardCharsets.UTF_8);
    }

    public String y(Charset charset) {
        AbstractC0879a.b(f6110f.contains(charset), "Unsupported charset: " + charset);
        if (a() == 0) {
            return null;
        }
        if (!charset.equals(StandardCharsets.US_ASCII)) {
            W();
        }
        String strK = K(e(charset) - this.f6112b, charset);
        if (this.f6112b == this.f6113c) {
            return strK;
        }
        e0(charset);
        return strK;
    }

    public int z() {
        byte[] bArr = this.f6111a;
        int i10 = this.f6112b;
        int i11 = i10 + 1;
        this.f6112b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f6112b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f6112b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f6112b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    public H(int i10) {
        this.f6111a = new byte[i10];
        this.f6113c = i10;
    }

    public H(byte[] bArr) {
        this.f6111a = bArr;
        this.f6113c = bArr.length;
    }

    public H(byte[] bArr, int i10) {
        this.f6111a = bArr;
        this.f6113c = i10;
    }
}
