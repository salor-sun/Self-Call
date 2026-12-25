package Lb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final j f8890M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static Sb.r f8891N = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private r f8892A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f8893B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List f8894C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List f8895D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f8896E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private List f8897F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private u f8898G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private List f8899H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private f f8900I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List f8901J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private byte f8902K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f8903L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f8904s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8905t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8906u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8907v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8908w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r f8909x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f8910y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f8911z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public j c(Sb.e eVar, Sb.g gVar) {
            return new j(eVar, gVar);
        }
    }

    static {
        j jVar = new j(true);
        f8890M = jVar;
        jVar.E0();
    }

    private void E0() {
        this.f8906u = 6;
        this.f8907v = 6;
        this.f8908w = 0;
        this.f8909x = r.X();
        this.f8910y = 0;
        List list = Collections.EMPTY_LIST;
        this.f8911z = list;
        this.f8892A = r.X();
        this.f8893B = 0;
        this.f8894C = list;
        this.f8895D = list;
        this.f8897F = list;
        this.f8898G = u.w();
        this.f8899H = list;
        this.f8900I = f.u();
        this.f8901J = list;
    }

    public static b F0() {
        return b.v();
    }

    public static b G0(j jVar) {
        return F0().k(jVar);
    }

    public static j I0(InputStream inputStream, Sb.g gVar) {
        return (j) f8891N.a(inputStream, gVar);
    }

    public static j e0() {
        return f8890M;
    }

    public boolean A0() {
        return (this.f8905t & 64) == 64;
    }

    public boolean B0() {
        return (this.f8905t & 8) == 8;
    }

    public boolean C0() {
        return (this.f8905t & 16) == 16;
    }

    public boolean D0() {
        return (this.f8905t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public b g() {
        return F0();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return G0(this);
    }

    public d X(int i10) {
        return (d) this.f8901J.get(i10);
    }

    public int Y() {
        return this.f8901J.size();
    }

    public r Z(int i10) {
        return (r) this.f8894C.get(i10);
    }

    public int a0() {
        return this.f8894C.size();
    }

    public List b0() {
        return this.f8895D;
    }

    public List c0() {
        return this.f8894C;
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8902K;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!x0()) {
            this.f8902K = (byte) 0;
            return false;
        }
        if (B0() && !l0().d()) {
            this.f8902K = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < o0(); i10++) {
            if (!n0(i10).d()) {
                this.f8902K = (byte) 0;
                return false;
            }
        }
        if (z0() && !j0().d()) {
            this.f8902K = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < a0(); i11++) {
            if (!Z(i11).d()) {
                this.f8902K = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < s0(); i12++) {
            if (!r0(i12).d()) {
                this.f8902K = (byte) 0;
                return false;
            }
        }
        if (D0() && !q0().d()) {
            this.f8902K = (byte) 0;
            return false;
        }
        if (v0() && !d0().d()) {
            this.f8902K = (byte) 0;
            return false;
        }
        for (int i13 = 0; i13 < Y(); i13++) {
            if (!X(i13).d()) {
                this.f8902K = (byte) 0;
                return false;
            }
        }
        if (r()) {
            this.f8902K = (byte) 1;
            return true;
        }
        this.f8902K = (byte) 0;
        return false;
    }

    public f d0() {
        return this.f8900I;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f8905t & 2) == 2) {
            fVar.Z(1, this.f8907v);
        }
        if ((this.f8905t & 4) == 4) {
            fVar.Z(2, this.f8908w);
        }
        if ((this.f8905t & 8) == 8) {
            fVar.c0(3, this.f8909x);
        }
        for (int i10 = 0; i10 < this.f8911z.size(); i10++) {
            fVar.c0(4, (Sb.p) this.f8911z.get(i10));
        }
        if ((this.f8905t & 32) == 32) {
            fVar.c0(5, this.f8892A);
        }
        for (int i11 = 0; i11 < this.f8897F.size(); i11++) {
            fVar.c0(6, (Sb.p) this.f8897F.get(i11));
        }
        if ((this.f8905t & 16) == 16) {
            fVar.Z(7, this.f8910y);
        }
        if ((this.f8905t & 64) == 64) {
            fVar.Z(8, this.f8893B);
        }
        if ((this.f8905t & 1) == 1) {
            fVar.Z(9, this.f8906u);
        }
        for (int i12 = 0; i12 < this.f8894C.size(); i12++) {
            fVar.c0(10, (Sb.p) this.f8894C.get(i12));
        }
        if (b0().size() > 0) {
            fVar.n0(90);
            fVar.n0(this.f8896E);
        }
        for (int i13 = 0; i13 < this.f8895D.size(); i13++) {
            fVar.a0(((Integer) this.f8895D.get(i13)).intValue());
        }
        if ((this.f8905t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            fVar.c0(30, this.f8898G);
        }
        for (int i14 = 0; i14 < this.f8899H.size(); i14++) {
            fVar.Z(31, ((Integer) this.f8899H.get(i14)).intValue());
        }
        if ((this.f8905t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            fVar.c0(32, this.f8900I);
        }
        for (int i15 = 0; i15 < this.f8901J.size(); i15++) {
            fVar.c0(33, (Sb.p) this.f8901J.get(i15));
        }
        aVarY.a(19000, fVar);
        fVar.h0(this.f8904s);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8903L;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f8905t & 2) == 2 ? Sb.f.o(1, this.f8907v) : 0;
        if ((this.f8905t & 4) == 4) {
            iO += Sb.f.o(2, this.f8908w);
        }
        if ((this.f8905t & 8) == 8) {
            iO += Sb.f.r(3, this.f8909x);
        }
        for (int i11 = 0; i11 < this.f8911z.size(); i11++) {
            iO += Sb.f.r(4, (Sb.p) this.f8911z.get(i11));
        }
        if ((this.f8905t & 32) == 32) {
            iO += Sb.f.r(5, this.f8892A);
        }
        for (int i12 = 0; i12 < this.f8897F.size(); i12++) {
            iO += Sb.f.r(6, (Sb.p) this.f8897F.get(i12));
        }
        if ((this.f8905t & 16) == 16) {
            iO += Sb.f.o(7, this.f8910y);
        }
        if ((this.f8905t & 64) == 64) {
            iO += Sb.f.o(8, this.f8893B);
        }
        if ((this.f8905t & 1) == 1) {
            iO += Sb.f.o(9, this.f8906u);
        }
        for (int i13 = 0; i13 < this.f8894C.size(); i13++) {
            iO += Sb.f.r(10, (Sb.p) this.f8894C.get(i13));
        }
        int iP = 0;
        for (int i14 = 0; i14 < this.f8895D.size(); i14++) {
            iP += Sb.f.p(((Integer) this.f8895D.get(i14)).intValue());
        }
        int iR = iO + iP;
        if (!b0().isEmpty()) {
            iR = iR + 1 + Sb.f.p(iP);
        }
        this.f8896E = iP;
        if ((this.f8905t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            iR += Sb.f.r(30, this.f8898G);
        }
        int iP2 = 0;
        for (int i15 = 0; i15 < this.f8899H.size(); i15++) {
            iP2 += Sb.f.p(((Integer) this.f8899H.get(i15)).intValue());
        }
        int size = iR + iP2 + (u0().size() * 2);
        if ((this.f8905t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            size += Sb.f.r(32, this.f8900I);
        }
        for (int i16 = 0; i16 < this.f8901J.size(); i16++) {
            size += Sb.f.r(33, (Sb.p) this.f8901J.get(i16));
        }
        int iT = size + t() + this.f8904s.size();
        this.f8903L = iT;
        return iT;
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public j h() {
        return f8890M;
    }

    public int g0() {
        return this.f8906u;
    }

    public int h0() {
        return this.f8908w;
    }

    public int i0() {
        return this.f8907v;
    }

    public r j0() {
        return this.f8892A;
    }

    public int k0() {
        return this.f8893B;
    }

    public r l0() {
        return this.f8909x;
    }

    public int m0() {
        return this.f8910y;
    }

    public t n0(int i10) {
        return (t) this.f8911z.get(i10);
    }

    public int o0() {
        return this.f8911z.size();
    }

    public List p0() {
        return this.f8911z;
    }

    public u q0() {
        return this.f8898G;
    }

    public v r0(int i10) {
        return (v) this.f8897F.get(i10);
    }

    public int s0() {
        return this.f8897F.size();
    }

    public List t0() {
        return this.f8897F;
    }

    public List u0() {
        return this.f8899H;
    }

    public boolean v0() {
        return (this.f8905t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256;
    }

    public boolean w0() {
        return (this.f8905t & 1) == 1;
    }

    public boolean x0() {
        return (this.f8905t & 4) == 4;
    }

    public boolean y0() {
        return (this.f8905t & 2) == 2;
    }

    public boolean z0() {
        return (this.f8905t & 32) == 32;
    }

    private j(Sb.i.c cVar) {
        super(cVar);
        this.f8896E = -1;
        this.f8902K = (byte) -1;
        this.f8903L = -1;
        this.f8904s = cVar.j();
    }

    private j(boolean z10) {
        this.f8896E = -1;
        this.f8902K = (byte) -1;
        this.f8903L = -1;
        this.f8904s = Sb.d.f16273q;
    }

    private j(Sb.e eVar, Sb.g gVar) {
        boolean z10;
        this.f8896E = -1;
        this.f8902K = (byte) -1;
        this.f8903L = -1;
        E0();
        Sb.d.b bVarY = Sb.d.y();
        boolean z11 = true;
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z12 = false;
        int i10 = 0;
        while (!z12) {
            try {
                try {
                    int iJ = eVar.J();
                    switch (iJ) {
                        case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                            z10 = z11;
                            z12 = z10;
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 8:
                            z10 = z11;
                            this.f8905t |= 2;
                            this.f8907v = eVar.r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                            z10 = z11;
                            this.f8905t |= 4;
                            this.f8908w = eVar.r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 26:
                            z10 = z11;
                            r.c cVarA0 = (this.f8905t & 8) == 8 ? this.f8909x.c() : null;
                            r rVar = (r) eVar.t(r.f9048L, gVar);
                            this.f8909x = rVar;
                            if (cVarA0 != null) {
                                cVarA0.k(rVar);
                                this.f8909x = cVarA0.t();
                            }
                            this.f8905t |= 8;
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 34:
                            z10 = z11;
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f8911z = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f8911z.add(eVar.t(t.f9130E, gVar));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 42:
                            z10 = z11;
                            r.c cVarA1 = (this.f8905t & 32) == 32 ? this.f8892A.c() : null;
                            r rVar2 = (r) eVar.t(r.f9048L, gVar);
                            this.f8892A = rVar2;
                            if (cVarA1 != null) {
                                cVarA1.k(rVar2);
                                this.f8892A = cVarA1.t();
                            }
                            this.f8905t |= 32;
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 50:
                            z10 = z11;
                            int i12 = (i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                            i10 = i10;
                            if (i12 != 1024) {
                                this.f8897F = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                            }
                            this.f8897F.add(eVar.t(v.f9167D, gVar));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 56:
                            z10 = z11;
                            this.f8905t |= 16;
                            this.f8910y = eVar.r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                            z10 = z11;
                            this.f8905t |= 64;
                            this.f8893B = eVar.r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 72:
                            z10 = z11;
                            this.f8905t |= 1;
                            this.f8906u = eVar.r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 82:
                            z10 = z11;
                            int i13 = (i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            i10 = i10;
                            if (i13 != 256) {
                                this.f8894C = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            }
                            this.f8894C.add(eVar.t(r.f9048L, gVar));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 88:
                            z10 = z11;
                            int i14 = (i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            i10 = i10;
                            if (i14 != 512) {
                                this.f8895D = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            }
                            this.f8895D.add(Integer.valueOf(eVar.r()));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 90:
                            z10 = z11;
                            int i15 = eVar.i(eVar.z());
                            int i16 = (i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            i10 = i10;
                            if (i16 != 512) {
                                i10 = i10;
                                if (eVar.e() > 0) {
                                    this.f8895D = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                                }
                            }
                            while (eVar.e() > 0) {
                                this.f8895D.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i15);
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 242:
                            z10 = z11;
                            u.b bVarG = (this.f8905t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128 ? this.f8898G.c() : null;
                            u uVar = (u) eVar.t(u.f9156y, gVar);
                            this.f8898G = uVar;
                            if (bVarG != null) {
                                bVarG.k(uVar);
                                this.f8898G = bVarG.o();
                            }
                            this.f8905t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 248:
                            z10 = z11;
                            int i17 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i17 != 4096) {
                                this.f8899H = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            this.f8899H.add(Integer.valueOf(eVar.r()));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 250:
                            int i18 = eVar.i(eVar.z());
                            int i19 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i19 != 4096) {
                                i10 = i10;
                                if (eVar.e() > 0) {
                                    this.f8899H = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 4096;
                                }
                            }
                            while (eVar.e() > 0) {
                                this.f8899H.add(Integer.valueOf(eVar.r()));
                                z11 = z11;
                            }
                            z10 = z11;
                            eVar.h(i18);
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 258:
                            f.b bVarB = (this.f8905t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256 ? this.f8900I.c() : null;
                            f fVar = (f) eVar.t(f.f8820w, gVar);
                            this.f8900I = fVar;
                            if (bVarB != null) {
                                bVarB.k(fVar);
                                this.f8900I = bVarB.o();
                            }
                            this.f8905t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            i10 = i10;
                            break;
                        case 266:
                            int i20 = (i10 == true ? 1 : 0) & 16384;
                            int i21 = i10;
                            if (i20 != 16384) {
                                this.f8901J = new ArrayList();
                                i21 = (i10 == true ? 1 : 0) | 16384;
                            }
                            this.f8901J.add(eVar.t(d.f8794y, gVar));
                            i10 = i21;
                            break;
                        default:
                            i10 = i10;
                            if (!o(eVar, fVarI, gVar, iJ)) {
                                z12 = z11;
                                z10 = z12;
                            }
                            z11 = z10;
                            i10 = i10;
                            break;
                    }
                    z10 = z11;
                    z11 = z10;
                    i10 = i10;
                } catch (Throwable th) {
                    if (((i10 == true ? 1 : 0) & 32) == 32) {
                        this.f8911z = Collections.unmodifiableList(this.f8911z);
                    }
                    if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
                        this.f8897F = Collections.unmodifiableList(this.f8897F);
                    }
                    if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                        this.f8894C = Collections.unmodifiableList(this.f8894C);
                    }
                    if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                        this.f8895D = Collections.unmodifiableList(this.f8895D);
                    }
                    if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                        this.f8899H = Collections.unmodifiableList(this.f8899H);
                    }
                    if (((i10 == true ? 1 : 0) & 16384) == 16384) {
                        this.f8901J = Collections.unmodifiableList(this.f8901J);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f8904s = bVarY.j();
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
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f8911z = Collections.unmodifiableList(this.f8911z);
        }
        if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            this.f8897F = Collections.unmodifiableList(this.f8897F);
        }
        if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
            this.f8894C = Collections.unmodifiableList(this.f8894C);
        }
        if (((i10 == true ? 1 : 0) & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
            this.f8895D = Collections.unmodifiableList(this.f8895D);
        }
        if (((i10 == true ? 1 : 0) & 4096) == 4096) {
            this.f8899H = Collections.unmodifiableList(this.f8899H);
        }
        if (((i10 == true ? 1 : 0) & 16384) == 16384) {
            this.f8901J = Collections.unmodifiableList(this.f8901J);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8904s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private r f8912A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f8913B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private List f8914C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private List f8915D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private List f8916E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private u f8917F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private List f8918G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private f f8919H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private List f8920I;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f8921t;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f8924w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f8926y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List f8927z;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f8922u = 6;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f8923v = 6;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private r f8925x = r.X();

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f8927z = list;
            this.f8912A = r.X();
            this.f8914C = list;
            this.f8915D = list;
            this.f8916E = list;
            this.f8917F = u.w();
            this.f8918G = list;
            this.f8919H = f.u();
            this.f8920I = list;
            D();
        }

        private void A() {
            if ((this.f8921t & 32) != 32) {
                this.f8927z = new ArrayList(this.f8927z);
                this.f8921t |= 32;
            }
        }

        private void B() {
            if ((this.f8921t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 1024) {
                this.f8916E = new ArrayList(this.f8916E);
                this.f8921t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            }
        }

        private void C() {
            if ((this.f8921t & 4096) != 4096) {
                this.f8918G = new ArrayList(this.f8918G);
                this.f8921t |= 4096;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f8921t & 16384) != 16384) {
                this.f8920I = new ArrayList(this.f8920I);
                this.f8921t |= 16384;
            }
        }

        private void x() {
            if ((this.f8921t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 512) {
                this.f8915D = new ArrayList(this.f8915D);
                this.f8921t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            }
        }

        private void y() {
            if ((this.f8921t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 256) {
                this.f8914C = new ArrayList(this.f8914C);
                this.f8921t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            }
        }

        public b E(f fVar) {
            if ((this.f8921t & 8192) != 8192 || this.f8919H == f.u()) {
                this.f8919H = fVar;
            } else {
                this.f8919H = f.z(this.f8919H).k(fVar).o();
            }
            this.f8921t |= 8192;
            return this;
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b k(j jVar) {
            if (jVar == j.e0()) {
                return this;
            }
            if (jVar.w0()) {
                L(jVar.g0());
            }
            if (jVar.y0()) {
                N(jVar.i0());
            }
            if (jVar.x0()) {
                M(jVar.h0());
            }
            if (jVar.B0()) {
                I(jVar.l0());
            }
            if (jVar.C0()) {
                Q(jVar.m0());
            }
            if (!jVar.f8911z.isEmpty()) {
                if (this.f8927z.isEmpty()) {
                    this.f8927z = jVar.f8911z;
                    this.f8921t &= -33;
                } else {
                    A();
                    this.f8927z.addAll(jVar.f8911z);
                }
            }
            if (jVar.z0()) {
                H(jVar.j0());
            }
            if (jVar.A0()) {
                O(jVar.k0());
            }
            if (!jVar.f8894C.isEmpty()) {
                if (this.f8914C.isEmpty()) {
                    this.f8914C = jVar.f8894C;
                    this.f8921t &= -257;
                } else {
                    y();
                    this.f8914C.addAll(jVar.f8894C);
                }
            }
            if (!jVar.f8895D.isEmpty()) {
                if (this.f8915D.isEmpty()) {
                    this.f8915D = jVar.f8895D;
                    this.f8921t &= -513;
                } else {
                    x();
                    this.f8915D.addAll(jVar.f8895D);
                }
            }
            if (!jVar.f8897F.isEmpty()) {
                if (this.f8916E.isEmpty()) {
                    this.f8916E = jVar.f8897F;
                    this.f8921t &= -1025;
                } else {
                    B();
                    this.f8916E.addAll(jVar.f8897F);
                }
            }
            if (jVar.D0()) {
                K(jVar.q0());
            }
            if (!jVar.f8899H.isEmpty()) {
                if (this.f8918G.isEmpty()) {
                    this.f8918G = jVar.f8899H;
                    this.f8921t &= -4097;
                } else {
                    C();
                    this.f8918G.addAll(jVar.f8899H);
                }
            }
            if (jVar.v0()) {
                E(jVar.d0());
            }
            if (!jVar.f8901J.isEmpty()) {
                if (this.f8920I.isEmpty()) {
                    this.f8920I = jVar.f8901J;
                    this.f8921t &= -16385;
                } else {
                    w();
                    this.f8920I.addAll(jVar.f8901J);
                }
            }
            p(jVar);
            l(j().b(jVar.f8904s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            j jVar = null;
            try {
                try {
                    j jVar2 = (j) j.f8891N.c(eVar, gVar);
                    if (jVar2 != null) {
                        k(jVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    j jVar3 = (j) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        jVar = jVar3;
                        if (jVar != null) {
                            k(jVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (jVar != null) {
                    k(jVar);
                }
                throw th;
            }
        }

        public b H(r rVar) {
            if ((this.f8921t & 64) != 64 || this.f8912A == r.X()) {
                this.f8912A = rVar;
            } else {
                this.f8912A = r.y0(this.f8912A).k(rVar).t();
            }
            this.f8921t |= 64;
            return this;
        }

        public b I(r rVar) {
            if ((this.f8921t & 8) != 8 || this.f8925x == r.X()) {
                this.f8925x = rVar;
            } else {
                this.f8925x = r.y0(this.f8925x).k(rVar).t();
            }
            this.f8921t |= 8;
            return this;
        }

        public b K(u uVar) {
            if ((this.f8921t & 2048) != 2048 || this.f8917F == u.w()) {
                this.f8917F = uVar;
            } else {
                this.f8917F = u.E(this.f8917F).k(uVar).o();
            }
            this.f8921t |= 2048;
            return this;
        }

        public b L(int i10) {
            this.f8921t |= 1;
            this.f8922u = i10;
            return this;
        }

        public b M(int i10) {
            this.f8921t |= 4;
            this.f8924w = i10;
            return this;
        }

        public b N(int i10) {
            this.f8921t |= 2;
            this.f8923v = i10;
            return this;
        }

        public b O(int i10) {
            this.f8921t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            this.f8913B = i10;
            return this;
        }

        public b Q(int i10) {
            this.f8921t |= 16;
            this.f8926y = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public j build() {
            j jVarT = t();
            if (jVarT.d()) {
                return jVarT;
            }
            throw Sb.a.AbstractC0236a.i(jVarT);
        }

        public j t() {
            j jVar = new j(this);
            int i10 = this.f8921t;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            jVar.f8906u = this.f8922u;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            jVar.f8907v = this.f8923v;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            jVar.f8908w = this.f8924w;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            jVar.f8909x = this.f8925x;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            jVar.f8910y = this.f8926y;
            if ((this.f8921t & 32) == 32) {
                this.f8927z = Collections.unmodifiableList(this.f8927z);
                this.f8921t &= -33;
            }
            jVar.f8911z = this.f8927z;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            jVar.f8892A = this.f8912A;
            if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                i11 |= 64;
            }
            jVar.f8893B = this.f8913B;
            if ((this.f8921t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                this.f8914C = Collections.unmodifiableList(this.f8914C);
                this.f8921t &= -257;
            }
            jVar.f8894C = this.f8914C;
            if ((this.f8921t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                this.f8915D = Collections.unmodifiableList(this.f8915D);
                this.f8921t &= -513;
            }
            jVar.f8895D = this.f8915D;
            if ((this.f8921t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
                this.f8916E = Collections.unmodifiableList(this.f8916E);
                this.f8921t &= -1025;
            }
            jVar.f8897F = this.f8916E;
            if ((i10 & 2048) == 2048) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            }
            jVar.f8898G = this.f8917F;
            if ((this.f8921t & 4096) == 4096) {
                this.f8918G = Collections.unmodifiableList(this.f8918G);
                this.f8921t &= -4097;
            }
            jVar.f8899H = this.f8918G;
            if ((i10 & 8192) == 8192) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            }
            jVar.f8900I = this.f8919H;
            if ((this.f8921t & 16384) == 16384) {
                this.f8920I = Collections.unmodifiableList(this.f8920I);
                this.f8921t &= -16385;
            }
            jVar.f8901J = this.f8920I;
            jVar.f8905t = i11;
            return jVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        private void D() {
        }
    }
}
