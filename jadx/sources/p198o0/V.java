package p198o0;

import I.c;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f40125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2708p f40126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k0 f40129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f40130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f40131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f40132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private K0.b f40133i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final P f40134j;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I f40135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f40136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f40137c;

        public a(I i10, boolean z10, boolean z11) {
            this.f40135a = i10;
            this.f40136b = z10;
            this.f40137c = z11;
        }

        public final I a() {
            return this.f40135a;
        }

        public final boolean b() {
            return this.f40137c;
        }

        public final boolean c() {
            return this.f40136b;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40138a;

        static {
            int[] iArr = new int[I.e.values().length];
            try {
                iArr[I.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[I.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[I.e.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[I.e.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[I.e.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f40138a = iArr;
        }
    }

    public V(I i10) {
        this.f40125a = i10;
        n0.a aVar = n0.f40316l;
        C2708p c2708p = new C2708p(aVar.a());
        this.f40126b = c2708p;
        this.f40129e = new k0();
        this.f40130f = new c(new n0.b[16], 0);
        this.f40131g = 1L;
        c cVar = new c(new a[16], 0);
        this.f40132h = cVar;
        this.f40134j = aVar.a() ? new P(i10, c2708p, cVar.k()) : null;
    }

    private final void A(I i10) {
        c cVarF0 = i10.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i11 = 0; i11 < iO; i11++) {
            I i12 = (I) objArr[i11];
            if (t(i12)) {
                if (O.a(i12)) {
                    B(i12, true);
                } else {
                    A(i12);
                }
            }
        }
    }

    private final void B(I i10, boolean z10) {
        K0.b bVar;
        if (i10.x()) {
            return;
        }
        if (i10 == this.f40125a) {
            bVar = this.f40133i;
            n.d(bVar);
        } else {
            bVar = null;
        }
        if (z10) {
            g(i10, bVar);
        } else {
            h(i10, bVar);
        }
    }

    public static /* synthetic */ boolean H(V v10, I i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return v10.G(i10, z10);
    }

    private final void d() {
        c cVar = this.f40130f;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        for (int i10 = 0; i10 < iO; i10++) {
            ((n0.b) objArr[i10]).j();
        }
        this.f40130f.l();
    }

    public static /* synthetic */ void f(V v10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        v10.e(z10);
    }

    private final boolean g(I i10, K0.b bVar) {
        if (i10.h0() == null) {
            return false;
        }
        boolean zW0 = bVar != null ? i10.W0(bVar) : I.X0(i10, null, 1, null);
        I iW0 = i10.w0();
        if (zW0 && iW0 != null) {
            if (iW0.h0() == null) {
                I.w1(iW0, false, false, false, 3, null);
                return zW0;
            }
            if (i10.n0() == I.g.InMeasureBlock) {
                I.s1(iW0, false, false, false, 3, null);
                return zW0;
            }
            if (i10.n0() == I.g.InLayoutBlock) {
                I.q1(iW0, false, 1, null);
            }
        }
        return zW0;
    }

    private final boolean h(I i10, K0.b bVar) {
        boolean zK1 = bVar != null ? i10.k1(bVar) : I.l1(i10, null, 1, null);
        I iW0 = i10.w0();
        if (zK1 && iW0 != null) {
            if (i10.m0() == I.g.InMeasureBlock) {
                I.w1(iW0, false, false, false, 3, null);
                return zK1;
            }
            if (i10.m0() == I.g.InLayoutBlock) {
                I.u1(iW0, false, 1, null);
            }
        }
        return zK1;
    }

    private final void i() {
        if (this.f40132h.o() != 0) {
            c cVar = this.f40132h;
            Object[] objArr = cVar.f7230q;
            int iO = cVar.o();
            for (int i10 = 0; i10 < iO; i10++) {
                a aVar = (a) objArr[i10];
                if (aVar.a().a()) {
                    if (aVar.c()) {
                        I.s1(aVar.a(), aVar.b(), false, false, 2, null);
                    } else {
                        I.w1(aVar.a(), aVar.b(), false, false, 2, null);
                    }
                }
            }
            this.f40132h.l();
        }
    }

    private final void k(I i10, boolean z10) {
        c cVarF0 = i10.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i11 = 0; i11 < iO; i11++) {
            I i12 = (I) objArr[i11];
            if ((!z10 && t(i12)) || (z10 && q(i12))) {
                if (O.a(i12) && !z10) {
                    if (i12.f0() && this.f40126b.f(i12, true)) {
                        z(i12, true, false);
                    } else {
                        j(i12, true);
                    }
                }
                y(i12, z10);
                if (!w(i12, z10)) {
                    k(i12, z10);
                }
            }
        }
        y(i10, z10);
    }

    private final boolean l(I i10) {
        InterfaceC2686b interfaceC2686bO;
        AbstractC2684a abstractC2684aY;
        if (i10.f0()) {
            return (i10.n0() == I.g.NotUsed && ((interfaceC2686bO = i10.b0().o()) == null || (abstractC2684aY = interfaceC2686bO.y()) == null || !abstractC2684aY.k())) ? false : true;
        }
        return false;
    }

    private final boolean m(I i10) {
        return i10.k0() && s(i10);
    }

    private final boolean q(I i10) {
        InterfaceC2686b interfaceC2686bO;
        AbstractC2684a abstractC2684aY;
        return i10.n0() == I.g.InMeasureBlock || !((interfaceC2686bO = i10.b0().o()) == null || (abstractC2684aY = interfaceC2686bO.y()) == null || !abstractC2684aY.k());
    }

    private final boolean s(I i10) {
        do {
            if (i10.m0() == I.g.NotUsed && !i10.b0().b().y().k()) {
                I iW0 = i10.w0();
                if ((iW0 != null ? iW0.d0() : null) != I.e.Measuring) {
                    return false;
                }
            }
            i10 = i10.w0();
            if (i10 == null) {
                return false;
            }
        } while (!i10.o());
        return true;
    }

    private final boolean t(I i10) {
        return i10.m0() == I.g.InMeasureBlock || i10.b0().b().y().k();
    }

    private final boolean w(I i10, boolean z10) {
        return z10 ? i10.f0() : i10.k0();
    }

    private final void y(I i10, boolean z10) {
        if (w(i10, z10)) {
            z(i10, z10, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean z(I i10, boolean z10, boolean z11) {
        K0.b bVar;
        boolean zG;
        I iW0;
        if (i10.x()) {
            return false;
        }
        if (!i10.o() && !i10.T0() && !m(i10) && !n.c(i10.U0(), Boolean.TRUE) && !l(i10) && !i10.J()) {
            return false;
        }
        if (i10 == this.f40125a) {
            bVar = this.f40133i;
            n.d(bVar);
        } else {
            bVar = null;
        }
        if (z10) {
            zG = i10.f0() ? g(i10, bVar) : false;
            if (z11 && ((zG || i10.e0()) && n.c(i10.U0(), Boolean.TRUE))) {
                i10.Y0();
            }
        } else {
            boolean zH = i10.k0() ? h(i10, bVar) : false;
            if (z11 && i10.c0() && (i10 == this.f40125a || ((iW0 = i10.w0()) != null && iW0.o() && i10.T0()))) {
                if (i10 == this.f40125a) {
                    i10.i1(0, 0);
                } else {
                    i10.o1();
                }
                this.f40129e.d(i10);
                M.b(i10).getRectManager().i(i10);
                P p10 = this.f40134j;
                if (p10 != null) {
                    p10.a();
                }
            }
            zG = zH;
        }
        i();
        return zG;
    }

    public final boolean C(I i10, boolean z10) {
        int i11 = b.f40138a[i10.d0().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4 && i11 != 5) {
                        throw new Ma.n();
                    }
                }
            }
            if ((i10.f0() || i10.e0()) && !z10) {
                P p10 = this.f40134j;
                if (p10 != null) {
                    p10.a();
                }
                return false;
            }
            i10.a1();
            i10.Z0();
            if (i10.x()) {
                return false;
            }
            I iW0 = i10.w0();
            if (n.c(i10.U0(), Boolean.TRUE) && ((iW0 == null || !iW0.f0()) && (iW0 == null || !iW0.e0()))) {
                this.f40126b.d(i10, A.LookaheadPlacement);
            } else if (i10.o() && ((iW0 == null || !iW0.c0()) && (iW0 == null || !iW0.k0()))) {
                this.f40126b.d(i10, A.Placement);
            }
            return !this.f40128d;
        }
        P p11 = this.f40134j;
        if (p11 != null) {
            p11.a();
        }
        return false;
    }

    public final boolean D(I i10, boolean z10) {
        I iW0;
        I iW1;
        if (!(i10.h0() != null)) {
            p156l0.a.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i11 = b.f40138a[i10.d0().ordinal()];
        if (i11 != 1) {
            if (i11 != 2 && i11 != 3 && i11 != 4) {
                if (i11 != 5) {
                    throw new Ma.n();
                }
                if (i10.f0() && !z10) {
                    return false;
                }
                i10.b1();
                i10.c1();
                if (i10.x()) {
                    return false;
                }
                if ((n.c(i10.U0(), Boolean.TRUE) || l(i10)) && ((iW0 = i10.w0()) == null || !iW0.f0())) {
                    this.f40126b.d(i10, A.LookaheadMeasurement);
                } else if ((i10.o() || m(i10)) && ((iW1 = i10.w0()) == null || !iW1.k0())) {
                    this.f40126b.d(i10, A.Measurement);
                }
                return !this.f40128d;
            }
            this.f40132h.b(new a(i10, true, z10));
            P p10 = this.f40134j;
            if (p10 != null) {
                p10.a();
            }
        }
        return false;
    }

    public final void E(I i10) {
        this.f40129e.d(i10);
    }

    public final boolean F(I i10, boolean z10) {
        int i11 = b.f40138a[i10.d0().ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            P p10 = this.f40134j;
            if (p10 != null) {
                p10.a();
            }
            return false;
        }
        if (i11 != 5) {
            throw new Ma.n();
        }
        I iW0 = i10.w0();
        boolean z11 = iW0 == null || iW0.o();
        if (!z10 && (i10.k0() || (i10.c0() && i10.o() == z11 && i10.o() == i10.T0()))) {
            P p11 = this.f40134j;
            if (p11 != null) {
                p11.a();
            }
            return false;
        }
        i10.Z0();
        if (!i10.x() && i10.T0() && z11) {
            if ((iW0 == null || !iW0.c0()) && (iW0 == null || !iW0.k0())) {
                this.f40126b.d(i10, A.Placement);
            }
            if (!this.f40128d) {
                return true;
            }
        }
        return false;
    }

    public final boolean G(I i10, boolean z10) {
        int i11 = b.f40138a[i10.d0().ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3 && i11 != 4) {
                if (i11 != 5) {
                    throw new Ma.n();
                }
                if (i10.k0() && !z10) {
                    return false;
                }
                i10.c1();
                if (i10.x()) {
                    return false;
                }
                if (!i10.o() && !m(i10)) {
                    return false;
                }
                I iW0 = i10.w0();
                if (iW0 == null || !iW0.k0()) {
                    this.f40126b.d(i10, A.Measurement);
                }
                return !this.f40128d;
            }
            this.f40132h.b(new a(i10, false, z10));
            P p10 = this.f40134j;
            if (p10 != null) {
                p10.a();
            }
        }
        return false;
    }

    public final void J(long j10) {
        K0.b bVar = this.f40133i;
        if (bVar == null ? false : K0.b.f(bVar.q(), j10)) {
            return;
        }
        if (this.f40127c) {
            p156l0.a.a("updateRootConstraints called while measuring");
        }
        this.f40133i = K0.b.a(j10);
        if (this.f40125a.h0() != null) {
            this.f40125a.b1();
        }
        this.f40125a.c1();
        C2708p c2708p = this.f40126b;
        I i10 = this.f40125a;
        c2708p.d(i10, i10.h0() != null ? A.LookaheadMeasurement : A.Measurement);
    }

    public final void e(boolean z10) {
        if (z10) {
            this.f40129e.e(this.f40125a);
        }
        if (this.f40129e.c()) {
            this.f40129e.a();
        }
    }

    public final void j(I i10, boolean z10) {
        if (!this.f40127c) {
            p156l0.a.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (w(i10, z10)) {
            p156l0.a.a("node not yet measured");
        }
        k(i10, z10);
    }

    public final boolean n() {
        return this.f40127c;
    }

    public final boolean o() {
        return this.f40126b.i();
    }

    public final boolean p() {
        return this.f40129e.c();
    }

    public final long r() {
        if (!this.f40127c) {
            p156l0.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return this.f40131g;
    }

    public final boolean u(p012ab.a aVar) {
        boolean z10;
        I iD;
        boolean z11;
        boolean z12;
        if (!this.f40125a.a()) {
            p156l0.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!this.f40125a.o()) {
            p156l0.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f40127c) {
            p156l0.a.a("performMeasureAndLayout called during measure layout");
        }
        boolean z13 = false;
        if (this.f40133i != null) {
            this.f40127c = true;
            this.f40128d = true;
            try {
                if (this.f40126b.i()) {
                    C2708p c2708p = this.f40126b;
                    z10 = false;
                    while (true) {
                        if (!c2708p.f40320a.c()) {
                            iD = c2708p.f40320a.d();
                            z12 = iD.h0() != null;
                            z11 = false;
                        } else if (!c2708p.f40321b.c()) {
                            iD = c2708p.f40321b.d();
                            z12 = iD.h0() != null;
                            z11 = true;
                        } else {
                            if (c2708p.f40322c.c()) {
                                break;
                            }
                            iD = c2708p.f40322c.d();
                            z11 = true;
                            z12 = false;
                        }
                        boolean z14 = z(iD, z12, z11);
                        if (!z11) {
                            if (iD.e0()) {
                                this.f40126b.d(iD, A.LookaheadPlacement);
                            }
                            if (iD.c0()) {
                                this.f40126b.d(iD, A.Placement);
                            }
                        }
                        if (iD == this.f40125a && z14) {
                            z10 = true;
                        }
                    }
                    if (aVar != null) {
                        aVar.invoke();
                    }
                } else {
                    z10 = false;
                }
                this.f40127c = false;
                this.f40128d = false;
                P p10 = this.f40134j;
                if (p10 != null) {
                    p10.a();
                }
                z13 = z10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.f40127c = false;
                    this.f40128d = false;
                    throw th2;
                }
            }
        }
        d();
        return z13;
    }

    public final void v() {
        if (this.f40126b.i()) {
            if (!this.f40125a.a()) {
                p156l0.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!this.f40125a.o()) {
                p156l0.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f40127c) {
                p156l0.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.f40133i != null) {
                this.f40127c = true;
                this.f40128d = false;
                try {
                    if (this.f40126b.g()) {
                        if (this.f40125a.h0() != null) {
                            B(this.f40125a, true);
                        } else {
                            A(this.f40125a);
                        }
                    }
                    B(this.f40125a, false);
                    this.f40127c = false;
                    this.f40128d = false;
                    P p10 = this.f40134j;
                    if (p10 != null) {
                        p10.a();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.f40127c = false;
                        this.f40128d = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final void x(I i10) {
        this.f40126b.j(i10);
        this.f40129e.f(i10);
    }

    public final void I(v0.a aVar) {
    }
}
