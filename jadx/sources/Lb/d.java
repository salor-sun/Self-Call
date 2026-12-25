package Lb;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final d f8793x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Sb.r f8794y = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f8795r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8796s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8797t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Sb.d f8798u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f8799v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8800w;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public d c(Sb.e eVar, Sb.g gVar) {
            return new d(eVar, gVar);
        }
    }

    static {
        d dVar = new d(true);
        f8793x = dVar;
        dVar.A();
    }

    private void A() {
        this.f8797t = 0;
        this.f8798u = Sb.d.f16273q;
    }

    public static b B() {
        return b.q();
    }

    public static b C(d dVar) {
        return B().k(dVar);
    }

    public static d w() {
        return f8793x;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public b g() {
        return B();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public b c() {
        return C(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8799v;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!z()) {
            this.f8799v = (byte) 0;
            return false;
        }
        if (y()) {
            this.f8799v = (byte) 1;
            return true;
        }
        this.f8799v = (byte) 0;
        return false;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        if ((this.f8796s & 1) == 1) {
            fVar.Z(1, this.f8797t);
        }
        if ((this.f8796s & 2) == 2) {
            fVar.N(2, this.f8798u);
        }
        fVar.h0(this.f8795r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8800w;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f8796s & 1) == 1 ? Sb.f.o(1, this.f8797t) : 0;
        if ((this.f8796s & 2) == 2) {
            iO += Sb.f.d(2, this.f8798u);
        }
        int size = iO + this.f8795r.size();
        this.f8800w = size;
        return size;
    }

    public Sb.d v() {
        return this.f8798u;
    }

    public int x() {
        return this.f8797t;
    }

    public boolean y() {
        return (this.f8796s & 2) == 2;
    }

    public boolean z() {
        return (this.f8796s & 1) == 1;
    }

    private d(Sb.i.b bVar) {
        super(bVar);
        this.f8799v = (byte) -1;
        this.f8800w = -1;
        this.f8795r = bVar.j();
    }

    private d(boolean z10) {
        this.f8799v = (byte) -1;
        this.f8800w = -1;
        this.f8795r = Sb.d.f16273q;
    }

    private d(Sb.e eVar, Sb.g gVar) {
        this.f8799v = (byte) -1;
        this.f8800w = -1;
        A();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f8796s |= 1;
                            this.f8797t = eVar.r();
                        } else if (iJ != 18) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            this.f8796s |= 2;
                            this.f8798u = eVar.k();
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f8795r = bVarY.j();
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
            this.f8795r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f8801r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f8802s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private Sb.d f8803t = Sb.d.f16273q;

        private b() {
            r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public d build() {
            d dVarO = o();
            if (dVarO.d()) {
                return dVarO;
            }
            throw Sb.a.AbstractC0236a.i(dVarO);
        }

        public d o() {
            d dVar = new d(this);
            int i10 = this.f8801r;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            dVar.f8797t = this.f8802s;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            dVar.f8798u = this.f8803t;
            dVar.f8796s = i11;
            return dVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b k(d dVar) {
            if (dVar == d.w()) {
                return this;
            }
            if (dVar.z()) {
                w(dVar.x());
            }
            if (dVar.y()) {
                v(dVar.v());
            }
            l(j().b(dVar.f8795r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            d dVar = null;
            try {
                try {
                    d dVar2 = (d) d.f8794y.c(eVar, gVar);
                    if (dVar2 != null) {
                        k(dVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    d dVar3 = (d) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        dVar = dVar3;
                        if (dVar != null) {
                            k(dVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (dVar != null) {
                    k(dVar);
                }
                throw th;
            }
        }

        public b v(Sb.d dVar) {
            dVar.getClass();
            this.f8801r |= 2;
            this.f8803t = dVar;
            return this;
        }

        public b w(int i10) {
            this.f8801r |= 1;
            this.f8802s = i10;
            return this;
        }

        private void r() {
        }
    }
}
