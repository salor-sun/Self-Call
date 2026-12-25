package Ob;

import Lb.m;
import Lb.o;
import Lb.t;
import Sb.f;
import Sb.g;
import Sb.i;
import Sb.j;
import Sb.k;
import Sb.p;
import Sb.q;
import Sb.r;
import Sb.y;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i.f f12403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i.f f12404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i.f f12405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i.f f12406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i.f f12407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i.f f12408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i.f f12409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i.f f12410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i.f f12411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i.f f12412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i.f f12413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i.f f12414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i.f f12415m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i.f f12416n;

    public static final class e extends i implements q {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final e f12456x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static r f12457y = new C0180a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Sb.d f12458r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f12459s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f12460t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f12461u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private byte f12462v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f12463w;

        /* JADX INFO: renamed from: Ob.a$e$a, reason: collision with other inner class name */
        static class C0180a extends Sb.b {
            C0180a() {
            }

            @Override // Sb.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public e c(Sb.e eVar, g gVar) {
                return new e(eVar, gVar);
            }
        }

        static {
            e eVar = new e(true);
            f12456x = eVar;
            eVar.z();
        }

        public static b A() {
            return b.q();
        }

        public static b B(e eVar) {
            return A().k(eVar);
        }

        public static e D(InputStream inputStream, g gVar) {
            return (e) f12457y.b(inputStream, gVar);
        }

        public static e w() {
            return f12456x;
        }

        private void z() {
            List list = Collections.EMPTY_LIST;
            this.f12459s = list;
            this.f12460t = list;
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b g() {
            return A();
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b c() {
            return B(this);
        }

        @Override // Sb.q
        public final boolean d() {
            byte b10 = this.f12462v;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f12462v = (byte) 1;
            return true;
        }

        @Override // Sb.p
        public void e(f fVar) throws IOException {
            f();
            for (int i10 = 0; i10 < this.f12459s.size(); i10++) {
                fVar.c0(1, (p) this.f12459s.get(i10));
            }
            if (x().size() > 0) {
                fVar.n0(42);
                fVar.n0(this.f12461u);
            }
            for (int i11 = 0; i11 < this.f12460t.size(); i11++) {
                fVar.a0(((Integer) this.f12460t.get(i11)).intValue());
            }
            fVar.h0(this.f12458r);
        }

        @Override // Sb.p
        public int f() {
            int i10 = this.f12463w;
            if (i10 != -1) {
                return i10;
            }
            int iR = 0;
            for (int i11 = 0; i11 < this.f12459s.size(); i11++) {
                iR += f.r(1, (p) this.f12459s.get(i11));
            }
            int iP = 0;
            for (int i12 = 0; i12 < this.f12460t.size(); i12++) {
                iP += f.p(((Integer) this.f12460t.get(i12)).intValue());
            }
            int iP2 = iR + iP;
            if (!x().isEmpty()) {
                iP2 = iP2 + 1 + f.p(iP);
            }
            this.f12461u = iP;
            int size = iP2 + this.f12458r.size();
            this.f12463w = size;
            return size;
        }

        public List x() {
            return this.f12460t;
        }

        public List y() {
            return this.f12459s;
        }

        public static final class c extends i implements q {

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            private static final c f12467D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            public static r f12468E = new C0181a();

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            private int f12469A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            private byte f12470B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            private int f12471C;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private final Sb.d f12472r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f12473s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private int f12474t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f12475u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private Object f12476v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private EnumC0182c f12477w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private List f12478x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private int f12479y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private List f12480z;

            /* JADX INFO: renamed from: Ob.a$e$c$a, reason: collision with other inner class name */
            static class C0181a extends Sb.b {
                C0181a() {
                }

                @Override // Sb.r
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public c c(Sb.e eVar, g gVar) {
                    return new c(eVar, gVar);
                }
            }

            /* JADX INFO: renamed from: Ob.a$e$c$c, reason: collision with other inner class name */
            public enum EnumC0182c implements j.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);


                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private static j.b f12491u = new C0183a();

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private final int f12493q;

                /* JADX INFO: renamed from: Ob.a$e$c$c$a, reason: collision with other inner class name */
                static class C0183a implements j.b {
                    C0183a() {
                    }

                    @Override // Sb.j.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC0182c a(int i10) {
                        return EnumC0182c.a(i10);
                    }
                }

                EnumC0182c(int i10, int i11) {
                    this.f12493q = i11;
                }

                public static EnumC0182c a(int i10) {
                    if (i10 == 0) {
                        return NONE;
                    }
                    if (i10 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // Sb.j.a
                public final int b() {
                    return this.f12493q;
                }
            }

            static {
                c cVar = new c(true);
                f12467D = cVar;
                cVar.Q();
            }

            public static c C() {
                return f12467D;
            }

            private void Q() {
                this.f12474t = 1;
                this.f12475u = 0;
                this.f12476v = "";
                this.f12477w = EnumC0182c.NONE;
                List list = Collections.EMPTY_LIST;
                this.f12478x = list;
                this.f12480z = list;
            }

            public static b R() {
                return b.q();
            }

            public static b S(c cVar) {
                return R().k(cVar);
            }

            public EnumC0182c D() {
                return this.f12477w;
            }

            public int E() {
                return this.f12475u;
            }

            public int F() {
                return this.f12474t;
            }

            public int G() {
                return this.f12480z.size();
            }

            public List H() {
                return this.f12480z;
            }

            public String I() {
                Object obj = this.f12476v;
                if (obj instanceof String) {
                    return (String) obj;
                }
                Sb.d dVar = (Sb.d) obj;
                String strG = dVar.G();
                if (dVar.x()) {
                    this.f12476v = strG;
                }
                return strG;
            }

            public Sb.d J() {
                Object obj = this.f12476v;
                if (!(obj instanceof String)) {
                    return (Sb.d) obj;
                }
                Sb.d dVarO = Sb.d.o((String) obj);
                this.f12476v = dVarO;
                return dVarO;
            }

            public int K() {
                return this.f12478x.size();
            }

            public List L() {
                return this.f12478x;
            }

            public boolean M() {
                return (this.f12473s & 8) == 8;
            }

            public boolean N() {
                return (this.f12473s & 2) == 2;
            }

            public boolean O() {
                return (this.f12473s & 1) == 1;
            }

            public boolean P() {
                return (this.f12473s & 4) == 4;
            }

            @Override // Sb.p
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public b g() {
                return R();
            }

            @Override // Sb.p
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b c() {
                return S(this);
            }

            @Override // Sb.q
            public final boolean d() {
                byte b10 = this.f12470B;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f12470B = (byte) 1;
                return true;
            }

            @Override // Sb.p
            public void e(f fVar) throws IOException {
                f();
                if ((this.f12473s & 1) == 1) {
                    fVar.Z(1, this.f12474t);
                }
                if ((this.f12473s & 2) == 2) {
                    fVar.Z(2, this.f12475u);
                }
                if ((this.f12473s & 8) == 8) {
                    fVar.R(3, this.f12477w.b());
                }
                if (L().size() > 0) {
                    fVar.n0(34);
                    fVar.n0(this.f12479y);
                }
                for (int i10 = 0; i10 < this.f12478x.size(); i10++) {
                    fVar.a0(((Integer) this.f12478x.get(i10)).intValue());
                }
                if (H().size() > 0) {
                    fVar.n0(42);
                    fVar.n0(this.f12469A);
                }
                for (int i11 = 0; i11 < this.f12480z.size(); i11++) {
                    fVar.a0(((Integer) this.f12480z.get(i11)).intValue());
                }
                if ((this.f12473s & 4) == 4) {
                    fVar.N(6, J());
                }
                fVar.h0(this.f12472r);
            }

            @Override // Sb.p
            public int f() {
                int i10 = this.f12471C;
                if (i10 != -1) {
                    return i10;
                }
                int iO = (this.f12473s & 1) == 1 ? f.o(1, this.f12474t) : 0;
                if ((this.f12473s & 2) == 2) {
                    iO += f.o(2, this.f12475u);
                }
                if ((this.f12473s & 8) == 8) {
                    iO += f.h(3, this.f12477w.b());
                }
                int iP = 0;
                for (int i11 = 0; i11 < this.f12478x.size(); i11++) {
                    iP += f.p(((Integer) this.f12478x.get(i11)).intValue());
                }
                int iP2 = iO + iP;
                if (!L().isEmpty()) {
                    iP2 = iP2 + 1 + f.p(iP);
                }
                this.f12479y = iP;
                int iP3 = 0;
                for (int i12 = 0; i12 < this.f12480z.size(); i12++) {
                    iP3 += f.p(((Integer) this.f12480z.get(i12)).intValue());
                }
                int iD = iP2 + iP3;
                if (!H().isEmpty()) {
                    iD = iD + 1 + f.p(iP3);
                }
                this.f12469A = iP3;
                if ((this.f12473s & 4) == 4) {
                    iD += f.d(6, J());
                }
                int size = iD + this.f12472r.size();
                this.f12471C = size;
                return size;
            }

            private c(i.b bVar) {
                super(bVar);
                this.f12479y = -1;
                this.f12469A = -1;
                this.f12470B = (byte) -1;
                this.f12471C = -1;
                this.f12472r = bVar.j();
            }

            private c(boolean z10) {
                this.f12479y = -1;
                this.f12469A = -1;
                this.f12470B = (byte) -1;
                this.f12471C = -1;
                this.f12472r = Sb.d.f16273q;
            }

            private c(Sb.e eVar, g gVar) {
                this.f12479y = -1;
                this.f12469A = -1;
                this.f12470B = (byte) -1;
                this.f12471C = -1;
                Q();
                Sb.d.b bVarY = Sb.d.y();
                f fVarI = f.I(bVarY, 1);
                boolean z10 = false;
                int i10 = 0;
                while (!z10) {
                    try {
                        try {
                            int iJ = eVar.J();
                            if (iJ != 0) {
                                if (iJ == 8) {
                                    this.f12473s |= 1;
                                    this.f12474t = eVar.r();
                                } else if (iJ == 16) {
                                    this.f12473s |= 2;
                                    this.f12475u = eVar.r();
                                } else if (iJ == 24) {
                                    int iM = eVar.m();
                                    EnumC0182c enumC0182cA = EnumC0182c.a(iM);
                                    if (enumC0182cA == null) {
                                        fVarI.n0(iJ);
                                        fVarI.n0(iM);
                                    } else {
                                        this.f12473s |= 8;
                                        this.f12477w = enumC0182cA;
                                    }
                                } else if (iJ == 32) {
                                    if ((i10 & 16) != 16) {
                                        this.f12478x = new ArrayList();
                                        i10 |= 16;
                                    }
                                    this.f12478x.add(Integer.valueOf(eVar.r()));
                                } else if (iJ == 34) {
                                    int i11 = eVar.i(eVar.z());
                                    if ((i10 & 16) != 16 && eVar.e() > 0) {
                                        this.f12478x = new ArrayList();
                                        i10 |= 16;
                                    }
                                    while (eVar.e() > 0) {
                                        this.f12478x.add(Integer.valueOf(eVar.r()));
                                    }
                                    eVar.h(i11);
                                } else if (iJ == 40) {
                                    if ((i10 & 32) != 32) {
                                        this.f12480z = new ArrayList();
                                        i10 |= 32;
                                    }
                                    this.f12480z.add(Integer.valueOf(eVar.r()));
                                } else if (iJ == 42) {
                                    int i12 = eVar.i(eVar.z());
                                    if ((i10 & 32) != 32 && eVar.e() > 0) {
                                        this.f12480z = new ArrayList();
                                        i10 |= 32;
                                    }
                                    while (eVar.e() > 0) {
                                        this.f12480z.add(Integer.valueOf(eVar.r()));
                                    }
                                    eVar.h(i12);
                                } else if (iJ != 50) {
                                    if (!o(eVar, fVarI, gVar, iJ)) {
                                    }
                                } else {
                                    Sb.d dVarK = eVar.k();
                                    this.f12473s |= 4;
                                    this.f12476v = dVarK;
                                }
                            }
                            z10 = true;
                        } catch (Throwable th) {
                            if ((i10 & 16) == 16) {
                                this.f12478x = Collections.unmodifiableList(this.f12478x);
                            }
                            if ((i10 & 32) == 32) {
                                this.f12480z = Collections.unmodifiableList(this.f12480z);
                            }
                            try {
                                fVarI.H();
                            } catch (IOException unused) {
                            } finally {
                                this.f12472r = bVarY.j();
                            }
                            l();
                            throw th;
                        }
                    } catch (k e10) {
                        throw e10.i(this);
                    } catch (IOException e11) {
                        throw new k(e11.getMessage()).i(this);
                    }
                }
                if ((i10 & 16) == 16) {
                    this.f12478x = Collections.unmodifiableList(this.f12478x);
                }
                if ((i10 & 32) == 32) {
                    this.f12480z = Collections.unmodifiableList(this.f12480z);
                }
                try {
                    fVarI.H();
                } catch (IOException unused2) {
                } finally {
                    this.f12472r = bVarY.j();
                }
                l();
            }

            public static final class b extends i.b implements q {

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                private int f12481r;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                private int f12483t;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                private List f12486w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                private List f12487x;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                private int f12482s = 1;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private Object f12484u = "";

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                private EnumC0182c f12485v = EnumC0182c.NONE;

                private b() {
                    List list = Collections.EMPTY_LIST;
                    this.f12486w = list;
                    this.f12487x = list;
                    u();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static b q() {
                    return new b();
                }

                private void r() {
                    if ((this.f12481r & 32) != 32) {
                        this.f12487x = new ArrayList(this.f12487x);
                        this.f12481r |= 32;
                    }
                }

                private void t() {
                    if ((this.f12481r & 16) != 16) {
                        this.f12486w = new ArrayList(this.f12486w);
                        this.f12481r |= 16;
                    }
                }

                public b A(int i10) {
                    this.f12481r |= 1;
                    this.f12482s = i10;
                    return this;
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
                    int i10 = this.f12481r;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f12474t = this.f12482s;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f12475u = this.f12483t;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f12476v = this.f12484u;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f12477w = this.f12485v;
                    if ((this.f12481r & 16) == 16) {
                        this.f12486w = Collections.unmodifiableList(this.f12486w);
                        this.f12481r &= -17;
                    }
                    cVar.f12478x = this.f12486w;
                    if ((this.f12481r & 32) == 32) {
                        this.f12487x = Collections.unmodifiableList(this.f12487x);
                        this.f12481r &= -33;
                    }
                    cVar.f12480z = this.f12487x;
                    cVar.f12473s = i11;
                    return cVar;
                }

                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public b clone() {
                    return q().k(o());
                }

                @Override // Sb.i.b
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public b k(c cVar) {
                    if (cVar == c.C()) {
                        return this;
                    }
                    if (cVar.O()) {
                        A(cVar.F());
                    }
                    if (cVar.N()) {
                        y(cVar.E());
                    }
                    if (cVar.P()) {
                        this.f12481r |= 4;
                        this.f12484u = cVar.f12476v;
                    }
                    if (cVar.M()) {
                        x(cVar.D());
                    }
                    if (!cVar.f12478x.isEmpty()) {
                        if (this.f12486w.isEmpty()) {
                            this.f12486w = cVar.f12478x;
                            this.f12481r &= -17;
                        } else {
                            t();
                            this.f12486w.addAll(cVar.f12478x);
                        }
                    }
                    if (!cVar.f12480z.isEmpty()) {
                        if (this.f12487x.isEmpty()) {
                            this.f12487x = cVar.f12480z;
                            this.f12481r &= -33;
                        } else {
                            r();
                            this.f12487x.addAll(cVar.f12480z);
                        }
                    }
                    l(j().b(cVar.f12472r));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // Sb.p.a
                /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
                public b s(Sb.e eVar, g gVar) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVar2 = (c) c.f12468E.c(eVar, gVar);
                            if (cVar2 != null) {
                                k(cVar2);
                            }
                            return this;
                        } catch (k e10) {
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

                public b x(EnumC0182c enumC0182c) {
                    enumC0182c.getClass();
                    this.f12481r |= 8;
                    this.f12485v = enumC0182c;
                    return this;
                }

                public b y(int i10) {
                    this.f12481r |= 2;
                    this.f12483t = i10;
                    return this;
                }

                private void u() {
                }
            }
        }

        private e(i.b bVar) {
            super(bVar);
            this.f12461u = -1;
            this.f12462v = (byte) -1;
            this.f12463w = -1;
            this.f12458r = bVar.j();
        }

        private e(boolean z10) {
            this.f12461u = -1;
            this.f12462v = (byte) -1;
            this.f12463w = -1;
            this.f12458r = Sb.d.f16273q;
        }

        private e(Sb.e eVar, g gVar) {
            this.f12461u = -1;
            this.f12462v = (byte) -1;
            this.f12463w = -1;
            z();
            Sb.d.b bVarY = Sb.d.y();
            f fVarI = f.I(bVarY, 1);
            boolean z10 = false;
            int i10 = 0;
            while (!z10) {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 10) {
                                if ((i10 & 1) != 1) {
                                    this.f12459s = new ArrayList();
                                    i10 |= 1;
                                }
                                this.f12459s.add(eVar.t(c.f12468E, gVar));
                            } else if (iJ == 40) {
                                if ((i10 & 2) != 2) {
                                    this.f12460t = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f12460t.add(Integer.valueOf(eVar.r()));
                            } else if (iJ != 42) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                int i11 = eVar.i(eVar.z());
                                if ((i10 & 2) != 2 && eVar.e() > 0) {
                                    this.f12460t = new ArrayList();
                                    i10 |= 2;
                                }
                                while (eVar.e() > 0) {
                                    this.f12460t.add(Integer.valueOf(eVar.r()));
                                }
                                eVar.h(i11);
                            }
                        }
                        z10 = true;
                    } catch (k e10) {
                        throw e10.i(this);
                    } catch (IOException e11) {
                        throw new k(e11.getMessage()).i(this);
                    }
                } catch (Throwable th) {
                    if ((i10 & 1) == 1) {
                        this.f12459s = Collections.unmodifiableList(this.f12459s);
                    }
                    if ((i10 & 2) == 2) {
                        this.f12460t = Collections.unmodifiableList(this.f12460t);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f12458r = bVarY.j();
                    }
                    l();
                    throw th;
                }
            }
            if ((i10 & 1) == 1) {
                this.f12459s = Collections.unmodifiableList(this.f12459s);
            }
            if ((i10 & 2) == 2) {
                this.f12460t = Collections.unmodifiableList(this.f12460t);
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f12458r = bVarY.j();
            }
            l();
        }

        public static final class b extends i.b implements q {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f12464r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private List f12465s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private List f12466t;

            private b() {
                List list = Collections.EMPTY_LIST;
                this.f12465s = list;
                this.f12466t = list;
                u();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b q() {
                return new b();
            }

            private void r() {
                if ((this.f12464r & 2) != 2) {
                    this.f12466t = new ArrayList(this.f12466t);
                    this.f12464r |= 2;
                }
            }

            private void t() {
                if ((this.f12464r & 1) != 1) {
                    this.f12465s = new ArrayList(this.f12465s);
                    this.f12464r |= 1;
                }
            }

            @Override // Sb.p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public e build() {
                e eVarO = o();
                if (eVarO.d()) {
                    return eVarO;
                }
                throw Sb.a.AbstractC0236a.i(eVarO);
            }

            public e o() {
                e eVar = new e(this);
                if ((this.f12464r & 1) == 1) {
                    this.f12465s = Collections.unmodifiableList(this.f12465s);
                    this.f12464r &= -2;
                }
                eVar.f12459s = this.f12465s;
                if ((this.f12464r & 2) == 2) {
                    this.f12466t = Collections.unmodifiableList(this.f12466t);
                    this.f12464r &= -3;
                }
                eVar.f12460t = this.f12466t;
                return eVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b clone() {
                return q().k(o());
            }

            @Override // Sb.i.b
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b k(e eVar) {
                if (eVar == e.w()) {
                    return this;
                }
                if (!eVar.f12459s.isEmpty()) {
                    if (this.f12465s.isEmpty()) {
                        this.f12465s = eVar.f12459s;
                        this.f12464r &= -2;
                    } else {
                        t();
                        this.f12465s.addAll(eVar.f12459s);
                    }
                }
                if (!eVar.f12460t.isEmpty()) {
                    if (this.f12466t.isEmpty()) {
                        this.f12466t = eVar.f12460t;
                        this.f12464r &= -3;
                    } else {
                        r();
                        this.f12466t.addAll(eVar.f12460t);
                    }
                }
                l(j().b(eVar.f12458r));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // Sb.p.a
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public b s(Sb.e eVar, g gVar) throws Throwable {
                e eVar2 = null;
                try {
                    try {
                        e eVar3 = (e) e.f12457y.c(eVar, gVar);
                        if (eVar3 != null) {
                            k(eVar3);
                        }
                        return this;
                    } catch (k e10) {
                        e eVar4 = (e) e10.a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            eVar2 = eVar4;
                            if (eVar2 != null) {
                                k(eVar2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (eVar2 != null) {
                        k(eVar2);
                    }
                    throw th;
                }
            }

            private void u() {
            }
        }
    }

    static {
        Lb.e eVarL = Lb.e.L();
        c cVarV = c.v();
        c cVarV2 = c.v();
        y.b bVar = y.b.f16381C;
        f12403a = i.n(eVarL, cVarV, cVarV2, null, 100, bVar, c.class);
        f12404b = i.n(Lb.j.e0(), c.v(), c.v(), null, 100, bVar, c.class);
        Lb.j jVarE0 = Lb.j.e0();
        y.b bVar2 = y.b.f16394w;
        f12405c = i.n(jVarE0, 0, null, null, 101, bVar2, Integer.class);
        f12406d = i.n(o.c0(), d.y(), d.y(), null, 100, bVar, d.class);
        f12407e = i.n(o.c0(), 0, null, null, 101, bVar2, Integer.class);
        f12408f = i.m(Lb.r.X(), Lb.b.z(), null, 100, bVar, false, Lb.b.class);
        f12409g = i.n(Lb.r.X(), Boolean.FALSE, null, null, 101, y.b.f16397z, Boolean.class);
        f12410h = i.m(t.K(), Lb.b.z(), null, 100, bVar, false, Lb.b.class);
        f12411i = i.n(Lb.c.C0(), 0, null, null, 101, bVar2, Integer.class);
        f12412j = i.m(Lb.c.C0(), o.c0(), null, 102, bVar, false, o.class);
        f12413k = i.n(Lb.c.C0(), 0, null, null, 103, bVar2, Integer.class);
        f12414l = i.n(Lb.c.C0(), 0, null, null, 104, bVar2, Integer.class);
        f12415m = i.n(m.K(), 0, null, null, 101, bVar2, Integer.class);
        f12416n = i.m(m.K(), o.c0(), null, 102, bVar, false, o.class);
    }

    public static void a(g gVar) {
        gVar.a(f12403a);
        gVar.a(f12404b);
        gVar.a(f12405c);
        gVar.a(f12406d);
        gVar.a(f12407e);
        gVar.a(f12408f);
        gVar.a(f12409g);
        gVar.a(f12410h);
        gVar.a(f12411i);
        gVar.a(f12412j);
        gVar.a(f12413k);
        gVar.a(f12414l);
        gVar.a(f12415m);
        gVar.a(f12416n);
    }

    public static final class b extends i implements q {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final b f12417x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static r f12418y = new C0176a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Sb.d f12419r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f12420s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f12421t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f12422u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private byte f12423v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f12424w;

        /* JADX INFO: renamed from: Ob.a$b$a, reason: collision with other inner class name */
        static class C0176a extends Sb.b {
            C0176a() {
            }

            @Override // Sb.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public b c(Sb.e eVar, g gVar) {
                return new b(eVar, gVar);
            }
        }

        static {
            b bVar = new b(true);
            f12417x = bVar;
            bVar.A();
        }

        private void A() {
            this.f12421t = 0;
            this.f12422u = 0;
        }

        public static C0177b B() {
            return C0177b.q();
        }

        public static C0177b C(b bVar) {
            return B().k(bVar);
        }

        public static b v() {
            return f12417x;
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C0177b g() {
            return B();
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C0177b c() {
            return C(this);
        }

        @Override // Sb.q
        public final boolean d() {
            byte b10 = this.f12423v;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f12423v = (byte) 1;
            return true;
        }

        @Override // Sb.p
        public void e(f fVar) throws IOException {
            f();
            if ((this.f12420s & 1) == 1) {
                fVar.Z(1, this.f12421t);
            }
            if ((this.f12420s & 2) == 2) {
                fVar.Z(2, this.f12422u);
            }
            fVar.h0(this.f12419r);
        }

        @Override // Sb.p
        public int f() {
            int i10 = this.f12424w;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f12420s & 1) == 1 ? f.o(1, this.f12421t) : 0;
            if ((this.f12420s & 2) == 2) {
                iO += f.o(2, this.f12422u);
            }
            int size = iO + this.f12419r.size();
            this.f12424w = size;
            return size;
        }

        public int w() {
            return this.f12422u;
        }

        public int x() {
            return this.f12421t;
        }

        public boolean y() {
            return (this.f12420s & 2) == 2;
        }

        public boolean z() {
            return (this.f12420s & 1) == 1;
        }

        private b(i.b bVar) {
            super(bVar);
            this.f12423v = (byte) -1;
            this.f12424w = -1;
            this.f12419r = bVar.j();
        }

        private b(boolean z10) {
            this.f12423v = (byte) -1;
            this.f12424w = -1;
            this.f12419r = Sb.d.f16273q;
        }

        private b(Sb.e eVar, g gVar) {
            this.f12423v = (byte) -1;
            this.f12424w = -1;
            A();
            Sb.d.b bVarY = Sb.d.y();
            f fVarI = f.I(bVarY, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 8) {
                                this.f12420s |= 1;
                                this.f12421t = eVar.r();
                            } else if (iJ != 16) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                this.f12420s |= 2;
                                this.f12422u = eVar.r();
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f12419r = bVarY.j();
                        }
                        l();
                        throw th;
                    }
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f12419r = bVarY.j();
            }
            l();
        }

        /* JADX INFO: renamed from: Ob.a$b$b, reason: collision with other inner class name */
        public static final class C0177b extends i.b implements q {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f12425r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f12426s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private int f12427t;

            private C0177b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0177b q() {
                return new C0177b();
            }

            @Override // Sb.p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarO = o();
                if (bVarO.d()) {
                    return bVarO;
                }
                throw Sb.a.AbstractC0236a.i(bVarO);
            }

            public b o() {
                b bVar = new b(this);
                int i10 = this.f12425r;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f12421t = this.f12426s;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f12422u = this.f12427t;
                bVar.f12420s = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C0177b clone() {
                return q().k(o());
            }

            @Override // Sb.i.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C0177b k(b bVar) {
                if (bVar == b.v()) {
                    return this;
                }
                if (bVar.z()) {
                    w(bVar.x());
                }
                if (bVar.y()) {
                    v(bVar.w());
                }
                l(j().b(bVar.f12419r));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // Sb.p.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C0177b s(Sb.e eVar, g gVar) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVar2 = (b) b.f12418y.c(eVar, gVar);
                        if (bVar2 != null) {
                            k(bVar2);
                        }
                        return this;
                    } catch (k e10) {
                        b bVar3 = (b) e10.a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            bVar = bVar3;
                            if (bVar != null) {
                                k(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bVar != null) {
                        k(bVar);
                    }
                    throw th;
                }
            }

            public C0177b v(int i10) {
                this.f12425r |= 2;
                this.f12427t = i10;
                return this;
            }

            public C0177b w(int i10) {
                this.f12425r |= 1;
                this.f12426s = i10;
                return this;
            }

            private void r() {
            }
        }
    }

    public static final class c extends i implements q {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final c f12428x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static r f12429y = new C0178a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Sb.d f12430r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f12431s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f12432t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f12433u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private byte f12434v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f12435w;

        /* JADX INFO: renamed from: Ob.a$c$a, reason: collision with other inner class name */
        static class C0178a extends Sb.b {
            C0178a() {
            }

            @Override // Sb.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public c c(Sb.e eVar, g gVar) {
                return new c(eVar, gVar);
            }
        }

        static {
            c cVar = new c(true);
            f12428x = cVar;
            cVar.A();
        }

        private void A() {
            this.f12432t = 0;
            this.f12433u = 0;
        }

        public static b B() {
            return b.q();
        }

        public static b C(c cVar) {
            return B().k(cVar);
        }

        public static c v() {
            return f12428x;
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
            byte b10 = this.f12434v;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f12434v = (byte) 1;
            return true;
        }

        @Override // Sb.p
        public void e(f fVar) throws IOException {
            f();
            if ((this.f12431s & 1) == 1) {
                fVar.Z(1, this.f12432t);
            }
            if ((this.f12431s & 2) == 2) {
                fVar.Z(2, this.f12433u);
            }
            fVar.h0(this.f12430r);
        }

        @Override // Sb.p
        public int f() {
            int i10 = this.f12435w;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f12431s & 1) == 1 ? f.o(1, this.f12432t) : 0;
            if ((this.f12431s & 2) == 2) {
                iO += f.o(2, this.f12433u);
            }
            int size = iO + this.f12430r.size();
            this.f12435w = size;
            return size;
        }

        public int w() {
            return this.f12433u;
        }

        public int x() {
            return this.f12432t;
        }

        public boolean y() {
            return (this.f12431s & 2) == 2;
        }

        public boolean z() {
            return (this.f12431s & 1) == 1;
        }

        private c(i.b bVar) {
            super(bVar);
            this.f12434v = (byte) -1;
            this.f12435w = -1;
            this.f12430r = bVar.j();
        }

        private c(boolean z10) {
            this.f12434v = (byte) -1;
            this.f12435w = -1;
            this.f12430r = Sb.d.f16273q;
        }

        private c(Sb.e eVar, g gVar) {
            this.f12434v = (byte) -1;
            this.f12435w = -1;
            A();
            Sb.d.b bVarY = Sb.d.y();
            f fVarI = f.I(bVarY, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 8) {
                                this.f12431s |= 1;
                                this.f12432t = eVar.r();
                            } else if (iJ != 16) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                this.f12431s |= 2;
                                this.f12433u = eVar.r();
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f12430r = bVarY.j();
                        }
                        l();
                        throw th;
                    }
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f12430r = bVarY.j();
            }
            l();
        }

        public static final class b extends i.b implements q {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f12436r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f12437s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private int f12438t;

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
                int i10 = this.f12436r;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f12432t = this.f12437s;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f12433u = this.f12438t;
                cVar.f12431s = i11;
                return cVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b clone() {
                return q().k(o());
            }

            @Override // Sb.i.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b k(c cVar) {
                if (cVar == c.v()) {
                    return this;
                }
                if (cVar.z()) {
                    w(cVar.x());
                }
                if (cVar.y()) {
                    v(cVar.w());
                }
                l(j().b(cVar.f12430r));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // Sb.p.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b s(Sb.e eVar, g gVar) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVar2 = (c) c.f12429y.c(eVar, gVar);
                        if (cVar2 != null) {
                            k(cVar2);
                        }
                        return this;
                    } catch (k e10) {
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

            public b v(int i10) {
                this.f12436r |= 2;
                this.f12438t = i10;
                return this;
            }

            public b w(int i10) {
                this.f12436r |= 1;
                this.f12437s = i10;
                return this;
            }

            private void r() {
            }
        }
    }

    public static final class d extends i implements q {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final d f12439A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static r f12440B = new C0179a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Sb.d f12441r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f12442s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private b f12443t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private c f12444u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private c f12445v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private c f12446w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private c f12447x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private byte f12448y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f12449z;

        /* JADX INFO: renamed from: Ob.a$d$a, reason: collision with other inner class name */
        static class C0179a extends Sb.b {
            C0179a() {
            }

            @Override // Sb.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public d c(Sb.e eVar, g gVar) {
                return new d(eVar, gVar);
            }
        }

        static {
            d dVar = new d(true);
            f12439A = dVar;
            dVar.J();
        }

        private void J() {
            this.f12443t = b.v();
            this.f12444u = c.v();
            this.f12445v = c.v();
            this.f12446w = c.v();
            this.f12447x = c.v();
        }

        public static b K() {
            return b.q();
        }

        public static b L(d dVar) {
            return K().k(dVar);
        }

        public static d y() {
            return f12439A;
        }

        public b A() {
            return this.f12443t;
        }

        public c B() {
            return this.f12445v;
        }

        public c C() {
            return this.f12446w;
        }

        public c D() {
            return this.f12444u;
        }

        public boolean E() {
            return (this.f12442s & 16) == 16;
        }

        public boolean F() {
            return (this.f12442s & 1) == 1;
        }

        public boolean G() {
            return (this.f12442s & 4) == 4;
        }

        public boolean H() {
            return (this.f12442s & 8) == 8;
        }

        public boolean I() {
            return (this.f12442s & 2) == 2;
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public b g() {
            return K();
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public b c() {
            return L(this);
        }

        @Override // Sb.q
        public final boolean d() {
            byte b10 = this.f12448y;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f12448y = (byte) 1;
            return true;
        }

        @Override // Sb.p
        public void e(f fVar) throws IOException {
            f();
            if ((this.f12442s & 1) == 1) {
                fVar.c0(1, this.f12443t);
            }
            if ((this.f12442s & 2) == 2) {
                fVar.c0(2, this.f12444u);
            }
            if ((this.f12442s & 4) == 4) {
                fVar.c0(3, this.f12445v);
            }
            if ((this.f12442s & 8) == 8) {
                fVar.c0(4, this.f12446w);
            }
            if ((this.f12442s & 16) == 16) {
                fVar.c0(5, this.f12447x);
            }
            fVar.h0(this.f12441r);
        }

        @Override // Sb.p
        public int f() {
            int i10 = this.f12449z;
            if (i10 != -1) {
                return i10;
            }
            int iR = (this.f12442s & 1) == 1 ? f.r(1, this.f12443t) : 0;
            if ((this.f12442s & 2) == 2) {
                iR += f.r(2, this.f12444u);
            }
            if ((this.f12442s & 4) == 4) {
                iR += f.r(3, this.f12445v);
            }
            if ((this.f12442s & 8) == 8) {
                iR += f.r(4, this.f12446w);
            }
            if ((this.f12442s & 16) == 16) {
                iR += f.r(5, this.f12447x);
            }
            int size = iR + this.f12441r.size();
            this.f12449z = size;
            return size;
        }

        public c z() {
            return this.f12447x;
        }

        private d(i.b bVar) {
            super(bVar);
            this.f12448y = (byte) -1;
            this.f12449z = -1;
            this.f12441r = bVar.j();
        }

        private d(boolean z10) {
            this.f12448y = (byte) -1;
            this.f12449z = -1;
            this.f12441r = Sb.d.f16273q;
        }

        private d(Sb.e eVar, g gVar) {
            this.f12448y = (byte) -1;
            this.f12449z = -1;
            J();
            Sb.d.b bVarY = Sb.d.y();
            f fVarI = f.I(bVarY, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 10) {
                                b.C0177b c0177bC = (this.f12442s & 1) == 1 ? this.f12443t.c() : null;
                                b bVar = (b) eVar.t(b.f12418y, gVar);
                                this.f12443t = bVar;
                                if (c0177bC != null) {
                                    c0177bC.k(bVar);
                                    this.f12443t = c0177bC.o();
                                }
                                this.f12442s |= 1;
                            } else if (iJ == 18) {
                                c.b bVarC = (this.f12442s & 2) == 2 ? this.f12444u.c() : null;
                                c cVar = (c) eVar.t(c.f12429y, gVar);
                                this.f12444u = cVar;
                                if (bVarC != null) {
                                    bVarC.k(cVar);
                                    this.f12444u = bVarC.o();
                                }
                                this.f12442s |= 2;
                            } else if (iJ == 26) {
                                c.b bVarC2 = (this.f12442s & 4) == 4 ? this.f12445v.c() : null;
                                c cVar2 = (c) eVar.t(c.f12429y, gVar);
                                this.f12445v = cVar2;
                                if (bVarC2 != null) {
                                    bVarC2.k(cVar2);
                                    this.f12445v = bVarC2.o();
                                }
                                this.f12442s |= 4;
                            } else if (iJ == 34) {
                                c.b bVarC3 = (this.f12442s & 8) == 8 ? this.f12446w.c() : null;
                                c cVar3 = (c) eVar.t(c.f12429y, gVar);
                                this.f12446w = cVar3;
                                if (bVarC3 != null) {
                                    bVarC3.k(cVar3);
                                    this.f12446w = bVarC3.o();
                                }
                                this.f12442s |= 8;
                            } else if (iJ != 42) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                c.b bVarC4 = (this.f12442s & 16) == 16 ? this.f12447x.c() : null;
                                c cVar4 = (c) eVar.t(c.f12429y, gVar);
                                this.f12447x = cVar4;
                                if (bVarC4 != null) {
                                    bVarC4.k(cVar4);
                                    this.f12447x = bVarC4.o();
                                }
                                this.f12442s |= 16;
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f12441r = bVarY.j();
                        }
                        l();
                        throw th;
                    }
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f12441r = bVarY.j();
            }
            l();
        }

        public static final class b extends i.b implements q {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f12450r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private b f12451s = b.v();

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private c f12452t = c.v();

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private c f12453u = c.v();

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private c f12454v = c.v();

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private c f12455w = c.v();

            private b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b q() {
                return new b();
            }

            public b A(c cVar) {
                if ((this.f12450r & 2) != 2 || this.f12452t == c.v()) {
                    this.f12452t = cVar;
                } else {
                    this.f12452t = c.C(this.f12452t).k(cVar).o();
                }
                this.f12450r |= 2;
                return this;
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
                int i10 = this.f12450r;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                dVar.f12443t = this.f12451s;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                dVar.f12444u = this.f12452t;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                dVar.f12445v = this.f12453u;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                dVar.f12446w = this.f12454v;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                dVar.f12447x = this.f12455w;
                dVar.f12442s = i11;
                return dVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b clone() {
                return q().k(o());
            }

            public b t(c cVar) {
                if ((this.f12450r & 16) != 16 || this.f12455w == c.v()) {
                    this.f12455w = cVar;
                } else {
                    this.f12455w = c.C(this.f12455w).k(cVar).o();
                }
                this.f12450r |= 16;
                return this;
            }

            public b u(b bVar) {
                if ((this.f12450r & 1) != 1 || this.f12451s == b.v()) {
                    this.f12451s = bVar;
                } else {
                    this.f12451s = b.C(this.f12451s).k(bVar).o();
                }
                this.f12450r |= 1;
                return this;
            }

            @Override // Sb.i.b
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b k(d dVar) {
                if (dVar == d.y()) {
                    return this;
                }
                if (dVar.F()) {
                    u(dVar.A());
                }
                if (dVar.I()) {
                    A(dVar.D());
                }
                if (dVar.G()) {
                    x(dVar.B());
                }
                if (dVar.H()) {
                    y(dVar.C());
                }
                if (dVar.E()) {
                    t(dVar.z());
                }
                l(j().b(dVar.f12441r));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // Sb.p.a
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public b s(Sb.e eVar, g gVar) throws Throwable {
                d dVar = null;
                try {
                    try {
                        d dVar2 = (d) d.f12440B.c(eVar, gVar);
                        if (dVar2 != null) {
                            k(dVar2);
                        }
                        return this;
                    } catch (k e10) {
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

            public b x(c cVar) {
                if ((this.f12450r & 4) != 4 || this.f12453u == c.v()) {
                    this.f12453u = cVar;
                } else {
                    this.f12453u = c.C(this.f12453u).k(cVar).o();
                }
                this.f12450r |= 4;
                return this;
            }

            public b y(c cVar) {
                if ((this.f12450r & 8) != 8 || this.f12454v == c.v()) {
                    this.f12454v = cVar;
                } else {
                    this.f12454v = c.C(this.f12454v).k(cVar).o();
                }
                this.f12450r |= 8;
                return this;
            }

            private void r() {
            }
        }
    }
}
