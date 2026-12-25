package Lb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final t f9129D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static Sb.r f9130E = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f9131A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private byte f9132B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f9133C;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f9134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f9137v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f9138w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f9139x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f9140y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f9141z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public t c(Sb.e eVar, Sb.g gVar) {
            return new t(eVar, gVar);
        }
    }

    public enum c implements Sb.j.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static Sb.j.b f9152u = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f9154q;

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
            this.f9154q = i11;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return IN;
            }
            if (i10 == 1) {
                return OUT;
            }
            if (i10 != 2) {
                return null;
            }
            return INV;
        }

        @Override // Sb.j.a
        public final int b() {
            return this.f9154q;
        }
    }

    static {
        t tVar = new t(true);
        f9129D = tVar;
        tVar.Y();
    }

    public static t K() {
        return f9129D;
    }

    private void Y() {
        this.f9136u = 0;
        this.f9137v = 0;
        this.f9138w = false;
        this.f9139x = c.INV;
        List list = Collections.EMPTY_LIST;
        this.f9140y = list;
        this.f9141z = list;
    }

    public static b Z() {
        return b.v();
    }

    public static b a0(t tVar) {
        return Z().k(tVar);
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public t h() {
        return f9129D;
    }

    public int M() {
        return this.f9136u;
    }

    public int N() {
        return this.f9137v;
    }

    public boolean O() {
        return this.f9138w;
    }

    public r P(int i10) {
        return (r) this.f9140y.get(i10);
    }

    public int Q() {
        return this.f9140y.size();
    }

    public List R() {
        return this.f9141z;
    }

    public List S() {
        return this.f9140y;
    }

    public c T() {
        return this.f9139x;
    }

    public boolean U() {
        return (this.f9135t & 1) == 1;
    }

    public boolean V() {
        return (this.f9135t & 2) == 2;
    }

    public boolean W() {
        return (this.f9135t & 4) == 4;
    }

    public boolean X() {
        return (this.f9135t & 8) == 8;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public b g() {
        return Z();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return a0(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f9132B;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!U()) {
            this.f9132B = (byte) 0;
            return false;
        }
        if (!V()) {
            this.f9132B = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < Q(); i10++) {
            if (!P(i10).d()) {
                this.f9132B = (byte) 0;
                return false;
            }
        }
        if (r()) {
            this.f9132B = (byte) 1;
            return true;
        }
        this.f9132B = (byte) 0;
        return false;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f9135t & 1) == 1) {
            fVar.Z(1, this.f9136u);
        }
        if ((this.f9135t & 2) == 2) {
            fVar.Z(2, this.f9137v);
        }
        if ((this.f9135t & 4) == 4) {
            fVar.K(3, this.f9138w);
        }
        if ((this.f9135t & 8) == 8) {
            fVar.R(4, this.f9139x.b());
        }
        for (int i10 = 0; i10 < this.f9140y.size(); i10++) {
            fVar.c0(5, (Sb.p) this.f9140y.get(i10));
        }
        if (R().size() > 0) {
            fVar.n0(50);
            fVar.n0(this.f9131A);
        }
        for (int i11 = 0; i11 < this.f9141z.size(); i11++) {
            fVar.a0(((Integer) this.f9141z.get(i11)).intValue());
        }
        aVarY.a(1000, fVar);
        fVar.h0(this.f9134s);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9133C;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f9135t & 1) == 1 ? Sb.f.o(1, this.f9136u) : 0;
        if ((this.f9135t & 2) == 2) {
            iO += Sb.f.o(2, this.f9137v);
        }
        if ((this.f9135t & 4) == 4) {
            iO += Sb.f.a(3, this.f9138w);
        }
        if ((this.f9135t & 8) == 8) {
            iO += Sb.f.h(4, this.f9139x.b());
        }
        for (int i11 = 0; i11 < this.f9140y.size(); i11++) {
            iO += Sb.f.r(5, (Sb.p) this.f9140y.get(i11));
        }
        int iP = 0;
        for (int i12 = 0; i12 < this.f9141z.size(); i12++) {
            iP += Sb.f.p(((Integer) this.f9141z.get(i12)).intValue());
        }
        int iP2 = iO + iP;
        if (!R().isEmpty()) {
            iP2 = iP2 + 1 + Sb.f.p(iP);
        }
        this.f9131A = iP;
        int iT = iP2 + t() + this.f9134s.size();
        this.f9133C = iT;
        return iT;
    }

    private t(Sb.i.c cVar) {
        super(cVar);
        this.f9131A = -1;
        this.f9132B = (byte) -1;
        this.f9133C = -1;
        this.f9134s = cVar.j();
    }

    private t(boolean z10) {
        this.f9131A = -1;
        this.f9132B = (byte) -1;
        this.f9133C = -1;
        this.f9134s = Sb.d.f16273q;
    }

    private t(Sb.e eVar, Sb.g gVar) {
        this.f9131A = -1;
        this.f9132B = (byte) -1;
        this.f9133C = -1;
        Y();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f9135t |= 1;
                            this.f9136u = eVar.r();
                        } else if (iJ == 16) {
                            this.f9135t |= 2;
                            this.f9137v = eVar.r();
                        } else if (iJ == 24) {
                            this.f9135t |= 4;
                            this.f9138w = eVar.j();
                        } else if (iJ == 32) {
                            int iM = eVar.m();
                            c cVarA = c.a(iM);
                            if (cVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM);
                            } else {
                                this.f9135t |= 8;
                                this.f9139x = cVarA;
                            }
                        } else if (iJ == 42) {
                            if ((i10 & 16) != 16) {
                                this.f9140y = new ArrayList();
                                i10 |= 16;
                            }
                            this.f9140y.add(eVar.t(r.f9048L, gVar));
                        } else if (iJ == 48) {
                            if ((i10 & 32) != 32) {
                                this.f9141z = new ArrayList();
                                i10 |= 32;
                            }
                            this.f9141z.add(Integer.valueOf(eVar.r()));
                        } else if (iJ != 50) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            int i11 = eVar.i(eVar.z());
                            if ((i10 & 32) != 32 && eVar.e() > 0) {
                                this.f9141z = new ArrayList();
                                i10 |= 32;
                            }
                            while (eVar.e() > 0) {
                                this.f9141z.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i11);
                        }
                    }
                    z10 = true;
                } catch (Sb.k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new Sb.k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if ((i10 & 16) == 16) {
                    this.f9140y = Collections.unmodifiableList(this.f9140y);
                }
                if ((i10 & 32) == 32) {
                    this.f9141z = Collections.unmodifiableList(this.f9141z);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f9134s = bVarY.j();
                }
                l();
                throw th;
            }
        }
        if ((i10 & 16) == 16) {
            this.f9140y = Collections.unmodifiableList(this.f9140y);
        }
        if ((i10 & 32) == 32) {
            this.f9141z = Collections.unmodifiableList(this.f9141z);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f9134s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9142t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f9143u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9144v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f9145w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private c f9146x = c.INV;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List f9147y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List f9148z;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f9147y = list;
            this.f9148z = list;
            y();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f9142t & 32) != 32) {
                this.f9148z = new ArrayList(this.f9148z);
                this.f9142t |= 32;
            }
        }

        private void x() {
            if ((this.f9142t & 16) != 16) {
                this.f9147y = new ArrayList(this.f9147y);
                this.f9142t |= 16;
            }
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b k(t tVar) {
            if (tVar == t.K()) {
                return this;
            }
            if (tVar.U()) {
                C(tVar.M());
            }
            if (tVar.V()) {
                D(tVar.N());
            }
            if (tVar.W()) {
                E(tVar.O());
            }
            if (tVar.X()) {
                F(tVar.T());
            }
            if (!tVar.f9140y.isEmpty()) {
                if (this.f9147y.isEmpty()) {
                    this.f9147y = tVar.f9140y;
                    this.f9142t &= -17;
                } else {
                    x();
                    this.f9147y.addAll(tVar.f9140y);
                }
            }
            if (!tVar.f9141z.isEmpty()) {
                if (this.f9148z.isEmpty()) {
                    this.f9148z = tVar.f9141z;
                    this.f9142t &= -33;
                } else {
                    w();
                    this.f9148z.addAll(tVar.f9141z);
                }
            }
            p(tVar);
            l(j().b(tVar.f9134s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            t tVar = null;
            try {
                try {
                    t tVar2 = (t) t.f9130E.c(eVar, gVar);
                    if (tVar2 != null) {
                        k(tVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    t tVar3 = (t) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        tVar = tVar3;
                        if (tVar != null) {
                            k(tVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (tVar != null) {
                    k(tVar);
                }
                throw th;
            }
        }

        public b C(int i10) {
            this.f9142t |= 1;
            this.f9143u = i10;
            return this;
        }

        public b D(int i10) {
            this.f9142t |= 2;
            this.f9144v = i10;
            return this;
        }

        public b E(boolean z10) {
            this.f9142t |= 4;
            this.f9145w = z10;
            return this;
        }

        public b F(c cVar) {
            cVar.getClass();
            this.f9142t |= 8;
            this.f9146x = cVar;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public t build() {
            t tVarT = t();
            if (tVarT.d()) {
                return tVarT;
            }
            throw Sb.a.AbstractC0236a.i(tVarT);
        }

        public t t() {
            t tVar = new t(this);
            int i10 = this.f9142t;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            tVar.f9136u = this.f9143u;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            tVar.f9137v = this.f9144v;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            tVar.f9138w = this.f9145w;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            tVar.f9139x = this.f9146x;
            if ((this.f9142t & 16) == 16) {
                this.f9147y = Collections.unmodifiableList(this.f9147y);
                this.f9142t &= -17;
            }
            tVar.f9140y = this.f9147y;
            if ((this.f9142t & 32) == 32) {
                this.f9148z = Collections.unmodifiableList(this.f9148z);
                this.f9142t &= -33;
            }
            tVar.f9141z = this.f9148z;
            tVar.f9135t = i11;
            return tVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        private void y() {
        }
    }
}
