package Z1;

import G1.AbstractC0879a;
import androidx.media3.exoplayer.C1849q0;

/* JADX INFO: loaded from: classes.dex */
final class j0 implements C, C.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C f19421q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f19422r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C.a f19423s;

    private static final class a implements c0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c0 f19424q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final long f19425r;

        public a(c0 c0Var, long j10) {
            this.f19424q = c0Var;
            this.f19425r = j10;
        }

        public c0 a() {
            return this.f19424q;
        }

        @Override // Z1.c0
        public void b() {
            this.f19424q.b();
        }

        @Override // Z1.c0
        public boolean g() {
            return this.f19424q.g();
        }

        @Override // Z1.c0
        public int r(long j10) {
            return this.f19424q.r(j10 - this.f19425r);
        }

        @Override // Z1.c0
        public int s(L1.F f10, K1.f fVar, int i10) {
            int iS = this.f19424q.s(f10, fVar, i10);
            if (iS == -4) {
                fVar.f8133v += this.f19425r;
            }
            return iS;
        }
    }

    public j0(C c10, long j10) {
        this.f19421q = c10;
        this.f19422r = j10;
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        return this.f19421q.a(c1849q0.a().f(c1849q0.f25186a - this.f19422r).d());
    }

    public C b() {
        return this.f19421q;
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        long jC = this.f19421q.c();
        if (jC == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jC + this.f19422r;
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return this.f19421q.d();
    }

    @Override // Z1.C
    public long e(long j10, L1.M m10) {
        return this.f19421q.e(j10 - this.f19422r, m10) + this.f19422r;
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        long jH = this.f19421q.h();
        if (jH == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jH + this.f19422r;
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
        this.f19421q.i(j10 - this.f19422r);
    }

    @Override // Z1.C
    public long j(p031c2.A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        c0[] c0VarArr2 = new c0[c0VarArr.length];
        int i10 = 0;
        while (true) {
            c0 c0VarA = null;
            if (i10 >= c0VarArr.length) {
                break;
            }
            a aVar = (a) c0VarArr[i10];
            if (aVar != null) {
                c0VarA = aVar.a();
            }
            c0VarArr2[i10] = c0VarA;
            i10++;
        }
        long j11 = this.f19421q.j(aArr, zArr, c0VarArr2, zArr2, j10 - this.f19422r);
        for (int i11 = 0; i11 < c0VarArr.length; i11++) {
            c0 c0Var = c0VarArr2[i11];
            if (c0Var == null) {
                c0VarArr[i11] = null;
            } else {
                c0 c0Var2 = c0VarArr[i11];
                if (c0Var2 == null || ((a) c0Var2).a() != c0Var) {
                    c0VarArr[i11] = new a(c0Var, this.f19422r);
                }
            }
        }
        return j11 + this.f19422r;
    }

    @Override // Z1.C
    public long k(long j10) {
        return this.f19421q.k(j10 - this.f19422r) + this.f19422r;
    }

    @Override // Z1.C
    public long l() {
        long jL = this.f19421q.l();
        if (jL == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jL + this.f19422r;
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        this.f19423s = aVar;
        this.f19421q.m(this, j10 - this.f19422r);
    }

    @Override // Z1.C.a
    public void n(C c10) {
        ((C.a) AbstractC0879a.e(this.f19423s)).n(this);
    }

    @Override // Z1.d0.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void g(C c10) {
        ((C.a) AbstractC0879a.e(this.f19423s)).g(this);
    }

    @Override // Z1.C
    public void q() {
        this.f19421q.q();
    }

    @Override // Z1.C
    public n0 u() {
        return this.f19421q.u();
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
        this.f19421q.v(j10 - this.f19422r, z10);
    }
}
