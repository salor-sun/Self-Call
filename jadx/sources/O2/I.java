package O2;

import G1.Y;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11871a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11876f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.M f11872b = new G1.M(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11877g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11878h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11879i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1.H f11873c = new G1.H();

    I(int i10) {
        this.f11871a = i10;
    }

    private int a(InterfaceC2473q interfaceC2473q) {
        this.f11873c.Y(Y.f6145f);
        this.f11874d = true;
        interfaceC2473q.d();
        return 0;
    }

    private int f(InterfaceC2473q interfaceC2473q, p102h2.I i10, int i11) {
        int iMin = (int) Math.min(this.f11871a, interfaceC2473q.getLength());
        long j10 = 0;
        if (interfaceC2473q.getPosition() != j10) {
            i10.f36864a = j10;
            return 1;
        }
        this.f11873c.X(iMin);
        interfaceC2473q.d();
        interfaceC2473q.o(this.f11873c.f(), 0, iMin);
        this.f11877g = g(this.f11873c, i11);
        this.f11875e = true;
        return 0;
    }

    private long g(G1.H h10, int i10) {
        int iJ = h10.j();
        for (int iG = h10.g(); iG < iJ; iG++) {
            if (h10.f()[iG] == 71) {
                long jC = M.c(h10, iG, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(InterfaceC2473q interfaceC2473q, p102h2.I i10, int i11) {
        long length = interfaceC2473q.getLength();
        int iMin = (int) Math.min(this.f11871a, length);
        long j10 = length - ((long) iMin);
        if (interfaceC2473q.getPosition() != j10) {
            i10.f36864a = j10;
            return 1;
        }
        this.f11873c.X(iMin);
        interfaceC2473q.d();
        interfaceC2473q.o(this.f11873c.f(), 0, iMin);
        this.f11878h = i(this.f11873c, i11);
        this.f11876f = true;
        return 0;
    }

    private long i(G1.H h10, int i10) {
        int iG = h10.g();
        int iJ = h10.j();
        for (int i11 = iJ - 188; i11 >= iG; i11--) {
            if (M.b(h10.f(), iG, iJ, i11)) {
                long jC = M.c(h10, i11, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f11879i;
    }

    public G1.M c() {
        return this.f11872b;
    }

    public boolean d() {
        return this.f11874d;
    }

    public int e(InterfaceC2473q interfaceC2473q, p102h2.I i10, int i11) {
        if (i11 <= 0) {
            return a(interfaceC2473q);
        }
        if (!this.f11876f) {
            return h(interfaceC2473q, i10, i11);
        }
        if (this.f11878h == -9223372036854775807L) {
            return a(interfaceC2473q);
        }
        if (!this.f11875e) {
            return f(interfaceC2473q, i10, i11);
        }
        long j10 = this.f11877g;
        if (j10 == -9223372036854775807L) {
            return a(interfaceC2473q);
        }
        this.f11879i = this.f11872b.c(this.f11878h) - this.f11872b.b(j10);
        return a(interfaceC2473q);
    }
}
