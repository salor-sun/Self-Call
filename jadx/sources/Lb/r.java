package Lb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final r f9047K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static Sb.r f9048L = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f9049A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f9050B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f9051C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private r f9052D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f9053E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private r f9054F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f9055G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f9056H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private byte f9057I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f9058J;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f9059s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9060t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f9061u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f9062v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9063w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r f9064x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f9065y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f9066z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public r c(Sb.e eVar, Sb.g gVar) {
            return new r(eVar, gVar);
        }
    }

    static {
        r rVar = new r(true);
        f9047K = rVar;
        rVar.w0();
    }

    public static r X() {
        return f9047K;
    }

    private void w0() {
        this.f9061u = Collections.EMPTY_LIST;
        this.f9062v = false;
        this.f9063w = 0;
        this.f9064x = X();
        this.f9065y = 0;
        this.f9066z = 0;
        this.f9049A = 0;
        this.f9050B = 0;
        this.f9051C = 0;
        this.f9052D = X();
        this.f9053E = 0;
        this.f9054F = X();
        this.f9055G = 0;
        this.f9056H = 0;
    }

    public static c x0() {
        return c.v();
    }

    public static c y0(r rVar) {
        return x0().k(rVar);
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public c c() {
        return y0(this);
    }

    public r R() {
        return this.f9054F;
    }

    public int S() {
        return this.f9055G;
    }

    public b T(int i10) {
        return (b) this.f9061u.get(i10);
    }

    public int U() {
        return this.f9061u.size();
    }

    public List V() {
        return this.f9061u;
    }

    public int W() {
        return this.f9066z;
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public r h() {
        return f9047K;
    }

    public int Z() {
        return this.f9056H;
    }

    public int a0() {
        return this.f9063w;
    }

    public r b0() {
        return this.f9064x;
    }

    public int c0() {
        return this.f9065y;
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f9057I;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < U(); i10++) {
            if (!T(i10).d()) {
                this.f9057I = (byte) 0;
                return false;
            }
        }
        if (o0() && !b0().d()) {
            this.f9057I = (byte) 0;
            return false;
        }
        if (r0() && !e0().d()) {
            this.f9057I = (byte) 0;
            return false;
        }
        if (j0() && !R().d()) {
            this.f9057I = (byte) 0;
            return false;
        }
        if (r()) {
            this.f9057I = (byte) 1;
            return true;
        }
        this.f9057I = (byte) 0;
        return false;
    }

    public boolean d0() {
        return this.f9062v;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f9060t & 4096) == 4096) {
            fVar.Z(1, this.f9056H);
        }
        for (int i10 = 0; i10 < this.f9061u.size(); i10++) {
            fVar.c0(2, (Sb.p) this.f9061u.get(i10));
        }
        if ((this.f9060t & 1) == 1) {
            fVar.K(3, this.f9062v);
        }
        if ((this.f9060t & 2) == 2) {
            fVar.Z(4, this.f9063w);
        }
        if ((this.f9060t & 4) == 4) {
            fVar.c0(5, this.f9064x);
        }
        if ((this.f9060t & 16) == 16) {
            fVar.Z(6, this.f9066z);
        }
        if ((this.f9060t & 32) == 32) {
            fVar.Z(7, this.f9049A);
        }
        if ((this.f9060t & 8) == 8) {
            fVar.Z(8, this.f9065y);
        }
        if ((this.f9060t & 64) == 64) {
            fVar.Z(9, this.f9050B);
        }
        if ((this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            fVar.c0(10, this.f9052D);
        }
        if ((this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
            fVar.Z(11, this.f9053E);
        }
        if ((this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            fVar.Z(12, this.f9051C);
        }
        if ((this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            fVar.c0(13, this.f9054F);
        }
        if ((this.f9060t & 2048) == 2048) {
            fVar.Z(14, this.f9055G);
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f9059s);
    }

    public r e0() {
        return this.f9052D;
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9058J;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f9060t & 4096) == 4096 ? Sb.f.o(1, this.f9056H) : 0;
        for (int i11 = 0; i11 < this.f9061u.size(); i11++) {
            iO += Sb.f.r(2, (Sb.p) this.f9061u.get(i11));
        }
        if ((this.f9060t & 1) == 1) {
            iO += Sb.f.a(3, this.f9062v);
        }
        if ((this.f9060t & 2) == 2) {
            iO += Sb.f.o(4, this.f9063w);
        }
        if ((this.f9060t & 4) == 4) {
            iO += Sb.f.r(5, this.f9064x);
        }
        if ((this.f9060t & 16) == 16) {
            iO += Sb.f.o(6, this.f9066z);
        }
        if ((this.f9060t & 32) == 32) {
            iO += Sb.f.o(7, this.f9049A);
        }
        if ((this.f9060t & 8) == 8) {
            iO += Sb.f.o(8, this.f9065y);
        }
        if ((this.f9060t & 64) == 64) {
            iO += Sb.f.o(9, this.f9050B);
        }
        if ((this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            iO += Sb.f.r(10, this.f9052D);
        }
        if ((this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
            iO += Sb.f.o(11, this.f9053E);
        }
        if ((this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            iO += Sb.f.o(12, this.f9051C);
        }
        if ((this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            iO += Sb.f.r(13, this.f9054F);
        }
        if ((this.f9060t & 2048) == 2048) {
            iO += Sb.f.o(14, this.f9055G);
        }
        int iT = iO + t() + this.f9059s.size();
        this.f9058J = iT;
        return iT;
    }

    public int f0() {
        return this.f9053E;
    }

    public int g0() {
        return this.f9051C;
    }

    public int h0() {
        return this.f9049A;
    }

    public int i0() {
        return this.f9050B;
    }

    public boolean j0() {
        return (this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024;
    }

    public boolean k0() {
        return (this.f9060t & 2048) == 2048;
    }

    public boolean l0() {
        return (this.f9060t & 16) == 16;
    }

    public boolean m0() {
        return (this.f9060t & 4096) == 4096;
    }

    public boolean n0() {
        return (this.f9060t & 2) == 2;
    }

    public boolean o0() {
        return (this.f9060t & 4) == 4;
    }

    public boolean p0() {
        return (this.f9060t & 8) == 8;
    }

    public boolean q0() {
        return (this.f9060t & 1) == 1;
    }

    public boolean r0() {
        return (this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256;
    }

    public boolean s0() {
        return (this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512;
    }

    public boolean t0() {
        return (this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128;
    }

    public boolean u0() {
        return (this.f9060t & 32) == 32;
    }

    public boolean v0() {
        return (this.f9060t & 64) == 64;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public c g() {
        return x0();
    }

    public static final class b extends Sb.i implements Sb.q {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final b f9067y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static Sb.r f9068z = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Sb.d f9069r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f9070s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private c f9071t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private r f9072u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9073v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private byte f9074w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f9075x;

        static class a extends Sb.b {
            a() {
            }

            @Override // Sb.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public b c(Sb.e eVar, Sb.g gVar) {
                return new b(eVar, gVar);
            }
        }

        public enum c implements Sb.j.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);


            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private static Sb.j.b f9084v = new a();

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f9086q;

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
                this.f9086q = i11;
            }

            public static c a(int i10) {
                if (i10 == 0) {
                    return IN;
                }
                if (i10 == 1) {
                    return OUT;
                }
                if (i10 == 2) {
                    return INV;
                }
                if (i10 != 3) {
                    return null;
                }
                return STAR;
            }

            @Override // Sb.j.a
            public final int b() {
                return this.f9086q;
            }
        }

        static {
            b bVar = new b(true);
            f9067y = bVar;
            bVar.D();
        }

        private void D() {
            this.f9071t = c.INV;
            this.f9072u = r.X();
            this.f9073v = 0;
        }

        public static C0145b E() {
            return C0145b.q();
        }

        public static C0145b F(b bVar) {
            return E().k(bVar);
        }

        public static b w() {
            return f9067y;
        }

        public boolean A() {
            return (this.f9070s & 1) == 1;
        }

        public boolean B() {
            return (this.f9070s & 2) == 2;
        }

        public boolean C() {
            return (this.f9070s & 4) == 4;
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public C0145b g() {
            return E();
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public C0145b c() {
            return F(this);
        }

        @Override // Sb.q
        public final boolean d() {
            byte b10 = this.f9074w;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!B() || y().d()) {
                this.f9074w = (byte) 1;
                return true;
            }
            this.f9074w = (byte) 0;
            return false;
        }

        @Override // Sb.p
        public void e(Sb.f fVar) throws IOException {
            f();
            if ((this.f9070s & 1) == 1) {
                fVar.R(1, this.f9071t.b());
            }
            if ((this.f9070s & 2) == 2) {
                fVar.c0(2, this.f9072u);
            }
            if ((this.f9070s & 4) == 4) {
                fVar.Z(3, this.f9073v);
            }
            fVar.h0(this.f9069r);
        }

        @Override // Sb.p
        public int f() {
            int i10 = this.f9075x;
            if (i10 != -1) {
                return i10;
            }
            int iH = (this.f9070s & 1) == 1 ? Sb.f.h(1, this.f9071t.b()) : 0;
            if ((this.f9070s & 2) == 2) {
                iH += Sb.f.r(2, this.f9072u);
            }
            if ((this.f9070s & 4) == 4) {
                iH += Sb.f.o(3, this.f9073v);
            }
            int size = iH + this.f9069r.size();
            this.f9075x = size;
            return size;
        }

        public c x() {
            return this.f9071t;
        }

        public r y() {
            return this.f9072u;
        }

        public int z() {
            return this.f9073v;
        }

        private b(Sb.i.b bVar) {
            super(bVar);
            this.f9074w = (byte) -1;
            this.f9075x = -1;
            this.f9069r = bVar.j();
        }

        private b(boolean z10) {
            this.f9074w = (byte) -1;
            this.f9075x = -1;
            this.f9069r = Sb.d.f16273q;
        }

        private b(Sb.e eVar, Sb.g gVar) {
            this.f9074w = (byte) -1;
            this.f9075x = -1;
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
                                    int iM = eVar.m();
                                    c cVarA = c.a(iM);
                                    if (cVarA == null) {
                                        fVarI.n0(iJ);
                                        fVarI.n0(iM);
                                    } else {
                                        this.f9070s |= 1;
                                        this.f9071t = cVarA;
                                    }
                                } else if (iJ == 18) {
                                    c cVarC = (this.f9070s & 2) == 2 ? this.f9072u.c() : null;
                                    r rVar = (r) eVar.t(r.f9048L, gVar);
                                    this.f9072u = rVar;
                                    if (cVarC != null) {
                                        cVarC.k(rVar);
                                        this.f9072u = cVarC.t();
                                    }
                                    this.f9070s |= 2;
                                } else if (iJ != 24) {
                                    if (!o(eVar, fVarI, gVar, iJ)) {
                                    }
                                } else {
                                    this.f9070s |= 4;
                                    this.f9073v = eVar.r();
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
                        this.f9069r = bVarY.j();
                    }
                    l();
                    throw th;
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f9069r = bVarY.j();
            }
            l();
        }

        /* JADX INFO: renamed from: Lb.r$b$b, reason: collision with other inner class name */
        public static final class C0145b extends Sb.i.b implements Sb.q {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f9076r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private c f9077s = c.INV;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private r f9078t = r.X();

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private int f9079u;

            private C0145b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0145b q() {
                return new C0145b();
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
                int i10 = this.f9076r;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f9071t = this.f9077s;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f9072u = this.f9078t;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                bVar.f9073v = this.f9079u;
                bVar.f9070s = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C0145b clone() {
                return q().k(o());
            }

            @Override // Sb.i.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C0145b k(b bVar) {
                if (bVar == b.w()) {
                    return this;
                }
                if (bVar.A()) {
                    w(bVar.x());
                }
                if (bVar.B()) {
                    v(bVar.y());
                }
                if (bVar.C()) {
                    x(bVar.z());
                }
                l(j().b(bVar.f9069r));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // Sb.p.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C0145b s(Sb.e eVar, Sb.g gVar) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVar2 = (b) b.f9068z.c(eVar, gVar);
                        if (bVar2 != null) {
                            k(bVar2);
                        }
                        return this;
                    } catch (Sb.k e10) {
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

            public C0145b v(r rVar) {
                if ((this.f9076r & 2) != 2 || this.f9078t == r.X()) {
                    this.f9078t = rVar;
                } else {
                    this.f9078t = r.y0(this.f9078t).k(rVar).t();
                }
                this.f9076r |= 2;
                return this;
            }

            public C0145b w(c cVar) {
                cVar.getClass();
                this.f9076r |= 1;
                this.f9077s = cVar;
                return this;
            }

            public C0145b x(int i10) {
                this.f9076r |= 4;
                this.f9079u = i10;
                return this;
            }

            private void r() {
            }
        }
    }

    private r(Sb.i.c cVar) {
        super(cVar);
        this.f9057I = (byte) -1;
        this.f9058J = -1;
        this.f9059s = cVar.j();
    }

    private r(boolean z10) {
        this.f9057I = (byte) -1;
        this.f9058J = -1;
        this.f9059s = Sb.d.f16273q;
    }

    private r(Sb.e eVar, Sb.g gVar) {
        c cVarC;
        this.f9057I = (byte) -1;
        this.f9058J = -1;
        w0();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iJ = eVar.J();
                        switch (iJ) {
                            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                                break;
                            case 8:
                                this.f9060t |= 4096;
                                this.f9056H = eVar.r();
                                continue;
                            case 18:
                                if (!z11) {
                                    this.f9061u = new ArrayList();
                                    z11 = true;
                                }
                                this.f9061u.add(eVar.t(b.f9068z, gVar));
                                continue;
                            case 24:
                                this.f9060t |= 1;
                                this.f9062v = eVar.j();
                                continue;
                            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                                this.f9060t |= 2;
                                this.f9063w = eVar.r();
                                continue;
                            case 42:
                                cVarC = (this.f9060t & 4) == 4 ? this.f9064x.c() : null;
                                r rVar = (r) eVar.t(f9048L, gVar);
                                this.f9064x = rVar;
                                if (cVarC != null) {
                                    cVarC.k(rVar);
                                    this.f9064x = cVarC.t();
                                }
                                this.f9060t |= 4;
                                continue;
                            case 48:
                                this.f9060t |= 16;
                                this.f9066z = eVar.r();
                                continue;
                            case 56:
                                this.f9060t |= 32;
                                this.f9049A = eVar.r();
                                continue;
                            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                                this.f9060t |= 8;
                                this.f9065y = eVar.r();
                                continue;
                            case 72:
                                this.f9060t |= 64;
                                this.f9050B = eVar.r();
                                continue;
                            case 82:
                                cVarC = (this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256 ? this.f9052D.c() : null;
                                r rVar2 = (r) eVar.t(f9048L, gVar);
                                this.f9052D = rVar2;
                                if (cVarC != null) {
                                    cVarC.k(rVar2);
                                    this.f9052D = cVarC.t();
                                }
                                this.f9060t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                                continue;
                            case 88:
                                this.f9060t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                                this.f9053E = eVar.r();
                                continue;
                            case 96:
                                this.f9060t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                                this.f9051C = eVar.r();
                                continue;
                            case 106:
                                cVarC = (this.f9060t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024 ? this.f9054F.c() : null;
                                r rVar3 = (r) eVar.t(f9048L, gVar);
                                this.f9054F = rVar3;
                                if (cVarC != null) {
                                    cVarC.k(rVar3);
                                    this.f9054F = cVarC.t();
                                }
                                this.f9060t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                                continue;
                            case 112:
                                this.f9060t |= 2048;
                                this.f9055G = eVar.r();
                                continue;
                            default:
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (Sb.k e10) {
                        throw e10.i(this);
                    }
                } catch (IOException e11) {
                    throw new Sb.k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if (z11) {
                    this.f9061u = Collections.unmodifiableList(this.f9061u);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f9059s = bVarY.j();
                }
                l();
                throw th;
            }
        }
        if (z11) {
            this.f9061u = Collections.unmodifiableList(this.f9061u);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f9059s = bVarY.j();
        }
        l();
    }

    public static final class c extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private int f9087A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f9088B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private int f9089C;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private int f9091E;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private int f9093G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private int f9094H;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9095t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f9097v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f9098w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f9100y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f9101z;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private List f9096u = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private r f9099x = r.X();

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private r f9090D = r.X();

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private r f9092F = r.X();

        private c() {
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c v() {
            return new c();
        }

        private void w() {
            if ((this.f9095t & 1) != 1) {
                this.f9096u = new ArrayList(this.f9096u);
                this.f9095t |= 1;
            }
        }

        public c A(r rVar) {
            if ((this.f9095t & 8) != 8 || this.f9099x == r.X()) {
                this.f9099x = rVar;
            } else {
                this.f9099x = r.y0(this.f9099x).k(rVar).t();
            }
            this.f9095t |= 8;
            return this;
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public c k(r rVar) {
            if (rVar == r.X()) {
                return this;
            }
            if (!rVar.f9061u.isEmpty()) {
                if (this.f9096u.isEmpty()) {
                    this.f9096u = rVar.f9061u;
                    this.f9095t &= -2;
                } else {
                    w();
                    this.f9096u.addAll(rVar.f9061u);
                }
            }
            if (rVar.q0()) {
                K(rVar.d0());
            }
            if (rVar.n0()) {
                H(rVar.a0());
            }
            if (rVar.o0()) {
                A(rVar.b0());
            }
            if (rVar.p0()) {
                I(rVar.c0());
            }
            if (rVar.l0()) {
                F(rVar.W());
            }
            if (rVar.u0()) {
                N(rVar.h0());
            }
            if (rVar.v0()) {
                O(rVar.i0());
            }
            if (rVar.t0()) {
                M(rVar.g0());
            }
            if (rVar.r0()) {
                D(rVar.e0());
            }
            if (rVar.s0()) {
                L(rVar.f0());
            }
            if (rVar.j0()) {
                y(rVar.R());
            }
            if (rVar.k0()) {
                E(rVar.S());
            }
            if (rVar.m0()) {
                G(rVar.Z());
            }
            p(rVar);
            l(j().b(rVar.f9059s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public c s(Sb.e eVar, Sb.g gVar) throws Throwable {
            r rVar = null;
            try {
                try {
                    r rVar2 = (r) r.f9048L.c(eVar, gVar);
                    if (rVar2 != null) {
                        k(rVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    r rVar3 = (r) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        rVar = rVar3;
                        if (rVar != null) {
                            k(rVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (rVar != null) {
                    k(rVar);
                }
                throw th;
            }
        }

        public c D(r rVar) {
            if ((this.f9095t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 512 || this.f9090D == r.X()) {
                this.f9090D = rVar;
            } else {
                this.f9090D = r.y0(this.f9090D).k(rVar).t();
            }
            this.f9095t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            return this;
        }

        public c E(int i10) {
            this.f9095t |= 4096;
            this.f9093G = i10;
            return this;
        }

        public c F(int i10) {
            this.f9095t |= 32;
            this.f9101z = i10;
            return this;
        }

        public c G(int i10) {
            this.f9095t |= 8192;
            this.f9094H = i10;
            return this;
        }

        public c H(int i10) {
            this.f9095t |= 4;
            this.f9098w = i10;
            return this;
        }

        public c I(int i10) {
            this.f9095t |= 16;
            this.f9100y = i10;
            return this;
        }

        public c K(boolean z10) {
            this.f9095t |= 2;
            this.f9097v = z10;
            return this;
        }

        public c L(int i10) {
            this.f9095t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            this.f9091E = i10;
            return this;
        }

        public c M(int i10) {
            this.f9095t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            this.f9089C = i10;
            return this;
        }

        public c N(int i10) {
            this.f9095t |= 64;
            this.f9087A = i10;
            return this;
        }

        public c O(int i10) {
            this.f9095t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            this.f9088B = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public r build() {
            r rVarT = t();
            if (rVarT.d()) {
                return rVarT;
            }
            throw Sb.a.AbstractC0236a.i(rVarT);
        }

        public r t() {
            r rVar = new r(this);
            int i10 = this.f9095t;
            if ((i10 & 1) == 1) {
                this.f9096u = Collections.unmodifiableList(this.f9096u);
                this.f9095t &= -2;
            }
            rVar.f9061u = this.f9096u;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            rVar.f9062v = this.f9097v;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            rVar.f9063w = this.f9098w;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            rVar.f9064x = this.f9099x;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            rVar.f9065y = this.f9100y;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            rVar.f9066z = this.f9101z;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            rVar.f9049A = this.f9087A;
            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                i11 |= 64;
            }
            rVar.f9050B = this.f9088B;
            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            }
            rVar.f9051C = this.f9089C;
            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            }
            rVar.f9052D = this.f9090D;
            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            }
            rVar.f9053E = this.f9091E;
            if ((i10 & 2048) == 2048) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            }
            rVar.f9054F = this.f9092F;
            if ((i10 & 4096) == 4096) {
                i11 |= 2048;
            }
            rVar.f9055G = this.f9093G;
            if ((i10 & 8192) == 8192) {
                i11 |= 4096;
            }
            rVar.f9056H = this.f9094H;
            rVar.f9060t = i11;
            return rVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c clone() {
            return v().k(t());
        }

        public c y(r rVar) {
            if ((this.f9095t & 2048) != 2048 || this.f9092F == r.X()) {
                this.f9092F = rVar;
            } else {
                this.f9092F = r.y0(this.f9092F).k(rVar).t();
            }
            this.f9095t |= 2048;
            return this;
        }

        private void x() {
        }
    }
}
