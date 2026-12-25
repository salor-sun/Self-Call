package Z1;

import D1.InterfaceC0730l;
import G1.AbstractC0879a;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p046d2.b f19253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1.H f19255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f19256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f19257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f19258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f19259g;

    private static final class a implements d2.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f19260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f19261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p046d2.a f19262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f19263d;

        public a(long j10, int i10) {
            d(j10, i10);
        }

        @Override // d2.b.a
        public p046d2.a a() {
            return (p046d2.a) AbstractC0879a.e(this.f19262c);
        }

        public a b() {
            this.f19262c = null;
            a aVar = this.f19263d;
            this.f19263d = null;
            return aVar;
        }

        public void c(p046d2.a aVar, a aVar2) {
            this.f19262c = aVar;
            this.f19263d = aVar2;
        }

        public void d(long j10, int i10) {
            AbstractC0879a.g(this.f19262c == null);
            this.f19260a = j10;
            this.f19261b = j10 + ((long) i10);
        }

        public int e(long j10) {
            return ((int) (j10 - this.f19260a)) + this.f19262c.f34100b;
        }

        @Override // d2.b.a
        public d2.b.a next() {
            a aVar = this.f19263d;
            if (aVar == null || aVar.f19262c == null) {
                return null;
            }
            return aVar;
        }
    }

    public Z(p046d2.b bVar) {
        this.f19253a = bVar;
        int iE = bVar.e();
        this.f19254b = iE;
        this.f19255c = new G1.H(32);
        a aVar = new a(0L, iE);
        this.f19256d = aVar;
        this.f19257e = aVar;
        this.f19258f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f19262c == null) {
            return;
        }
        this.f19253a.b(aVar);
        aVar.b();
    }

    private static a d(a aVar, long j10) {
        while (j10 >= aVar.f19261b) {
            aVar = aVar.f19263d;
        }
        return aVar;
    }

    private void g(int i10) {
        long j10 = this.f19259g + ((long) i10);
        this.f19259g = j10;
        a aVar = this.f19258f;
        if (j10 == aVar.f19261b) {
            this.f19258f = aVar.f19263d;
        }
    }

    private int h(int i10) {
        a aVar = this.f19258f;
        if (aVar.f19262c == null) {
            aVar.c(this.f19253a.a(), new a(this.f19258f.f19261b, this.f19254b));
        }
        return Math.min(i10, (int) (this.f19258f.f19261b - this.f19259g));
    }

    private static a i(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarD = d(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarD.f19261b - j10));
            byteBuffer.put(aVarD.f19262c.f34099a, aVarD.e(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarD.f19261b) {
                aVarD = aVarD.f19263d;
            }
        }
        return aVarD;
    }

    private static a j(a aVar, long j10, byte[] bArr, int i10) {
        a aVarD = d(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarD.f19261b - j10));
            System.arraycopy(aVarD.f19262c.f34099a, aVarD.e(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarD.f19261b) {
                aVarD = aVarD.f19263d;
            }
        }
        return aVarD;
    }

    private static a k(a aVar, K1.f fVar, b0.b bVar, G1.H h10) {
        long j10 = bVar.f19305b;
        int iU = 1;
        h10.X(1);
        a aVarJ = j(aVar, j10, h10.f(), 1);
        long j11 = j10 + 1;
        byte b10 = h10.f()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        K1.c cVar = fVar.f8130s;
        byte[] bArr = cVar.f8117a;
        if (bArr == null) {
            cVar.f8117a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j11, cVar.f8117a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            h10.X(2);
            aVarJ2 = j(aVarJ2, j12, h10.f(), 2);
            j12 += 2;
            iU = h10.U();
        }
        int i11 = iU;
        int[] iArr = cVar.f8120d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f8121e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            h10.X(i12);
            aVarJ2 = j(aVarJ2, j12, h10.f(), i12);
            j12 += (long) i12;
            h10.b0(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = h10.U();
                iArr4[i13] = h10.Q();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f19304a - ((int) (j12 - bVar.f19305b));
        }
        h2.O.a aVar2 = (h2.O.a) G1.Y.l(bVar.f19306c);
        cVar.c(i11, iArr2, iArr4, aVar2.f36882b, cVar.f8117a, aVar2.f36881a, aVar2.f36883c, aVar2.f36884d);
        long j13 = bVar.f19305b;
        int i14 = (int) (j12 - j13);
        bVar.f19305b = j13 + ((long) i14);
        bVar.f19304a -= i14;
        return aVarJ2;
    }

    private static a l(a aVar, K1.f fVar, b0.b bVar, G1.H h10) {
        if (fVar.A()) {
            aVar = k(aVar, fVar, bVar, h10);
        }
        if (!fVar.n()) {
            fVar.y(bVar.f19304a);
            return i(aVar, bVar.f19305b, fVar.f8131t, bVar.f19304a);
        }
        h10.X(4);
        a aVarJ = j(aVar, bVar.f19305b, h10.f(), 4);
        int iQ = h10.Q();
        bVar.f19305b += 4;
        bVar.f19304a -= 4;
        fVar.y(iQ);
        a aVarI = i(aVarJ, bVar.f19305b, fVar.f8131t, iQ);
        bVar.f19305b += (long) iQ;
        int i10 = bVar.f19304a - iQ;
        bVar.f19304a = i10;
        fVar.C(i10);
        return i(aVarI, bVar.f19305b, fVar.f8134w, bVar.f19304a);
    }

    public void b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f19256d;
            if (j10 < aVar.f19261b) {
                break;
            }
            this.f19253a.c(aVar.f19262c);
            this.f19256d = this.f19256d.b();
        }
        if (this.f19257e.f19260a < aVar.f19260a) {
            this.f19257e = aVar;
        }
    }

    public void c(long j10) {
        AbstractC0879a.a(j10 <= this.f19259g);
        this.f19259g = j10;
        if (j10 != 0) {
            a aVar = this.f19256d;
            if (j10 != aVar.f19260a) {
                while (this.f19259g > aVar.f19261b) {
                    aVar = aVar.f19263d;
                }
                a aVar2 = (a) AbstractC0879a.e(aVar.f19263d);
                a(aVar2);
                a aVar3 = new a(aVar.f19261b, this.f19254b);
                aVar.f19263d = aVar3;
                if (this.f19259g == aVar.f19261b) {
                    aVar = aVar3;
                }
                this.f19258f = aVar;
                if (this.f19257e == aVar2) {
                    this.f19257e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f19256d);
        a aVar4 = new a(this.f19259g, this.f19254b);
        this.f19256d = aVar4;
        this.f19257e = aVar4;
        this.f19258f = aVar4;
    }

    public long e() {
        return this.f19259g;
    }

    public void f(K1.f fVar, b0.b bVar) {
        l(this.f19257e, fVar, bVar, this.f19255c);
    }

    public void m(K1.f fVar, b0.b bVar) {
        this.f19257e = l(this.f19257e, fVar, bVar, this.f19255c);
    }

    public void n() {
        a(this.f19256d);
        this.f19256d.d(0L, this.f19254b);
        a aVar = this.f19256d;
        this.f19257e = aVar;
        this.f19258f = aVar;
        this.f19259g = 0L;
        this.f19253a.d();
    }

    public void o() {
        this.f19257e = this.f19256d;
    }

    public int p(InterfaceC0730l interfaceC0730l, int i10, boolean z10) throws EOFException {
        int iH = h(i10);
        a aVar = this.f19258f;
        int i11 = interfaceC0730l.read(aVar.f19262c.f34099a, aVar.e(this.f19259g), iH);
        if (i11 != -1) {
            g(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(G1.H h10, int i10) {
        while (i10 > 0) {
            int iH = h(i10);
            a aVar = this.f19258f;
            h10.q(aVar.f19262c.f34099a, aVar.e(this.f19259g), iH);
            i10 -= iH;
            g(iH);
        }
    }
}
