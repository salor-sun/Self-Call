package Lb;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final h f8854x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Sb.r f8855y = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f8856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8857t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8858u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f8859v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8860w;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public h c(Sb.e eVar, Sb.g gVar) {
            return new h(eVar, gVar);
        }
    }

    static {
        h hVar = new h(true);
        f8854x = hVar;
        hVar.H();
    }

    public static h D() {
        return f8854x;
    }

    private void H() {
        this.f8858u = 0;
    }

    public static b I() {
        return b.v();
    }

    public static b J(h hVar) {
        return I().k(hVar);
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public h h() {
        return f8854x;
    }

    public int F() {
        return this.f8858u;
    }

    public boolean G() {
        return (this.f8857t & 1) == 1;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b g() {
        return I();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b c() {
        return J(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8859v;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (r()) {
            this.f8859v = (byte) 1;
            return true;
        }
        this.f8859v = (byte) 0;
        return false;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f8857t & 1) == 1) {
            fVar.Z(1, this.f8858u);
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f8856s);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8860w;
        if (i10 != -1) {
            return i10;
        }
        int iO = ((this.f8857t & 1) == 1 ? Sb.f.o(1, this.f8858u) : 0) + t() + this.f8856s.size();
        this.f8860w = iO;
        return iO;
    }

    private h(Sb.i.c cVar) {
        super(cVar);
        this.f8859v = (byte) -1;
        this.f8860w = -1;
        this.f8856s = cVar.j();
    }

    private h(boolean z10) {
        this.f8859v = (byte) -1;
        this.f8860w = -1;
        this.f8856s = Sb.d.f16273q;
    }

    private h(Sb.e eVar, Sb.g gVar) {
        this.f8859v = (byte) -1;
        this.f8860w = -1;
        H();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ != 8) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                this.f8857t |= 1;
                                this.f8858u = eVar.r();
                            }
                        }
                        z10 = true;
                    } catch (Sb.k e10) {
                        throw e10.i(this);
                    }
                } catch (IOException e11) {
                    throw new Sb.k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f8856s = bVarY.j();
                }
                l();
                throw th;
            }
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8856s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f8861t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f8862u;

        private b() {
            w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        public b A(int i10) {
            this.f8861t |= 1;
            this.f8862u = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public h build() {
            h hVarT = t();
            if (hVarT.d()) {
                return hVarT;
            }
            throw Sb.a.AbstractC0236a.i(hVarT);
        }

        public h t() {
            h hVar = new h(this);
            int i10 = (this.f8861t & 1) != 1 ? 0 : 1;
            hVar.f8858u = this.f8862u;
            hVar.f8857t = i10;
            return hVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b k(h hVar) {
            if (hVar == h.D()) {
                return this;
            }
            if (hVar.G()) {
                A(hVar.F());
            }
            p(hVar);
            l(j().b(hVar.f8856s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            h hVar = null;
            try {
                try {
                    h hVar2 = (h) h.f8855y.c(eVar, gVar);
                    if (hVar2 != null) {
                        k(hVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    h hVar3 = (h) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        hVar = hVar3;
                        if (hVar != null) {
                            k(hVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (hVar != null) {
                    k(hVar);
                }
                throw th;
            }
        }

        private void w() {
        }
    }
}
