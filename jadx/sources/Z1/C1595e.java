package Z1;

import D1.C0739v;
import G1.AbstractC0879a;
import androidx.media3.exoplayer.C1849q0;

/* JADX INFO: renamed from: Z1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1595e implements C, C.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C f19312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C.a f19313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a[] f19314s = new a[0];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f19315t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f19316u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f19317v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C1596f.d f19318w;

    /* JADX INFO: renamed from: Z1.e$a */
    private final class a implements c0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final c0 f19319q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f19320r;

        public a(c0 c0Var) {
            this.f19319q = c0Var;
        }

        public void a() {
            this.f19320r = false;
        }

        @Override // Z1.c0
        public void b() {
            this.f19319q.b();
        }

        @Override // Z1.c0
        public boolean g() {
            return !C1595e.this.r() && this.f19319q.g();
        }

        @Override // Z1.c0
        public int r(long j10) {
            if (C1595e.this.r()) {
                return -3;
            }
            return this.f19319q.r(j10);
        }

        @Override // Z1.c0
        public int s(L1.F f10, K1.f fVar, int i10) {
            if (C1595e.this.r()) {
                return -3;
            }
            if (this.f19320r) {
                fVar.w(4);
                return -4;
            }
            long jH = C1595e.this.h();
            int iS = this.f19319q.s(f10, fVar, i10);
            if (iS == -5) {
                C0739v c0739v = (C0739v) AbstractC0879a.e(f10.f8466b);
                int i11 = c0739v.f3335J;
                if (i11 != 0 || c0739v.f3336K != 0) {
                    C1595e c1595e = C1595e.this;
                    if (c1595e.f19316u != 0) {
                        i11 = 0;
                    }
                    f10.f8466b = c0739v.b().d0(i11).e0(c1595e.f19317v == Long.MIN_VALUE ? c0739v.f3336K : 0).P();
                }
                return -5;
            }
            long j10 = C1595e.this.f19317v;
            if (j10 == Long.MIN_VALUE || ((iS != -4 || fVar.f8133v < j10) && !(iS == -3 && jH == Long.MIN_VALUE && !fVar.f8132u))) {
                return iS;
            }
            fVar.l();
            fVar.w(4);
            this.f19320r = true;
            return -4;
        }
    }

    public C1595e(C c10, boolean z10, long j10, long j11) {
        this.f19312q = c10;
        this.f19315t = z10 ? j10 : -9223372036854775807L;
        this.f19316u = j10;
        this.f19317v = j11;
    }

    private L1.M b(long j10, L1.M m10) {
        long jS = G1.Y.s(m10.f8495a, 0L, j10 - this.f19316u);
        long j11 = m10.f8496b;
        long j12 = this.f19317v;
        long jS2 = G1.Y.s(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jS == m10.f8495a && jS2 == m10.f8496b) ? m10 : new L1.M(jS, jS2);
    }

    private static long p(long j10, long j11, long j12) {
        long jMax = Math.max(j10, j11);
        return j12 != Long.MIN_VALUE ? Math.min(jMax, j12) : jMax;
    }

    private static boolean w(long j10, long j11, p031c2.A[] aArr) {
        if (j10 < j11) {
            return true;
        }
        if (j10 != 0) {
            for (p031c2.A a10 : aArr) {
                if (a10 != null) {
                    C0739v c0739vP = a10.p();
                    if (!D1.I.a(c0739vP.f3357o, c0739vP.f3353k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        return this.f19312q.a(c1849q0);
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        long jC = this.f19312q.c();
        if (jC != Long.MIN_VALUE) {
            long j10 = this.f19317v;
            if (j10 == Long.MIN_VALUE || jC < j10) {
                return jC;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return this.f19312q.d();
    }

    @Override // Z1.C
    public long e(long j10, L1.M m10) {
        long j11 = this.f19316u;
        if (j10 == j11) {
            return j11;
        }
        return this.f19312q.e(j10, b(j10, m10));
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        long jH = this.f19312q.h();
        if (jH != Long.MIN_VALUE) {
            long j10 = this.f19317v;
            if (j10 == Long.MIN_VALUE || jH < j10) {
                return jH;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
        this.f19312q.i(j10);
    }

    @Override // Z1.C
    public long j(p031c2.A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        this.f19314s = new a[c0VarArr.length];
        c0[] c0VarArr2 = new c0[c0VarArr.length];
        int i10 = 0;
        while (true) {
            c0 c0Var = null;
            if (i10 >= c0VarArr.length) {
                break;
            }
            a[] aVarArr = this.f19314s;
            a aVar = (a) c0VarArr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                c0Var = aVar.f19319q;
            }
            c0VarArr2[i10] = c0Var;
            i10++;
        }
        long j11 = this.f19312q.j(aArr, zArr, c0VarArr2, zArr2, j10);
        long jP = p(j11, j10, this.f19317v);
        this.f19315t = (r() && w(j11, j10, aArr)) ? jP : -9223372036854775807L;
        for (int i11 = 0; i11 < c0VarArr.length; i11++) {
            c0 c0Var2 = c0VarArr2[i11];
            if (c0Var2 == null) {
                this.f19314s[i11] = null;
            } else {
                a[] aVarArr2 = this.f19314s;
                a aVar2 = aVarArr2[i11];
                if (aVar2 == null || aVar2.f19319q != c0Var2) {
                    aVarArr2[i11] = new a(c0Var2);
                }
            }
            c0VarArr[i11] = this.f19314s[i11];
        }
        return jP;
    }

    @Override // Z1.C
    public long k(long j10) {
        this.f19315t = -9223372036854775807L;
        for (a aVar : this.f19314s) {
            if (aVar != null) {
                aVar.a();
            }
        }
        return p(this.f19312q.k(j10), this.f19316u, this.f19317v);
    }

    @Override // Z1.C
    public long l() {
        if (r()) {
            long j10 = this.f19315t;
            this.f19315t = -9223372036854775807L;
            long jL = l();
            return jL != -9223372036854775807L ? jL : j10;
        }
        long jL2 = this.f19312q.l();
        if (jL2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return p(jL2, this.f19316u, this.f19317v);
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        this.f19313r = aVar;
        this.f19312q.m(this, j10);
    }

    @Override // Z1.C.a
    public void n(C c10) {
        if (this.f19318w != null) {
            return;
        }
        ((C.a) AbstractC0879a.e(this.f19313r)).n(this);
    }

    @Override // Z1.C
    public void q() throws C1596f.d {
        C1596f.d dVar = this.f19318w;
        if (dVar != null) {
            throw dVar;
        }
        this.f19312q.q();
    }

    boolean r() {
        return this.f19315t != -9223372036854775807L;
    }

    @Override // Z1.d0.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void g(C c10) {
        ((C.a) AbstractC0879a.e(this.f19313r)).g(this);
    }

    public void t(C1596f.d dVar) {
        this.f19318w = dVar;
    }

    @Override // Z1.C
    public n0 u() {
        return this.f19312q.u();
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
        this.f19312q.v(j10, z10);
    }

    public void x(long j10, long j11) {
        this.f19316u = j10;
        this.f19317v = j11;
    }
}
