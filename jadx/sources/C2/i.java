package C2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.H;
import G1.Y;
import p102h2.I;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.O;
import p102h2.r;

/* JADX INFO: loaded from: classes.dex */
abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f2443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f2444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f2445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f2446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f2447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2450i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2454m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f2442a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f2451j = new b();

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C0739v f2455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f2456b;

        b() {
        }
    }

    private void a() {
        AbstractC0879a.i(this.f2443b);
        Y.l(this.f2444c);
    }

    private boolean i(InterfaceC2473q interfaceC2473q) {
        while (this.f2442a.d(interfaceC2473q)) {
            this.f2452k = interfaceC2473q.getPosition() - this.f2447f;
            if (!h(this.f2442a.c(), this.f2447f, this.f2451j)) {
                return true;
            }
            this.f2447f = interfaceC2473q.getPosition();
        }
        this.f2449h = 3;
        return false;
    }

    private int j(InterfaceC2473q interfaceC2473q) {
        if (!i(interfaceC2473q)) {
            return -1;
        }
        C0739v c0739v = this.f2451j.f2455a;
        this.f2450i = c0739v.f3333H;
        if (!this.f2454m) {
            this.f2443b.e(c0739v);
            this.f2454m = true;
        }
        g gVar = this.f2451j.f2456b;
        if (gVar != null) {
            this.f2445d = gVar;
        } else if (interfaceC2473q.getLength() == -1) {
            this.f2445d = new c();
        } else {
            f fVarB = this.f2442a.b();
            this.f2445d = new C2.a(this, this.f2447f, interfaceC2473q.getLength(), fVarB.f2435h + fVarB.f2436i, fVarB.f2430c, (fVarB.f2429b & 4) != 0);
        }
        this.f2449h = 2;
        this.f2442a.f();
        return 0;
    }

    private int k(InterfaceC2473q interfaceC2473q, I i10) {
        long jB = this.f2445d.b(interfaceC2473q);
        if (jB >= 0) {
            i10.f36864a = jB;
            return 1;
        }
        if (jB < -1) {
            e(-(jB + 2));
        }
        if (!this.f2453l) {
            J j10 = (J) AbstractC0879a.i(this.f2445d.c());
            this.f2444c.g(j10);
            this.f2443b.f(j10.m());
            this.f2453l = true;
        }
        if (this.f2452k <= 0 && !this.f2442a.d(interfaceC2473q)) {
            this.f2449h = 3;
            return -1;
        }
        this.f2452k = 0L;
        H hC = this.f2442a.c();
        long jF = f(hC);
        if (jF >= 0) {
            long j11 = this.f2448g;
            if (j11 + jF >= this.f2446e) {
                long jB2 = b(j11);
                this.f2443b.c(hC, hC.j());
                this.f2443b.a(jB2, 1, hC.j(), 0, null);
                this.f2446e = -1L;
            }
        }
        this.f2448g += jF;
        return 0;
    }

    protected long b(long j10) {
        return (j10 * 1000000) / ((long) this.f2450i);
    }

    protected long c(long j10) {
        return (((long) this.f2450i) * j10) / 1000000;
    }

    void d(r rVar, O o10) {
        this.f2444c = rVar;
        this.f2443b = o10;
        l(true);
    }

    protected void e(long j10) {
        this.f2448g = j10;
    }

    protected abstract long f(H h10);

    final int g(InterfaceC2473q interfaceC2473q, I i10) {
        a();
        int i11 = this.f2449h;
        if (i11 == 0) {
            return j(interfaceC2473q);
        }
        if (i11 == 1) {
            interfaceC2473q.m((int) this.f2447f);
            this.f2449h = 2;
            return 0;
        }
        if (i11 == 2) {
            Y.l(this.f2445d);
            return k(interfaceC2473q, i10);
        }
        if (i11 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean h(H h10, long j10, b bVar);

    protected void l(boolean z10) {
        if (z10) {
            this.f2451j = new b();
            this.f2447f = 0L;
            this.f2449h = 0;
        } else {
            this.f2449h = 1;
        }
        this.f2446e = -1L;
        this.f2448g = 0L;
    }

    final void m(long j10, long j11) {
        this.f2442a.e();
        if (j10 == 0) {
            l(!this.f2453l);
        } else if (this.f2449h != 0) {
            this.f2446e = c(j11);
            ((g) Y.l(this.f2445d)).d(this.f2446e);
            this.f2449h = 2;
        }
    }

    private static final class c implements g {
        private c() {
        }

        @Override // C2.g
        public long b(InterfaceC2473q interfaceC2473q) {
            return -1L;
        }

        @Override // C2.g
        public J c() {
            return new J.b(-9223372036854775807L);
        }

        @Override // C2.g
        public void d(long j10) {
        }
    }
}
