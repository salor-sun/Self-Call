package O2;

import G1.Y;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11832e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G1.M f11828a = new G1.M(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11833f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11834g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11835h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.H f11829b = new G1.H();

    A() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(InterfaceC2473q interfaceC2473q) {
        this.f11829b.Y(Y.f6145f);
        this.f11830c = true;
        interfaceC2473q.d();
        return 0;
    }

    private int f(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    private int h(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
        int iMin = (int) Math.min(20000L, interfaceC2473q.getLength());
        long j10 = 0;
        if (interfaceC2473q.getPosition() != j10) {
            i10.f36864a = j10;
            return 1;
        }
        this.f11829b.X(iMin);
        interfaceC2473q.d();
        interfaceC2473q.o(this.f11829b.f(), 0, iMin);
        this.f11833f = i(this.f11829b);
        this.f11831d = true;
        return 0;
    }

    private long i(G1.H h10) {
        int iJ = h10.j();
        for (int iG = h10.g(); iG < iJ - 3; iG++) {
            if (f(h10.f(), iG) == 442) {
                h10.b0(iG + 4);
                long jL = l(h10);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
        long length = interfaceC2473q.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (interfaceC2473q.getPosition() != j10) {
            i10.f36864a = j10;
            return 1;
        }
        this.f11829b.X(iMin);
        interfaceC2473q.d();
        interfaceC2473q.o(this.f11829b.f(), 0, iMin);
        this.f11834g = k(this.f11829b);
        this.f11832e = true;
        return 0;
    }

    private long k(G1.H h10) {
        int iG = h10.g();
        for (int iJ = h10.j() - 4; iJ >= iG; iJ--) {
            if (f(h10.f(), iJ) == 442) {
                h10.b0(iJ + 4);
                long jL = l(h10);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(G1.H h10) {
        int iG = h10.g();
        if (h10.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        h10.q(bArr, 0, 9);
        h10.b0(iG);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.f11835h;
    }

    public G1.M d() {
        return this.f11828a;
    }

    public boolean e() {
        return this.f11830c;
    }

    public int g(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
        if (!this.f11832e) {
            return j(interfaceC2473q, i10);
        }
        if (this.f11834g == -9223372036854775807L) {
            return b(interfaceC2473q);
        }
        if (!this.f11831d) {
            return h(interfaceC2473q, i10);
        }
        long j10 = this.f11833f;
        if (j10 == -9223372036854775807L) {
            return b(interfaceC2473q);
        }
        this.f11835h = this.f11828a.c(this.f11834g) - this.f11828a.b(j10);
        return b(interfaceC2473q);
    }
}
