package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import G1.InterfaceC0887i;

/* JADX INFO: renamed from: androidx.media3.exoplayer.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1836k implements L1.H {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final L1.N f25044q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a f25045r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private N0 f25046s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private L1.H f25047t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f25048u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f25049v;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.k$a */
    public interface a {
        void p(D1.M m10);
    }

    public C1836k(a aVar, InterfaceC0887i interfaceC0887i) {
        this.f25045r = aVar;
        this.f25044q = new L1.N(interfaceC0887i);
    }

    private boolean d(boolean z10) {
        N0 n10 = this.f25046s;
        if (n10 == null || n10.c()) {
            return true;
        }
        if (z10 && this.f25046s.getState() != 2) {
            return true;
        }
        if (this.f25046s.g()) {
            return false;
        }
        return z10 || this.f25046s.j();
    }

    private void j(boolean z10) {
        if (d(z10)) {
            this.f25048u = true;
            if (this.f25049v) {
                this.f25044q.b();
                return;
            }
            return;
        }
        L1.H h10 = (L1.H) AbstractC0879a.e(this.f25047t);
        long jI = h10.I();
        if (this.f25048u) {
            if (jI < this.f25044q.I()) {
                this.f25044q.c();
                return;
            } else {
                this.f25048u = false;
                if (this.f25049v) {
                    this.f25044q.b();
                }
            }
        }
        this.f25044q.a(jI);
        D1.M mE = h10.e();
        if (mE.equals(this.f25044q.e())) {
            return;
        }
        this.f25044q.f(mE);
        this.f25045r.p(mE);
    }

    @Override // L1.H
    public long I() {
        return this.f25048u ? this.f25044q.I() : ((L1.H) AbstractC0879a.e(this.f25047t)).I();
    }

    public void a(N0 n10) {
        if (n10 == this.f25046s) {
            this.f25047t = null;
            this.f25046s = null;
            this.f25048u = true;
        }
    }

    public void b(N0 n10) throws C1851s {
        L1.H h10;
        L1.H hP = n10.P();
        if (hP == null || hP == (h10 = this.f25047t)) {
            return;
        }
        if (h10 != null) {
            throw C1851s.k(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f25047t = hP;
        this.f25046s = n10;
        hP.f(this.f25044q.e());
    }

    public void c(long j10) {
        this.f25044q.a(j10);
    }

    @Override // L1.H
    public D1.M e() {
        L1.H h10 = this.f25047t;
        return h10 != null ? h10.e() : this.f25044q.e();
    }

    @Override // L1.H
    public void f(D1.M m10) {
        L1.H h10 = this.f25047t;
        if (h10 != null) {
            h10.f(m10);
            m10 = this.f25047t.e();
        }
        this.f25044q.f(m10);
    }

    public void g() {
        this.f25049v = true;
        this.f25044q.b();
    }

    public void h() {
        this.f25049v = false;
        this.f25044q.c();
    }

    public long i(boolean z10) {
        j(z10);
        return I();
    }

    @Override // L1.H
    public boolean u() {
        return this.f25048u ? this.f25044q.u() : ((L1.H) AbstractC0879a.e(this.f25047t)).u();
    }
}
