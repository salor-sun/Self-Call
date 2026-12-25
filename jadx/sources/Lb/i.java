package Lb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final i f8863C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static Sb.r f8864D = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private byte f8865A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f8866B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f8867r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8868s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8869t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8870u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f8871v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f8872w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f8873x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f8874y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f8875z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public i c(Sb.e eVar, Sb.g gVar) {
            return new i(eVar, gVar);
        }
    }

    public enum c implements Sb.j.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static Sb.j.b f8887u = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f8889q;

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
            this.f8889q = i11;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return TRUE;
            }
            if (i10 == 1) {
                return FALSE;
            }
            if (i10 != 2) {
                return null;
            }
            return NULL;
        }

        @Override // Sb.j.a
        public final int b() {
            return this.f8889q;
        }
    }

    static {
        i iVar = new i(true);
        f8863C = iVar;
        iVar.R();
    }

    public static i F() {
        return f8863C;
    }

    private void R() {
        this.f8869t = 0;
        this.f8870u = 0;
        this.f8871v = c.TRUE;
        this.f8872w = r.X();
        this.f8873x = 0;
        List list = Collections.EMPTY_LIST;
        this.f8874y = list;
        this.f8875z = list;
    }

    public static b S() {
        return b.q();
    }

    public static b T(i iVar) {
        return S().k(iVar);
    }

    public i C(int i10) {
        return (i) this.f8874y.get(i10);
    }

    public int D() {
        return this.f8874y.size();
    }

    public c E() {
        return this.f8871v;
    }

    public int G() {
        return this.f8869t;
    }

    public r H() {
        return this.f8872w;
    }

    public int I() {
        return this.f8873x;
    }

    public i J(int i10) {
        return (i) this.f8875z.get(i10);
    }

    public int K() {
        return this.f8875z.size();
    }

    public int L() {
        return this.f8870u;
    }

    public boolean M() {
        return (this.f8868s & 4) == 4;
    }

    public boolean N() {
        return (this.f8868s & 1) == 1;
    }

    public boolean O() {
        return (this.f8868s & 8) == 8;
    }

    public boolean P() {
        return (this.f8868s & 16) == 16;
    }

    public boolean Q() {
        return (this.f8868s & 2) == 2;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public b g() {
        return S();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b c() {
        return T(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8865A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (O() && !H().d()) {
            this.f8865A = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < D(); i10++) {
            if (!C(i10).d()) {
                this.f8865A = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < K(); i11++) {
            if (!J(i11).d()) {
                this.f8865A = (byte) 0;
                return false;
            }
        }
        this.f8865A = (byte) 1;
        return true;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        if ((this.f8868s & 1) == 1) {
            fVar.Z(1, this.f8869t);
        }
        if ((this.f8868s & 2) == 2) {
            fVar.Z(2, this.f8870u);
        }
        if ((this.f8868s & 4) == 4) {
            fVar.R(3, this.f8871v.b());
        }
        if ((this.f8868s & 8) == 8) {
            fVar.c0(4, this.f8872w);
        }
        if ((this.f8868s & 16) == 16) {
            fVar.Z(5, this.f8873x);
        }
        for (int i10 = 0; i10 < this.f8874y.size(); i10++) {
            fVar.c0(6, (Sb.p) this.f8874y.get(i10));
        }
        for (int i11 = 0; i11 < this.f8875z.size(); i11++) {
            fVar.c0(7, (Sb.p) this.f8875z.get(i11));
        }
        fVar.h0(this.f8867r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8866B;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f8868s & 1) == 1 ? Sb.f.o(1, this.f8869t) : 0;
        if ((this.f8868s & 2) == 2) {
            iO += Sb.f.o(2, this.f8870u);
        }
        if ((this.f8868s & 4) == 4) {
            iO += Sb.f.h(3, this.f8871v.b());
        }
        if ((this.f8868s & 8) == 8) {
            iO += Sb.f.r(4, this.f8872w);
        }
        if ((this.f8868s & 16) == 16) {
            iO += Sb.f.o(5, this.f8873x);
        }
        for (int i11 = 0; i11 < this.f8874y.size(); i11++) {
            iO += Sb.f.r(6, (Sb.p) this.f8874y.get(i11));
        }
        for (int i12 = 0; i12 < this.f8875z.size(); i12++) {
            iO += Sb.f.r(7, (Sb.p) this.f8875z.get(i12));
        }
        int size = iO + this.f8867r.size();
        this.f8866B = size;
        return size;
    }

    private i(Sb.i.b bVar) {
        super(bVar);
        this.f8865A = (byte) -1;
        this.f8866B = -1;
        this.f8867r = bVar.j();
    }

    private i(boolean z10) {
        this.f8865A = (byte) -1;
        this.f8866B = -1;
        this.f8867r = Sb.d.f16273q;
    }

    private i(Sb.e eVar, Sb.g gVar) {
        this.f8865A = (byte) -1;
        this.f8866B = -1;
        R();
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
                            this.f8868s |= 1;
                            this.f8869t = eVar.r();
                        } else if (iJ == 16) {
                            this.f8868s |= 2;
                            this.f8870u = eVar.r();
                        } else if (iJ == 24) {
                            int iM = eVar.m();
                            c cVarA = c.a(iM);
                            if (cVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM);
                            } else {
                                this.f8868s |= 4;
                                this.f8871v = cVarA;
                            }
                        } else if (iJ == 34) {
                            r.c cVarC = (this.f8868s & 8) == 8 ? this.f8872w.c() : null;
                            r rVar = (r) eVar.t(r.f9048L, gVar);
                            this.f8872w = rVar;
                            if (cVarC != null) {
                                cVarC.k(rVar);
                                this.f8872w = cVarC.t();
                            }
                            this.f8868s |= 8;
                        } else if (iJ == 40) {
                            this.f8868s |= 16;
                            this.f8873x = eVar.r();
                        } else if (iJ == 50) {
                            if ((i10 & 32) != 32) {
                                this.f8874y = new ArrayList();
                                i10 |= 32;
                            }
                            this.f8874y.add(eVar.t(f8864D, gVar));
                        } else if (iJ != 58) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            if ((i10 & 64) != 64) {
                                this.f8875z = new ArrayList();
                                i10 |= 64;
                            }
                            this.f8875z.add(eVar.t(f8864D, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f8874y = Collections.unmodifiableList(this.f8874y);
                    }
                    if ((i10 & 64) == 64) {
                        this.f8875z = Collections.unmodifiableList(this.f8875z);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f8867r = bVarY.j();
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
        if ((i10 & 32) == 32) {
            this.f8874y = Collections.unmodifiableList(this.f8874y);
        }
        if ((i10 & 64) == 64) {
            this.f8875z = Collections.unmodifiableList(this.f8875z);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8867r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f8876r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f8877s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f8878t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private c f8879u = c.TRUE;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private r f8880v = r.X();

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f8881w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List f8882x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List f8883y;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f8882x = list;
            this.f8883y = list;
            u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f8876r & 32) != 32) {
                this.f8882x = new ArrayList(this.f8882x);
                this.f8876r |= 32;
            }
        }

        private void t() {
            if ((this.f8876r & 64) != 64) {
                this.f8883y = new ArrayList(this.f8883y);
                this.f8876r |= 64;
            }
        }

        public b A(int i10) {
            this.f8876r |= 1;
            this.f8877s = i10;
            return this;
        }

        public b B(int i10) {
            this.f8876r |= 16;
            this.f8881w = i10;
            return this;
        }

        public b C(int i10) {
            this.f8876r |= 2;
            this.f8878t = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public i build() {
            i iVarO = o();
            if (iVarO.d()) {
                return iVarO;
            }
            throw Sb.a.AbstractC0236a.i(iVarO);
        }

        public i o() {
            i iVar = new i(this);
            int i10 = this.f8876r;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            iVar.f8869t = this.f8877s;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            iVar.f8870u = this.f8878t;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            iVar.f8871v = this.f8879u;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            iVar.f8872w = this.f8880v;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            iVar.f8873x = this.f8881w;
            if ((this.f8876r & 32) == 32) {
                this.f8882x = Collections.unmodifiableList(this.f8882x);
                this.f8876r &= -33;
            }
            iVar.f8874y = this.f8882x;
            if ((this.f8876r & 64) == 64) {
                this.f8883y = Collections.unmodifiableList(this.f8883y);
                this.f8876r &= -65;
            }
            iVar.f8875z = this.f8883y;
            iVar.f8868s = i11;
            return iVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b k(i iVar) {
            if (iVar == i.F()) {
                return this;
            }
            if (iVar.N()) {
                A(iVar.G());
            }
            if (iVar.Q()) {
                C(iVar.L());
            }
            if (iVar.M()) {
                y(iVar.E());
            }
            if (iVar.O()) {
                x(iVar.H());
            }
            if (iVar.P()) {
                B(iVar.I());
            }
            if (!iVar.f8874y.isEmpty()) {
                if (this.f8882x.isEmpty()) {
                    this.f8882x = iVar.f8874y;
                    this.f8876r &= -33;
                } else {
                    r();
                    this.f8882x.addAll(iVar.f8874y);
                }
            }
            if (!iVar.f8875z.isEmpty()) {
                if (this.f8883y.isEmpty()) {
                    this.f8883y = iVar.f8875z;
                    this.f8876r &= -65;
                } else {
                    t();
                    this.f8883y.addAll(iVar.f8875z);
                }
            }
            l(j().b(iVar.f8867r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            i iVar = null;
            try {
                try {
                    i iVar2 = (i) i.f8864D.c(eVar, gVar);
                    if (iVar2 != null) {
                        k(iVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    i iVar3 = (i) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        iVar = iVar3;
                        if (iVar != null) {
                            k(iVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (iVar != null) {
                    k(iVar);
                }
                throw th;
            }
        }

        public b x(r rVar) {
            if ((this.f8876r & 8) != 8 || this.f8880v == r.X()) {
                this.f8880v = rVar;
            } else {
                this.f8880v = r.y0(this.f8880v).k(rVar).t();
            }
            this.f8876r |= 8;
            return this;
        }

        public b y(c cVar) {
            cVar.getClass();
            this.f8876r |= 4;
            this.f8879u = cVar;
            return this;
        }

        private void u() {
        }
    }
}
