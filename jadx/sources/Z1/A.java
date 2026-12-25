package Z1;

import D1.C0719a;
import G1.AbstractC0879a;
import android.util.Pair;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class A extends p0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final boolean f19074C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final D1.V.d f19075D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final D1.V.b f19076E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private a f19077F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private C1615z f19078G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f19079H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f19080I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f19081J;

    private static final class a extends AbstractC1612w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f19082h = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f19083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Object f19084g;

        private a(D1.V v10, Object obj, Object obj2) {
            super(v10);
            this.f19083f = obj;
            this.f19084g = obj2;
        }

        public static a A(D1.V v10, Object obj, Object obj2) {
            return new a(v10, obj, obj2);
        }

        public static a z(D1.A a10) {
            return new a(new b(a10), D1.V.d.f3009q, f19082h);
        }

        @Override // Z1.AbstractC1612w, D1.V
        public int f(Object obj) {
            Object obj2;
            D1.V v10 = this.f19481e;
            if (f19082h.equals(obj) && (obj2 = this.f19084g) != null) {
                obj = obj2;
            }
            return v10.f(obj);
        }

        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
            this.f19481e.k(i10, bVar, z10);
            if (Objects.equals(bVar.f2993b, this.f19084g) && z10) {
                bVar.f2993b = f19082h;
            }
            return bVar;
        }

        @Override // Z1.AbstractC1612w, D1.V
        public Object q(int i10) {
            Object objQ = this.f19481e.q(i10);
            return Objects.equals(objQ, this.f19084g) ? f19082h : objQ;
        }

        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.d s(int i10, D1.V.d dVar, long j10) {
            this.f19481e.s(i10, dVar, j10);
            if (Objects.equals(dVar.f3019a, this.f19083f)) {
                dVar.f3019a = D1.V.d.f3009q;
            }
            return dVar;
        }

        public a y(D1.V v10) {
            return new a(v10, this.f19083f, this.f19084g);
        }
    }

    public static final class b extends D1.V {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final D1.A f19085e;

        public b(D1.A a10) {
            this.f19085e = a10;
        }

        @Override // D1.V
        public int f(Object obj) {
            return obj == a.f19082h ? 0 : -1;
        }

        @Override // D1.V
        public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
            bVar.u(z10 ? 0 : null, z10 ? a.f19082h : null, 0, -9223372036854775807L, 0L, C0719a.f3046g, true);
            return bVar;
        }

        @Override // D1.V
        public int m() {
            return 1;
        }

        @Override // D1.V
        public Object q(int i10) {
            return a.f19082h;
        }

        @Override // D1.V
        public D1.V.d s(int i10, D1.V.d dVar, long j10) {
            dVar.h(D1.V.d.f3009q, this.f19085e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            dVar.f3029k = true;
            return dVar;
        }

        @Override // D1.V
        public int t() {
            return 1;
        }
    }

    public A(D d10, boolean z10) {
        super(d10);
        this.f19074C = z10 && d10.m();
        this.f19075D = new D1.V.d();
        this.f19076E = new D1.V.b();
        D1.V vO = d10.o();
        if (vO == null) {
            this.f19077F = a.z(d10.f());
        } else {
            this.f19077F = a.A(vO, null, null);
            this.f19081J = true;
        }
    }

    private Object Y(Object obj) {
        return (this.f19077F.f19084g == null || !this.f19077F.f19084g.equals(obj)) ? obj : a.f19082h;
    }

    private Object Z(Object obj) {
        return (this.f19077F.f19084g == null || !obj.equals(a.f19082h)) ? obj : this.f19077F.f19084g;
    }

    private boolean b0(long j10) {
        C1615z c1615z = this.f19078G;
        int iF = this.f19077F.f(c1615z.f19495q.f19094a);
        if (iF == -1) {
            return false;
        }
        long j11 = this.f19077F.j(iF, this.f19076E).f2995d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        c1615z.w(j10);
        return true;
    }

    @Override // Z1.AbstractC1598h, Z1.AbstractC1591a
    public void G() {
        this.f19080I = false;
        this.f19079H = false;
        super.G();
    }

    @Override // Z1.p0
    protected D.b N(D.b bVar) {
        return bVar.a(Y(bVar.f19094a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // Z1.p0
    protected void T(D1.V v10) {
        long j10;
        D.b bVarA;
        if (this.f19080I) {
            this.f19077F = this.f19077F.y(v10);
            C1615z c1615z = this.f19078G;
            if (c1615z != null) {
                b0(c1615z.p());
            }
        } else {
            if (!v10.u()) {
                v10.r(0, this.f19075D);
                long jD = this.f19075D.d();
                Object obj = this.f19075D.f3019a;
                C1615z c1615z2 = this.f19078G;
                if (c1615z2 != null) {
                    long jR = c1615z2.r();
                    this.f19077F.l(this.f19078G.f19495q.f19094a, this.f19076E);
                    long jO = this.f19076E.o() + jR;
                    if (jO != this.f19077F.r(0, this.f19075D).d()) {
                        j10 = jO;
                    } else {
                        j10 = jD;
                    }
                } else {
                    j10 = jD;
                }
                Pair pairN = v10.n(this.f19075D, this.f19076E, 0, j10);
                Object obj2 = pairN.first;
                long jLongValue = ((Long) pairN.second).longValue();
                this.f19077F = this.f19081J ? this.f19077F.y(v10) : a.A(v10, obj, obj2);
                C1615z c1615z3 = this.f19078G;
                if (c1615z3 != null && b0(jLongValue)) {
                    D.b bVar = c1615z3.f19495q;
                    bVarA = bVar.a(Z(bVar.f19094a));
                }
                this.f19081J = true;
                this.f19080I = true;
                F(this.f19077F);
                if (bVarA != null) {
                    ((C1615z) AbstractC0879a.e(this.f19078G)).b(bVarA);
                }
            }
            this.f19077F = this.f19081J ? this.f19077F.y(v10) : a.A(v10, D1.V.d.f3009q, a.f19082h);
        }
        bVarA = null;
        this.f19081J = true;
        this.f19080I = true;
        F(this.f19077F);
        if (bVarA != null) {
            ((C1615z) AbstractC0879a.e(this.f19078G)).b(bVarA);
        }
    }

    @Override // Z1.p0
    public void W() {
        if (this.f19074C) {
            return;
        }
        this.f19079H = true;
        V();
    }

    @Override // Z1.D
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public C1615z u(D.b bVar, p046d2.b bVar2, long j10) {
        C1615z c1615z = new C1615z(bVar, bVar2, j10);
        c1615z.y(this.f19444A);
        if (this.f19080I) {
            c1615z.b(bVar.a(Z(bVar.f19094a)));
            return c1615z;
        }
        this.f19078G = c1615z;
        if (!this.f19079H) {
            this.f19079H = true;
            V();
        }
        return c1615z;
    }

    public D1.V a0() {
        return this.f19077F;
    }

    @Override // Z1.p0, Z1.D
    public void b(D1.A a10) {
        if (this.f19081J) {
            this.f19077F = this.f19077F.y(new k0(this.f19077F.f19481e, a10));
        } else {
            this.f19077F = a.z(a10);
        }
        this.f19444A.b(a10);
    }

    @Override // Z1.D
    public boolean c(D1.A a10) {
        return this.f19444A.c(a10);
    }

    @Override // Z1.D
    public void g(C c10) {
        ((C1615z) c10).x();
        if (c10 == this.f19078G) {
            this.f19078G = null;
        }
    }
}
