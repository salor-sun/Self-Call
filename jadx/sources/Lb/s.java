package Lb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final s f9102G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static Sb.r f9103H = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f9104A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List f9105B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List f9106C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List f9107D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private byte f9108E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f9109F;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f9110s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9111t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f9113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f9114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r f9115x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f9116y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private r f9117z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public s c(Sb.e eVar, Sb.g gVar) {
            return new s(eVar, gVar);
        }
    }

    static {
        s sVar = new s(true);
        f9102G = sVar;
        sVar.n0();
    }

    public static s V() {
        return f9102G;
    }

    private void n0() {
        this.f9112u = 6;
        this.f9113v = 0;
        List list = Collections.EMPTY_LIST;
        this.f9114w = list;
        this.f9115x = r.X();
        this.f9116y = 0;
        this.f9117z = r.X();
        this.f9104A = 0;
        this.f9105B = list;
        this.f9106C = list;
        this.f9107D = list;
    }

    public static b o0() {
        return b.v();
    }

    public static b p0(s sVar) {
        return o0().k(sVar);
    }

    public static s r0(InputStream inputStream, Sb.g gVar) {
        return (s) f9103H.b(inputStream, gVar);
    }

    public Lb.b Q(int i10) {
        return (Lb.b) this.f9105B.get(i10);
    }

    public int R() {
        return this.f9105B.size();
    }

    public List S() {
        return this.f9105B;
    }

    public d T(int i10) {
        return (d) this.f9107D.get(i10);
    }

    public int U() {
        return this.f9107D.size();
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public s h() {
        return f9102G;
    }

    public r X() {
        return this.f9117z;
    }

    public int Y() {
        return this.f9104A;
    }

    public int Z() {
        return this.f9112u;
    }

    public int a0() {
        return this.f9113v;
    }

    public t b0(int i10) {
        return (t) this.f9114w.get(i10);
    }

    public int c0() {
        return this.f9114w.size();
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f9108E;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!k0()) {
            this.f9108E = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < c0(); i10++) {
            if (!b0(i10).d()) {
                this.f9108E = (byte) 0;
                return false;
            }
        }
        if (l0() && !e0().d()) {
            this.f9108E = (byte) 0;
            return false;
        }
        if (h0() && !X().d()) {
            this.f9108E = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < R(); i11++) {
            if (!Q(i11).d()) {
                this.f9108E = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < U(); i12++) {
            if (!T(i12).d()) {
                this.f9108E = (byte) 0;
                return false;
            }
        }
        if (r()) {
            this.f9108E = (byte) 1;
            return true;
        }
        this.f9108E = (byte) 0;
        return false;
    }

    public List d0() {
        return this.f9114w;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f9111t & 1) == 1) {
            fVar.Z(1, this.f9112u);
        }
        if ((this.f9111t & 2) == 2) {
            fVar.Z(2, this.f9113v);
        }
        for (int i10 = 0; i10 < this.f9114w.size(); i10++) {
            fVar.c0(3, (Sb.p) this.f9114w.get(i10));
        }
        if ((this.f9111t & 4) == 4) {
            fVar.c0(4, this.f9115x);
        }
        if ((this.f9111t & 8) == 8) {
            fVar.Z(5, this.f9116y);
        }
        if ((this.f9111t & 16) == 16) {
            fVar.c0(6, this.f9117z);
        }
        if ((this.f9111t & 32) == 32) {
            fVar.Z(7, this.f9104A);
        }
        for (int i11 = 0; i11 < this.f9105B.size(); i11++) {
            fVar.c0(8, (Sb.p) this.f9105B.get(i11));
        }
        for (int i12 = 0; i12 < this.f9106C.size(); i12++) {
            fVar.Z(31, ((Integer) this.f9106C.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.f9107D.size(); i13++) {
            fVar.c0(32, (Sb.p) this.f9107D.get(i13));
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f9110s);
    }

    public r e0() {
        return this.f9115x;
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9109F;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f9111t & 1) == 1 ? Sb.f.o(1, this.f9112u) : 0;
        if ((this.f9111t & 2) == 2) {
            iO += Sb.f.o(2, this.f9113v);
        }
        for (int i11 = 0; i11 < this.f9114w.size(); i11++) {
            iO += Sb.f.r(3, (Sb.p) this.f9114w.get(i11));
        }
        if ((this.f9111t & 4) == 4) {
            iO += Sb.f.r(4, this.f9115x);
        }
        if ((this.f9111t & 8) == 8) {
            iO += Sb.f.o(5, this.f9116y);
        }
        if ((this.f9111t & 16) == 16) {
            iO += Sb.f.r(6, this.f9117z);
        }
        if ((this.f9111t & 32) == 32) {
            iO += Sb.f.o(7, this.f9104A);
        }
        for (int i12 = 0; i12 < this.f9105B.size(); i12++) {
            iO += Sb.f.r(8, (Sb.p) this.f9105B.get(i12));
        }
        int iP = 0;
        for (int i13 = 0; i13 < this.f9106C.size(); i13++) {
            iP += Sb.f.p(((Integer) this.f9106C.get(i13)).intValue());
        }
        int size = iO + iP + (g0().size() * 2);
        for (int i14 = 0; i14 < this.f9107D.size(); i14++) {
            size += Sb.f.r(32, (Sb.p) this.f9107D.get(i14));
        }
        int iT = size + t() + this.f9110s.size();
        this.f9109F = iT;
        return iT;
    }

    public int f0() {
        return this.f9116y;
    }

    public List g0() {
        return this.f9106C;
    }

    public boolean h0() {
        return (this.f9111t & 16) == 16;
    }

    public boolean i0() {
        return (this.f9111t & 32) == 32;
    }

    public boolean j0() {
        return (this.f9111t & 1) == 1;
    }

    public boolean k0() {
        return (this.f9111t & 2) == 2;
    }

    public boolean l0() {
        return (this.f9111t & 4) == 4;
    }

    public boolean m0() {
        return (this.f9111t & 8) == 8;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public b g() {
        return o0();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return p0(this);
    }

    private s(Sb.i.c cVar) {
        super(cVar);
        this.f9108E = (byte) -1;
        this.f9109F = -1;
        this.f9110s = cVar.j();
    }

    private s(boolean z10) {
        this.f9108E = (byte) -1;
        this.f9109F = -1;
        this.f9110s = Sb.d.f16273q;
    }

    private s(Sb.e eVar, Sb.g gVar) {
        r.c cVarC;
        this.f9108E = (byte) -1;
        this.f9109F = -1;
        n0();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    switch (iJ) {
                        case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                            break;
                        case 8:
                            this.f9111t |= 1;
                            this.f9112u = eVar.r();
                            continue;
                        case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                            this.f9111t |= 2;
                            this.f9113v = eVar.r();
                            continue;
                        case 26:
                            if ((i10 & 4) != 4) {
                                this.f9114w = new ArrayList();
                                i10 |= 4;
                            }
                            this.f9114w.add(eVar.t(t.f9130E, gVar));
                            continue;
                        case 34:
                            cVarC = (this.f9111t & 4) == 4 ? this.f9115x.c() : null;
                            r rVar = (r) eVar.t(r.f9048L, gVar);
                            this.f9115x = rVar;
                            if (cVarC != null) {
                                cVarC.k(rVar);
                                this.f9115x = cVarC.t();
                            }
                            this.f9111t |= 4;
                            continue;
                        case 40:
                            this.f9111t |= 8;
                            this.f9116y = eVar.r();
                            continue;
                        case 50:
                            cVarC = (this.f9111t & 16) == 16 ? this.f9117z.c() : null;
                            r rVar2 = (r) eVar.t(r.f9048L, gVar);
                            this.f9117z = rVar2;
                            if (cVarC != null) {
                                cVarC.k(rVar2);
                                this.f9117z = cVarC.t();
                            }
                            this.f9111t |= 16;
                            continue;
                        case 56:
                            this.f9111t |= 32;
                            this.f9104A = eVar.r();
                            continue;
                        case 66:
                            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 128) {
                                this.f9105B = new ArrayList();
                                i10 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                            }
                            this.f9105B.add(eVar.t(Lb.b.f8654y, gVar));
                            continue;
                        case 248:
                            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 256) {
                                this.f9106C = new ArrayList();
                                i10 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            }
                            this.f9106C.add(Integer.valueOf(eVar.r()));
                            continue;
                        case 250:
                            int i11 = eVar.i(eVar.z());
                            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 256 && eVar.e() > 0) {
                                this.f9106C = new ArrayList();
                                i10 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            }
                            while (eVar.e() > 0) {
                                this.f9106C.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i11);
                            continue;
                        case 258:
                            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 512) {
                                this.f9107D = new ArrayList();
                                i10 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            }
                            this.f9107D.add(eVar.t(d.f8794y, gVar));
                            continue;
                        default:
                            if (!o(eVar, fVarI, gVar, iJ)) {
                                break;
                            }
                            break;
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 4) == 4) {
                        this.f9114w = Collections.unmodifiableList(this.f9114w);
                    }
                    if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                        this.f9105B = Collections.unmodifiableList(this.f9105B);
                    }
                    if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                        this.f9106C = Collections.unmodifiableList(this.f9106C);
                    }
                    if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                        this.f9107D = Collections.unmodifiableList(this.f9107D);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f9110s = bVarY.j();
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
        if ((i10 & 4) == 4) {
            this.f9114w = Collections.unmodifiableList(this.f9114w);
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            this.f9105B = Collections.unmodifiableList(this.f9105B);
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            this.f9106C = Collections.unmodifiableList(this.f9106C);
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
            this.f9107D = Collections.unmodifiableList(this.f9107D);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f9110s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private int f9118A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private List f9119B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private List f9120C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private List f9121D;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9122t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f9123u = 6;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9124v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List f9125w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private r f9126x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f9127y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private r f9128z;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f9125w = list;
            this.f9126x = r.X();
            this.f9128z = r.X();
            this.f9119B = list;
            this.f9120C = list;
            this.f9121D = list;
            B();
        }

        private void A() {
            if ((this.f9122t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 256) {
                this.f9120C = new ArrayList(this.f9120C);
                this.f9122t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f9122t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 128) {
                this.f9119B = new ArrayList(this.f9119B);
                this.f9122t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            }
        }

        private void x() {
            if ((this.f9122t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 512) {
                this.f9121D = new ArrayList(this.f9121D);
                this.f9122t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            }
        }

        private void y() {
            if ((this.f9122t & 4) != 4) {
                this.f9125w = new ArrayList(this.f9125w);
                this.f9122t |= 4;
            }
        }

        public b C(r rVar) {
            if ((this.f9122t & 32) != 32 || this.f9128z == r.X()) {
                this.f9128z = rVar;
            } else {
                this.f9128z = r.y0(this.f9128z).k(rVar).t();
            }
            this.f9122t |= 32;
            return this;
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b k(s sVar) {
            if (sVar == s.V()) {
                return this;
            }
            if (sVar.j0()) {
                H(sVar.Z());
            }
            if (sVar.k0()) {
                I(sVar.a0());
            }
            if (!sVar.f9114w.isEmpty()) {
                if (this.f9125w.isEmpty()) {
                    this.f9125w = sVar.f9114w;
                    this.f9122t &= -5;
                } else {
                    y();
                    this.f9125w.addAll(sVar.f9114w);
                }
            }
            if (sVar.l0()) {
                F(sVar.e0());
            }
            if (sVar.m0()) {
                K(sVar.f0());
            }
            if (sVar.h0()) {
                C(sVar.X());
            }
            if (sVar.i0()) {
                G(sVar.Y());
            }
            if (!sVar.f9105B.isEmpty()) {
                if (this.f9119B.isEmpty()) {
                    this.f9119B = sVar.f9105B;
                    this.f9122t &= -129;
                } else {
                    w();
                    this.f9119B.addAll(sVar.f9105B);
                }
            }
            if (!sVar.f9106C.isEmpty()) {
                if (this.f9120C.isEmpty()) {
                    this.f9120C = sVar.f9106C;
                    this.f9122t &= -257;
                } else {
                    A();
                    this.f9120C.addAll(sVar.f9106C);
                }
            }
            if (!sVar.f9107D.isEmpty()) {
                if (this.f9121D.isEmpty()) {
                    this.f9121D = sVar.f9107D;
                    this.f9122t &= -513;
                } else {
                    x();
                    this.f9121D.addAll(sVar.f9107D);
                }
            }
            p(sVar);
            l(j().b(sVar.f9110s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            s sVar = null;
            try {
                try {
                    s sVar2 = (s) s.f9103H.c(eVar, gVar);
                    if (sVar2 != null) {
                        k(sVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    s sVar3 = (s) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        sVar = sVar3;
                        if (sVar != null) {
                            k(sVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (sVar != null) {
                    k(sVar);
                }
                throw th;
            }
        }

        public b F(r rVar) {
            if ((this.f9122t & 8) != 8 || this.f9126x == r.X()) {
                this.f9126x = rVar;
            } else {
                this.f9126x = r.y0(this.f9126x).k(rVar).t();
            }
            this.f9122t |= 8;
            return this;
        }

        public b G(int i10) {
            this.f9122t |= 64;
            this.f9118A = i10;
            return this;
        }

        public b H(int i10) {
            this.f9122t |= 1;
            this.f9123u = i10;
            return this;
        }

        public b I(int i10) {
            this.f9122t |= 2;
            this.f9124v = i10;
            return this;
        }

        public b K(int i10) {
            this.f9122t |= 16;
            this.f9127y = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public s build() {
            s sVarT = t();
            if (sVarT.d()) {
                return sVarT;
            }
            throw Sb.a.AbstractC0236a.i(sVarT);
        }

        public s t() {
            s sVar = new s(this);
            int i10 = this.f9122t;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            sVar.f9112u = this.f9123u;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            sVar.f9113v = this.f9124v;
            if ((this.f9122t & 4) == 4) {
                this.f9125w = Collections.unmodifiableList(this.f9125w);
                this.f9122t &= -5;
            }
            sVar.f9114w = this.f9125w;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            sVar.f9115x = this.f9126x;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            sVar.f9116y = this.f9127y;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            sVar.f9117z = this.f9128z;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            sVar.f9104A = this.f9118A;
            if ((this.f9122t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                this.f9119B = Collections.unmodifiableList(this.f9119B);
                this.f9122t &= -129;
            }
            sVar.f9105B = this.f9119B;
            if ((this.f9122t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                this.f9120C = Collections.unmodifiableList(this.f9120C);
                this.f9122t &= -257;
            }
            sVar.f9106C = this.f9120C;
            if ((this.f9122t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                this.f9121D = Collections.unmodifiableList(this.f9121D);
                this.f9122t &= -513;
            }
            sVar.f9107D = this.f9121D;
            sVar.f9111t = i11;
            return sVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        private void B() {
        }
    }
}
