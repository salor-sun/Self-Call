package G1;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f6104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6107d;

    public G() {
        this.f6104a = Y.f6145f;
    }

    private void a() {
        int i10;
        int i11 = this.f6105b;
        AbstractC0879a.g(i11 >= 0 && (i11 < (i10 = this.f6107d) || (i11 == i10 && this.f6106c == 0)));
    }

    public int b() {
        return ((this.f6107d - this.f6105b) * 8) - this.f6106c;
    }

    public void c() {
        if (this.f6106c == 0) {
            return;
        }
        this.f6106c = 0;
        this.f6105b++;
        a();
    }

    public int d() {
        AbstractC0879a.g(this.f6106c == 0);
        return this.f6105b;
    }

    public int e() {
        return (this.f6105b * 8) + this.f6106c;
    }

    public void f(int i10, int i11) {
        if (i11 < 32) {
            i10 &= (1 << i11) - 1;
        }
        int iMin = Math.min(8 - this.f6106c, i11);
        int i12 = this.f6106c;
        int i13 = (8 - i12) - iMin;
        byte[] bArr = this.f6104a;
        int i14 = this.f6105b;
        byte b10 = (byte) (((65280 >> i12) | ((1 << i13) - 1)) & bArr[i14]);
        bArr[i14] = b10;
        int i15 = i11 - iMin;
        bArr[i14] = (byte) (b10 | ((i10 >>> i15) << i13));
        int i16 = i14 + 1;
        while (i15 > 8) {
            this.f6104a[i16] = (byte) (i10 >>> (i15 - 8));
            i15 -= 8;
            i16++;
        }
        int i17 = 8 - i15;
        byte[] bArr2 = this.f6104a;
        byte b11 = (byte) (bArr2[i16] & ((1 << i17) - 1));
        bArr2[i16] = b11;
        bArr2[i16] = (byte) (((i10 & ((1 << i15) - 1)) << i17) | b11);
        r(i11);
        a();
    }

    public boolean g() {
        boolean z10 = (this.f6104a[this.f6105b] & (IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT >> this.f6106c)) != 0;
        q();
        return z10;
    }

    public int h(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.f6106c += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f6106c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f6106c = i13;
            byte[] bArr = this.f6104a;
            int i14 = this.f6105b;
            this.f6105b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f6104a;
        int i15 = this.f6105b;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f6106c = 0;
            this.f6105b = i15 + 1;
        }
        a();
        return i16;
    }

    public void i(byte[] bArr, int i10, int i11) {
        int i12 = (i11 >> 3) + i10;
        while (i10 < i12) {
            byte[] bArr2 = this.f6104a;
            int i13 = this.f6105b;
            int i14 = i13 + 1;
            this.f6105b = i14;
            byte b10 = bArr2[i13];
            int i15 = this.f6106c;
            byte b11 = (byte) (b10 << i15);
            bArr[i10] = b11;
            bArr[i10] = (byte) (((255 & bArr2[i14]) >> (8 - i15)) | b11);
            i10++;
        }
        int i16 = i11 & 7;
        if (i16 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i12] & (255 >> i16));
        bArr[i12] = b12;
        int i17 = this.f6106c;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.f6104a;
            int i18 = this.f6105b;
            this.f6105b = i18 + 1;
            bArr[i12] = (byte) (b12 | ((bArr3[i18] & 255) << i17));
            this.f6106c = i17 - 8;
        }
        int i19 = this.f6106c + i16;
        this.f6106c = i19;
        byte[] bArr4 = this.f6104a;
        int i20 = this.f6105b;
        bArr[i12] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i12]);
        if (i19 == 8) {
            this.f6106c = 0;
            this.f6105b = i20 + 1;
        }
        a();
    }

    public long j(int i10) {
        return i10 <= 32 ? Y.z1(h(i10)) : Y.y1(h(i10 - 32), h(32));
    }

    public void k(byte[] bArr, int i10, int i11) {
        AbstractC0879a.g(this.f6106c == 0);
        System.arraycopy(this.f6104a, this.f6105b, bArr, i10, i11);
        this.f6105b += i11;
        a();
    }

    public String l(int i10, Charset charset) {
        byte[] bArr = new byte[i10];
        k(bArr, 0, i10);
        return new String(bArr, charset);
    }

    public void m(H h10) {
        o(h10.f(), h10.j());
        p(h10.g() * 8);
    }

    public void n(byte[] bArr) {
        o(bArr, bArr.length);
    }

    public void o(byte[] bArr, int i10) {
        this.f6104a = bArr;
        this.f6105b = 0;
        this.f6106c = 0;
        this.f6107d = i10;
    }

    public void p(int i10) {
        int i11 = i10 / 8;
        this.f6105b = i11;
        this.f6106c = i10 - (i11 * 8);
        a();
    }

    public void q() {
        int i10 = this.f6106c + 1;
        this.f6106c = i10;
        if (i10 == 8) {
            this.f6106c = 0;
            this.f6105b++;
        }
        a();
    }

    public void r(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f6105b + i11;
        this.f6105b = i12;
        int i13 = this.f6106c + (i10 - (i11 * 8));
        this.f6106c = i13;
        if (i13 > 7) {
            this.f6105b = i12 + 1;
            this.f6106c = i13 - 8;
        }
        a();
    }

    public void s(int i10) {
        AbstractC0879a.g(this.f6106c == 0);
        this.f6105b += i10;
        a();
    }

    public G(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public G(byte[] bArr, int i10) {
        this.f6104a = bArr;
        this.f6107d = i10;
    }
}
