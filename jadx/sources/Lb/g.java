package Lb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static Sb.r f8827A = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final g f8828z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f8829r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8830s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f8831t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f8832u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private i f8833v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d f8834w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte f8835x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f8836y;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public g c(Sb.e eVar, Sb.g gVar) {
            return new g(eVar, gVar);
        }
    }

    public enum c implements Sb.j.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static Sb.j.b f8845u = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f8847q;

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
            this.f8847q = i11;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return RETURNS_CONSTANT;
            }
            if (i10 == 1) {
                return CALLS;
            }
            if (i10 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }

        @Override // Sb.j.a
        public final int b() {
            return this.f8847q;
        }
    }

    public enum d implements Sb.j.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static Sb.j.b f8851u = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f8853q;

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
            this.f8853q = i11;
        }

        public static d a(int i10) {
            if (i10 == 0) {
                return AT_MOST_ONCE;
            }
            if (i10 == 1) {
                return EXACTLY_ONCE;
            }
            if (i10 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }

        @Override // Sb.j.a
        public final int b() {
            return this.f8853q;
        }
    }

    static {
        g gVar = new g(true);
        f8828z = gVar;
        gVar.H();
    }

    private void H() {
        this.f8831t = c.RETURNS_CONSTANT;
        this.f8832u = Collections.EMPTY_LIST;
        this.f8833v = i.F();
        this.f8834w = d.AT_MOST_ONCE;
    }

    public static b I() {
        return b.q();
    }

    public static b J(g gVar) {
        return I().k(gVar);
    }

    public static g z() {
        return f8828z;
    }

    public i A(int i10) {
        return (i) this.f8832u.get(i10);
    }

    public int B() {
        return this.f8832u.size();
    }

    public c C() {
        return this.f8831t;
    }

    public d D() {
        return this.f8834w;
    }

    public boolean E() {
        return (this.f8830s & 2) == 2;
    }

    public boolean F() {
        return (this.f8830s & 1) == 1;
    }

    public boolean G() {
        return (this.f8830s & 4) == 4;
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
        byte b10 = this.f8835x;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < B(); i10++) {
            if (!A(i10).d()) {
                this.f8835x = (byte) 0;
                return false;
            }
        }
        if (!E() || y().d()) {
            this.f8835x = (byte) 1;
            return true;
        }
        this.f8835x = (byte) 0;
        return false;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        if ((this.f8830s & 1) == 1) {
            fVar.R(1, this.f8831t.b());
        }
        for (int i10 = 0; i10 < this.f8832u.size(); i10++) {
            fVar.c0(2, (Sb.p) this.f8832u.get(i10));
        }
        if ((this.f8830s & 2) == 2) {
            fVar.c0(3, this.f8833v);
        }
        if ((this.f8830s & 4) == 4) {
            fVar.R(4, this.f8834w.b());
        }
        fVar.h0(this.f8829r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8836y;
        if (i10 != -1) {
            return i10;
        }
        int iH = (this.f8830s & 1) == 1 ? Sb.f.h(1, this.f8831t.b()) : 0;
        for (int i11 = 0; i11 < this.f8832u.size(); i11++) {
            iH += Sb.f.r(2, (Sb.p) this.f8832u.get(i11));
        }
        if ((this.f8830s & 2) == 2) {
            iH += Sb.f.r(3, this.f8833v);
        }
        if ((this.f8830s & 4) == 4) {
            iH += Sb.f.h(4, this.f8834w.b());
        }
        int size = iH + this.f8829r.size();
        this.f8836y = size;
        return size;
    }

    public i y() {
        return this.f8833v;
    }

    private g(Sb.i.b bVar) {
        super(bVar);
        this.f8835x = (byte) -1;
        this.f8836y = -1;
        this.f8829r = bVar.j();
    }

    private g(boolean z10) {
        this.f8835x = (byte) -1;
        this.f8836y = -1;
        this.f8829r = Sb.d.f16273q;
    }

    private g(Sb.e eVar, Sb.g gVar) {
        this.f8835x = (byte) -1;
        this.f8836y = -1;
        H();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            int iM = eVar.m();
                            c cVarA = c.a(iM);
                            if (cVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM);
                            } else {
                                this.f8830s |= 1;
                                this.f8831t = cVarA;
                            }
                        } else if (iJ == 18) {
                            if ((c10 & 2) != 2) {
                                this.f8832u = new ArrayList();
                                c10 = 2;
                            }
                            this.f8832u.add(eVar.t(i.f8864D, gVar));
                        } else if (iJ == 26) {
                            i.b bVarC = (this.f8830s & 2) == 2 ? this.f8833v.c() : null;
                            i iVar = (i) eVar.t(i.f8864D, gVar);
                            this.f8833v = iVar;
                            if (bVarC != null) {
                                bVarC.k(iVar);
                                this.f8833v = bVarC.o();
                            }
                            this.f8830s |= 2;
                        } else if (iJ != 32) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            int iM2 = eVar.m();
                            d dVarA = d.a(iM2);
                            if (dVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM2);
                            } else {
                                this.f8830s |= 4;
                                this.f8834w = dVarA;
                            }
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f8832u = Collections.unmodifiableList(this.f8832u);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f8829r = bVarY.j();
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
        if ((c10 & 2) == 2) {
            this.f8832u = Collections.unmodifiableList(this.f8832u);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8829r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f8837r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private c f8838s = c.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f8839t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private i f8840u = i.F();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private d f8841v = d.AT_MOST_ONCE;

        private b() {
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f8837r & 2) != 2) {
                this.f8839t = new ArrayList(this.f8839t);
                this.f8837r |= 2;
            }
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public g build() {
            g gVarO = o();
            if (gVarO.d()) {
                return gVarO;
            }
            throw Sb.a.AbstractC0236a.i(gVarO);
        }

        public g o() {
            g gVar = new g(this);
            int i10 = this.f8837r;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            gVar.f8831t = this.f8838s;
            if ((this.f8837r & 2) == 2) {
                this.f8839t = Collections.unmodifiableList(this.f8839t);
                this.f8837r &= -3;
            }
            gVar.f8832u = this.f8839t;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            gVar.f8833v = this.f8840u;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            gVar.f8834w = this.f8841v;
            gVar.f8830s = i11;
            return gVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        public b u(i iVar) {
            if ((this.f8837r & 4) != 4 || this.f8840u == i.F()) {
                this.f8840u = iVar;
            } else {
                this.f8840u = i.T(this.f8840u).k(iVar).o();
            }
            this.f8837r |= 4;
            return this;
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b k(g gVar) {
            if (gVar == g.z()) {
                return this;
            }
            if (gVar.F()) {
                x(gVar.C());
            }
            if (!gVar.f8832u.isEmpty()) {
                if (this.f8839t.isEmpty()) {
                    this.f8839t = gVar.f8832u;
                    this.f8837r &= -3;
                } else {
                    r();
                    this.f8839t.addAll(gVar.f8832u);
                }
            }
            if (gVar.E()) {
                u(gVar.y());
            }
            if (gVar.G()) {
                y(gVar.D());
            }
            l(j().b(gVar.f8829r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            g gVar2 = null;
            try {
                try {
                    g gVar3 = (g) g.f8827A.c(eVar, gVar);
                    if (gVar3 != null) {
                        k(gVar3);
                    }
                    return this;
                } catch (Sb.k e10) {
                    g gVar4 = (g) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        gVar2 = gVar4;
                        if (gVar2 != null) {
                            k(gVar2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (gVar2 != null) {
                    k(gVar2);
                }
                throw th;
            }
        }

        public b x(c cVar) {
            cVar.getClass();
            this.f8837r |= 1;
            this.f8838s = cVar;
            return this;
        }

        public b y(d dVar) {
            dVar.getClass();
            this.f8837r |= 8;
            this.f8841v = dVar;
            return this;
        }

        private void t() {
        }
    }
}
