package p198o0;

import K0.n;
import Ma.D;
import Ma.g;
import androidx.compose.ui.layout.m;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p026bb.p;
import p044d0.C2331c;
import p170m0.AbstractC2658a;
import p170m0.r;

/* JADX INFO: loaded from: classes.dex */
public final class W extends m implements r, InterfaceC2686b, Y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f40139A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f40141C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f40142D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Function1 f40143E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private C2331c f40144F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f40145G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f40146H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Object f40147I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f40148J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f40149K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f40150L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f40151M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f40152N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final AbstractC2684a f40153O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final I.c f40154P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f40155Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f40156R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f40157S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final p012ab.a f40158T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final p012ab.a f40159U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f40160V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f40161W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private Function1 f40162X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private C2331c f40163Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private long f40164Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f40165a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final p012ab.a f40166b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f40167c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f40168d0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final N f40169v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f40170w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f40173z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f40171x = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f40172y = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private I.g f40140B = I.g.NotUsed;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f40175b;

        static {
            int[] iArr = new int[I.e.values().length];
            try {
                iArr[I.e.Measuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[I.e.LayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40174a = iArr;
            int[] iArr2 = new int[I.g.values().length];
            try {
                iArr2[I.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[I.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f40175b = iArr2;
        }
    }

    static final class b extends p implements p012ab.a {

        static final class a extends p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final a f40177r = new a();

            a() {
                super(1);
            }

            public final void a(InterfaceC2686b interfaceC2686b) {
                interfaceC2686b.y().t(false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((InterfaceC2686b) obj);
                return D.f10906a;
            }
        }

        /* JADX INFO: renamed from: o0.W$b$b, reason: collision with other inner class name */
        static final class C0535b extends p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final C0535b f40178r = new C0535b();

            C0535b() {
                super(1);
            }

            public final void a(InterfaceC2686b interfaceC2686b) {
                interfaceC2686b.y().q(interfaceC2686b.y().l());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((InterfaceC2686b) obj);
                return D.f10906a;
            }
        }

        b() {
            super(0);
        }

        public final void a() {
            W.this.l1();
            W.this.a0(a.f40177r);
            W.this.S().q1().z();
            W.this.k1();
            W.this.a0(C0535b.f40178r);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class c extends p implements p012ab.a {
        c() {
            super(0);
        }

        public final void a() {
            W.this.v1().U(W.this.f40157S);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class d extends p implements p012ab.a {
        d() {
            super(0);
        }

        public final void a() {
            m.a placementScope;
            AbstractC2691d0 abstractC2691d0T2 = W.this.v1().t2();
            if (abstractC2691d0T2 == null || (placementScope = abstractC2691d0T2.s1()) == null) {
                placementScope = M.b(W.this.p1()).getPlacementScope();
            }
            m.a aVar = placementScope;
            W w10 = W.this;
            Function1 function1 = w10.f40162X;
            C2331c c2331c = w10.f40163Y;
            if (c2331c != null) {
                aVar.b0(w10.v1(), w10.f40164Z, c2331c, w10.f40165a0);
            } else if (function1 == null) {
                aVar.N(w10.v1(), w10.f40164Z, w10.f40165a0);
            } else {
                aVar.a0(w10.v1(), w10.f40164Z, w10.f40165a0, function1);
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class e extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final e f40181r = new e();

        e() {
            super(1);
        }

        public final void a(InterfaceC2686b interfaceC2686b) {
            interfaceC2686b.y().u(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((InterfaceC2686b) obj);
            return D.f10906a;
        }
    }

    public W(N n10) {
        this.f40169v = n10;
        n.a aVar = n.f8087b;
        this.f40142D = aVar.b();
        this.f40146H = true;
        this.f40153O = new J(this);
        this.f40154P = new I.c(new W[16], 0);
        this.f40155Q = true;
        this.f40157S = K0.c.b(0, 0, 0, 0, 15, null);
        this.f40158T = new c();
        this.f40159U = new b();
        this.f40164Z = aVar.b();
        this.f40166b0 = new d();
    }

    private final void F1() {
        boolean zO = o();
        T1(true);
        I iP1 = p1();
        if (!zO) {
            iP1.W().M2();
            if (iP1.k0()) {
                I.w1(iP1, true, false, false, 6, null);
            } else if (iP1.f0()) {
                I.s1(iP1, true, false, false, 6, null);
            }
        }
        AbstractC2691d0 abstractC2691d0S2 = iP1.W().s2();
        for (AbstractC2691d0 abstractC2691d0S0 = iP1.s0(); !p026bb.n.c(abstractC2691d0S0, abstractC2691d0S2) && abstractC2691d0S0 != null; abstractC2691d0S0 = abstractC2691d0S0.s2()) {
            if (abstractC2691d0S0.j2()) {
                abstractC2691d0S0.C2();
            }
        }
        I.c cVarF0 = iP1.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (i11.x0() != Integer.MAX_VALUE) {
                i11.j0().F1();
                iP1.x1(i11);
            }
        }
    }

    private final void G1() {
        if (o()) {
            T1(false);
            I iP1 = p1();
            AbstractC2691d0 abstractC2691d0S2 = iP1.W().s2();
            for (AbstractC2691d0 abstractC2691d0S0 = iP1.s0(); !p026bb.n.c(abstractC2691d0S0, abstractC2691d0S2) && abstractC2691d0S0 != null; abstractC2691d0S0 = abstractC2691d0S0.s2()) {
                abstractC2691d0S0.O2();
                abstractC2691d0S0.V2();
            }
            I.c cVarF0 = p1().F0();
            Object[] objArr = cVarF0.f7230q;
            int iO = cVarF0.o();
            for (int i10 = 0; i10 < iO; i10++) {
                ((I) objArr[i10]).j0().G1();
            }
        }
    }

    private final void I1() {
        I.c cVarF0 = p1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (i11.k0() && i11.m0() == I.g.InMeasureBlock && I.l1(i11, null, 1, null)) {
                I.w1(p1(), false, false, false, 7, null);
            }
        }
    }

    private final void M1(long j10, float f10, Function1 function1, C2331c c2331c) {
        if (p1().x()) {
            p156l0.a.a("place is called on a deactivated node");
        }
        R1(I.e.LayingOut);
        this.f40142D = j10;
        this.f40145G = f10;
        this.f40143E = function1;
        this.f40144F = c2331c;
        this.f40161W = false;
        n0 n0VarB = M.b(p1());
        if (this.f40151M || !o()) {
            y().r(false);
            this.f40169v.N(false);
            this.f40162X = function1;
            this.f40164Z = j10;
            this.f40165a0 = f10;
            this.f40163Y = c2331c;
            n0VarB.getSnapshotObserver().b(p1(), false, this.f40166b0);
        } else {
            v1().S2(j10, f10, function1, c2331c);
            K1();
        }
        R1(I.e.Idle);
        this.f40139A = true;
    }

    private final void N1(long j10, float f10, Function1 function1, C2331c c2331c) throws Throwable {
        m.a placementScope;
        I iP1 = p1();
        boolean z10 = true;
        try {
            this.f40149K = true;
            if (!n.f(j10, this.f40142D) || this.f40167c0) {
                if (this.f40169v.e() || this.f40169v.f() || this.f40167c0) {
                    this.f40151M = true;
                    this.f40167c0 = false;
                }
                H1();
            }
            U uS1 = s1();
            if (uS1 != null && uS1.u1()) {
                AbstractC2691d0 abstractC2691d0T2 = v1().t2();
                if (abstractC2691d0T2 == null || (placementScope = abstractC2691d0T2.s1()) == null) {
                    placementScope = M.b(p1()).getPlacementScope();
                }
                m.a aVar = placementScope;
                U uS2 = s1();
                p026bb.n.d(uS2);
                I iW0 = p1().w0();
                if (iW0 != null) {
                    iW0.b0().X(0);
                }
                uS2.R1(Integer.MAX_VALUE);
                m.a.L(aVar, uS2, n.g(j10), n.h(j10), 0.0f, 4, null);
            }
            U uS3 = s1();
            if (uS3 == null || uS3.w1()) {
                z10 = false;
            }
            if (z10) {
                p156l0.a.b("Error: Placement happened before lookahead.");
            }
            M1(j10, f10, function1, c2331c);
            D d10 = D.f10906a;
        } catch (Throwable th) {
            iP1.A1(th);
            throw new g();
        }
    }

    private final void V1(I i10) {
        I.g gVar;
        I iW0 = i10.w0();
        if (iW0 == null) {
            this.f40140B = I.g.NotUsed;
            return;
        }
        if (!(this.f40140B == I.g.NotUsed || i10.L())) {
            p156l0.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i11 = a.f40174a[iW0.d0().ordinal()];
        if (i11 == 1) {
            gVar = I.g.InMeasureBlock;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + iW0.d0());
            }
            gVar = I.g.InLayoutBlock;
        }
        this.f40140B = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k1() {
        I iP1 = p1();
        I.c cVarF0 = iP1.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (i11.j0().f40171x != i11.x0()) {
                iP1.h1();
                iP1.L0();
                if (i11.x0() == Integer.MAX_VALUE) {
                    if (i11.b0().h()) {
                        U uG0 = i11.g0();
                        p026bb.n.d(uG0);
                        uG0.A1(false);
                    }
                    i11.j0().G1();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l1() {
        this.f40169v.Y(0);
        I.c cVarF0 = p1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            W wJ0 = ((I) objArr[i10]).j0();
            wJ0.f40171x = wJ0.f40172y;
            wJ0.f40172y = Integer.MAX_VALUE;
            wJ0.f40149K = false;
            if (wJ0.f40140B == I.g.InLayoutBlock) {
                wJ0.f40140B = I.g.NotUsed;
            }
        }
    }

    private final U s1() {
        return this.f40169v.u();
    }

    @Override // androidx.compose.ui.layout.m
    public int A0() {
        return v1().A0();
    }

    public final void A1() {
        this.f40146H = true;
    }

    public final boolean B1() {
        return this.f40149K;
    }

    public final void C1() {
        this.f40169v.P(true);
    }

    public final void D1() {
        this.f40151M = true;
        this.f40152N = true;
    }

    public final void E1() {
        this.f40150L = true;
    }

    @Override // p198o0.InterfaceC2686b
    public Map H() {
        if (!this.f40141C) {
            if (r1() == I.e.Measuring) {
                y().s(true);
                if (y().g()) {
                    D1();
                }
            } else {
                y().r(true);
            }
        }
        S().E1(true);
        N();
        S().E1(false);
        return y().h();
    }

    public final void H1() {
        if (this.f40169v.c() > 0) {
            I.c cVarF0 = p1().F0();
            Object[] objArr = cVarF0.f7230q;
            int iO = cVarF0.o();
            for (int i10 = 0; i10 < iO; i10++) {
                I i11 = (I) objArr[i10];
                N nB0 = i11.b0();
                if ((nB0.f() || nB0.e()) && !nB0.m()) {
                    I.u1(i11, false, 1, null);
                }
                nB0.v().H1();
            }
        }
    }

    @Override // p198o0.InterfaceC2686b
    public InterfaceC2686b I() {
        N nB0;
        I iW0 = p1().w0();
        if (iW0 == null || (nB0 = iW0.b0()) == null) {
            return null;
        }
        return nB0.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m
    public void I0(long j10, float f10, C2331c c2331c) throws Throwable {
        N1(j10, f10, null, c2331c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m
    public void J0(long j10, float f10, Function1 function1) throws Throwable {
        N1(j10, f10, function1, null);
    }

    public final void J1() {
        this.f40172y = Integer.MAX_VALUE;
        this.f40171x = Integer.MAX_VALUE;
        T1(false);
    }

    @Override // p198o0.Y
    public void K(boolean z10) {
        if (z10 != v1().x1()) {
            v1().D1(z10);
            this.f40167c0 = true;
        }
        U1(z10);
    }

    public final void K1() {
        this.f40161W = true;
        I iW0 = p1().w0();
        float fU2 = S().u2();
        I iP1 = p1();
        AbstractC2691d0 abstractC2691d0S0 = iP1.s0();
        AbstractC2691d0 abstractC2691d0W = iP1.W();
        while (abstractC2691d0S0 != abstractC2691d0W) {
            p026bb.n.e(abstractC2691d0S0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            E e10 = (E) abstractC2691d0S0;
            fU2 += e10.u2();
            abstractC2691d0S0 = e10.s2();
        }
        if (fU2 != this.f40160V) {
            this.f40160V = fU2;
            if (iW0 != null) {
                iW0.h1();
            }
            if (iW0 != null) {
                iW0.L0();
            }
        }
        if (o()) {
            p1().W().M2();
        } else {
            if (iW0 != null) {
                iW0.L0();
            }
            F1();
            if (this.f40170w && iW0 != null) {
                I.u1(iW0, false, 1, null);
            }
        }
        if (iW0 == null) {
            this.f40172y = 0;
        } else if (!this.f40170w && iW0.d0() == I.e.LayingOut) {
            if (!(this.f40172y == Integer.MAX_VALUE)) {
                p156l0.a.b("Place was called on a node which was placed already");
            }
            this.f40172y = iW0.b0().y();
            N nB0 = iW0.b0();
            nB0.Y(nB0.y() + 1);
        }
        N();
    }

    @Override // p170m0.u
    public int L(AbstractC2658a abstractC2658a) {
        I iW0 = p1().w0();
        if ((iW0 != null ? iW0.d0() : null) == I.e.Measuring) {
            y().u(true);
        } else {
            I iW1 = p1().w0();
            if ((iW1 != null ? iW1.d0() : null) == I.e.LayingOut) {
                y().t(true);
            }
        }
        this.f40141C = true;
        int iL = v1().L(abstractC2658a);
        this.f40141C = false;
        return iL;
    }

    public final void L1(long j10) {
        I.e eVarR1 = r1();
        I.e eVar = I.e.Idle;
        if (!(eVarR1 == eVar)) {
            p156l0.a.b("layout state is not idle before measure starts");
        }
        this.f40157S = j10;
        I.e eVar2 = I.e.Measuring;
        R1(eVar2);
        this.f40150L = false;
        M.b(p1()).getSnapshotObserver().f(p1(), false, this.f40158T);
        if (r1() == eVar2) {
            D1();
            R1(eVar);
        }
    }

    @Override // p198o0.InterfaceC2686b
    public void N() {
        this.f40156R = true;
        y().o();
        if (this.f40151M) {
            I1();
        }
        if (this.f40152N || (!this.f40141C && !S().y1() && this.f40151M)) {
            this.f40151M = false;
            I.e eVarR1 = r1();
            R1(I.e.LayingOut);
            this.f40169v.O(false);
            I iP1 = p1();
            M.b(iP1).getSnapshotObserver().d(iP1, false, this.f40159U);
            R1(eVarR1);
            if (S().y1() && this.f40169v.f()) {
                requestLayout();
            }
            this.f40152N = false;
        }
        if (y().l()) {
            y().q(true);
        }
        if (y().g() && y().k()) {
            y().n();
        }
        this.f40156R = false;
    }

    public final boolean O1(long j10) throws Throwable {
        I iP1 = p1();
        try {
            if (p1().x()) {
                p156l0.a.a("measure is called on a deactivated node");
            }
            n0 n0VarB = M.b(p1());
            I iW0 = p1().w0();
            boolean z10 = true;
            p1().B1(p1().L() || (iW0 != null && iW0.L()));
            if (!p1().k0() && K0.b.f(B0(), j10)) {
                n0.p(n0VarB, p1(), false, 2, null);
                p1().z1();
                return false;
            }
            y().s(false);
            a0(e.f40181r);
            this.f40173z = true;
            long jG = v1().g();
            N0(j10);
            L1(j10);
            if (K0.r.e(v1().g(), jG) && v1().C0() == C0() && v1().t0() == t0()) {
                z10 = false;
            }
            K0(K0.r.c((((long) v1().t0()) & 4294967295L) | (((long) v1().C0()) << 32)));
            return z10;
        } catch (Throwable th) {
            iP1.A1(th);
            throw new g();
        }
    }

    public final void P1() {
        W w10;
        I iW0;
        try {
            this.f40170w = true;
            if (!this.f40139A) {
                p156l0.a.b("replace called on unplaced item");
            }
            boolean zO = o();
            w10 = this;
            try {
                w10.M1(this.f40142D, this.f40145G, this.f40143E, this.f40144F);
                if (zO && !w10.f40161W && (iW0 = p1().w0()) != null) {
                    I.u1(iW0, false, 1, null);
                }
                w10.f40170w = false;
            } catch (Throwable th) {
                th = th;
                try {
                    p1().A1(th);
                    throw new g();
                } catch (Throwable th2) {
                    w10.f40170w = false;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            w10 = this;
        }
    }

    public final void Q1(boolean z10) {
        this.f40155Q = z10;
    }

    public final void R1(I.e eVar) {
        this.f40169v.R(eVar);
    }

    @Override // p198o0.InterfaceC2686b
    public AbstractC2691d0 S() {
        return p1().W();
    }

    public final void S1(I.g gVar) {
        this.f40140B = gVar;
    }

    public void T1(boolean z10) {
        this.f40148J = z10;
    }

    @Override // p170m0.r
    public m U(long j10) throws Throwable {
        I.g gVarZ = p1().Z();
        I.g gVar = I.g.NotUsed;
        if (gVarZ == gVar) {
            p1().A();
        }
        if (O.a(p1())) {
            U uS1 = s1();
            p026bb.n.d(uS1);
            uS1.Q1(gVar);
            uS1.U(j10);
        }
        V1(p1());
        O1(j10);
        return this;
    }

    public void U1(boolean z10) {
        this.f40168d0 = z10;
    }

    public final boolean W1() {
        if ((b() == null && v1().b() == null) || !this.f40146H) {
            return false;
        }
        this.f40146H = false;
        this.f40147I = v1().b();
        return true;
    }

    @Override // p198o0.InterfaceC2686b
    public void a0(Function1 function1) {
        I.c cVarF0 = p1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            function1.c(((I) objArr[i10]).b0().b());
        }
    }

    @Override // p170m0.u, p170m0.g
    public Object b() {
        return this.f40147I;
    }

    @Override // p198o0.InterfaceC2686b
    public void e0() {
        I.w1(p1(), false, false, false, 7, null);
    }

    public final List m1() {
        p1().N1();
        if (!this.f40155Q) {
            return this.f40154P.k();
        }
        I iP1 = p1();
        I.c cVar = this.f40154P;
        I.c cVarF0 = iP1.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (cVar.o() <= i10) {
                cVar.b(i11.b0().v());
            } else {
                cVar.y(i10, i11.b0().v());
            }
        }
        cVar.u(iP1.O().size(), cVar.o());
        this.f40155Q = false;
        return this.f40154P.k();
    }

    public final K0.b n1() {
        if (this.f40173z) {
            return K0.b.a(B0());
        }
        return null;
    }

    @Override // p198o0.InterfaceC2686b
    public boolean o() {
        return this.f40148J;
    }

    public final boolean o1() {
        return this.f40156R;
    }

    public final I p1() {
        return this.f40169v.l();
    }

    public final boolean q1() {
        return this.f40151M;
    }

    public final I.e r1() {
        return this.f40169v.n();
    }

    @Override // p198o0.InterfaceC2686b
    public void requestLayout() {
        I.u1(p1(), false, 1, null);
    }

    public final boolean t1() {
        return this.f40150L;
    }

    public final I.g u1() {
        return this.f40140B;
    }

    @Override // androidx.compose.ui.layout.m
    public int v0() {
        return v1().v0();
    }

    public final AbstractC2691d0 v1() {
        return this.f40169v.z();
    }

    public final int w1() {
        return this.f40172y;
    }

    public final boolean x1() {
        return this.f40139A;
    }

    @Override // p198o0.InterfaceC2686b
    public AbstractC2684a y() {
        return this.f40153O;
    }

    public final float y1() {
        return this.f40160V;
    }

    public final void z1(boolean z10) {
        I i10;
        I iW0 = p1().w0();
        I.g gVarZ = p1().Z();
        if (iW0 == null || gVarZ == I.g.NotUsed) {
            return;
        }
        do {
            i10 = iW0;
            if (i10.Z() != gVarZ) {
                break;
            } else {
                iW0 = i10.w0();
            }
        } while (iW0 != null);
        int i11 = a.f40175b[gVarZ.ordinal()];
        if (i11 == 1) {
            I.w1(i10, z10, false, false, 6, null);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            i10.t1(z10);
        }
    }
}
