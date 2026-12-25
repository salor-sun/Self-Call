package Z1;

import G1.AbstractC0879a;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: Z1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1596f extends p0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final long f19325C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final long f19326D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final boolean f19327E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final boolean f19328F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f19329G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final boolean f19330H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final ArrayList f19331I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final D1.V.d f19332J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private c f19333K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private d f19334L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f19335M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f19336N;

    /* JADX INFO: renamed from: Z1.f$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D f19337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f19338b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f19341e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f19342f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f19343g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f19344h;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f19340d = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f19339c = Long.MIN_VALUE;

        public b(D d10) {
            this.f19337a = (D) AbstractC0879a.e(d10);
        }

        public C1596f h() {
            this.f19344h = true;
            return new C1596f(this);
        }

        public b i(boolean z10) {
            AbstractC0879a.g(!this.f19344h);
            this.f19341e = z10;
            return this;
        }

        public b j(boolean z10) {
            AbstractC0879a.g(!this.f19344h);
            this.f19343g = z10;
            return this;
        }

        public b k(boolean z10) {
            AbstractC0879a.g(!this.f19344h);
            this.f19340d = z10;
            return this;
        }

        public b l(long j10) {
            AbstractC0879a.g(!this.f19344h);
            this.f19339c = j10;
            return this;
        }

        public b m(boolean z10) {
            AbstractC0879a.g(!this.f19344h);
            this.f19342f = z10;
            return this;
        }

        public b n(long j10) {
            AbstractC0879a.a(j10 >= 0);
            AbstractC0879a.g(!this.f19344h);
            this.f19338b = j10;
            return this;
        }
    }

    /* JADX INFO: renamed from: Z1.f$c */
    private static final class c extends AbstractC1612w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f19345f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f19346g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f19347h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f19348i;

        public c(D1.V v10, long j10, long j11, boolean z10) throws d {
            super(v10);
            if (j11 != Long.MIN_VALUE && j11 < j10) {
                throw new d(2, j10, j11);
            }
            boolean z11 = false;
            if (v10.m() != 1) {
                throw new d(0);
            }
            D1.V.d dVarR = v10.r(0, new D1.V.d());
            long jMax = Math.max(0L, j10);
            if (!z10 && !dVarR.f3029k && jMax != 0 && !dVarR.f3026h) {
                throw new d(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? dVarR.f3031m : Math.max(0L, j11);
            long j12 = dVarR.f3031m;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f19345f = jMax;
            this.f19346g = jMax2;
            this.f19347h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (dVarR.f3027i && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z11 = true;
            }
            this.f19348i = z11;
        }

        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
            this.f19481e.k(0, bVar, z10);
            long jO = bVar.o() - this.f19345f;
            long j10 = this.f19347h;
            return bVar.t(bVar.f2992a, bVar.f2993b, 0, j10 != -9223372036854775807L ? j10 - jO : -9223372036854775807L, jO);
        }

        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.d s(int i10, D1.V.d dVar, long j10) {
            this.f19481e.s(0, dVar, 0L);
            long j11 = dVar.f3034p;
            long j12 = this.f19345f;
            dVar.f3034p = j11 + j12;
            dVar.f3031m = this.f19347h;
            dVar.f3027i = this.f19348i;
            long j13 = dVar.f3030l;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                dVar.f3030l = jMax;
                long j14 = this.f19346g;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                dVar.f3030l = jMax - this.f19345f;
            }
            long jB1 = G1.Y.B1(this.f19345f);
            long j15 = dVar.f3023e;
            if (j15 != -9223372036854775807L) {
                dVar.f3023e = j15 + jB1;
            }
            long j16 = dVar.f3024f;
            if (j16 != -9223372036854775807L) {
                dVar.f3024f = j16 + jB1;
            }
            return dVar;
        }
    }

    /* JADX INFO: renamed from: Z1.f$d */
    public static final class d extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f19349q;

        public d(int i10) {
            this(i10, -9223372036854775807L, -9223372036854775807L);
        }

        private static String a(int i10, long j10, long j11) {
            if (i10 == 0) {
                return "invalid period count";
            }
            if (i10 == 1) {
                return "not seekable to start";
            }
            if (i10 != 2) {
                return "unknown";
            }
            AbstractC0879a.g((j10 == -9223372036854775807L || j11 == -9223372036854775807L) ? false : true);
            return "start exceeds end. Start time: " + j10 + ", End time: " + j11;
        }

        public d(int i10, long j10, long j11) {
            super("Illegal clipping: " + a(i10, j10, j11));
            this.f19349q = i10;
        }
    }

    private void X(D1.V v10) {
        long j10;
        v10.r(0, this.f19332J);
        long jF = this.f19332J.f();
        long j11 = Long.MIN_VALUE;
        if (this.f19333K == null || this.f19331I.isEmpty() || this.f19328F) {
            j10 = this.f19325C;
            long j12 = this.f19326D;
            if (this.f19329G) {
                long jD = this.f19332J.d();
                j10 += jD;
                j12 += jD;
            }
            this.f19335M = jF + j10;
            this.f19336N = this.f19326D != Long.MIN_VALUE ? jF + j12 : Long.MIN_VALUE;
            int size = this.f19331I.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((C1595e) this.f19331I.get(i10)).x(this.f19335M, this.f19336N);
            }
            j11 = j12;
        } else {
            j10 = this.f19335M - jF;
            if (this.f19326D != Long.MIN_VALUE) {
                j11 = this.f19336N - jF;
            }
        }
        try {
            c cVar = new c(v10, j10, j11, this.f19330H);
            this.f19333K = cVar;
            F(cVar);
        } catch (d e10) {
            this.f19334L = e10;
            for (int i11 = 0; i11 < this.f19331I.size(); i11++) {
                ((C1595e) this.f19331I.get(i11)).t(this.f19334L);
            }
        }
    }

    @Override // Z1.AbstractC1598h, Z1.AbstractC1591a
    protected void G() {
        super.G();
        this.f19334L = null;
        this.f19333K = null;
    }

    @Override // Z1.p0
    protected void T(D1.V v10) {
        if (this.f19334L != null) {
            return;
        }
        X(v10);
    }

    @Override // Z1.D
    public boolean c(D1.A a10) {
        return f().f2673f.equals(a10.f2673f) && this.f19444A.c(a10);
    }

    @Override // Z1.D
    public void g(C c10) {
        AbstractC0879a.g(this.f19331I.remove(c10));
        this.f19444A.g(((C1595e) c10).f19312q);
        if (!this.f19331I.isEmpty() || this.f19328F) {
            return;
        }
        X(((c) AbstractC0879a.e(this.f19333K)).f19481e);
    }

    @Override // Z1.AbstractC1598h, Z1.D
    public void k() throws d {
        d dVar = this.f19334L;
        if (dVar != null) {
            throw dVar;
        }
        super.k();
    }

    @Override // Z1.D
    public C u(D.b bVar, p046d2.b bVar2, long j10) {
        C1595e c1595e = new C1595e(this.f19444A.u(bVar, bVar2, j10), this.f19327E, this.f19335M, this.f19336N);
        this.f19331I.add(c1595e);
        return c1595e;
    }

    private C1596f(b bVar) {
        super(bVar.f19337a);
        this.f19325C = bVar.f19338b;
        this.f19326D = bVar.f19339c;
        this.f19327E = bVar.f19340d;
        this.f19328F = bVar.f19341e;
        this.f19329G = bVar.f19342f;
        this.f19330H = bVar.f19343g;
        this.f19331I = new ArrayList();
        this.f19332J = new D1.V.d();
    }
}
