package p198o0;

import G.InterfaceC0826i;
import K0.k;
import K0.r;
import K0.t;
import Ma.D;
import android.view.View;
import androidx.compose.ui.platform.AbstractC1716q0;
import androidx.compose.ui.platform.M0;
import androidx.compose.ui.platform.d1;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Comparator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.S;
import p026bb.p;
import p044d0.C2331c;
import p114i0.L;
import p170m0.m;
import p170m0.s;
import p296v0.C;
import p296v0.l;
import p296v0.n;

/* JADX INFO: loaded from: classes.dex */
public final class I implements InterfaceC0826i, o0, m, n, InterfaceC2696g, n0.b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final d f39965g0 = new d(null);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f39966h0 = 8;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final f f39967i0 = new c();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final p012ab.a f39968j0 = a.f40013r;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final d1 f39969k0 = new b();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Comparator f39970l0 = new Comparator() { // from class: o0.H
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return I.q((I) obj, (I) obj2);
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Z f39971A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private I.c f39972B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f39973C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private I f39974D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private n0 f39975E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f39976F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f39977G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f39978H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private l f39979I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f39980J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final I.c f39981K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f39982L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private s f39983M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private K0.d f39984N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private t f39985O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private d1 f39986P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private G.I f39987Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private g f39988R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private g f39989S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f39990T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final C2687b0 f39991U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final N f39992V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private androidx.compose.ui.layout.h f39993W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private AbstractC2691d0 f39994X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f39995Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private androidx.compose.ui.e f39996Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private androidx.compose.ui.e f39997a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Function1 f39998b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Function1 f39999c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f40000d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f40001e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f40002f0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f40003q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40004r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f40005s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f40006t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f40007u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f40008v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f40009w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f40010x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private I f40011y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f40012z;

    static final class a extends p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f40013r = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final I invoke() {
            return new I(false, 0 == true ? 1 : 0, 3, null);
        }
    }

    public static final class b implements d1 {
        b() {
        }

        @Override // androidx.compose.ui.platform.d1
        public long a() {
            return 300L;
        }

        @Override // androidx.compose.ui.platform.d1
        public long b() {
            return 40L;
        }

        @Override // androidx.compose.ui.platform.d1
        public long c() {
            return 400L;
        }

        @Override // androidx.compose.ui.platform.d1
        public long d() {
            return k.f8084a.a();
        }

        @Override // androidx.compose.ui.platform.d1
        public float f() {
            return 16.0f;
        }
    }

    public static final class c extends f {
        c() {
            super("Undefined intrinsics block and it is required");
        }

        public Void a(androidx.compose.ui.layout.j jVar, List list, long j10) {
            throw new IllegalStateException("Undefined measure and it is required");
        }

        @Override // p170m0.s
        public /* bridge */ /* synthetic */ p170m0.t d(androidx.compose.ui.layout.j jVar, List list, long j10) {
            return (p170m0.t) a(jVar, list, j10);
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p012ab.a a() {
            return I.f39968j0;
        }

        public final Comparator b() {
            return I.f39970l0;
        }

        private d() {
        }
    }

    public enum e {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f40020w = Ta.a.a(a());
    }

    public static abstract class f implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40021a;

        public f(String str) {
            this.f40021a = str;
        }
    }

    public enum g {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f40026u = Ta.a.a(a());
    }

    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40027a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f40027a = iArr;
        }
    }

    static final class i extends p implements p012ab.a {
        i() {
            super(0);
        }

        public final void a() {
            I.this.b0().C();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class j extends p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p026bb.D f40030s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(p026bb.D d10) {
            super(0);
            this.f40030s = d10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.e$c] */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.e$c] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v3, types: [I.c] */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v6, types: [I.c] */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r6v11 */
        public final void a() {
            C2687b0 c2687b0Q0 = I.this.q0();
            int iA = AbstractC2695f0.a(8);
            p026bb.D d10 = this.f40030s;
            if ((c2687b0Q0.i() & iA) != 0) {
                for (androidx.compose.ui.e.c cVarO = c2687b0Q0.o(); cVarO != null; cVarO = cVarO.q1()) {
                    if ((cVarO.o1() & iA) != 0) {
                        ?? H10 = cVarO;
                        ?? cVar = 0;
                        while (H10 != 0) {
                            if (H10 instanceof x0) {
                                x0 x0Var = (x0) H10;
                                if (x0Var.S()) {
                                    l lVar = new l();
                                    d10.f27317q = lVar;
                                    lVar.E(true);
                                }
                                if (x0Var.d1()) {
                                    ((l) d10.f27317q).F(true);
                                }
                                x0Var.P((C) d10.f27317q);
                            } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                int i10 = 0;
                                H10 = H10;
                                cVar = cVar;
                                while (cVarN1 != null) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        cVar = cVar;
                                        if (i10 == 1) {
                                            H10 = cVarN1;
                                        } else {
                                            if (cVar == 0) {
                                                cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (H10 != 0) {
                                                cVar.b(H10);
                                                H10 = 0;
                                            }
                                            cVar.b(cVarN1);
                                        }
                                    }
                                    cVarN1 = cVarN1.k1();
                                    H10 = H10;
                                    cVar = cVar;
                                }
                                if (i10 == 1) {
                                }
                            }
                            H10 = AbstractC2703k.h(cVar);
                        }
                    }
                }
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public I(boolean z10, int i10) {
        this.f40003q = z10;
        this.f40004r = i10;
        K0.n.a aVar = K0.n.f8087b;
        this.f40005s = aVar.a();
        this.f40006t = r.f8097b.a();
        this.f40007u = aVar.a();
        this.f40008v = true;
        this.f39971A = new Z(new I.c(new I[16], 0), new i());
        this.f39981K = new I.c(new I[16], 0);
        this.f39982L = true;
        this.f39983M = f39967i0;
        this.f39984N = M.f40033a;
        this.f39985O = t.Ltr;
        this.f39986P = f39969k0;
        this.f39987Q = G.I.f5673a.a();
        g gVar = g.NotUsed;
        this.f39988R = gVar;
        this.f39989S = gVar;
        this.f39991U = new C2687b0(this);
        this.f39992V = new N(this);
        this.f39995Y = true;
        this.f39996Z = androidx.compose.ui.e.f21722a;
    }

    private final S.f A0() {
        return (S.f) P().a(S.j.c());
    }

    private final void B() {
        this.f39989S = this.f39988R;
        this.f39988R = g.NotUsed;
        I.c cVarF0 = F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (i11.f39988R == g.InLayoutBlock) {
                i11.B();
            }
        }
    }

    private final String D(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        I.c cVarF0 = F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i12 = 0; i12 < iO; i12++) {
            sb2.append(((I) objArr[i12]).D(i10 + 1));
        }
        String string = sb2.toString();
        if (i10 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        p026bb.n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final float D0() {
        return j0().y1();
    }

    static /* synthetic */ String E(I i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return i10.D(i11);
    }

    private final void F1(I i10) {
        if (p026bb.n.c(i10, this.f40011y)) {
            return;
        }
        this.f40011y = i10;
        if (i10 != null) {
            this.f39992V.a();
            AbstractC2691d0 abstractC2691d0S2 = W().s2();
            for (AbstractC2691d0 abstractC2691d0S0 = s0(); !p026bb.n.c(abstractC2691d0S0, abstractC2691d0S2) && abstractC2691d0S0 != null; abstractC2691d0S0 = abstractC2691d0S0.s2()) {
                abstractC2691d0S0.b2();
            }
        } else {
            this.f39992V.I();
        }
        N0();
    }

    public static /* synthetic */ void H0(I i10, long j10, C2714w c2714w, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = L.f37405a.e();
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            z10 = true;
        }
        i10.G0(j10, c2714w, i13, z10);
    }

    private final String I(I i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot insert ");
        sb2.append(i10);
        sb2.append(" because it already has a parent or an owner. This tree: ");
        sb2.append(E(this, 0, 1, null));
        sb2.append(" Other tree: ");
        I i11 = i10.f39974D;
        sb2.append(i11 != null ? E(i11, 0, 1, null) : null);
        return sb2.toString();
    }

    public static /* synthetic */ void J0(I i10, long j10, C2714w c2714w, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = L.f37405a.d();
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            z10 = true;
        }
        i10.I0(j10, c2714w, i13, z10);
    }

    private final void S0() {
        I i10;
        if (this.f40012z > 0) {
            this.f39973C = true;
        }
        if (!this.f40003q || (i10 = this.f39974D) == null) {
            return;
        }
        i10.S0();
    }

    public static /* synthetic */ boolean X0(I i10, K0.b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = i10.f39992V.k();
        }
        return i10.W0(bVar);
    }

    private final void e1(I i10) {
        if (i10.f39992V.c() > 0) {
            N n10 = this.f39992V;
            n10.L(n10.c() - 1);
        }
        if (this.f39975E != null) {
            i10.F();
        }
        i10.f39974D = null;
        if (i10.f40001e0 > 0) {
            C1(this.f40001e0 - 1);
        }
        i10.s0().a3(null);
        if (i10.f40003q) {
            this.f40012z--;
            I.c cVarC = i10.f39971A.c();
            Object[] objArr = cVarC.f7230q;
            int iO = cVarC.o();
            for (int i11 = 0; i11 < iO; i11++) {
                ((I) objArr[i11]).s0().a3(null);
            }
        }
        S0();
        h1();
    }

    private final void f1() {
        N0();
        I iW0 = w0();
        if (iW0 != null) {
            iW0.L0();
        }
        M0();
    }

    private final void j1() {
        if (this.f39973C) {
            this.f39973C = false;
            I.c cVar = this.f39972B;
            if (cVar == null) {
                cVar = new I.c(new I[16], 0);
                this.f39972B = cVar;
            }
            cVar.l();
            I.c cVarC = this.f39971A.c();
            Object[] objArr = cVarC.f7230q;
            int iO = cVarC.o();
            for (int i10 = 0; i10 < iO; i10++) {
                I i11 = (I) objArr[i10];
                if (i11.f40003q) {
                    cVar.e(cVar.o(), i11.F0());
                } else {
                    cVar.b(i11);
                }
            }
            this.f39992V.C();
        }
    }

    public static /* synthetic */ boolean l1(I i10, K0.b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = i10.f39992V.j();
        }
        return i10.k1(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(I i10, I i11) {
        return i10.D0() == i11.D0() ? p026bb.n.h(i10.x0(), i11.x0()) : Float.compare(i10.D0(), i11.D0());
    }

    public static /* synthetic */ void q1(I i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        i10.p1(z10);
    }

    public static /* synthetic */ void s1(I i10, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        i10.r1(z10, z11, z12);
    }

    private final void u(androidx.compose.ui.e eVar) {
        boolean zP = this.f39991U.p(AbstractC2695f0.a(16));
        boolean zP2 = this.f39991U.p(AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET));
        this.f39996Z = eVar;
        this.f39991U.E(eVar);
        boolean zP3 = this.f39991U.p(AbstractC2695f0.a(16));
        boolean zP4 = this.f39991U.p(AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET));
        this.f39992V.Z();
        if (this.f40011y == null && this.f39991U.p(AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING))) {
            F1(this);
        }
        if (zP == zP3 && zP2 == zP4) {
            return;
        }
        M.b(this).getRectManager().p(this, zP4, zP3);
    }

    public static /* synthetic */ void u1(I i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        i10.t1(z10);
    }

    public static /* synthetic */ void w1(I i10, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        i10.v1(z10, z11, z12);
    }

    private final void y1() {
        this.f39991U.x();
    }

    private final l z() {
        this.f39980J = true;
        p026bb.D d10 = new p026bb.D();
        d10.f27317q = new l();
        M.b(this).getSnapshotObserver().i(this, new j(d10));
        this.f39980J = false;
        return (l) d10.f27317q;
    }

    public final void A() {
        this.f39989S = this.f39988R;
        this.f39988R = g.NotUsed;
        I.c cVarF0 = F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (i11.f39988R != g.NotUsed) {
                i11.A();
            }
        }
    }

    public final Void A1(Throwable th) throws Throwable {
        S.f fVarA0 = A0();
        if (fVarA0 == null) {
            throw th;
        }
        fVarA0.a(th, this);
        throw th;
    }

    public d1 B0() {
        return this.f39986P;
    }

    public final void B1(boolean z10) {
        this.f39990T = z10;
    }

    @Override // p198o0.InterfaceC2696g
    public void C(t tVar) {
        if (this.f39985O != tVar) {
            this.f39985O = tVar;
            f1();
            for (androidx.compose.ui.e.c cVarK = this.f39991U.k(); cVarK != null; cVarK = cVarK.k1()) {
                cVarK.X();
            }
        }
    }

    public int C0() {
        return this.f39992V.A();
    }

    public final void C1(int i10) {
        I iW0;
        I iW1;
        int i11 = this.f40001e0;
        if (i11 != i10) {
            if (i10 > 0 && i11 == 0 && (iW1 = w0()) != null) {
                iW1.C1(iW1.f40001e0 + 1);
            }
            if (i10 == 0 && this.f40001e0 > 0 && (iW0 = w0()) != null) {
                iW0.C1(iW0.f40001e0 - 1);
            }
            this.f40001e0 = i10;
        }
    }

    public final void D1(boolean z10) {
        this.f39995Y = z10;
    }

    public final I.c E0() {
        if (this.f39982L) {
            this.f39981K.l();
            I.c cVar = this.f39981K;
            cVar.e(cVar.o(), F0());
            this.f39981K.A(f39970l0);
            this.f39982L = false;
        }
        return this.f39981K;
    }

    public final void E1(long j10) {
        this.f40006t = j10;
    }

    public final void F() {
        n0 n0Var = this.f39975E;
        if (n0Var == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot detach node that is already detached!  Tree: ");
            I iW0 = w0();
            sb2.append(iW0 != null ? E(iW0, 0, 1, null) : null);
            p156l0.a.c(sb2.toString());
            throw new Ma.g();
        }
        I iW1 = w0();
        if (iW1 != null) {
            iW1.L0();
            iW1.N0();
            W wJ0 = j0();
            g gVar = g.NotUsed;
            wJ0.S1(gVar);
            U uG0 = g0();
            if (uG0 != null) {
                uG0.Q1(gVar);
            }
        }
        this.f39992V.K();
        AbstractC2691d0 abstractC2691d0S2 = W().s2();
        for (AbstractC2691d0 abstractC2691d0S0 = s0(); !p026bb.n.c(abstractC2691d0S0, abstractC2691d0S2) && abstractC2691d0S0 != null; abstractC2691d0S0 = abstractC2691d0S0.s2()) {
            abstractC2691d0S0.J2();
        }
        Function1 function1 = this.f39999c0;
        if (function1 != null) {
            function1.c(n0Var);
        }
        if (!T.f.f16465c && this.f39991U.p(AbstractC2695f0.a(8))) {
            R0();
        }
        this.f39991U.z();
        this.f39977G = true;
        I.c cVarC = this.f39971A.c();
        Object[] objArr = cVarC.f7230q;
        int iO = cVarC.o();
        for (int i10 = 0; i10 < iO; i10++) {
            ((I) objArr[i10]).F();
        }
        D d10 = D.f10906a;
        this.f39977G = false;
        this.f39991U.t();
        n0Var.m(this);
        this.f39975E = null;
        this.f40005s = K0.n.f8087b.a();
        F1(null);
        this.f39976F = 0;
        j0().J1();
        U uG1 = g0();
        if (uG1 != null) {
            uG1.F1();
        }
        if (T.f.f16465c && this.f39991U.p(AbstractC2695f0.a(8))) {
            l lVar = this.f39979I;
            this.f39979I = null;
            this.f39978H = false;
            n0Var.getSemanticsOwner().e(this, lVar);
            n0Var.D();
        }
    }

    public final I.c F0() {
        N1();
        if (this.f40012z == 0) {
            return this.f39971A.c();
        }
        I.c cVar = this.f39972B;
        p026bb.n.d(cVar);
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public final void G() {
        if (d0() != e.Idle || c0() || k0() || x() || !o()) {
            return;
        }
        C2687b0 c2687b0 = this.f39991U;
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
        if ((c2687b0.i() & iA) != 0) {
            for (androidx.compose.ui.e.c cVarK = c2687b0.k(); cVarK != null; cVarK = cVarK.k1()) {
                if ((cVarK.o1() & iA) != 0) {
                    ?? H10 = cVarK;
                    ?? cVar = 0;
                    while (H10 != 0) {
                        if (H10 instanceof InterfaceC2713v) {
                            InterfaceC2713v interfaceC2713v = (InterfaceC2713v) H10;
                            interfaceC2713v.K(AbstractC2703k.i(interfaceC2713v, AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER)));
                        } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                            androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                            int i10 = 0;
                            H10 = H10;
                            cVar = cVar;
                            while (cVarN1 != null) {
                                if ((cVarN1.o1() & iA) != 0) {
                                    i10++;
                                    cVar = cVar;
                                    if (i10 == 1) {
                                        H10 = cVarN1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                        }
                                        if (H10 != 0) {
                                            cVar.b(H10);
                                            H10 = 0;
                                        }
                                        cVar.b(cVarN1);
                                    }
                                }
                                cVarN1 = cVarN1.k1();
                                H10 = H10;
                                cVar = cVar;
                            }
                            if (i10 == 1) {
                            }
                        }
                        H10 = AbstractC2703k.h(cVar);
                    }
                }
                if ((cVarK.j1() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final void G0(long j10, C2714w c2714w, int i10, boolean z10) {
        s0().A2(AbstractC2691d0.f40223e0.a(), AbstractC2691d0.e2(s0(), j10, false, 2, null), c2714w, i10, z10);
    }

    public final void G1(boolean z10) {
        this.f40000d0 = z10;
    }

    public final void H(S s10, C2331c c2331c) throws Throwable {
        try {
            s0().Y1(s10, c2331c);
            D d10 = D.f10906a;
        } catch (Throwable th) {
            A1(th);
            throw new Ma.g();
        }
    }

    public final void H1(long j10) {
        this.f40005s = j10;
    }

    public final void I0(long j10, C2714w c2714w, int i10, boolean z10) {
        s0().A2(AbstractC2691d0.f40223e0.b(), AbstractC2691d0.e2(s0(), j10, false, 2, null), c2714w, L.f37405a.d(), z10);
    }

    public final void I1(long j10) {
        this.f40007u = j10;
    }

    public final boolean J() {
        InterfaceC2686b interfaceC2686bO;
        AbstractC2684a abstractC2684aY;
        N n10 = this.f39992V;
        return n10.b().y().k() || !((interfaceC2686bO = n10.o()) == null || (abstractC2684aY = interfaceC2686bO.y()) == null || !abstractC2684aY.k());
    }

    public final void J1(boolean z10) {
        this.f40008v = z10;
    }

    public final boolean K() {
        return this.f39997a0 != null;
    }

    public final void K0(int i10, I i11) {
        if (!(i11.f39974D == null || i11.f39975E == null)) {
            p156l0.a.b(I(i11));
        }
        i11.f39974D = this;
        this.f39971A.a(i10, i11);
        h1();
        if (i11.f40003q) {
            this.f40012z++;
        }
        S0();
        n0 n0Var = this.f39975E;
        if (n0Var != null) {
            i11.y(n0Var);
        }
        if (i11.f39992V.c() > 0) {
            N n10 = this.f39992V;
            n10.L(n10.c() + 1);
        }
        if (i11.f40001e0 > 0) {
            C1(this.f40001e0 + 1);
        }
    }

    public void K1(int i10) {
        this.f40004r = i10;
    }

    public final boolean L() {
        return this.f39990T;
    }

    public final void L0() {
        AbstractC2691d0 abstractC2691d0X = X();
        if (abstractC2691d0X != null) {
            abstractC2691d0X.C2();
            return;
        }
        I iW0 = w0();
        if (iW0 != null) {
            iW0.L0();
        }
    }

    public final void L1(boolean z10) {
        this.f39978H = z10;
    }

    public final List M() {
        U uG0 = g0();
        p026bb.n.d(uG0);
        return uG0.k1();
    }

    public final void M0() {
        AbstractC2691d0 abstractC2691d0S0 = s0();
        AbstractC2691d0 abstractC2691d0W = W();
        while (abstractC2691d0S0 != abstractC2691d0W) {
            p026bb.n.e(abstractC2691d0S0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            E e10 = (E) abstractC2691d0S0;
            m0 m0VarL2 = e10.l2();
            if (m0VarL2 != null) {
                m0VarL2.invalidate();
            }
            abstractC2691d0S0 = e10.s2();
        }
        m0 m0VarL3 = W().l2();
        if (m0VarL3 != null) {
            m0VarL3.invalidate();
        }
    }

    public final void M1(androidx.compose.ui.layout.h hVar) {
        this.f39993W = hVar;
    }

    public final List N() {
        return j0().m1();
    }

    public final void N0() {
        if (this.f40003q) {
            I iW0 = w0();
            if (iW0 != null) {
                iW0.N0();
                return;
            }
            return;
        }
        if (this.f40011y != null) {
            s1(this, false, false, false, 7, null);
        } else {
            w1(this, false, false, false, 7, null);
        }
    }

    public final void N1() {
        if (this.f40012z > 0) {
            j1();
        }
    }

    public final List O() {
        return F0().k();
    }

    public final void O0() {
        long j10 = this.f40005s;
        K0.n.a aVar = K0.n.f8087b;
        if (K0.n.f(j10, aVar.a())) {
            return;
        }
        this.f40005s = aVar.a();
        I.c cVarF0 = F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            ((I) objArr[i10]).O0();
        }
    }

    public G.I P() {
        return this.f39987Q;
    }

    public final void P0() {
        if (this.f40001e0 == 0 || c0() || k0() || this.f40000d0) {
            return;
        }
        M.b(this).q(this);
    }

    public K0.d Q() {
        return this.f39984N;
    }

    public final void Q0() {
        this.f39992V.B();
    }

    public final int R() {
        return this.f39976F;
    }

    public final void R0() {
        if (this.f39980J) {
            return;
        }
        if (!T.f.f16465c) {
            this.f39979I = null;
            M.b(this).D();
        } else {
            if (this.f39991U.r() || K()) {
                this.f39978H = true;
                return;
            }
            l lVar = this.f39979I;
            this.f39979I = z();
            this.f39978H = false;
            n0 n0VarB = M.b(this);
            n0VarB.getSemanticsOwner().e(this, lVar);
            n0VarB.D();
        }
    }

    public final List S() {
        return this.f39971A.c().k();
    }

    public final int T() {
        return this.f40001e0;
    }

    public final boolean T0() {
        return j0().B1();
    }

    public final boolean U() {
        long jK2 = W().k2();
        return K0.b.j(jK2) && K0.b.i(jK2);
    }

    public final Boolean U0() {
        U uG0 = g0();
        if (uG0 != null) {
            return Boolean.valueOf(uG0.o());
        }
        return null;
    }

    public int V() {
        return this.f39992V.i();
    }

    public final boolean V0() {
        return this.f40010x;
    }

    public final AbstractC2691d0 W() {
        return this.f39991U.l();
    }

    public final boolean W0(K0.b bVar) {
        if (bVar == null || this.f40011y == null) {
            return false;
        }
        U uG0 = g0();
        p026bb.n.d(uG0);
        return uG0.J1(bVar.q());
    }

    public final AbstractC2691d0 X() {
        if (this.f39995Y) {
            AbstractC2691d0 abstractC2691d0W = W();
            AbstractC2691d0 abstractC2691d0T2 = s0().t2();
            this.f39994X = null;
            while (!p026bb.n.c(abstractC2691d0W, abstractC2691d0T2)) {
                if ((abstractC2691d0W != null ? abstractC2691d0W.l2() : null) != null) {
                    this.f39994X = abstractC2691d0W;
                    break;
                }
                abstractC2691d0W = abstractC2691d0W != null ? abstractC2691d0W.t2() : null;
            }
        }
        AbstractC2691d0 abstractC2691d0 = this.f39994X;
        if (abstractC2691d0 == null || abstractC2691d0.l2() != null) {
            return abstractC2691d0;
        }
        p156l0.a.c("layer was not set");
        throw new Ma.g();
    }

    public View Y() {
        return null;
    }

    public final void Y0() {
        if (this.f39988R == g.NotUsed) {
            B();
        }
        U uG0 = g0();
        p026bb.n.d(uG0);
        uG0.K1();
    }

    public final g Z() {
        return this.f39988R;
    }

    public final void Z0() {
        this.f39992V.D();
    }

    @Override // p170m0.m
    public boolean a() {
        return this.f39975E != null;
    }

    public final long a0() {
        return this.f40006t;
    }

    public final void a1() {
        this.f39992V.E();
    }

    @Override // p198o0.InterfaceC2696g
    public void b(K0.d dVar) {
        if (p026bb.n.c(this.f39984N, dVar)) {
            return;
        }
        this.f39984N = dVar;
        f1();
        for (androidx.compose.ui.e.c cVarK = this.f39991U.k(); cVarK != null; cVarK = cVarK.k1()) {
            cVarK.a();
        }
    }

    public final N b0() {
        return this.f39992V;
    }

    public final void b1() {
        this.f39992V.F();
    }

    @Override // G.InterfaceC0826i
    public void c() {
        androidx.compose.ui.layout.h hVar = this.f39993W;
        if (hVar != null) {
            hVar.c();
        }
        AbstractC2691d0 abstractC2691d0S2 = W().s2();
        for (AbstractC2691d0 abstractC2691d0S0 = s0(); !p026bb.n.c(abstractC2691d0S0, abstractC2691d0S2) && abstractC2691d0S0 != null; abstractC2691d0S0 = abstractC2691d0S0.s2()) {
            abstractC2691d0S0.N2();
        }
    }

    public final boolean c0() {
        return this.f39992V.m();
    }

    public final void c1() {
        this.f39992V.G();
    }

    @Override // p296v0.n
    public l d() {
        if (!a() || x() || !this.f39991U.p(AbstractC2695f0.a(8))) {
            return null;
        }
        if (!T.f.f16465c && this.f39979I == null) {
            this.f39979I = z();
        }
        return this.f39979I;
    }

    public final e d0() {
        return this.f39992V.n();
    }

    public final void d1(int i10, int i11, int i12) {
        if (i10 == i11) {
            return;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            this.f39971A.a(i10 > i11 ? i11 + i13 : (i11 + i12) - 2, (I) this.f39971A.d(i10 > i11 ? i10 + i13 : i10));
        }
        h1();
        S0();
        N0();
    }

    @Override // p198o0.InterfaceC2696g
    public void e(s sVar) {
        if (p026bb.n.c(this.f39983M, sVar)) {
            return;
        }
        this.f39983M = sVar;
        N0();
    }

    public final boolean e0() {
        return this.f39992V.r();
    }

    @Override // p198o0.InterfaceC2696g
    public void f(int i10) {
        this.f40009w = i10;
    }

    public final boolean f0() {
        return this.f39992V.t();
    }

    @Override // p296v0.n
    public n g() {
        return w0();
    }

    public final U g0() {
        return this.f39992V.u();
    }

    public void g1() {
        if (!a()) {
            p156l0.a.a("onReuse is only expected on attached node");
        }
        androidx.compose.ui.layout.h hVar = this.f39993W;
        if (hVar != null) {
            hVar.H();
        }
        this.f39980J = false;
        if (x()) {
            this.f40002f0 = false;
            if (!T.f.f16465c) {
                R0();
            }
        } else {
            y1();
        }
        int iW = w();
        K1(p296v0.r.a());
        n0 n0Var = this.f39975E;
        if (n0Var != null) {
            n0Var.t(this, iW);
        }
        this.f39991U.s();
        this.f39991U.y();
        if (T.f.f16465c && this.f39991U.p(AbstractC2695f0.a(8))) {
            R0();
        }
        x1(this);
        n0 n0Var2 = this.f39975E;
        if (n0Var2 != null) {
            n0Var2.f(this, iW);
        }
    }

    @Override // p170m0.m
    public t getLayoutDirection() {
        return this.f39985O;
    }

    @Override // G.InterfaceC0826i
    public void h() {
        androidx.compose.ui.layout.h hVar = this.f39993W;
        if (hVar != null) {
            hVar.h();
        }
        this.f40002f0 = true;
        y1();
        if (a()) {
            if (T.f.f16465c) {
                this.f39979I = null;
                this.f39978H = false;
            } else {
                R0();
            }
        }
        n0 n0Var = this.f39975E;
        if (n0Var != null) {
            n0Var.u(this);
        }
    }

    public final I h0() {
        return this.f40011y;
    }

    public final void h1() {
        if (!this.f40003q) {
            this.f39982L = true;
            return;
        }
        I iW0 = w0();
        if (iW0 != null) {
            iW0.h1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // p198o0.InterfaceC2696g
    public void i(d1 d1Var) {
        if (p026bb.n.c(this.f39986P, d1Var)) {
            return;
        }
        this.f39986P = d1Var;
        C2687b0 c2687b0 = this.f39991U;
        int iA = AbstractC2695f0.a(16);
        if ((c2687b0.i() & iA) != 0) {
            for (androidx.compose.ui.e.c cVarK = c2687b0.k(); cVarK != null; cVarK = cVarK.k1()) {
                if ((cVarK.o1() & iA) != 0) {
                    ?? H10 = cVarK;
                    ?? cVar = 0;
                    while (H10 != 0) {
                        if (H10 instanceof t0) {
                            ((t0) H10).a1();
                        } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                            androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                            int i10 = 0;
                            H10 = H10;
                            cVar = cVar;
                            while (cVarN1 != null) {
                                if ((cVarN1.o1() & iA) != 0) {
                                    i10++;
                                    cVar = cVar;
                                    if (i10 == 1) {
                                        H10 = cVarN1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                        }
                                        if (H10 != 0) {
                                            cVar.b(H10);
                                            H10 = 0;
                                        }
                                        cVar.b(cVarN1);
                                    }
                                }
                                cVarN1 = cVarN1.k1();
                                H10 = H10;
                                cVar = cVar;
                            }
                            if (i10 == 1) {
                            }
                        }
                        H10 = AbstractC2703k.h(cVar);
                    }
                }
                if ((cVarK.j1() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final K i0() {
        return M.b(this).getSharedDrawScope();
    }

    public final void i1(int i10, int i11) {
        androidx.compose.ui.layout.m.a placementScope;
        AbstractC2691d0 abstractC2691d0W;
        if (this.f39988R == g.NotUsed) {
            B();
        }
        I iW0 = w0();
        if (iW0 == null || (abstractC2691d0W = iW0.W()) == null || (placementScope = abstractC2691d0W.s1()) == null) {
            placementScope = M.b(this).getPlacementScope();
        }
        androidx.compose.ui.layout.m.a.S(placementScope, j0(), i10, i11, 0.0f, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // o0.n0.b
    public void j() {
        AbstractC2691d0 abstractC2691d0W = W();
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        boolean zI = AbstractC2697g0.i(iA);
        androidx.compose.ui.e.c cVarR2 = abstractC2691d0W.r2();
        if (!zI && (cVarR2 = cVarR2.q1()) == null) {
            return;
        }
        for (androidx.compose.ui.e.c cVarX2 = abstractC2691d0W.x2(zI); cVarX2 != null && (cVarX2.j1() & iA) != 0; cVarX2 = cVarX2.k1()) {
            if ((cVarX2.o1() & iA) != 0) {
                ?? H10 = cVarX2;
                ?? cVar = 0;
                while (H10 != 0) {
                    if (H10 instanceof C) {
                        ((C) H10).N0(W());
                    } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                        androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                        int i10 = 0;
                        H10 = H10;
                        cVar = cVar;
                        while (cVarN1 != null) {
                            if ((cVarN1.o1() & iA) != 0) {
                                i10++;
                                cVar = cVar;
                                if (i10 == 1) {
                                    H10 = cVarN1;
                                } else {
                                    if (cVar == 0) {
                                        cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                    }
                                    if (H10 != 0) {
                                        cVar.b(H10);
                                        H10 = 0;
                                    }
                                    cVar.b(cVarN1);
                                }
                            }
                            cVarN1 = cVarN1.k1();
                            H10 = H10;
                            cVar = cVar;
                        }
                        if (i10 == 1) {
                        }
                    }
                    H10 = AbstractC2703k.h(cVar);
                }
            }
            if (cVarX2 == cVarR2) {
                return;
            }
        }
    }

    public final W j0() {
        return this.f39992V.v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // p198o0.InterfaceC2696g
    public void k(G.I i10) {
        this.f39987Q = i10;
        b((K0.d) i10.a(AbstractC1716q0.d()));
        C((t) i10.a(AbstractC1716q0.h()));
        i((d1) i10.a(AbstractC1716q0.m()));
        C2687b0 c2687b0 = this.f39991U;
        int iA = AbstractC2695f0.a(32768);
        if ((c2687b0.i() & iA) != 0) {
            for (androidx.compose.ui.e.c cVarK = c2687b0.k(); cVarK != null; cVarK = cVarK.k1()) {
                if ((cVarK.o1() & iA) != 0) {
                    ?? H10 = cVarK;
                    ?? cVar = 0;
                    while (H10 != 0) {
                        if (H10 instanceof InterfaceC2698h) {
                            androidx.compose.ui.e.c cVarE0 = ((InterfaceC2698h) H10).e0();
                            if (cVarE0.t1()) {
                                AbstractC2697g0.e(cVarE0);
                            } else {
                                cVarE0.K1(true);
                            }
                        } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                            androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                            int i11 = 0;
                            H10 = H10;
                            cVar = cVar;
                            while (cVarN1 != null) {
                                if ((cVarN1.o1() & iA) != 0) {
                                    i11++;
                                    cVar = cVar;
                                    if (i11 == 1) {
                                        H10 = cVarN1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                        }
                                        if (H10 != 0) {
                                            cVar.b(H10);
                                            H10 = 0;
                                        }
                                        cVar.b(cVarN1);
                                    }
                                }
                                cVarN1 = cVarN1.k1();
                                H10 = H10;
                                cVar = cVar;
                            }
                            if (i11 == 1) {
                            }
                        }
                        H10 = AbstractC2703k.h(cVar);
                    }
                }
                if ((cVarK.j1() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final boolean k0() {
        return this.f39992V.w();
    }

    public final boolean k1(K0.b bVar) {
        if (bVar == null) {
            return false;
        }
        if (this.f39988R == g.NotUsed) {
            A();
        }
        return j0().O1(bVar.q());
    }

    @Override // p198o0.InterfaceC2696g
    public void l(androidx.compose.ui.e eVar) {
        if (!(!this.f40003q || o0() == androidx.compose.ui.e.f21722a)) {
            p156l0.a.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (x()) {
            p156l0.a.a("modifier is updated when deactivated");
        }
        if (!a()) {
            this.f39997a0 = eVar;
            return;
        }
        u(eVar);
        if (this.f39978H) {
            R0();
        }
    }

    public s l0() {
        return this.f39983M;
    }

    @Override // p296v0.n
    public List m() {
        return O();
    }

    public final g m0() {
        return j0().u1();
    }

    public final void m1() {
        int iO = this.f39971A.c().o();
        while (true) {
            iO--;
            if (-1 >= iO) {
                this.f39971A.b();
                return;
            }
            e1((I) this.f39971A.c().f7230q[iO]);
        }
    }

    @Override // p296v0.n
    public boolean n() {
        return s0().F2();
    }

    public final g n0() {
        g gVarT1;
        U uG0 = g0();
        return (uG0 == null || (gVarT1 = uG0.t1()) == null) ? g.NotUsed : gVarT1;
    }

    public final void n1(int i10, int i11) {
        if (!(i11 >= 0)) {
            p156l0.a.a("count (" + i11 + ") must be greater than 0");
        }
        int i12 = (i11 + i10) - 1;
        if (i10 > i12) {
            return;
        }
        while (true) {
            e1((I) this.f39971A.c().f7230q[i12]);
            if (i12 == i10) {
                return;
            } else {
                i12--;
            }
        }
    }

    @Override // p170m0.m
    public boolean o() {
        return j0().o();
    }

    public androidx.compose.ui.e o0() {
        return this.f39996Z;
    }

    public final void o1() {
        if (this.f39988R == g.NotUsed) {
            B();
        }
        j0().P1();
    }

    public final boolean p0() {
        return this.f40000d0;
    }

    public final void p1(boolean z10) {
        n0 n0Var;
        this.f40008v = true;
        if (this.f40003q || (n0Var = this.f39975E) == null) {
            return;
        }
        n0Var.h(this, true, z10);
    }

    public final C2687b0 q0() {
        return this.f39991U;
    }

    public final long r0() {
        return this.f40005s;
    }

    public final void r1(boolean z10, boolean z11, boolean z12) {
        if (!(this.f40011y != null)) {
            p156l0.a.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        this.f40008v = true;
        n0 n0Var = this.f39975E;
        if (n0Var == null || this.f39977G || this.f40003q) {
            return;
        }
        n0Var.i(this, true, z10, z11);
        if (z12) {
            U uG0 = g0();
            p026bb.n.d(uG0);
            uG0.x1(z10);
        }
    }

    public final AbstractC2691d0 s0() {
        return this.f39991U.n();
    }

    public final long t0() {
        return this.f40007u;
    }

    public final void t1(boolean z10) {
        n0 n0Var;
        this.f40008v = true;
        if (this.f40003q || (n0Var = this.f39975E) == null) {
            return;
        }
        n0.d(n0Var, this, false, z10, 2, null);
    }

    public String toString() {
        return M0.a(this, null) + " children: " + O().size() + " measurePolicy: " + l0() + " deactivated: " + x();
    }

    public final boolean u0() {
        return this.f40008v;
    }

    @Override // p170m0.m
    public p170m0.i v() {
        return W();
    }

    public final n0 v0() {
        return this.f39975E;
    }

    public final void v1(boolean z10, boolean z11, boolean z12) {
        n0 n0Var;
        this.f40008v = true;
        if (this.f39977G || this.f40003q || (n0Var = this.f39975E) == null) {
            return;
        }
        n0.r(n0Var, this, false, z10, z11, 2, null);
        if (z12) {
            j0().z1(z10);
        }
    }

    @Override // p170m0.m
    public int w() {
        return this.f40004r;
    }

    public final I w0() {
        I i10 = this.f39974D;
        while (i10 != null && i10.f40003q) {
            i10 = i10.f39974D;
        }
        return i10;
    }

    @Override // p170m0.m
    public boolean x() {
        return this.f40002f0;
    }

    public final int x0() {
        return j0().w1();
    }

    public final void x1(I i10) {
        if (h.f40027a[i10.d0().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + i10.d0());
        }
        if (i10.f0()) {
            s1(i10, true, false, false, 6, null);
            return;
        }
        if (i10.e0()) {
            i10.p1(true);
        }
        if (i10.k0()) {
            w1(i10, true, false, false, 6, null);
        } else if (i10.c0()) {
            i10.t1(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    public final void y(n0 n0Var) {
        boolean z10;
        I i10;
        if (!(this.f39975E == null)) {
            p156l0.a.b("Cannot attach " + this + " as it already is attached.  Tree: " + E(this, 0, 1, null));
        }
        I i11 = this.f39974D;
        if (i11 == null) {
            z10 = true;
        } else if (p026bb.n.c(i11 != null ? i11.f39975E : null, n0Var)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Attaching to a different owner(");
            sb2.append(n0Var);
            sb2.append(") than the parent's owner(");
            I iW0 = w0();
            sb2.append(iW0 != null ? iW0.f39975E : null);
            sb2.append("). This tree: ");
            sb2.append(E(this, 0, 1, null));
            sb2.append(" Parent tree: ");
            I i12 = this.f39974D;
            sb2.append(i12 != null ? E(i12, 0, 1, null) : null);
            p156l0.a.b(sb2.toString());
        }
        I iW1 = w0();
        if (iW1 == null) {
            j0().T1(true);
            U uG0 = g0();
            if (uG0 != null) {
                uG0.D1();
            }
        }
        s0().a3(iW1 != null ? iW1.W() : null);
        this.f39975E = n0Var;
        this.f39976F = (iW1 != null ? iW1.f39976F : -1) + 1;
        androidx.compose.ui.e eVar = this.f39997a0;
        if (eVar != null) {
            u(eVar);
        }
        this.f39997a0 = null;
        if (!T.f.f16465c && this.f39991U.p(AbstractC2695f0.a(8))) {
            R0();
        }
        n0Var.x(this);
        if (this.f40010x) {
            F1(this);
        } else {
            I i13 = this.f39974D;
            if (i13 == null || (i10 = i13.f40011y) == null) {
                i10 = this.f40011y;
            }
            F1(i10);
            if (this.f40011y == null && this.f39991U.p(AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING))) {
                F1(this);
            }
        }
        if (!x()) {
            this.f39991U.s();
        }
        I.c cVarC = this.f39971A.c();
        Object[] objArr = cVarC.f7230q;
        int iO = cVarC.o();
        for (int i14 = 0; i14 < iO; i14++) {
            ((I) objArr[i14]).y(n0Var);
        }
        if (!x()) {
            this.f39991U.y();
        }
        N0();
        if (iW1 != null) {
            iW1.N0();
        }
        Function1 function1 = this.f39998b0;
        if (function1 != null) {
            function1.c(n0Var);
        }
        this.f39992V.Z();
        if (T.f.f16465c && !x() && this.f39991U.p(AbstractC2695f0.a(8))) {
            R0();
        }
        n0Var.n(this);
    }

    @Override // p198o0.o0
    public boolean y0() {
        return a();
    }

    public final androidx.compose.ui.layout.h z0() {
        return this.f39993W;
    }

    public final void z1() {
        I.c cVarF0 = F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            g gVar = i11.f39989S;
            i11.f39988R = gVar;
            if (gVar != g.NotUsed) {
                i11.z1();
            }
        }
    }

    public /* synthetic */ I(boolean z10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? p296v0.r.a() : i10);
    }
}
