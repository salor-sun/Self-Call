package Lb;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final w f9185B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static Sb.r f9186C = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f9187A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f9188r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9189s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9190t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9191u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f9192v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9193w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f9194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f9195y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private byte f9196z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public w c(Sb.e eVar, Sb.g gVar) {
            return new w(eVar, gVar);
        }
    }

    public enum c implements Sb.j.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static Sb.j.b f9207u = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f9209q;

        static class a implements Sb.j.b {
            a() {
            }

            @Override // Sb.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c a(int i10) {
                return c.a(i10);
            }
        }

        c(int i10, int i11) {
            this.f9209q = i11;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return WARNING;
            }
            if (i10 == 1) {
                return ERROR;
            }
            if (i10 != 2) {
                return null;
            }
            return HIDDEN;
        }

        @Override // Sb.j.a
        public final int b() {
            return this.f9209q;
        }
    }

    public enum d implements Sb.j.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static Sb.j.b f9213u = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f9215q;

        static class a implements Sb.j.b {
            a() {
            }

            @Override // Sb.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d a(int i10) {
                return d.a(i10);
            }
        }

        d(int i10, int i11) {
            this.f9215q = i11;
        }

        public static d a(int i10) {
            if (i10 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i10 == 1) {
                return COMPILER_VERSION;
            }
            if (i10 != 2) {
                return null;
            }
            return API_VERSION;
        }

        @Override // Sb.j.a
        public final int b() {
            return this.f9215q;
        }
    }

    static {
        w wVar = new w(true);
        f9185B = wVar;
        wVar.M();
    }

    private void M() {
        this.f9190t = 0;
        this.f9191u = 0;
        this.f9192v = c.ERROR;
        this.f9193w = 0;
        this.f9194x = 0;
        this.f9195y = d.LANGUAGE_VERSION;
    }

    public static b N() {
        return b.q();
    }

    public static b O(w wVar) {
        return N().k(wVar);
    }

    public static w z() {
        return f9185B;
    }

    public int A() {
        return this.f9193w;
    }

    public c B() {
        return this.f9192v;
    }

    public int C() {
        return this.f9194x;
    }

    public int D() {
        return this.f9190t;
    }

    public int E() {
        return this.f9191u;
    }

    public d F() {
        return this.f9195y;
    }

    public boolean G() {
        return (this.f9189s & 8) == 8;
    }

    public boolean H() {
        return (this.f9189s & 4) == 4;
    }

    public boolean I() {
        return (this.f9189s & 16) == 16;
    }

    public boolean J() {
        return (this.f9189s & 1) == 1;
    }

    public boolean K() {
        return (this.f9189s & 2) == 2;
    }

    public boolean L() {
        return (this.f9189s & 32) == 32;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public b g() {
        return N();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public b c() {
        return O(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f9196z;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f9196z = (byte) 1;
        return true;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        if ((this.f9189s & 1) == 1) {
            fVar.Z(1, this.f9190t);
        }
        if ((this.f9189s & 2) == 2) {
            fVar.Z(2, this.f9191u);
        }
        if ((this.f9189s & 4) == 4) {
            fVar.R(3, this.f9192v.b());
        }
        if ((this.f9189s & 8) == 8) {
            fVar.Z(4, this.f9193w);
        }
        if ((this.f9189s & 16) == 16) {
            fVar.Z(5, this.f9194x);
        }
        if ((this.f9189s & 32) == 32) {
            fVar.R(6, this.f9195y.b());
        }
        fVar.h0(this.f9188r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9187A;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f9189s & 1) == 1 ? Sb.f.o(1, this.f9190t) : 0;
        if ((this.f9189s & 2) == 2) {
            iO += Sb.f.o(2, this.f9191u);
        }
        if ((this.f9189s & 4) == 4) {
            iO += Sb.f.h(3, this.f9192v.b());
        }
        if ((this.f9189s & 8) == 8) {
            iO += Sb.f.o(4, this.f9193w);
        }
        if ((this.f9189s & 16) == 16) {
            iO += Sb.f.o(5, this.f9194x);
        }
        if ((this.f9189s & 32) == 32) {
            iO += Sb.f.h(6, this.f9195y.b());
        }
        int size = iO + this.f9188r.size();
        this.f9187A = size;
        return size;
    }

    private w(Sb.i.b bVar) {
        super(bVar);
        this.f9196z = (byte) -1;
        this.f9187A = -1;
        this.f9188r = bVar.j();
    }

    private w(boolean z10) {
        this.f9196z = (byte) -1;
        this.f9187A = -1;
        this.f9188r = Sb.d.f16273q;
    }

    private w(Sb.e eVar, Sb.g gVar) {
        this.f9196z = (byte) -1;
        this.f9187A = -1;
        M();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f9189s |= 1;
                            this.f9190t = eVar.r();
                        } else if (iJ == 16) {
                            this.f9189s |= 2;
                            this.f9191u = eVar.r();
                        } else if (iJ == 24) {
                            int iM = eVar.m();
                            c cVarA = c.a(iM);
                            if (cVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM);
                            } else {
                                this.f9189s |= 4;
                                this.f9192v = cVarA;
                            }
                        } else if (iJ == 32) {
                            this.f9189s |= 8;
                            this.f9193w = eVar.r();
                        } else if (iJ == 40) {
                            this.f9189s |= 16;
                            this.f9194x = eVar.r();
                        } else if (iJ != 48) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            int iM2 = eVar.m();
                            d dVarA = d.a(iM2);
                            if (dVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM2);
                            } else {
                                this.f9189s |= 32;
                                this.f9195y = dVarA;
                            }
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f9188r = bVarY.j();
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
            this.f9188r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f9197r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f9198s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9199t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9201v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f9202w;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private c f9200u = c.ERROR;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private d f9203x = d.LANGUAGE_VERSION;

        private b() {
            r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        public b A(int i10) {
            this.f9197r |= 2;
            this.f9199t = i10;
            return this;
        }

        public b B(d dVar) {
            dVar.getClass();
            this.f9197r |= 32;
            this.f9203x = dVar;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public w build() {
            w wVarO = o();
            if (wVarO.d()) {
                return wVarO;
            }
            throw Sb.a.AbstractC0236a.i(wVarO);
        }

        public w o() {
            w wVar = new w(this);
            int i10 = this.f9197r;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            wVar.f9190t = this.f9198s;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            wVar.f9191u = this.f9199t;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            wVar.f9192v = this.f9200u;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            wVar.f9193w = this.f9201v;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            wVar.f9194x = this.f9202w;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            wVar.f9195y = this.f9203x;
            wVar.f9189s = i11;
            return wVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b k(w wVar) {
            if (wVar == w.z()) {
                return this;
            }
            if (wVar.J()) {
                y(wVar.D());
            }
            if (wVar.K()) {
                A(wVar.E());
            }
            if (wVar.H()) {
                w(wVar.B());
            }
            if (wVar.G()) {
                v(wVar.A());
            }
            if (wVar.I()) {
                x(wVar.C());
            }
            if (wVar.L()) {
                B(wVar.F());
            }
            l(j().b(wVar.f9188r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            w wVar = null;
            try {
                try {
                    w wVar2 = (w) w.f9186C.c(eVar, gVar);
                    if (wVar2 != null) {
                        k(wVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    w wVar3 = (w) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        wVar = wVar3;
                        if (wVar != null) {
                            k(wVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (wVar != null) {
                    k(wVar);
                }
                throw th;
            }
        }

        public b v(int i10) {
            this.f9197r |= 8;
            this.f9201v = i10;
            return this;
        }

        public b w(c cVar) {
            cVar.getClass();
            this.f9197r |= 4;
            this.f9200u = cVar;
            return this;
        }

        public b x(int i10) {
            this.f9197r |= 16;
            this.f9202w = i10;
            return this;
        }

        public b y(int i10) {
            this.f9197r |= 1;
            this.f9198s = i10;
            return this;
        }

        private void r() {
        }
    }
}
