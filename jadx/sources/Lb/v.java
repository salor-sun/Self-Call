package Lb;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final v f9166C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static Sb.r f9167D = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private byte f9168A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f9169B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f9170s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9171t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9172u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f9173v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f9174w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f9175x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private r f9176y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f9177z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public v c(Sb.e eVar, Sb.g gVar) {
            return new v(eVar, gVar);
        }
    }

    static {
        v vVar = new v(true);
        f9166C = vVar;
        vVar.W();
    }

    public static v I() {
        return f9166C;
    }

    private void W() {
        this.f9172u = 0;
        this.f9173v = 0;
        this.f9174w = r.X();
        this.f9175x = 0;
        this.f9176y = r.X();
        this.f9177z = 0;
    }

    public static b X() {
        return b.v();
    }

    public static b Y(v vVar) {
        return X().k(vVar);
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public v h() {
        return f9166C;
    }

    public int K() {
        return this.f9172u;
    }

    public int L() {
        return this.f9173v;
    }

    public r M() {
        return this.f9174w;
    }

    public int N() {
        return this.f9175x;
    }

    public r O() {
        return this.f9176y;
    }

    public int P() {
        return this.f9177z;
    }

    public boolean Q() {
        return (this.f9171t & 1) == 1;
    }

    public boolean R() {
        return (this.f9171t & 2) == 2;
    }

    public boolean S() {
        return (this.f9171t & 4) == 4;
    }

    public boolean T() {
        return (this.f9171t & 8) == 8;
    }

    public boolean U() {
        return (this.f9171t & 16) == 16;
    }

    public boolean V() {
        return (this.f9171t & 32) == 32;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public b g() {
        return X();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return Y(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f9168A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!R()) {
            this.f9168A = (byte) 0;
            return false;
        }
        if (S() && !M().d()) {
            this.f9168A = (byte) 0;
            return false;
        }
        if (U() && !O().d()) {
            this.f9168A = (byte) 0;
            return false;
        }
        if (r()) {
            this.f9168A = (byte) 1;
            return true;
        }
        this.f9168A = (byte) 0;
        return false;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f9171t & 1) == 1) {
            fVar.Z(1, this.f9172u);
        }
        if ((this.f9171t & 2) == 2) {
            fVar.Z(2, this.f9173v);
        }
        if ((this.f9171t & 4) == 4) {
            fVar.c0(3, this.f9174w);
        }
        if ((this.f9171t & 16) == 16) {
            fVar.c0(4, this.f9176y);
        }
        if ((this.f9171t & 8) == 8) {
            fVar.Z(5, this.f9175x);
        }
        if ((this.f9171t & 32) == 32) {
            fVar.Z(6, this.f9177z);
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f9170s);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9169B;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f9171t & 1) == 1 ? Sb.f.o(1, this.f9172u) : 0;
        if ((this.f9171t & 2) == 2) {
            iO += Sb.f.o(2, this.f9173v);
        }
        if ((this.f9171t & 4) == 4) {
            iO += Sb.f.r(3, this.f9174w);
        }
        if ((this.f9171t & 16) == 16) {
            iO += Sb.f.r(4, this.f9176y);
        }
        if ((this.f9171t & 8) == 8) {
            iO += Sb.f.o(5, this.f9175x);
        }
        if ((this.f9171t & 32) == 32) {
            iO += Sb.f.o(6, this.f9177z);
        }
        int iT = iO + t() + this.f9170s.size();
        this.f9169B = iT;
        return iT;
    }

    private v(Sb.i.c cVar) {
        super(cVar);
        this.f9168A = (byte) -1;
        this.f9169B = -1;
        this.f9170s = cVar.j();
    }

    private v(boolean z10) {
        this.f9168A = (byte) -1;
        this.f9169B = -1;
        this.f9170s = Sb.d.f16273q;
    }

    private v(Sb.e eVar, Sb.g gVar) {
        r.c cVarC;
        this.f9168A = (byte) -1;
        this.f9169B = -1;
        W();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f9171t |= 1;
                            this.f9172u = eVar.r();
                        } else if (iJ != 16) {
                            if (iJ == 26) {
                                cVarC = (this.f9171t & 4) == 4 ? this.f9174w.c() : null;
                                r rVar = (r) eVar.t(r.f9048L, gVar);
                                this.f9174w = rVar;
                                if (cVarC != null) {
                                    cVarC.k(rVar);
                                    this.f9174w = cVarC.t();
                                }
                                this.f9171t |= 4;
                            } else if (iJ == 34) {
                                cVarC = (this.f9171t & 16) == 16 ? this.f9176y.c() : null;
                                r rVar2 = (r) eVar.t(r.f9048L, gVar);
                                this.f9176y = rVar2;
                                if (cVarC != null) {
                                    cVarC.k(rVar2);
                                    this.f9176y = cVarC.t();
                                }
                                this.f9171t |= 16;
                            } else if (iJ == 40) {
                                this.f9171t |= 8;
                                this.f9175x = eVar.r();
                            } else if (iJ != 48) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                this.f9171t |= 32;
                                this.f9177z = eVar.r();
                            }
                        } else {
                            this.f9171t |= 2;
                            this.f9173v = eVar.r();
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f9170s = bVarY.j();
                    }
                    l();
                    throw th;
                }
            } catch (Sb.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new Sb.k(e11.getMessage()).i(this);
            }
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f9170s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9178t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f9179u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9180v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f9182x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f9184z;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private r f9181w = r.X();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private r f9183y = r.X();

        private b() {
            w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        public b A(r rVar) {
            if ((this.f9178t & 4) != 4 || this.f9181w == r.X()) {
                this.f9181w = rVar;
            } else {
                this.f9181w = r.y0(this.f9181w).k(rVar).t();
            }
            this.f9178t |= 4;
            return this;
        }

        public b B(r rVar) {
            if ((this.f9178t & 16) != 16 || this.f9183y == r.X()) {
                this.f9183y = rVar;
            } else {
                this.f9183y = r.y0(this.f9183y).k(rVar).t();
            }
            this.f9178t |= 16;
            return this;
        }

        public b C(int i10) {
            this.f9178t |= 1;
            this.f9179u = i10;
            return this;
        }

        public b D(int i10) {
            this.f9178t |= 2;
            this.f9180v = i10;
            return this;
        }

        public b E(int i10) {
            this.f9178t |= 8;
            this.f9182x = i10;
            return this;
        }

        public b F(int i10) {
            this.f9178t |= 32;
            this.f9184z = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public v build() {
            v vVarT = t();
            if (vVarT.d()) {
                return vVarT;
            }
            throw Sb.a.AbstractC0236a.i(vVarT);
        }

        public v t() {
            v vVar = new v(this);
            int i10 = this.f9178t;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            vVar.f9172u = this.f9179u;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            vVar.f9173v = this.f9180v;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            vVar.f9174w = this.f9181w;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            vVar.f9175x = this.f9182x;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            vVar.f9176y = this.f9183y;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            vVar.f9177z = this.f9184z;
            vVar.f9171t = i11;
            return vVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b k(v vVar) {
            if (vVar == v.I()) {
                return this;
            }
            if (vVar.Q()) {
                C(vVar.K());
            }
            if (vVar.R()) {
                D(vVar.L());
            }
            if (vVar.S()) {
                A(vVar.M());
            }
            if (vVar.T()) {
                E(vVar.N());
            }
            if (vVar.U()) {
                B(vVar.O());
            }
            if (vVar.V()) {
                F(vVar.P());
            }
            p(vVar);
            l(j().b(vVar.f9170s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            v vVar = null;
            try {
                try {
                    v vVar2 = (v) v.f9167D.c(eVar, gVar);
                    if (vVar2 != null) {
                        k(vVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    v vVar3 = (v) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        vVar = vVar3;
                        if (vVar != null) {
                            k(vVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (vVar != null) {
                    k(vVar);
                }
                throw th;
            }
        }

        private void w() {
        }
    }
}
