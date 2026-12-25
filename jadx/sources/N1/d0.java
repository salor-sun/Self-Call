package N1;

import G1.AbstractC0879a;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends E1.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f11287i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final short f11288j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f11289k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f11290l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f11291m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11292n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11293o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f11295q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f11297s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11298t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f11299u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f11300v;

    public d0() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    private void A(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        AbstractC0879a.a(this.f11299u >= i10);
        if (i11 == 2) {
            int i12 = this.f11298t;
            int i13 = this.f11299u;
            int i14 = i12 + i13;
            byte[] bArr = this.f11297s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, (i12 + i13) - i10, this.f11300v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f11300v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f11300v, 0, i15);
                    System.arraycopy(this.f11297s, 0, this.f11300v, i15, length);
                }
            }
        } else {
            int i16 = this.f11298t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f11297s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f11300v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f11300v, 0, length2);
                System.arraycopy(this.f11297s, 0, this.f11300v, length2, i10 - length2);
            }
        }
        AbstractC0879a.b(i10 % this.f11292n == 0, "sizeToOutput is not aligned to frame size: " + i10);
        AbstractC0879a.g(this.f11298t < this.f11297s.length);
        y(this.f11300v, i10, i11);
    }

    private void B(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f11297s.length));
        int iS = s(byteBuffer);
        if (iS == byteBuffer.position()) {
            this.f11294p = 1;
        } else {
            byteBuffer.limit(Math.min(iS, byteBuffer.capacity()));
            x(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void C(byte[] bArr, int i10, int i11) {
        if (i11 >= 32767) {
            bArr[i10] = -1;
            bArr[i10 + 1] = 127;
        } else if (i11 <= -32768) {
            bArr[i10] = 0;
            bArr[i10 + 1] = -128;
        } else {
            bArr[i10] = (byte) (i11 & 255);
            bArr[i10 + 1] = (byte) (i11 >> 8);
        }
    }

    private void E(ByteBuffer byteBuffer) {
        int length;
        int i10;
        AbstractC0879a.g(this.f11298t < this.f11297s.length);
        int iLimit = byteBuffer.limit();
        int iT = t(byteBuffer);
        int iPosition = iT - byteBuffer.position();
        int i11 = this.f11298t;
        int i12 = this.f11299u;
        int i13 = i11 + i12;
        byte[] bArr = this.f11297s;
        if (i13 < bArr.length) {
            length = bArr.length - (i12 + i11);
            i10 = i11 + i12;
        } else {
            int length2 = i12 - (bArr.length - i11);
            length = i11 - length2;
            i10 = length2;
        }
        boolean z10 = iT < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f11297s, i10, iMin);
        int i14 = this.f11299u + iMin;
        this.f11299u = i14;
        AbstractC0879a.g(i14 <= this.f11297s.length);
        boolean z11 = z10 && iPosition < length;
        z(z11);
        if (z11) {
            this.f11294p = 0;
            this.f11296r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int F(byte b10, byte b11) {
        return (b10 << 8) | (b11 & 255);
    }

    private int m(float f10) {
        return n((int) f10);
    }

    private int n(int i10) {
        int i11 = this.f11292n;
        return (i10 / i11) * i11;
    }

    private int o(int i10, int i11) {
        int i12 = this.f11289k;
        return i12 + ((((100 - i12) * (i10 * 1000)) / i11) / 1000);
    }

    private int p(int i10, int i11) {
        return (((this.f11289k - 100) * ((i10 * 1000) / i11)) / 1000) + 100;
    }

    private int q(int i10) {
        int iR = ((r(this.f11291m) - this.f11296r) * this.f11292n) - (this.f11297s.length / 2);
        AbstractC0879a.g(iR >= 0);
        return m(Math.min((i10 * this.f11287i) + 0.5f, iR));
    }

    private int r(long j10) {
        return (int) ((j10 * ((long) this.f4463b.f4458a)) / 1000000);
    }

    private int s(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (v(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i10 = this.f11292n;
                return ((iLimit / i10) * i10) + i10;
            }
        }
        return byteBuffer.position();
    }

    private int t(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (v(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i10 = this.f11292n;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    private boolean v(byte b10, byte b11) {
        return Math.abs(F(b10, b11)) > this.f11288j;
    }

    private void w(byte[] bArr, int i10, int i11) {
        if (i11 == 3) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12 += 2) {
            C(bArr, i12, (F(bArr[i12 + 1], bArr[i12]) * (i11 == 0 ? p(i12, i10 - 1) : i11 == 2 ? o(i12, i10 - 1) : this.f11289k)) / 100);
        }
    }

    private void x(ByteBuffer byteBuffer) {
        l(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void y(byte[] bArr, int i10, int i11) {
        AbstractC0879a.b(i10 % this.f11292n == 0, "byteOutput size is not aligned to frame size " + i10);
        w(bArr, i10, i11);
        l(i10).put(bArr, 0, i10).flip();
    }

    private void z(boolean z10) {
        int length;
        int iQ;
        int i10 = this.f11299u;
        byte[] bArr = this.f11297s;
        if (i10 == bArr.length || z10) {
            if (this.f11296r == 0) {
                if (z10) {
                    A(i10, 3);
                    length = i10;
                } else {
                    AbstractC0879a.g(i10 >= bArr.length / 2);
                    length = this.f11297s.length / 2;
                    A(length, 0);
                }
                iQ = length;
            } else if (z10) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iQ2 = q(length2) + (this.f11297s.length / 2);
                A(iQ2, 2);
                iQ = iQ2;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                iQ = q(length);
                A(iQ, 1);
            }
            AbstractC0879a.h(length % this.f11292n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            AbstractC0879a.g(i10 >= iQ);
            this.f11299u -= length;
            int i11 = this.f11298t + length;
            this.f11298t = i11;
            this.f11298t = i11 % this.f11297s.length;
            int i12 = this.f11296r;
            int i13 = this.f11292n;
            this.f11296r = i12 + (iQ / i13);
            this.f11295q += (long) ((length - iQ) / i13);
        }
    }

    public void D(boolean z10) {
        this.f11293o = z10;
    }

    @Override // E1.q, E1.o
    public boolean b() {
        return super.b() && this.f11293o;
    }

    @Override // E1.o
    public void f(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !a()) {
            int i10 = this.f11294p;
            if (i10 == 0) {
                B(byteBuffer);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                E(byteBuffer);
            }
        }
    }

    @Override // E1.q
    protected E1.o.a h(E1.o.a aVar) throws E1.o.b {
        if (aVar.f4460c == 2) {
            return aVar.f4458a == -1 ? E1.o.a.f4457e : aVar;
        }
        throw new E1.o.b(aVar);
    }

    @Override // E1.q
    public void i() {
        if (b()) {
            this.f11292n = this.f4463b.f4459b * 2;
            int iN = n(r(this.f11290l) / 2) * 2;
            if (this.f11297s.length != iN) {
                this.f11297s = new byte[iN];
                this.f11300v = new byte[iN];
            }
        }
        this.f11294p = 0;
        this.f11295q = 0L;
        this.f11296r = 0;
        this.f11298t = 0;
        this.f11299u = 0;
    }

    @Override // E1.q
    public void j() {
        if (this.f11299u > 0) {
            z(true);
            this.f11296r = 0;
        }
    }

    @Override // E1.q
    public void k() {
        this.f11293o = false;
        byte[] bArr = G1.Y.f6145f;
        this.f11297s = bArr;
        this.f11300v = bArr;
    }

    public long u() {
        return this.f11295q;
    }

    public d0(long j10, float f10, long j11, int i10, short s10) {
        boolean z10 = false;
        this.f11296r = 0;
        this.f11298t = 0;
        this.f11299u = 0;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            z10 = true;
        }
        AbstractC0879a.a(z10);
        this.f11290l = j10;
        this.f11287i = f10;
        this.f11291m = j11;
        this.f11289k = i10;
        this.f11288j = s10;
        byte[] bArr = G1.Y.f6145f;
        this.f11297s = bArr;
        this.f11300v = bArr;
    }
}
