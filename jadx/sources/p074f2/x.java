package p074f2;

import D1.i0;
import G1.AbstractC0879a;
import G1.C0901x;
import G1.InterfaceC0887i;
import G1.L;

/* JADX INFO: loaded from: classes.dex */
final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f35405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f35406b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f35415k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t.a f35407c = new t.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L f35408d = new L();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final L f35409e = new L();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0901x f35410f = new C0901x();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f35411g = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i0 f35414j = i0.f3228e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35412h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f35413i = -9223372036854775807L;

    interface a {
        void a();

        void b(i0 i0Var);

        void c(long j10, long j11, boolean z10);
    }

    public x(a aVar, t tVar) {
        this.f35405a = aVar;
        this.f35406b = tVar;
    }

    private void a() {
        this.f35410f.f();
        this.f35405a.a();
    }

    private static Object c(L l10) {
        AbstractC0879a.a(l10.l() > 0);
        while (l10.l() > 1) {
            l10.i();
        }
        return AbstractC0879a.e(l10.i());
    }

    private boolean e(long j10) {
        Long l10 = (Long) this.f35409e.j(j10);
        if (l10 == null || l10.longValue() == this.f35415k) {
            return false;
        }
        this.f35415k = l10.longValue();
        return true;
    }

    private boolean f(long j10) {
        i0 i0Var = (i0) this.f35408d.j(j10);
        if (i0Var == null || i0Var.equals(i0.f3228e) || i0Var.equals(this.f35414j)) {
            return false;
        }
        this.f35414j = i0Var;
        return true;
    }

    private void k(boolean z10) {
        long jF = this.f35410f.f();
        if (f(jF)) {
            this.f35405a.b(this.f35414j);
        }
        this.f35405a.c(z10 ? InterfaceC0887i.f6170a.a() : this.f35407c.g(), jF, this.f35406b.g());
    }

    public void b() {
        this.f35410f.b();
        this.f35411g = -9223372036854775807L;
        this.f35412h = -9223372036854775807L;
        this.f35413i = -9223372036854775807L;
        if (this.f35409e.l() > 0) {
            this.f35415k = ((Long) c(this.f35409e)).longValue();
        }
        if (this.f35408d.l() > 0) {
            this.f35408d.a(0L, (i0) c(this.f35408d));
        }
    }

    public boolean d() {
        long j10 = this.f35413i;
        return j10 != -9223372036854775807L && this.f35412h == j10;
    }

    public void g(long j10) {
        this.f35410f.a(j10);
        this.f35411g = j10;
        this.f35413i = -9223372036854775807L;
    }

    public void h(int i10, long j10) {
        if (this.f35410f.e()) {
            this.f35406b.j(i10);
            this.f35415k = j10;
        } else {
            L l10 = this.f35409e;
            long j11 = this.f35411g;
            l10.a(j11 == -9223372036854775807L ? -4611686018427387904L : j11 + 1, Long.valueOf(j10));
        }
    }

    public void i(int i10, int i11) {
        L l10 = this.f35408d;
        long j10 = this.f35411g;
        l10.a(j10 == -9223372036854775807L ? 0L : j10 + 1, new i0(i10, i11));
    }

    public void j(long j10, long j11) {
        while (!this.f35410f.e()) {
            long jD = this.f35410f.d();
            if (e(jD)) {
                this.f35406b.j(2);
            }
            int iC = this.f35406b.c(jD, j10, j11, this.f35415k, false, false, this.f35407c);
            if (iC == 0 || iC == 1) {
                this.f35412h = jD;
                k(iC == 0);
            } else if (iC == 2 || iC == 3) {
                this.f35412h = jD;
                a();
            } else {
                if (iC != 4) {
                    if (iC != 5) {
                        throw new IllegalStateException(String.valueOf(iC));
                    }
                    return;
                }
                this.f35412h = jD;
            }
        }
    }

    public void l() {
        if (this.f35411g == -9223372036854775807L) {
            this.f35411g = Long.MIN_VALUE;
            this.f35412h = Long.MIN_VALUE;
        }
        this.f35413i = this.f35411g;
    }
}
