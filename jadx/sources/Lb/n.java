package Lb;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final n f8959A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static Sb.r f8960B = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f8961s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8962t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private q f8963u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p f8964v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private m f8965w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f8966x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f8967y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f8968z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public n c(Sb.e eVar, Sb.g gVar) {
            return new n(eVar, gVar);
        }
    }

    static {
        n nVar = new n(true);
        f8959A = nVar;
        nVar.S();
    }

    public static n K() {
        return f8959A;
    }

    private void S() {
        this.f8963u = q.u();
        this.f8964v = p.u();
        this.f8965w = m.K();
        this.f8966x = Collections.EMPTY_LIST;
    }

    public static b T() {
        return b.v();
    }

    public static b U(n nVar) {
        return T().k(nVar);
    }

    public static n W(InputStream inputStream, Sb.g gVar) {
        return (n) f8960B.a(inputStream, gVar);
    }

    public c H(int i10) {
        return (c) this.f8966x.get(i10);
    }

    public int I() {
        return this.f8966x.size();
    }

    public List J() {
        return this.f8966x;
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public n h() {
        return f8959A;
    }

    public m M() {
        return this.f8965w;
    }

    public p N() {
        return this.f8964v;
    }

    public q O() {
        return this.f8963u;
    }

    public boolean P() {
        return (this.f8962t & 4) == 4;
    }

    public boolean Q() {
        return (this.f8962t & 2) == 2;
    }

    public boolean R() {
        return (this.f8962t & 1) == 1;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b g() {
        return T();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b c() {
        return U(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8967y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (Q() && !N().d()) {
            this.f8967y = (byte) 0;
            return false;
        }
        if (P() && !M().d()) {
            this.f8967y = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < I(); i10++) {
            if (!H(i10).d()) {
                this.f8967y = (byte) 0;
                return false;
            }
        }
        if (r()) {
            this.f8967y = (byte) 1;
            return true;
        }
        this.f8967y = (byte) 0;
        return false;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f8962t & 1) == 1) {
            fVar.c0(1, this.f8963u);
        }
        if ((this.f8962t & 2) == 2) {
            fVar.c0(2, this.f8964v);
        }
        if ((this.f8962t & 4) == 4) {
            fVar.c0(3, this.f8965w);
        }
        for (int i10 = 0; i10 < this.f8966x.size(); i10++) {
            fVar.c0(4, (Sb.p) this.f8966x.get(i10));
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f8961s);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8968z;
        if (i10 != -1) {
            return i10;
        }
        int iR = (this.f8962t & 1) == 1 ? Sb.f.r(1, this.f8963u) : 0;
        if ((this.f8962t & 2) == 2) {
            iR += Sb.f.r(2, this.f8964v);
        }
        if ((this.f8962t & 4) == 4) {
            iR += Sb.f.r(3, this.f8965w);
        }
        for (int i11 = 0; i11 < this.f8966x.size(); i11++) {
            iR += Sb.f.r(4, (Sb.p) this.f8966x.get(i11));
        }
        int iT = iR + t() + this.f8961s.size();
        this.f8968z = iT;
        return iT;
    }

    private n(Sb.i.c cVar) {
        super(cVar);
        this.f8967y = (byte) -1;
        this.f8968z = -1;
        this.f8961s = cVar.j();
    }

    private n(boolean z10) {
        this.f8967y = (byte) -1;
        this.f8968z = -1;
        this.f8961s = Sb.d.f16273q;
    }

    private n(Sb.e eVar, Sb.g gVar) {
        this.f8967y = (byte) -1;
        this.f8968z = -1;
        S();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 10) {
                                q.b bVarB = (this.f8962t & 1) == 1 ? this.f8963u.c() : null;
                                q qVar = (q) eVar.t(q.f9040w, gVar);
                                this.f8963u = qVar;
                                if (bVarB != null) {
                                    bVarB.k(qVar);
                                    this.f8963u = bVarB.o();
                                }
                                this.f8962t |= 1;
                            } else if (iJ == 18) {
                                p.b bVarB2 = (this.f8962t & 2) == 2 ? this.f8964v.c() : null;
                                p pVar = (p) eVar.t(p.f9013w, gVar);
                                this.f8964v = pVar;
                                if (bVarB2 != null) {
                                    bVarB2.k(pVar);
                                    this.f8964v = bVarB2.o();
                                }
                                this.f8962t |= 2;
                            } else if (iJ == 26) {
                                m.b bVarC = (this.f8962t & 4) == 4 ? this.f8965w.c() : null;
                                m mVar = (m) eVar.t(m.f8943C, gVar);
                                this.f8965w = mVar;
                                if (bVarC != null) {
                                    bVarC.k(mVar);
                                    this.f8965w = bVarC.t();
                                }
                                this.f8962t |= 4;
                            } else if (iJ != 34) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                int i10 = (c10 == true ? 1 : 0) & '\b';
                                c10 = c10;
                                if (i10 != 8) {
                                    this.f8966x = new ArrayList();
                                    c10 = '\b';
                                }
                                this.f8966x.add(eVar.t(c.f8721c0, gVar));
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
                if (((c10 == true ? 1 : 0) & '\b') == 8) {
                    this.f8966x = Collections.unmodifiableList(this.f8966x);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f8961s = bVarY.j();
                }
                l();
                throw th;
            }
        }
        if (((c10 == true ? 1 : 0) & '\b') == 8) {
            this.f8966x = Collections.unmodifiableList(this.f8966x);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8961s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f8969t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private q f8970u = q.u();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private p f8971v = p.u();

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private m f8972w = m.K();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List f8973x = Collections.EMPTY_LIST;

        private b() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f8969t & 8) != 8) {
                this.f8973x = new ArrayList(this.f8973x);
                this.f8969t |= 8;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            n nVar = null;
            try {
                try {
                    n nVar2 = (n) n.f8960B.c(eVar, gVar);
                    if (nVar2 != null) {
                        k(nVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    n nVar3 = (n) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        nVar = nVar3;
                        if (nVar != null) {
                            k(nVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (nVar != null) {
                    k(nVar);
                }
                throw th;
            }
        }

        public b B(m mVar) {
            if ((this.f8969t & 4) != 4 || this.f8972w == m.K()) {
                this.f8972w = mVar;
            } else {
                this.f8972w = m.b0(this.f8972w).k(mVar).t();
            }
            this.f8969t |= 4;
            return this;
        }

        public b C(p pVar) {
            if ((this.f8969t & 2) != 2 || this.f8971v == p.u()) {
                this.f8971v = pVar;
            } else {
                this.f8971v = p.z(this.f8971v).k(pVar).o();
            }
            this.f8969t |= 2;
            return this;
        }

        public b D(q qVar) {
            if ((this.f8969t & 1) != 1 || this.f8970u == q.u()) {
                this.f8970u = qVar;
            } else {
                this.f8970u = q.z(this.f8970u).k(qVar).o();
            }
            this.f8969t |= 1;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public n build() {
            n nVarT = t();
            if (nVarT.d()) {
                return nVarT;
            }
            throw Sb.a.AbstractC0236a.i(nVarT);
        }

        public n t() {
            n nVar = new n(this);
            int i10 = this.f8969t;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            nVar.f8963u = this.f8970u;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            nVar.f8964v = this.f8971v;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            nVar.f8965w = this.f8972w;
            if ((this.f8969t & 8) == 8) {
                this.f8973x = Collections.unmodifiableList(this.f8973x);
                this.f8969t &= -9;
            }
            nVar.f8966x = this.f8973x;
            nVar.f8962t = i11;
            return nVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b k(n nVar) {
            if (nVar == n.K()) {
                return this;
            }
            if (nVar.R()) {
                D(nVar.O());
            }
            if (nVar.Q()) {
                C(nVar.N());
            }
            if (nVar.P()) {
                B(nVar.M());
            }
            if (!nVar.f8966x.isEmpty()) {
                if (this.f8973x.isEmpty()) {
                    this.f8973x = nVar.f8966x;
                    this.f8969t &= -9;
                } else {
                    w();
                    this.f8973x.addAll(nVar.f8966x);
                }
            }
            p(nVar);
            l(j().b(nVar.f8961s));
            return this;
        }

        private void x() {
        }
    }
}
