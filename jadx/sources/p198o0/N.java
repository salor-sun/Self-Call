package p198o0;

import K0.b;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f40034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40036c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f40039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f40040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f40042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f40043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f40044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f40046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f40047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40048o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private U f40050q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private I.e f40037d = I.e.Idle;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final W f40049p = new W(this);

    public N(I i10) {
        this.f40034a = i10;
    }

    public final int A() {
        return this.f40049p.C0();
    }

    public final void B() {
        this.f40049p.A1();
        U u10 = this.f40050q;
        if (u10 != null) {
            u10.y1();
        }
    }

    public final void C() {
        this.f40049p.Q1(true);
        U u10 = this.f40050q;
        if (u10 != null) {
            u10.L1(true);
        }
    }

    public final void D() {
        this.f40049p.D1();
    }

    public final void E() {
        this.f40039f = true;
        this.f40040g = true;
    }

    public final void F() {
        this.f40038e = true;
    }

    public final void G() {
        this.f40049p.E1();
    }

    public final void H() {
        I.e eVarD0 = this.f40034a.d0();
        if (eVarD0 == I.e.LayingOut || eVarD0 == I.e.LookaheadLayingOut) {
            if (this.f40049p.o1()) {
                O(true);
            } else {
                N(true);
            }
        }
        if (eVarD0 == I.e.LookaheadLayingOut) {
            U u10 = this.f40050q;
            if (u10 == null || !u10.n1()) {
                S(true);
            } else {
                T(true);
            }
        }
    }

    public final void I() {
        this.f40050q = null;
        this.f40039f = false;
        this.f40038e = false;
    }

    public final void J(long j10) {
        U u10 = this.f40050q;
        if (u10 != null) {
            u10.H1(j10);
        }
    }

    public final void K() {
        AbstractC2684a abstractC2684aY;
        this.f40049p.y().p();
        U u10 = this.f40050q;
        if (u10 == null || (abstractC2684aY = u10.y()) == null) {
            return;
        }
        abstractC2684aY.p();
    }

    public final void L(int i10) {
        int i11 = this.f40045l;
        this.f40045l = i10;
        if ((i11 == 0) != (i10 == 0)) {
            I iW0 = this.f40034a.w0();
            N nB0 = iW0 != null ? iW0.b0() : null;
            if (nB0 != null) {
                if (i10 == 0) {
                    nB0.L(nB0.f40045l - 1);
                } else {
                    nB0.L(nB0.f40045l + 1);
                }
            }
        }
    }

    public final void M(int i10) {
        int i11 = this.f40048o;
        this.f40048o = i10;
        if ((i11 == 0) != (i10 == 0)) {
            I iW0 = this.f40034a.w0();
            N nB0 = iW0 != null ? iW0.b0() : null;
            if (nB0 != null) {
                if (i10 == 0) {
                    nB0.M(nB0.f40048o - 1);
                } else {
                    nB0.M(nB0.f40048o + 1);
                }
            }
        }
    }

    public final void N(boolean z10) {
        if (this.f40044k != z10) {
            this.f40044k = z10;
            if (z10 && !this.f40043j) {
                L(this.f40045l + 1);
            } else {
                if (z10 || this.f40043j) {
                    return;
                }
                L(this.f40045l - 1);
            }
        }
    }

    public final void O(boolean z10) {
        if (this.f40043j != z10) {
            this.f40043j = z10;
            if (z10 && !this.f40044k) {
                L(this.f40045l + 1);
            } else {
                if (z10 || this.f40044k) {
                    return;
                }
                L(this.f40045l - 1);
            }
        }
    }

    public final void P(boolean z10) {
        this.f40035b = z10;
    }

    public final void Q(boolean z10) {
        this.f40036c = z10;
    }

    public final void R(I.e eVar) {
        this.f40037d = eVar;
    }

    public final void S(boolean z10) {
        if (this.f40047n != z10) {
            this.f40047n = z10;
            if (z10 && !this.f40046m) {
                M(this.f40048o + 1);
            } else {
                if (z10 || this.f40046m) {
                    return;
                }
                M(this.f40048o - 1);
            }
        }
    }

    public final void T(boolean z10) {
        if (this.f40046m != z10) {
            this.f40046m = z10;
            if (z10 && !this.f40047n) {
                M(this.f40048o + 1);
            } else {
                if (z10 || this.f40047n) {
                    return;
                }
                M(this.f40048o - 1);
            }
        }
    }

    public final void U(boolean z10) {
        this.f40039f = z10;
    }

    public final void V(boolean z10) {
        this.f40040g = z10;
    }

    public final void W(boolean z10) {
        this.f40038e = z10;
    }

    public final void X(int i10) {
        this.f40041h = i10;
    }

    public final void Y(int i10) {
        this.f40042i = i10;
    }

    public final void Z() {
        I iW0;
        if (this.f40049p.W1() && (iW0 = this.f40034a.w0()) != null) {
            I.w1(iW0, false, false, false, 7, null);
        }
        U u10 = this.f40050q;
        if (u10 == null || !u10.U1()) {
            return;
        }
        if (O.a(this.f40034a)) {
            I iW1 = this.f40034a.w0();
            if (iW1 != null) {
                I.w1(iW1, false, false, false, 7, null);
                return;
            }
            return;
        }
        I iW2 = this.f40034a.w0();
        if (iW2 != null) {
            I.s1(iW2, false, false, false, 7, null);
        }
    }

    public final void a() {
        if (this.f40050q == null) {
            this.f40050q = new U(this);
        }
    }

    public final InterfaceC2686b b() {
        return this.f40049p;
    }

    public final int c() {
        return this.f40045l;
    }

    public final int d() {
        return this.f40048o;
    }

    public final boolean e() {
        return this.f40044k;
    }

    public final boolean f() {
        return this.f40043j;
    }

    public final boolean g() {
        return this.f40035b;
    }

    public final boolean h() {
        return this.f40036c;
    }

    public final int i() {
        return this.f40049p.t0();
    }

    public final b j() {
        return this.f40049p.n1();
    }

    public final b k() {
        U u10 = this.f40050q;
        if (u10 != null) {
            return u10.m1();
        }
        return null;
    }

    public final I l() {
        return this.f40034a;
    }

    public final boolean m() {
        return this.f40049p.q1();
    }

    public final I.e n() {
        return this.f40037d;
    }

    public final InterfaceC2686b o() {
        return this.f40050q;
    }

    public final boolean p() {
        return this.f40047n;
    }

    public final boolean q() {
        return this.f40046m;
    }

    public final boolean r() {
        return this.f40039f;
    }

    public final boolean s() {
        return this.f40040g;
    }

    public final boolean t() {
        return this.f40038e;
    }

    public final U u() {
        return this.f40050q;
    }

    public final W v() {
        return this.f40049p;
    }

    public final boolean w() {
        return this.f40049p.t1();
    }

    public final int x() {
        return this.f40041h;
    }

    public final int y() {
        return this.f40042i;
    }

    public final AbstractC2691d0 z() {
        return this.f40034a.q0().n();
    }
}
