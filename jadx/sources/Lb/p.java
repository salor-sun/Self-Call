package Lb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final p f9012v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Sb.r f9013w = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f9014r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f9015s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte f9016t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9017u;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public p c(Sb.e eVar, Sb.g gVar) {
            return new p(eVar, gVar);
        }
    }

    static {
        p pVar = new p(true);
        f9012v = pVar;
        pVar.x();
    }

    public static p u() {
        return f9012v;
    }

    private void x() {
        this.f9015s = Collections.EMPTY_LIST;
    }

    public static b y() {
        return b.q();
    }

    public static b z(p pVar) {
        return y().k(pVar);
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
        byte b10 = this.f9016t;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < w(); i10++) {
            if (!v(i10).d()) {
                this.f9016t = (byte) 0;
                return false;
            }
        }
        this.f9016t = (byte) 1;
        return true;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        for (int i10 = 0; i10 < this.f9015s.size(); i10++) {
            fVar.c0(1, (Sb.p) this.f9015s.get(i10));
        }
        fVar.h0(this.f9014r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9017u;
        if (i10 != -1) {
            return i10;
        }
        int iR = 0;
        for (int i11 = 0; i11 < this.f9015s.size(); i11++) {
            iR += Sb.f.r(1, (Sb.p) this.f9015s.get(i11));
        }
        int size = iR + this.f9014r.size();
        this.f9017u = size;
        return size;
    }

    public c v(int i10) {
        return (c) this.f9015s.get(i10);
    }

    public int w() {
        return this.f9015s.size();
    }

    public static final class c extends Sb.i implements Sb.q {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final c f9020y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static Sb.r f9021z = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Sb.d f9022r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f9023s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9024t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f9025u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private EnumC0144c f9026v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private byte f9027w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f9028x;

        static class a extends Sb.b {
            a() {
            }

            @Override // Sb.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public c c(Sb.e eVar, Sb.g gVar) {
                return new c(eVar, gVar);
            }
        }

        /* JADX INFO: renamed from: Lb.p$c$c, reason: collision with other inner class name */
        public enum EnumC0144c implements Sb.j.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);


            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private static Sb.j.b f9036u = new a();

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f9038q;

            /* JADX INFO: renamed from: Lb.p$c$c$a */
            static class a implements Sb.j.b {
                a() {
                }

                @Override // Sb.j.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public EnumC0144c a(int i10) {
                    return EnumC0144c.a(i10);
                }
            }

            EnumC0144c(int i10, int i11) {
                this.f9038q = i11;
            }

            public static EnumC0144c a(int i10) {
                if (i10 == 0) {
                    return CLASS;
                }
                if (i10 == 1) {
                    return PACKAGE;
                }
                if (i10 != 2) {
                    return null;
                }
                return LOCAL;
            }

            @Override // Sb.j.a
            public final int b() {
                return this.f9038q;
            }
        }

        static {
            c cVar = new c(true);
            f9020y = cVar;
            cVar.D();
        }

        private void D() {
            this.f9024t = -1;
            this.f9025u = 0;
            this.f9026v = EnumC0144c.PACKAGE;
        }

        public static b E() {
            return b.q();
        }

        public static b F(c cVar) {
            return E().k(cVar);
        }

        public static c w() {
            return f9020y;
        }

        public boolean A() {
            return (this.f9023s & 4) == 4;
        }

        public boolean B() {
            return (this.f9023s & 1) == 1;
        }

        public boolean C() {
            return (this.f9023s & 2) == 2;
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b g() {
            return E();
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b c() {
            return F(this);
        }

        @Override // Sb.q
        public final boolean d() {
            byte b10 = this.f9027w;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (C()) {
                this.f9027w = (byte) 1;
                return true;
            }
            this.f9027w = (byte) 0;
            return false;
        }

        @Override // Sb.p
        public void e(Sb.f fVar) throws IOException {
            f();
            if ((this.f9023s & 1) == 1) {
                fVar.Z(1, this.f9024t);
            }
            if ((this.f9023s & 2) == 2) {
                fVar.Z(2, this.f9025u);
            }
            if ((this.f9023s & 4) == 4) {
                fVar.R(3, this.f9026v.b());
            }
            fVar.h0(this.f9022r);
        }

        @Override // Sb.p
        public int f() {
            int i10 = this.f9028x;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f9023s & 1) == 1 ? Sb.f.o(1, this.f9024t) : 0;
            if ((this.f9023s & 2) == 2) {
                iO += Sb.f.o(2, this.f9025u);
            }
            if ((this.f9023s & 4) == 4) {
                iO += Sb.f.h(3, this.f9026v.b());
            }
            int size = iO + this.f9022r.size();
            this.f9028x = size;
            return size;
        }

        public EnumC0144c x() {
            return this.f9026v;
        }

        public int y() {
            return this.f9024t;
        }

        public int z() {
            return this.f9025u;
        }

        private c(Sb.i.b bVar) {
            super(bVar);
            this.f9027w = (byte) -1;
            this.f9028x = -1;
            this.f9022r = bVar.j();
        }

        private c(boolean z10) {
            this.f9027w = (byte) -1;
            this.f9028x = -1;
            this.f9022r = Sb.d.f16273q;
        }

        private c(Sb.e eVar, Sb.g gVar) {
            this.f9027w = (byte) -1;
            this.f9028x = -1;
            D();
            Sb.d.b bVarY = Sb.d.y();
            Sb.f fVarI = Sb.f.I(bVarY, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iJ = eVar.J();
                            if (iJ != 0) {
                                if (iJ == 8) {
                                    this.f9023s |= 1;
                                    this.f9024t = eVar.r();
                                } else if (iJ == 16) {
                                    this.f9023s |= 2;
                                    this.f9025u = eVar.r();
                                } else if (iJ != 24) {
                                    if (!o(eVar, fVarI, gVar, iJ)) {
                                    }
                                } else {
                                    int iM = eVar.m();
                                    EnumC0144c enumC0144cA = EnumC0144c.a(iM);
                                    if (enumC0144cA == null) {
                                        fVarI.n0(iJ);
                                        fVarI.n0(iM);
                                    } else {
                                        this.f9023s |= 4;
                                        this.f9026v = enumC0144cA;
                                    }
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
                        this.f9022r = bVarY.j();
                    }
                    l();
                    throw th;
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f9022r = bVarY.j();
            }
            l();
        }

        public static final class b extends Sb.i.b implements Sb.q {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f9029r;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private int f9031t;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f9030s = -1;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private EnumC0144c f9032u = EnumC0144c.PACKAGE;

            private b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b q() {
                return new b();
            }

            @Override // Sb.p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarO = o();
                if (cVarO.d()) {
                    return cVarO;
                }
                throw Sb.a.AbstractC0236a.i(cVarO);
            }

            public c o() {
                c cVar = new c(this);
                int i10 = this.f9029r;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f9024t = this.f9030s;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f9025u = this.f9031t;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f9026v = this.f9032u;
                cVar.f9023s = i11;
                return cVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b clone() {
                return q().k(o());
            }

            @Override // Sb.i.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b k(c cVar) {
                if (cVar == c.w()) {
                    return this;
                }
                if (cVar.B()) {
                    w(cVar.y());
                }
                if (cVar.C()) {
                    x(cVar.z());
                }
                if (cVar.A()) {
                    v(cVar.x());
                }
                l(j().b(cVar.f9022r));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // Sb.p.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVar2 = (c) c.f9021z.c(eVar, gVar);
                        if (cVar2 != null) {
                            k(cVar2);
                        }
                        return this;
                    } catch (Sb.k e10) {
                        c cVar3 = (c) e10.a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            cVar = cVar3;
                            if (cVar != null) {
                                k(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cVar != null) {
                        k(cVar);
                    }
                    throw th;
                }
            }

            public b v(EnumC0144c enumC0144c) {
                enumC0144c.getClass();
                this.f9029r |= 4;
                this.f9032u = enumC0144c;
                return this;
            }

            public b w(int i10) {
                this.f9029r |= 1;
                this.f9030s = i10;
                return this;
            }

            public b x(int i10) {
                this.f9029r |= 2;
                this.f9031t = i10;
                return this;
            }

            private void r() {
            }
        }
    }

    private p(Sb.i.b bVar) {
        super(bVar);
        this.f9016t = (byte) -1;
        this.f9017u = -1;
        this.f9014r = bVar.j();
    }

    private p(boolean z10) {
        this.f9016t = (byte) -1;
        this.f9017u = -1;
        this.f9014r = Sb.d.f16273q;
    }

    private p(Sb.e eVar, Sb.g gVar) {
        this.f9016t = (byte) -1;
        this.f9017u = -1;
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
                            if (!z11) {
                                this.f9015s = new ArrayList();
                                z11 = true;
                            }
                            this.f9015s.add(eVar.t(c.f9021z, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (z11) {
                        this.f9015s = Collections.unmodifiableList(this.f9015s);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f9014r = bVarY.j();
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
            this.f9015s = Collections.unmodifiableList(this.f9015s);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f9014r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f9018r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f9019s = Collections.EMPTY_LIST;

        private b() {
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f9018r & 1) != 1) {
                this.f9019s = new ArrayList(this.f9019s);
                this.f9018r |= 1;
            }
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public p build() {
            p pVarO = o();
            if (pVarO.d()) {
                return pVarO;
            }
            throw Sb.a.AbstractC0236a.i(pVarO);
        }

        public p o() {
            p pVar = new p(this);
            if ((this.f9018r & 1) == 1) {
                this.f9019s = Collections.unmodifiableList(this.f9019s);
                this.f9018r &= -2;
            }
            pVar.f9015s = this.f9019s;
            return pVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b k(p pVar) {
            if (pVar == p.u()) {
                return this;
            }
            if (!pVar.f9015s.isEmpty()) {
                if (this.f9019s.isEmpty()) {
                    this.f9019s = pVar.f9015s;
                    this.f9018r &= -2;
                } else {
                    r();
                    this.f9019s.addAll(pVar.f9015s);
                }
            }
            l(j().b(pVar.f9014r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            p pVar = null;
            try {
                try {
                    p pVar2 = (p) p.f9013w.c(eVar, gVar);
                    if (pVar2 != null) {
                        k(pVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    p pVar3 = (p) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        pVar = pVar3;
                        if (pVar != null) {
                            k(pVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (pVar != null) {
                    k(pVar);
                }
                throw th;
            }
        }

        private void t() {
        }
    }
}
