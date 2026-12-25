package p198o0;

import K0.n;
import Ma.D;
import Ma.g;
import androidx.compose.ui.layout.m;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import p026bb.p;
import p044d0.C2331c;
import p170m0.AbstractC2658a;
import p170m0.r;

/* JADX INFO: loaded from: classes.dex */
public final class U extends m implements r, InterfaceC2686b, Y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f40086A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f40087B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f40088C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private K0.b f40089D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f40091F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Function1 f40092G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private C2331c f40093H;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f40098M;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f40101P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f40102Q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final N f40103v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f40104w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f40105x = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f40106y = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private I.g f40107z = I.g.NotUsed;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f40090E = n.f8087b.b();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private a f40094I = a.IsNotPlaced;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final AbstractC2684a f40095J = new Q(this);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final I.c f40096K = new I.c(new U[16], 0);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f40097L = true;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f40099N = true;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Object f40100O = s1().b();

    private enum a {
        IsPlacedInLookahead,
        IsPlacedInApproach,
        IsNotPlaced;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f40112u = Ta.a.a(a());
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f40114b;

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
                iArr[I.e.LayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[I.e.LookaheadLayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f40113a = iArr;
            int[] iArr2 = new int[I.g.values().length];
            try {
                iArr2[I.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[I.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f40114b = iArr2;
        }
    }

    static final class c extends p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ T f40116s;

        static final class a extends p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final a f40117r = new a();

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

        static final class b extends p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final b f40118r = new b();

            b() {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(T t10) {
            super(0);
            this.f40116s = t10;
        }

        public final void a() {
            U.this.j1();
            U.this.a0(a.f40117r);
            T tM2 = U.this.S().m2();
            if (tM2 != null) {
                boolean zY1 = tM2.y1();
                List listO = U.this.o1().O();
                int size = listO.size();
                for (int i10 = 0; i10 < size; i10++) {
                    T tM3 = ((I) listO.get(i10)).s0().m2();
                    if (tM3 != null) {
                        tM3.E1(zY1);
                    }
                }
            }
            this.f40116s.q1().z();
            T tM4 = U.this.S().m2();
            if (tM4 != null) {
                tM4.y1();
                List listO2 = U.this.o1().O();
                int size2 = listO2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    T tM5 = ((I) listO2.get(i11)).s0().m2();
                    if (tM5 != null) {
                        tM5.E1(false);
                    }
                }
            }
            U.this.e1();
            U.this.a0(b.f40118r);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class d extends p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f40120s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j10) {
            super(0);
            this.f40120s = j10;
        }

        public final void a() {
            T tM2 = U.this.v1().m2();
            p026bb.n.d(tM2);
            tM2.U(this.f40120s);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class e extends p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ n0 f40122s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ long f40123t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n0 n0Var, long j10) {
            super(0);
            this.f40122s = n0Var;
            this.f40123t = j10;
        }

        public final void a() {
            T tM2;
            m.a aVarS1 = null;
            if (O.a(U.this.o1()) || U.this.f40103v.h()) {
                AbstractC2691d0 abstractC2691d0T2 = U.this.v1().t2();
                if (abstractC2691d0T2 != null) {
                    aVarS1 = abstractC2691d0T2.s1();
                }
            } else {
                AbstractC2691d0 abstractC2691d0T3 = U.this.v1().t2();
                if (abstractC2691d0T3 != null && (tM2 = abstractC2691d0T3.m2()) != null) {
                    aVarS1 = tM2.s1();
                }
            }
            if (aVarS1 == null) {
                aVarS1 = this.f40122s.getPlacementScope();
            }
            U u10 = U.this;
            long j10 = this.f40123t;
            T tM3 = u10.v1().m2();
            p026bb.n.d(tM3);
            m.a.P(aVarS1, tM3, j10, 0.0f, 2, null);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class f extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final f f40124r = new f();

        f() {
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

    public U(N n10) {
        this.f40103v = n10;
    }

    private final void B1() {
        a aVar = this.f40094I;
        if (l1()) {
            this.f40094I = a.IsPlacedInApproach;
        } else {
            this.f40094I = a.IsPlacedInLookahead;
        }
        if (aVar != a.IsPlacedInLookahead && this.f40103v.t()) {
            I.s1(o1(), true, false, false, 6, null);
        }
        I.c cVarF0 = o1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            U uG0 = i11.g0();
            if (uG0 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (uG0.f40106y != Integer.MAX_VALUE) {
                uG0.B1();
                i11.x1(i11);
            }
        }
    }

    private final void E1() {
        I.c cVarF0 = o1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (i11.f0() && i11.n0() == I.g.InMeasureBlock) {
                U u10 = i11.b0().u();
                p026bb.n.d(u10);
                K0.b bVarK = i11.b0().k();
                p026bb.n.d(bVarK);
                if (u10.J1(bVarK.q())) {
                    I.s1(o1(), false, false, false, 7, null);
                }
            }
        }
    }

    private final void I1(long j10, float f10, Function1 function1, C2331c c2331c) throws Throwable {
        I iO1 = o1();
        try {
            I iW0 = o1().w0();
            I.e eVarD0 = iW0 != null ? iW0.d0() : null;
            I.e eVar = I.e.LookaheadLayingOut;
            if (eVarD0 == eVar) {
                this.f40103v.Q(false);
            }
            if (o1().x()) {
                p156l0.a.a("place is called on a deactivated node");
            }
            O1(eVar);
            this.f40087B = true;
            this.f40102Q = false;
            if (!n.f(j10, this.f40090E)) {
                if (this.f40103v.p() || this.f40103v.q()) {
                    M1(true);
                }
                C1();
            }
            n0 n0VarB = M.b(o1());
            if (p1() || !o()) {
                this.f40103v.S(false);
                y().r(false);
                p0.c(n0VarB.getSnapshotObserver(), o1(), false, new e(n0VarB, j10), 2, null);
            } else {
                T tM2 = v1().m2();
                p026bb.n.d(tM2);
                tM2.Q1(j10);
                G1();
            }
            this.f40090E = j10;
            this.f40091F = f10;
            this.f40092G = function1;
            this.f40093H = c2331c;
            O1(I.e.Idle);
            D d10 = D.f10906a;
        } catch (Throwable th) {
            iO1.A1(th);
            throw new g();
        }
    }

    private final void M1(boolean z10) {
        this.f40103v.U(z10);
    }

    private final void N1(boolean z10) {
        this.f40103v.V(z10);
    }

    private final void O1(I.e eVar) {
        this.f40103v.R(eVar);
    }

    private final void P1(boolean z10) {
        this.f40103v.W(z10);
    }

    private final void T1(I i10) {
        I.g gVar;
        I iW0 = i10.w0();
        if (iW0 == null) {
            this.f40107z = I.g.NotUsed;
            return;
        }
        if (!(this.f40107z == I.g.NotUsed || i10.L())) {
            p156l0.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i11 = b.f40113a[iW0.d0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            gVar = I.g.InMeasureBlock;
        } else {
            if (i11 != 3 && i11 != 4) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + iW0.d0());
            }
            gVar = I.g.InLayoutBlock;
        }
        this.f40107z = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e1() {
        I.c cVarF0 = o1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            U u10 = ((I) objArr[i10]).b0().u();
            p026bb.n.d(u10);
            int i11 = u10.f40105x;
            int i12 = u10.f40106y;
            if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                u10.A1(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j1() {
        this.f40103v.X(0);
        I.c cVarF0 = o1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            U u10 = ((I) objArr[i10]).b0().u();
            p026bb.n.d(u10);
            u10.f40105x = u10.f40106y;
            u10.f40106y = Integer.MAX_VALUE;
            if (u10.f40107z == I.g.InLayoutBlock) {
                u10.f40107z = I.g.NotUsed;
            }
        }
    }

    private final boolean l1() {
        return this.f40103v.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final I o1() {
        return this.f40103v.l();
    }

    private final boolean p1() {
        return this.f40103v.r();
    }

    private final boolean q1() {
        return this.f40103v.s();
    }

    private final I.e r1() {
        return this.f40103v.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC2691d0 v1() {
        return this.f40103v.z();
    }

    public final void A1(boolean z10) {
        if (z10 && l1()) {
            return;
        }
        if (z10 || l1()) {
            this.f40094I = a.IsNotPlaced;
            I.c cVarF0 = o1().F0();
            Object[] objArr = cVarF0.f7230q;
            int iO = cVarF0.o();
            for (int i10 = 0; i10 < iO; i10++) {
                U u10 = ((I) objArr[i10]).b0().u();
                p026bb.n.d(u10);
                u10.A1(true);
            }
        }
    }

    public final void C1() {
        if (this.f40103v.d() > 0) {
            I.c cVarF0 = o1().F0();
            Object[] objArr = cVarF0.f7230q;
            int iO = cVarF0.o();
            for (int i10 = 0; i10 < iO; i10++) {
                I i11 = (I) objArr[i10];
                N nB0 = i11.b0();
                if ((nB0.q() || nB0.p()) && !nB0.r()) {
                    I.q1(i11, false, 1, null);
                }
                U u10 = nB0.u();
                if (u10 != null) {
                    u10.C1();
                }
            }
        }
    }

    public final void D1() {
        this.f40094I = a.IsPlacedInLookahead;
    }

    public final void F1() {
        this.f40106y = Integer.MAX_VALUE;
        this.f40105x = Integer.MAX_VALUE;
        this.f40094I = a.IsNotPlaced;
    }

    public final void G1() {
        this.f40102Q = true;
        I iW0 = o1().w0();
        if ((this.f40094I != a.IsPlacedInLookahead && !l1()) || (this.f40094I != a.IsPlacedInApproach && l1())) {
            B1();
            if (this.f40104w && iW0 != null) {
                I.q1(iW0, false, 1, null);
            }
        }
        if (iW0 == null) {
            this.f40106y = 0;
        } else if (!this.f40104w && (iW0.d0() == I.e.LayingOut || iW0.d0() == I.e.LookaheadLayingOut)) {
            if (!(this.f40106y == Integer.MAX_VALUE)) {
                p156l0.a.b("Place was called on a node which was placed already");
            }
            this.f40106y = iW0.b0().x();
            N nB0 = iW0.b0();
            nB0.X(nB0.x() + 1);
        }
        N();
    }

    @Override // p198o0.InterfaceC2686b
    public Map H() {
        if (!this.f40086A) {
            if (r1() == I.e.LookaheadMeasuring) {
                y().s(true);
                if (y().g()) {
                    this.f40103v.E();
                }
            } else {
                y().r(true);
            }
        }
        T tM2 = S().m2();
        if (tM2 != null) {
            tM2.E1(true);
        }
        N();
        T tM3 = S().m2();
        if (tM3 != null) {
            tM3.E1(false);
        }
        return y().h();
    }

    public final void H1(long j10) {
        O1(I.e.LookaheadMeasuring);
        P1(false);
        p0.g(M.b(o1()).getSnapshotObserver(), o1(), false, new d(j10), 2, null);
        z1();
        if (O.a(o1())) {
            s1().D1();
        } else {
            s1().E1();
        }
        O1(I.e.Idle);
    }

    @Override // p198o0.InterfaceC2686b
    public InterfaceC2686b I() {
        N nB0;
        I iW0 = o1().w0();
        if (iW0 == null || (nB0 = iW0.b0()) == null) {
            return null;
        }
        return nB0.o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m
    public void I0(long j10, float f10, C2331c c2331c) throws Throwable {
        I1(j10, f10, null, c2331c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m
    public void J0(long j10, float f10, Function1 function1) throws Throwable {
        I1(j10, f10, function1, null);
    }

    public final boolean J1(long j10) throws Throwable {
        long jC;
        I iO1 = o1();
        try {
            if (o1().x()) {
                p156l0.a.a("measure is called on a deactivated node");
            }
            I iW0 = o1().w0();
            o1().B1(o1().L() || (iW0 != null && iW0.L()));
            if (!o1().f0()) {
                K0.b bVar = this.f40089D;
                if (bVar == null ? false : K0.b.f(bVar.q(), j10)) {
                    n0 n0VarV0 = o1().v0();
                    if (n0VarV0 != null) {
                        n0VarV0.k(o1(), true);
                    }
                    o1().z1();
                    return false;
                }
            }
            this.f40089D = K0.b.a(j10);
            N0(j10);
            y().s(false);
            a0(f.f40124r);
            if (this.f40088C) {
                jC = x0();
            } else {
                long j11 = Integer.MIN_VALUE;
                jC = K0.r.c((j11 & 4294967295L) | (j11 << 32));
            }
            this.f40088C = true;
            T tM2 = v1().m2();
            if (!(tM2 != null)) {
                p156l0.a.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            this.f40103v.J(j10);
            K0(K0.r.c((((long) tM2.t0()) & 4294967295L) | (((long) tM2.C0()) << 32)));
            return (((int) (jC >> 32)) == tM2.C0() && ((int) (jC & 4294967295L)) == tM2.t0()) ? false : true;
        } catch (Throwable th) {
            iO1.A1(th);
            throw new g();
        }
    }

    @Override // p198o0.Y
    public void K(boolean z10) {
        T tM2;
        T tM3 = v1().m2();
        if (!p026bb.n.c(Boolean.valueOf(z10), tM3 != null ? Boolean.valueOf(tM3.x1()) : null) && (tM2 = v1().m2()) != null) {
            tM2.D1(z10);
        }
        S1(z10);
    }

    public final void K1() {
        U u10;
        I iW0;
        try {
            this.f40104w = true;
            if (!this.f40087B) {
                p156l0.a.b("replace() called on item that was not placed");
            }
            this.f40102Q = false;
            boolean zO = o();
            u10 = this;
            try {
                u10.I1(this.f40090E, 0.0f, this.f40092G, this.f40093H);
                if (zO && !u10.f40102Q && (iW0 = o1().w0()) != null) {
                    I.q1(iW0, false, 1, null);
                }
                u10.f40104w = false;
            } catch (Throwable th) {
                th = th;
                u10.f40104w = false;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            u10 = this;
        }
    }

    @Override // p170m0.u
    public int L(AbstractC2658a abstractC2658a) {
        I iW0 = o1().w0();
        if ((iW0 != null ? iW0.d0() : null) == I.e.LookaheadMeasuring) {
            y().u(true);
        } else {
            I iW1 = o1().w0();
            if ((iW1 != null ? iW1.d0() : null) == I.e.LookaheadLayingOut) {
                y().t(true);
            }
        }
        this.f40086A = true;
        T tM2 = v1().m2();
        p026bb.n.d(tM2);
        int iL = tM2.L(abstractC2658a);
        this.f40086A = false;
        return iL;
    }

    public final void L1(boolean z10) {
        this.f40097L = z10;
    }

    @Override // p198o0.InterfaceC2686b
    public void N() {
        this.f40098M = true;
        y().o();
        if (p1()) {
            E1();
        }
        T tM2 = S().m2();
        p026bb.n.d(tM2);
        if (q1() || (!this.f40086A && !tM2.y1() && p1())) {
            M1(false);
            I.e eVarR1 = r1();
            O1(I.e.LookaheadLayingOut);
            n0 n0VarB = M.b(o1());
            this.f40103v.T(false);
            p0.e(n0VarB.getSnapshotObserver(), o1(), false, new c(tM2), 2, null);
            O1(eVarR1);
            if (this.f40103v.q() && tM2.y1()) {
                requestLayout();
            }
            N1(false);
        }
        if (y().l()) {
            y().q(true);
        }
        if (y().g() && y().k()) {
            y().n();
        }
        this.f40098M = false;
    }

    public final void Q1(I.g gVar) {
        this.f40107z = gVar;
    }

    public final void R1(int i10) {
        this.f40106y = i10;
    }

    @Override // p198o0.InterfaceC2686b
    public AbstractC2691d0 S() {
        return o1().W();
    }

    public void S1(boolean z10) {
        this.f40101P = z10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    @Override // p170m0.r
    public m U(long j10) throws Throwable {
        I iW0 = o1().w0();
        if ((iW0 != null ? iW0.d0() : null) == I.e.LookaheadMeasuring) {
            this.f40103v.P(false);
        } else {
            I iW1 = o1().w0();
            if ((iW1 != null ? iW1.d0() : null) == I.e.LookaheadLayingOut) {
                this.f40103v.P(false);
            }
        }
        T1(o1());
        if (o1().Z() == I.g.NotUsed) {
            o1().A();
        }
        J1(j10);
        return this;
    }

    public final boolean U1() {
        if (b() == null) {
            T tM2 = v1().m2();
            p026bb.n.d(tM2);
            if (tM2.b() == null) {
                return false;
            }
        }
        if (!this.f40099N) {
            return false;
        }
        this.f40099N = false;
        T tM3 = v1().m2();
        p026bb.n.d(tM3);
        this.f40100O = tM3.b();
        return true;
    }

    @Override // p198o0.InterfaceC2686b
    public void a0(Function1 function1) {
        I.c cVarF0 = o1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            InterfaceC2686b interfaceC2686bO = ((I) objArr[i10]).b0().o();
            p026bb.n.d(interfaceC2686bO);
            function1.c(interfaceC2686bO);
        }
    }

    @Override // p170m0.u, p170m0.g
    public Object b() {
        return this.f40100O;
    }

    @Override // p198o0.InterfaceC2686b
    public void e0() {
        I.s1(o1(), false, false, false, 7, null);
    }

    public final List k1() {
        o1().O();
        if (!this.f40097L) {
            return this.f40096K.k();
        }
        I iO1 = o1();
        I.c cVar = this.f40096K;
        I.c cVarF0 = iO1.F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (cVar.o() <= i10) {
                U u10 = i11.b0().u();
                p026bb.n.d(u10);
                cVar.b(u10);
            } else {
                U u11 = i11.b0().u();
                p026bb.n.d(u11);
                cVar.y(i10, u11);
            }
        }
        cVar.u(iO1.O().size(), cVar.o());
        this.f40097L = false;
        return this.f40096K.k();
    }

    public final K0.b m1() {
        return this.f40089D;
    }

    public final boolean n1() {
        return this.f40098M;
    }

    @Override // p198o0.InterfaceC2686b
    public boolean o() {
        return this.f40094I != a.IsNotPlaced;
    }

    @Override // p198o0.InterfaceC2686b
    public void requestLayout() {
        I.q1(o1(), false, 1, null);
    }

    public final W s1() {
        return this.f40103v.v();
    }

    public final I.g t1() {
        return this.f40107z;
    }

    public final boolean u1() {
        if (O.a(o1())) {
            return true;
        }
        if (this.f40094I == a.IsNotPlaced && !this.f40103v.g()) {
            this.f40103v.Q(true);
        }
        return l1();
    }

    public final boolean w1() {
        return this.f40087B;
    }

    public final void x1(boolean z10) {
        I i10;
        I iW0 = o1().w0();
        I.g gVarZ = o1().Z();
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
        int i11 = b.f40114b[gVarZ.ordinal()];
        if (i11 == 1) {
            if (i10.h0() != null) {
                I.s1(i10, z10, false, false, 6, null);
                return;
            } else {
                I.w1(i10, z10, false, false, 6, null);
                return;
            }
        }
        if (i11 != 2) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (i10.h0() != null) {
            i10.p1(z10);
        } else {
            i10.t1(z10);
        }
    }

    @Override // p198o0.InterfaceC2686b
    public AbstractC2684a y() {
        return this.f40095J;
    }

    public final void y1() {
        this.f40099N = true;
    }

    public final void z1() {
        M1(true);
        N1(true);
    }
}
