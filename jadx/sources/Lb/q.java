package Lb;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final q f9039v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Sb.r f9040w = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f9041r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Sb.n f9042s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte f9043t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9044u;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public q c(Sb.e eVar, Sb.g gVar) {
            return new q(eVar, gVar);
        }
    }

    static {
        q qVar = new q(true);
        f9039v = qVar;
        qVar.x();
    }

    public static q u() {
        return f9039v;
    }

    private void x() {
        this.f9042s = Sb.m.f16332r;
    }

    public static b y() {
        return b.q();
    }

    public static b z(q qVar) {
        return y().k(qVar);
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b g() {
        return y();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b c() {
        return z(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f9043t;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f9043t = (byte) 1;
        return true;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        for (int i10 = 0; i10 < this.f9042s.size(); i10++) {
            fVar.N(1, this.f9042s.v(i10));
        }
        fVar.h0(this.f9041r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9044u;
        if (i10 != -1) {
            return i10;
        }
        int iE = 0;
        for (int i11 = 0; i11 < this.f9042s.size(); i11++) {
            iE += Sb.f.e(this.f9042s.v(i11));
        }
        int size = iE + w().size() + this.f9041r.size();
        this.f9044u = size;
        return size;
    }

    public String v(int i10) {
        return (String) this.f9042s.get(i10);
    }

    public Sb.s w() {
        return this.f9042s;
    }

    private q(Sb.i.b bVar) {
        super(bVar);
        this.f9043t = (byte) -1;
        this.f9044u = -1;
        this.f9041r = bVar.j();
    }

    private q(boolean z10) {
        this.f9043t = (byte) -1;
        this.f9044u = -1;
        this.f9041r = Sb.d.f16273q;
    }

    private q(Sb.e eVar, Sb.g gVar) {
        this.f9043t = (byte) -1;
        this.f9044u = -1;
        x();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ != 10) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            Sb.d dVarK = eVar.k();
                            if (!z11) {
                                this.f9042s = new Sb.m();
                                z11 = true;
                            }
                            this.f9042s.t(dVarK);
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (z11) {
                        this.f9042s = this.f9042s.K();
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f9041r = bVarY.j();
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
        if (z11) {
            this.f9042s = this.f9042s.K();
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f9041r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f9045r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Sb.n f9046s = Sb.m.f16332r;

        private b() {
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f9045r & 1) != 1) {
                this.f9046s = new Sb.m(this.f9046s);
                this.f9045r |= 1;
            }
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public q build() {
            q qVarO = o();
            if (qVarO.d()) {
                return qVarO;
            }
            throw Sb.a.AbstractC0236a.i(qVarO);
        }

        public q o() {
            q qVar = new q(this);
            if ((this.f9045r & 1) == 1) {
                this.f9046s = this.f9046s.K();
                this.f9045r &= -2;
            }
            qVar.f9042s = this.f9046s;
            return qVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b k(q qVar) {
            if (qVar == q.u()) {
                return this;
            }
            if (!qVar.f9042s.isEmpty()) {
                if (this.f9046s.isEmpty()) {
                    this.f9046s = qVar.f9042s;
                    this.f9045r &= -2;
                } else {
                    r();
                    this.f9046s.addAll(qVar.f9042s);
                }
            }
            l(j().b(qVar.f9041r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            q qVar = null;
            try {
                try {
                    q qVar2 = (q) q.f9040w.c(eVar, gVar);
                    if (qVar2 != null) {
                        k(qVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    q qVar3 = (q) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        qVar = qVar3;
                        if (qVar != null) {
                            k(qVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (qVar != null) {
                    k(qVar);
                }
                throw th;
            }
        }

        private void t() {
        }
    }
}
