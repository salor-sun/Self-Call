package Lb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final o f8974M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static Sb.r f8975N = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private r f8976A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f8977B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List f8978C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List f8979D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f8980E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private v f8981F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f8982G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f8983H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private List f8984I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List f8985J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private byte f8986K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f8987L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f8988s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8989t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8990u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8991v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8992w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r f8993x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f8994y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f8995z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public o c(Sb.e eVar, Sb.g gVar) {
            return new o(eVar, gVar);
        }
    }

    static {
        o oVar = new o(true);
        f8974M = oVar;
        oVar.C0();
    }

    private void C0() {
        this.f8990u = 518;
        this.f8991v = 2054;
        this.f8992w = 0;
        this.f8993x = r.X();
        this.f8994y = 0;
        List list = Collections.EMPTY_LIST;
        this.f8995z = list;
        this.f8976A = r.X();
        this.f8977B = 0;
        this.f8978C = list;
        this.f8979D = list;
        this.f8981F = v.I();
        this.f8982G = 0;
        this.f8983H = 0;
        this.f8984I = list;
        this.f8985J = list;
    }

    public static b D0() {
        return b.v();
    }

    public static b E0(o oVar) {
        return D0().k(oVar);
    }

    public static o c0() {
        return f8974M;
    }

    public boolean A0() {
        return (this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512;
    }

    public boolean B0() {
        return (this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public b g() {
        return D0();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return E0(this);
    }

    public d W(int i10) {
        return (d) this.f8985J.get(i10);
    }

    public int X() {
        return this.f8985J.size();
    }

    public r Y(int i10) {
        return (r) this.f8978C.get(i10);
    }

    public int Z() {
        return this.f8978C.size();
    }

    public List a0() {
        return this.f8979D;
    }

    public List b0() {
        return this.f8978C;
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8986K;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!u0()) {
            this.f8986K = (byte) 0;
            return false;
        }
        if (y0() && !k0().d()) {
            this.f8986K = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < p0(); i10++) {
            if (!o0(i10).d()) {
                this.f8986K = (byte) 0;
                return false;
            }
        }
        if (w0() && !i0().d()) {
            this.f8986K = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < Z(); i11++) {
            if (!Y(i11).d()) {
                this.f8986K = (byte) 0;
                return false;
            }
        }
        if (B0() && !n0().d()) {
            this.f8986K = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < X(); i12++) {
            if (!W(i12).d()) {
                this.f8986K = (byte) 0;
                return false;
            }
        }
        if (r()) {
            this.f8986K = (byte) 1;
            return true;
        }
        this.f8986K = (byte) 0;
        return false;
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public o h() {
        return f8974M;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f8989t & 2) == 2) {
            fVar.Z(1, this.f8991v);
        }
        if ((this.f8989t & 4) == 4) {
            fVar.Z(2, this.f8992w);
        }
        if ((this.f8989t & 8) == 8) {
            fVar.c0(3, this.f8993x);
        }
        for (int i10 = 0; i10 < this.f8995z.size(); i10++) {
            fVar.c0(4, (Sb.p) this.f8995z.get(i10));
        }
        if ((this.f8989t & 32) == 32) {
            fVar.c0(5, this.f8976A);
        }
        if ((this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            fVar.c0(6, this.f8981F);
        }
        if ((this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            fVar.Z(7, this.f8982G);
        }
        if ((this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
            fVar.Z(8, this.f8983H);
        }
        if ((this.f8989t & 16) == 16) {
            fVar.Z(9, this.f8994y);
        }
        if ((this.f8989t & 64) == 64) {
            fVar.Z(10, this.f8977B);
        }
        if ((this.f8989t & 1) == 1) {
            fVar.Z(11, this.f8990u);
        }
        for (int i11 = 0; i11 < this.f8978C.size(); i11++) {
            fVar.c0(12, (Sb.p) this.f8978C.get(i11));
        }
        if (a0().size() > 0) {
            fVar.n0(106);
            fVar.n0(this.f8980E);
        }
        for (int i12 = 0; i12 < this.f8979D.size(); i12++) {
            fVar.a0(((Integer) this.f8979D.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.f8984I.size(); i13++) {
            fVar.Z(31, ((Integer) this.f8984I.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f8985J.size(); i14++) {
            fVar.c0(32, (Sb.p) this.f8985J.get(i14));
        }
        aVarY.a(19000, fVar);
        fVar.h0(this.f8988s);
    }

    public int e0() {
        return this.f8990u;
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8987L;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f8989t & 2) == 2 ? Sb.f.o(1, this.f8991v) : 0;
        if ((this.f8989t & 4) == 4) {
            iO += Sb.f.o(2, this.f8992w);
        }
        if ((this.f8989t & 8) == 8) {
            iO += Sb.f.r(3, this.f8993x);
        }
        for (int i11 = 0; i11 < this.f8995z.size(); i11++) {
            iO += Sb.f.r(4, (Sb.p) this.f8995z.get(i11));
        }
        if ((this.f8989t & 32) == 32) {
            iO += Sb.f.r(5, this.f8976A);
        }
        if ((this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            iO += Sb.f.r(6, this.f8981F);
        }
        if ((this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            iO += Sb.f.o(7, this.f8982G);
        }
        if ((this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
            iO += Sb.f.o(8, this.f8983H);
        }
        if ((this.f8989t & 16) == 16) {
            iO += Sb.f.o(9, this.f8994y);
        }
        if ((this.f8989t & 64) == 64) {
            iO += Sb.f.o(10, this.f8977B);
        }
        if ((this.f8989t & 1) == 1) {
            iO += Sb.f.o(11, this.f8990u);
        }
        for (int i12 = 0; i12 < this.f8978C.size(); i12++) {
            iO += Sb.f.r(12, (Sb.p) this.f8978C.get(i12));
        }
        int iP = 0;
        for (int i13 = 0; i13 < this.f8979D.size(); i13++) {
            iP += Sb.f.p(((Integer) this.f8979D.get(i13)).intValue());
        }
        int iP2 = iO + iP;
        if (!a0().isEmpty()) {
            iP2 = iP2 + 1 + Sb.f.p(iP);
        }
        this.f8980E = iP;
        int iP3 = 0;
        for (int i14 = 0; i14 < this.f8984I.size(); i14++) {
            iP3 += Sb.f.p(((Integer) this.f8984I.get(i14)).intValue());
        }
        int size = iP2 + iP3 + (r0().size() * 2);
        for (int i15 = 0; i15 < this.f8985J.size(); i15++) {
            size += Sb.f.r(32, (Sb.p) this.f8985J.get(i15));
        }
        int iT = size + t() + this.f8988s.size();
        this.f8987L = iT;
        return iT;
    }

    public int f0() {
        return this.f8982G;
    }

    public int g0() {
        return this.f8992w;
    }

    public int h0() {
        return this.f8991v;
    }

    public r i0() {
        return this.f8976A;
    }

    public int j0() {
        return this.f8977B;
    }

    public r k0() {
        return this.f8993x;
    }

    public int l0() {
        return this.f8994y;
    }

    public int m0() {
        return this.f8983H;
    }

    public v n0() {
        return this.f8981F;
    }

    public t o0(int i10) {
        return (t) this.f8995z.get(i10);
    }

    public int p0() {
        return this.f8995z.size();
    }

    public List q0() {
        return this.f8995z;
    }

    public List r0() {
        return this.f8984I;
    }

    public boolean s0() {
        return (this.f8989t & 1) == 1;
    }

    public boolean t0() {
        return (this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256;
    }

    public boolean u0() {
        return (this.f8989t & 4) == 4;
    }

    public boolean v0() {
        return (this.f8989t & 2) == 2;
    }

    public boolean w0() {
        return (this.f8989t & 32) == 32;
    }

    public boolean x0() {
        return (this.f8989t & 64) == 64;
    }

    public boolean y0() {
        return (this.f8989t & 8) == 8;
    }

    public boolean z0() {
        return (this.f8989t & 16) == 16;
    }

    private o(Sb.i.c cVar) {
        super(cVar);
        this.f8980E = -1;
        this.f8986K = (byte) -1;
        this.f8987L = -1;
        this.f8988s = cVar.j();
    }

    private o(boolean z10) {
        this.f8980E = -1;
        this.f8986K = (byte) -1;
        this.f8987L = -1;
        this.f8988s = Sb.d.f16273q;
    }

    private o(Sb.e eVar, Sb.g gVar) {
        this.f8980E = -1;
        this.f8986K = (byte) -1;
        this.f8987L = -1;
        C0();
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
                            this.f8989t |= 2;
                            this.f8991v = eVar.r();
                            continue;
                        case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                            this.f8989t |= 4;
                            this.f8992w = eVar.r();
                            continue;
                        case 26:
                            r.c cVarA0 = (this.f8989t & 8) == 8 ? this.f8993x.c() : null;
                            r rVar = (r) eVar.t(r.f9048L, gVar);
                            this.f8993x = rVar;
                            if (cVarA0 != null) {
                                cVarA0.k(rVar);
                                this.f8993x = cVarA0.t();
                            }
                            this.f8989t |= 8;
                            continue;
                        case 34:
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f8995z = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f8995z.add(eVar.t(t.f9130E, gVar));
                            continue;
                        case 42:
                            r.c cVarA1 = (this.f8989t & 32) == 32 ? this.f8976A.c() : null;
                            r rVar2 = (r) eVar.t(r.f9048L, gVar);
                            this.f8976A = rVar2;
                            if (cVarA1 != null) {
                                cVarA1.k(rVar2);
                                this.f8976A = cVarA1.t();
                            }
                            this.f8989t |= 32;
                            continue;
                        case 50:
                            v.b bVarA0 = (this.f8989t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128 ? this.f8981F.c() : null;
                            v vVar = (v) eVar.t(v.f9167D, gVar);
                            this.f8981F = vVar;
                            if (bVarA0 != null) {
                                bVarA0.k(vVar);
                                this.f8981F = bVarA0.t();
                            }
                            this.f8989t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                            continue;
                        case 56:
                            this.f8989t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            this.f8982G = eVar.r();
                            continue;
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                            this.f8989t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            this.f8983H = eVar.r();
                            continue;
                        case 72:
                            this.f8989t |= 16;
                            this.f8994y = eVar.r();
                            continue;
                        case 80:
                            this.f8989t |= 64;
                            this.f8977B = eVar.r();
                            continue;
                        case 88:
                            this.f8989t |= 1;
                            this.f8990u = eVar.r();
                            continue;
                        case 98:
                            int i12 = (i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            i10 = i10;
                            if (i12 != 256) {
                                this.f8978C = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            }
                            this.f8978C.add(eVar.t(r.f9048L, gVar));
                            continue;
                        case 104:
                            int i13 = (i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            i10 = i10;
                            if (i13 != 512) {
                                this.f8979D = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            }
                            this.f8979D.add(Integer.valueOf(eVar.r()));
                            continue;
                        case 106:
                            int i14 = eVar.i(eVar.z());
                            int i15 = (i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            i10 = i10;
                            if (i15 != 512) {
                                i10 = i10;
                                if (eVar.e() > 0) {
                                    this.f8979D = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                                }
                            }
                            while (eVar.e() > 0) {
                                this.f8979D.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i14);
                            continue;
                        case 248:
                            int i16 = (i10 == true ? 1 : 0) & 8192;
                            i10 = i10;
                            if (i16 != 8192) {
                                this.f8984I = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 8192;
                            }
                            this.f8984I.add(Integer.valueOf(eVar.r()));
                            continue;
                        case 250:
                            int i17 = eVar.i(eVar.z());
                            int i18 = (i10 == true ? 1 : 0) & 8192;
                            i10 = i10;
                            if (i18 != 8192) {
                                i10 = i10;
                                if (eVar.e() > 0) {
                                    this.f8984I = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 8192;
                                }
                            }
                            while (eVar.e() > 0) {
                                this.f8984I.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i17);
                            continue;
                        case 258:
                            int i19 = (i10 == true ? 1 : 0) & 16384;
                            i10 = i10;
                            if (i19 != 16384) {
                                this.f8985J = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 16384;
                            }
                            this.f8985J.add(eVar.t(d.f8794y, gVar));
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
                } catch (IOException e11) {
                    throw new Sb.k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f8995z = Collections.unmodifiableList(this.f8995z);
                }
                if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                    this.f8978C = Collections.unmodifiableList(this.f8978C);
                }
                if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                    this.f8979D = Collections.unmodifiableList(this.f8979D);
                }
                if (((i10 == true ? 1 : 0) & 8192) == 8192) {
                    this.f8984I = Collections.unmodifiableList(this.f8984I);
                }
                if (((i10 == true ? 1 : 0) & 16384) == 16384) {
                    this.f8985J = Collections.unmodifiableList(this.f8985J);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f8988s = bVarY.j();
                }
                l();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f8995z = Collections.unmodifiableList(this.f8995z);
        }
        if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            this.f8978C = Collections.unmodifiableList(this.f8978C);
        }
        if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
            this.f8979D = Collections.unmodifiableList(this.f8979D);
        }
        if (((i10 == true ? 1 : 0) & 8192) == 8192) {
            this.f8984I = Collections.unmodifiableList(this.f8984I);
        }
        if (((i10 == true ? 1 : 0) & 16384) == 16384) {
            this.f8985J = Collections.unmodifiableList(this.f8985J);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8988s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private r f8996A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f8997B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private List f8998C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private List f8999D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private v f9000E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private int f9001F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private int f9002G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private List f9003H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private List f9004I;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9005t;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f9008w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f9010y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List f9011z;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f9006u = 518;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9007v = 2054;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private r f9009x = r.X();

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f9011z = list;
            this.f8996A = r.X();
            this.f8998C = list;
            this.f8999D = list;
            this.f9000E = v.I();
            this.f9003H = list;
            this.f9004I = list;
            C();
        }

        private void A() {
            if ((this.f9005t & 32) != 32) {
                this.f9011z = new ArrayList(this.f9011z);
                this.f9005t |= 32;
            }
        }

        private void B() {
            if ((this.f9005t & 8192) != 8192) {
                this.f9003H = new ArrayList(this.f9003H);
                this.f9005t |= 8192;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f9005t & 16384) != 16384) {
                this.f9004I = new ArrayList(this.f9004I);
                this.f9005t |= 16384;
            }
        }

        private void x() {
            if ((this.f9005t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 512) {
                this.f8999D = new ArrayList(this.f8999D);
                this.f9005t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            }
        }

        private void y() {
            if ((this.f9005t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 256) {
                this.f8998C = new ArrayList(this.f8998C);
                this.f9005t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            }
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b k(o oVar) {
            if (oVar == o.c0()) {
                return this;
            }
            if (oVar.s0()) {
                I(oVar.e0());
            }
            if (oVar.v0()) {
                M(oVar.h0());
            }
            if (oVar.u0()) {
                L(oVar.g0());
            }
            if (oVar.y0()) {
                G(oVar.k0());
            }
            if (oVar.z0()) {
                O(oVar.l0());
            }
            if (!oVar.f8995z.isEmpty()) {
                if (this.f9011z.isEmpty()) {
                    this.f9011z = oVar.f8995z;
                    this.f9005t &= -33;
                } else {
                    A();
                    this.f9011z.addAll(oVar.f8995z);
                }
            }
            if (oVar.w0()) {
                F(oVar.i0());
            }
            if (oVar.x0()) {
                N(oVar.j0());
            }
            if (!oVar.f8978C.isEmpty()) {
                if (this.f8998C.isEmpty()) {
                    this.f8998C = oVar.f8978C;
                    this.f9005t &= -257;
                } else {
                    y();
                    this.f8998C.addAll(oVar.f8978C);
                }
            }
            if (!oVar.f8979D.isEmpty()) {
                if (this.f8999D.isEmpty()) {
                    this.f8999D = oVar.f8979D;
                    this.f9005t &= -513;
                } else {
                    x();
                    this.f8999D.addAll(oVar.f8979D);
                }
            }
            if (oVar.B0()) {
                H(oVar.n0());
            }
            if (oVar.t0()) {
                K(oVar.f0());
            }
            if (oVar.A0()) {
                Q(oVar.m0());
            }
            if (!oVar.f8984I.isEmpty()) {
                if (this.f9003H.isEmpty()) {
                    this.f9003H = oVar.f8984I;
                    this.f9005t &= -8193;
                } else {
                    B();
                    this.f9003H.addAll(oVar.f8984I);
                }
            }
            if (!oVar.f8985J.isEmpty()) {
                if (this.f9004I.isEmpty()) {
                    this.f9004I = oVar.f8985J;
                    this.f9005t &= -16385;
                } else {
                    w();
                    this.f9004I.addAll(oVar.f8985J);
                }
            }
            p(oVar);
            l(j().b(oVar.f8988s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            o oVar = null;
            try {
                try {
                    o oVar2 = (o) o.f8975N.c(eVar, gVar);
                    if (oVar2 != null) {
                        k(oVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    o oVar3 = (o) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        oVar = oVar3;
                        if (oVar != null) {
                            k(oVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (oVar != null) {
                    k(oVar);
                }
                throw th;
            }
        }

        public b F(r rVar) {
            if ((this.f9005t & 64) != 64 || this.f8996A == r.X()) {
                this.f8996A = rVar;
            } else {
                this.f8996A = r.y0(this.f8996A).k(rVar).t();
            }
            this.f9005t |= 64;
            return this;
        }

        public b G(r rVar) {
            if ((this.f9005t & 8) != 8 || this.f9009x == r.X()) {
                this.f9009x = rVar;
            } else {
                this.f9009x = r.y0(this.f9009x).k(rVar).t();
            }
            this.f9005t |= 8;
            return this;
        }

        public b H(v vVar) {
            if ((this.f9005t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 1024 || this.f9000E == v.I()) {
                this.f9000E = vVar;
            } else {
                this.f9000E = v.Y(this.f9000E).k(vVar).t();
            }
            this.f9005t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            return this;
        }

        public b I(int i10) {
            this.f9005t |= 1;
            this.f9006u = i10;
            return this;
        }

        public b K(int i10) {
            this.f9005t |= 2048;
            this.f9001F = i10;
            return this;
        }

        public b L(int i10) {
            this.f9005t |= 4;
            this.f9008w = i10;
            return this;
        }

        public b M(int i10) {
            this.f9005t |= 2;
            this.f9007v = i10;
            return this;
        }

        public b N(int i10) {
            this.f9005t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            this.f8997B = i10;
            return this;
        }

        public b O(int i10) {
            this.f9005t |= 16;
            this.f9010y = i10;
            return this;
        }

        public b Q(int i10) {
            this.f9005t |= 4096;
            this.f9002G = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public o build() {
            o oVarT = t();
            if (oVarT.d()) {
                return oVarT;
            }
            throw Sb.a.AbstractC0236a.i(oVarT);
        }

        public o t() {
            o oVar = new o(this);
            int i10 = this.f9005t;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            oVar.f8990u = this.f9006u;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            oVar.f8991v = this.f9007v;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            oVar.f8992w = this.f9008w;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            oVar.f8993x = this.f9009x;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            oVar.f8994y = this.f9010y;
            if ((this.f9005t & 32) == 32) {
                this.f9011z = Collections.unmodifiableList(this.f9011z);
                this.f9005t &= -33;
            }
            oVar.f8995z = this.f9011z;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            oVar.f8976A = this.f8996A;
            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                i11 |= 64;
            }
            oVar.f8977B = this.f8997B;
            if ((this.f9005t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                this.f8998C = Collections.unmodifiableList(this.f8998C);
                this.f9005t &= -257;
            }
            oVar.f8978C = this.f8998C;
            if ((this.f9005t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                this.f8999D = Collections.unmodifiableList(this.f8999D);
                this.f9005t &= -513;
            }
            oVar.f8979D = this.f8999D;
            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            }
            oVar.f8981F = this.f9000E;
            if ((i10 & 2048) == 2048) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            }
            oVar.f8982G = this.f9001F;
            if ((i10 & 4096) == 4096) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            }
            oVar.f8983H = this.f9002G;
            if ((this.f9005t & 8192) == 8192) {
                this.f9003H = Collections.unmodifiableList(this.f9003H);
                this.f9005t &= -8193;
            }
            oVar.f8984I = this.f9003H;
            if ((this.f9005t & 16384) == 16384) {
                this.f9004I = Collections.unmodifiableList(this.f9004I);
                this.f9005t &= -16385;
            }
            oVar.f8985J = this.f9004I;
            oVar.f8989t = i11;
            return oVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        private void C() {
        }
    }
}
