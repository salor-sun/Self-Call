package p198o0;

import K0.n;
import K0.o;
import K0.s;
import Ma.D;
import Q.AbstractC1231l;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.S;
import p001a0.i0;
import p001a0.m0;
import p026bb.p;
import p044d0.C2331c;
import p114i0.L;
import p170m0.r;
import p170m0.t;
import p225q.K;
import p225q.T;

/* JADX INFO: renamed from: o0.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2691d0 extends S implements r, p170m0.i, o0 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final e f40223e0 = new e(null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Function1 f40224f0 = d.f40256r;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Function1 f40225g0 = c.f40255r;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final androidx.compose.ui.graphics.g f40226h0 = new androidx.compose.ui.graphics.g();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final B f40227i0 = new B();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final float[] f40228j0 = i0.c(null, 1, null);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final f f40229k0 = new a();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final f f40230l0 = new b();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final I f40231G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f40232H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f40233I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private AbstractC2691d0 f40234J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private AbstractC2691d0 f40235K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f40236L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f40237M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private Function1 f40238N;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private t f40242R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private K f40243S;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private float f40245U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Z.c f40246V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private B f40247W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private C2331c f40248X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private S f40249Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private Function2 f40250Z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f40252b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private m0 f40253c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private C2331c f40254d0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private K0.d f40239O = p1().Q();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private K0.t f40240P = p1().getLayoutDirection();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f40241Q = 0.8f;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f40244T = n.f8087b.b();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final p012ab.a f40251a0 = new i();

    /* JADX INFO: renamed from: o0.d0$a */
    public static final class a implements f {
        a() {
        }

        @Override // p198o0.AbstractC2691d0.f
        public void a(I i10, long j10, C2714w c2714w, int i11, boolean z10) {
            i10.G0(j10, c2714w, i11, z10);
        }

        @Override // p198o0.AbstractC2691d0.f
        public int b() {
            return AbstractC2695f0.a(16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [androidx.compose.ui.e$c] */
        /* JADX WARN: Type inference failed for: r10v1, types: [androidx.compose.ui.e$c] */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [androidx.compose.ui.e$c] */
        /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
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
        /* JADX WARN: Type inference failed for: r5v4 */
        @Override // p198o0.AbstractC2691d0.f
        public boolean c(androidx.compose.ui.e.c cVar) {
            int iA = AbstractC2695f0.a(16);
            ?? cVar2 = 0;
            while (cVar != 0) {
                if (cVar instanceof t0) {
                    if (((t0) cVar).V()) {
                        return true;
                    }
                } else if ((cVar.o1() & iA) != 0 && (cVar instanceof AbstractC2705m)) {
                    androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVar).N1();
                    int i10 = 0;
                    cVar2 = cVar2;
                    cVar = cVar;
                    while (cVarN1 != null) {
                        if ((cVarN1.o1() & iA) != 0) {
                            i10++;
                            cVar2 = cVar2;
                            if (i10 == 1) {
                                cVar = cVarN1;
                            } else {
                                if (cVar2 == 0) {
                                    cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                }
                                if (cVar != 0) {
                                    cVar2.b(cVar);
                                    cVar = 0;
                                }
                                cVar2.b(cVarN1);
                            }
                        }
                        cVarN1 = cVarN1.k1();
                        cVar2 = cVar2;
                        cVar = cVar;
                    }
                    if (i10 == 1) {
                    }
                }
                cVar = AbstractC2703k.h(cVar2);
            }
            return false;
        }

        @Override // p198o0.AbstractC2691d0.f
        public boolean d(I i10) {
            return true;
        }
    }

    /* JADX INFO: renamed from: o0.d0$b */
    public static final class b implements f {
        b() {
        }

        @Override // p198o0.AbstractC2691d0.f
        public void a(I i10, long j10, C2714w c2714w, int i11, boolean z10) {
            i10.I0(j10, c2714w, i11, z10);
        }

        @Override // p198o0.AbstractC2691d0.f
        public int b() {
            return AbstractC2695f0.a(8);
        }

        @Override // p198o0.AbstractC2691d0.f
        public boolean c(androidx.compose.ui.e.c cVar) {
            return false;
        }

        @Override // p198o0.AbstractC2691d0.f
        public boolean d(I i10) {
            p296v0.l lVarD = i10.d();
            boolean z10 = false;
            if (lVarD != null && lVarD.z()) {
                z10 = true;
            }
            return !z10;
        }
    }

    /* JADX INFO: renamed from: o0.d0$c */
    static final class c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final c f40255r = new c();

        c() {
            super(1);
        }

        public final void a(AbstractC2691d0 abstractC2691d0) {
            m0 m0VarL2 = abstractC2691d0.l2();
            if (m0VarL2 != null) {
                m0VarL2.invalidate();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((AbstractC2691d0) obj);
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o0.d0$d */
    static final class d extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final d f40256r = new d();

        d() {
            super(1);
        }

        public final void a(AbstractC2691d0 abstractC2691d0) {
            if (abstractC2691d0.y0() && AbstractC2691d0.k3(abstractC2691d0, false, 1, null)) {
                I iP1 = abstractC2691d0.p1();
                N nB0 = iP1.b0();
                if (nB0.c() > 0) {
                    if (nB0.e() || nB0.f()) {
                        I.u1(iP1, false, 1, null);
                    }
                    nB0.v().H1();
                }
                iP1.O0();
                n0 n0VarB = M.b(iP1);
                n0VarB.getRectManager().j(iP1);
                if (iP1.T() > 0) {
                    n0VarB.q(iP1);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((AbstractC2691d0) obj);
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o0.d0$e */
    public static final class e {
        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a() {
            return AbstractC2691d0.f40229k0;
        }

        public final f b() {
            return AbstractC2691d0.f40230l0;
        }

        private e() {
        }
    }

    /* JADX INFO: renamed from: o0.d0$f */
    public interface f {
        void a(I i10, long j10, C2714w c2714w, int i11, boolean z10);

        int b();

        boolean c(androidx.compose.ui.e.c cVar);

        boolean d(I i10);
    }

    /* JADX INFO: renamed from: o0.d0$g */
    static final class g extends p implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p012ab.a f40258s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(p012ab.a aVar) {
            super(2);
            this.f40258s = aVar;
        }

        public final void a(S s10, C2331c c2331c) {
            if (!AbstractC2691d0.this.p1().o()) {
                AbstractC2691d0.this.f40252b0 = true;
                return;
            }
            AbstractC2691d0.this.f40249Y = s10;
            AbstractC2691d0.this.f40248X = c2331c;
            AbstractC2691d0.this.q2().h(AbstractC2691d0.this, AbstractC2691d0.f40225g0, this.f40258s);
            AbstractC2691d0.this.f40252b0 = false;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((S) obj, (C2331c) obj2);
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o0.d0$h */
    static final class h extends p implements p012ab.a {
        h() {
            super(0);
        }

        public final void a() {
            AbstractC2691d0 abstractC2691d0 = AbstractC2691d0.this;
            S s10 = abstractC2691d0.f40249Y;
            p026bb.n.d(s10);
            abstractC2691d0.a2(s10, AbstractC2691d0.this.f40248X);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o0.d0$i */
    static final class i extends p implements p012ab.a {
        i() {
            super(0);
        }

        public final void a() {
            AbstractC2691d0 abstractC2691d0T2 = AbstractC2691d0.this.t2();
            if (abstractC2691d0T2 != null) {
                abstractC2691d0T2.C2();
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o0.d0$j */
    static final class j extends p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e.c f40262s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ f f40263t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f40264u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C2714w f40265v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f40266w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ boolean f40267x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ float f40268y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ boolean f40269z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(androidx.compose.ui.e.c cVar, f fVar, long j10, C2714w c2714w, int i10, boolean z10, float f10, boolean z11) {
            super(0);
            this.f40262s = cVar;
            this.f40263t = fVar;
            this.f40264u = j10;
            this.f40265v = c2714w;
            this.f40266w = i10;
            this.f40267x = z10;
            this.f40268y = f10;
            this.f40269z = z11;
        }

        public final void a() {
            AbstractC2691d0.this.P2(AbstractC2693e0.d(this.f40262s, this.f40263t.b(), AbstractC2695f0.a(2)), this.f40263t, this.f40264u, this.f40265v, this.f40266w, this.f40267x, this.f40268y, this.f40269z);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o0.d0$k */
    static final class k extends p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e.c f40271s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ f f40272t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f40273u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C2714w f40274v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f40275w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ boolean f40276x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ float f40277y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(androidx.compose.ui.e.c cVar, f fVar, long j10, C2714w c2714w, int i10, boolean z10, float f10) {
            super(0);
            this.f40271s = cVar;
            this.f40272t = fVar;
            this.f40273u = j10;
            this.f40274v = c2714w;
            this.f40275w = i10;
            this.f40276x = z10;
            this.f40277y = f10;
        }

        public final void a() {
            AbstractC2691d0.this.P2(AbstractC2693e0.d(this.f40271s, this.f40272t.b(), AbstractC2695f0.a(2)), this.f40272t, this.f40273u, this.f40274v, this.f40275w, this.f40276x, this.f40277y, false);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o0.d0$l */
    static final class l extends p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function1 f40278r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Function1 function1) {
            super(0);
            this.f40278r = function1;
        }

        public final void a() {
            this.f40278r.c(AbstractC2691d0.f40226h0);
            AbstractC2691d0.f40226h0.b0();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public AbstractC2691d0(I i10) {
        this.f40231G = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [I.c] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [I.c] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    private final boolean D2(androidx.compose.ui.e.c cVar, long j10, int i10) {
        if (cVar == 0) {
            return false;
        }
        L.a aVar = L.f37405a;
        if (!L.g(i10, aVar.c()) && !L.g(i10, aVar.a())) {
            return false;
        }
        int iA = AbstractC2695f0.a(16);
        ?? cVar2 = 0;
        while (cVar != 0) {
            if (cVar instanceof t0) {
                long jV0 = ((t0) cVar).v0();
                int i11 = (int) (j10 >> 32);
                if (Float.intBitsToFloat(i11) >= (-C0.b(jV0, getLayoutDirection())) && Float.intBitsToFloat(i11) < A0() + C0.c(jV0, getLayoutDirection())) {
                    int i12 = (int) (j10 & 4294967295L);
                    if (Float.intBitsToFloat(i12) >= (-C0.h(jV0)) && Float.intBitsToFloat(i12) < v0() + C0.e(jV0)) {
                        return true;
                    }
                }
                return false;
            }
            if ((cVar.o1() & iA) != 0 && (cVar instanceof AbstractC2705m)) {
                androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVar).N1();
                int i13 = 0;
                cVar2 = cVar2;
                cVar = cVar;
                while (cVarN1 != null) {
                    if ((cVarN1.o1() & iA) != 0) {
                        i13++;
                        cVar2 = cVar2;
                        if (i13 == 1) {
                            cVar = cVarN1;
                        } else {
                            if (cVar2 == 0) {
                                cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
                            }
                            if (cVar != 0) {
                                cVar2.b(cVar);
                                cVar = 0;
                            }
                            cVar2.b(cVarN1);
                        }
                    }
                    cVarN1 = cVarN1.k1();
                    cVar2 = cVar2;
                    cVar = cVar;
                }
                if (i13 == 1) {
                }
            }
            cVar = AbstractC2703k.h(cVar2);
        }
        return false;
    }

    private final long G2(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat < 0.0f ? -fIntBitsToFloat : fIntBitsToFloat - A0());
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return Z.e.e((((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 < 0.0f ? -fIntBitsToFloat2 : fIntBitsToFloat2 - v0()))) & 4294967295L) | (((long) Float.floatToRawIntBits(fMax)) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P2(androidx.compose.ui.e.c cVar, f fVar, long j10, C2714w c2714w, int i10, boolean z10, float f10, boolean z11) {
        if (cVar == null) {
            B2(fVar, j10, c2714w, i10, z10);
            return;
        }
        if (D2(cVar, j10, i10)) {
            c2714w.B(cVar, z10, new j(cVar, fVar, j10, c2714w, i10, z10, f10, z11));
        } else if (z11) {
            z2(cVar, fVar, j10, c2714w, i10, z10, f10);
        } else {
            c3(cVar, fVar, j10, c2714w, i10, z10, f10);
        }
    }

    private final void R2(long j10, float f10, Function1 function1, C2331c c2331c) {
        if (c2331c != null) {
            if (!(function1 == null)) {
                p156l0.a.a("both ways to create layers shouldn't be used together");
            }
            if (this.f40254d0 != c2331c) {
                this.f40254d0 = null;
                i3(this, null, false, 2, null);
                this.f40254d0 = c2331c;
            }
            if (this.f40253c0 == null) {
                m0 m0VarF = M.b(p1()).F(h2(), this.f40251a0, c2331c);
                m0VarF.d(x0());
                m0VarF.i(j10);
                this.f40253c0 = m0VarF;
                p1().D1(true);
                this.f40251a0.invoke();
            }
        } else {
            if (this.f40254d0 != null) {
                this.f40254d0 = null;
                i3(this, null, false, 2, null);
            }
            i3(this, function1, false, 2, null);
        }
        if (!n.f(t1(), j10)) {
            M.b(p1()).w(T.g.f16477a.a());
            Y2(j10);
            p1().b0().v().H1();
            m0 m0Var = this.f40253c0;
            if (m0Var != null) {
                m0Var.i(j10);
            } else {
                AbstractC2691d0 abstractC2691d0 = this.f40235K;
                if (abstractC2691d0 != null) {
                    abstractC2691d0.C2();
                }
            }
            I.c cVarF0 = p1().F0();
            Object[] objArr = cVarF0.f7230q;
            int iO = cVarF0.o();
            for (int i10 = 0; i10 < iO; i10++) {
                ((I) objArr[i10]).O0();
            }
            v1(this);
            n0 n0VarV0 = p1().v0();
            if (n0VarV0 != null) {
                n0VarV0.o(p1());
            }
        }
        this.f40245U = f10;
        if (!y1()) {
            k1(q1());
        }
        if (this == p1().s0()) {
            M.b(p1()).getRectManager().k(p1(), !p1().j0().x1());
        }
    }

    private final void U1(AbstractC2691d0 abstractC2691d0, Z.c cVar, boolean z10) {
        if (abstractC2691d0 == this) {
            return;
        }
        AbstractC2691d0 abstractC2691d1 = this.f40235K;
        if (abstractC2691d1 != null) {
            abstractC2691d1.U1(abstractC2691d0, cVar, z10);
        }
        f2(cVar, z10);
    }

    public static /* synthetic */ void U2(AbstractC2691d0 abstractC2691d0, Z.c cVar, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        abstractC2691d0.T2(cVar, z10, z11);
    }

    private final long V1(AbstractC2691d0 abstractC2691d0, long j10, boolean z10) {
        if (abstractC2691d0 == this) {
            return j10;
        }
        AbstractC2691d0 abstractC2691d1 = this.f40235K;
        return (abstractC2691d1 == null || p026bb.n.c(abstractC2691d0, abstractC2691d1)) ? d2(j10, z10) : d2(abstractC2691d1.V1(abstractC2691d0, j10, z10), z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a2(S s10, C2331c c2331c) {
        androidx.compose.ui.e.c cVarW2 = w2(AbstractC2695f0.a(4));
        if (cVarW2 == null) {
            Q2(s10, c2331c);
        } else {
            p1().i0().a(s10, s.c(g()), this, cVarW2, c2331c);
        }
    }

    private final void c3(androidx.compose.ui.e.c cVar, f fVar, long j10, C2714w c2714w, int i10, boolean z10, float f10) {
        if (cVar == null) {
            B2(fVar, j10, c2714w, i10, z10);
        } else if (fVar.c(cVar)) {
            c2714w.I(cVar, f10, z10, new k(cVar, fVar, j10, c2714w, i10, z10, f10));
        } else {
            P2(AbstractC2693e0.d(cVar, fVar.b(), AbstractC2695f0.a(2)), fVar, j10, c2714w, i10, z10, f10, false);
        }
    }

    private final AbstractC2691d0 d3(p170m0.i iVar) {
        AbstractC2691d0 abstractC2691d0B;
        p170m0.p pVar = iVar instanceof p170m0.p ? (p170m0.p) iVar : null;
        if (pVar != null && (abstractC2691d0B = pVar.b()) != null) {
            return abstractC2691d0B;
        }
        p026bb.n.e(iVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (AbstractC2691d0) iVar;
    }

    public static /* synthetic */ long e2(AbstractC2691d0 abstractC2691d0, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return abstractC2691d0.d2(j10, z10);
    }

    private final void f2(Z.c cVar, boolean z10) {
        float fG = n.g(t1());
        cVar.i(cVar.b() - fG);
        cVar.j(cVar.c() - fG);
        float fH = n.h(t1());
        cVar.k(cVar.d() - fH);
        cVar.h(cVar.a() - fH);
        m0 m0Var = this.f40253c0;
        if (m0Var != null) {
            m0Var.b(cVar, true);
            if (this.f40237M && z10) {
                cVar.e(0.0f, 0.0f, (int) (g() >> 32), (int) (g() & 4294967295L));
                cVar.f();
            }
        }
    }

    public static /* synthetic */ long f3(AbstractC2691d0 abstractC2691d0, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return abstractC2691d0.e3(j10, z10);
    }

    private final Function2 h2() {
        Function2 function2 = this.f40250Z;
        if (function2 != null) {
            return function2;
        }
        g gVar = new g(new h());
        this.f40250Z = gVar;
        return gVar;
    }

    public static /* synthetic */ void i3(AbstractC2691d0 abstractC2691d0, Function1 function1, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        abstractC2691d0.h3(function1, z10);
    }

    private final boolean j3(boolean z10) {
        n0 n0VarV0;
        if (this.f40254d0 != null) {
            return false;
        }
        m0 m0Var = this.f40253c0;
        if (m0Var == null) {
            if (!(this.f40238N == null)) {
                p156l0.a.b("null layer with a non-null layerBlock");
            }
            return false;
        }
        Function1 function1 = this.f40238N;
        if (function1 == null) {
            p156l0.a.c("updateLayerParameters requires a non-null layerBlock");
            throw new Ma.g();
        }
        androidx.compose.ui.graphics.g gVar = f40226h0;
        gVar.V();
        gVar.X(p1().Q());
        gVar.Y(p1().getLayoutDirection());
        gVar.a0(s.c(g()));
        q2().h(this, f40224f0, new l(function1));
        B b10 = this.f40247W;
        if (b10 == null) {
            b10 = new B();
            this.f40247W = b10;
        }
        B b11 = f40227i0;
        b11.b(b10);
        b10.a(gVar);
        m0Var.g(gVar);
        boolean z11 = this.f40237M;
        this.f40237M = gVar.y();
        this.f40241Q = gVar.a();
        boolean zC = b11.c(b10);
        boolean z12 = !zC;
        if (z10 && ((!zC || z11 != this.f40237M) && (n0VarV0 = p1().v0()) != null)) {
            n0VarV0.o(p1());
        }
        return z12;
    }

    static /* synthetic */ boolean k3(AbstractC2691d0 abstractC2691d0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return abstractC2691d0.j3(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p0 q2() {
        return M.b(p1()).getSnapshotObserver();
    }

    private final boolean v2(int i10) {
        androidx.compose.ui.e.c cVarX2 = x2(AbstractC2697g0.i(i10));
        return cVarX2 != null && AbstractC2703k.f(cVarX2, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.e.c x2(boolean z10) {
        androidx.compose.ui.e.c cVarR2;
        if (p1().s0() == this) {
            return p1().q0().k();
        }
        if (!z10) {
            AbstractC2691d0 abstractC2691d0 = this.f40235K;
            if (abstractC2691d0 != null) {
                return abstractC2691d0.r2();
            }
            return null;
        }
        AbstractC2691d0 abstractC2691d1 = this.f40235K;
        if (abstractC2691d1 == null || (cVarR2 = abstractC2691d1.r2()) == null) {
            return null;
        }
        return cVarR2.k1();
    }

    private final void y2(androidx.compose.ui.e.c cVar, f fVar, long j10, C2714w c2714w, int i10, boolean z10) {
        if (cVar == null) {
            B2(fVar, j10, c2714w, i10, z10);
            return;
        }
        int i11 = c2714w.f40345s;
        c2714w.H(c2714w.f40345s + 1, c2714w.size());
        c2714w.f40345s++;
        c2714w.f40343q.k(cVar);
        c2714w.f40344r.d(AbstractC2715x.a(-1.0f, z10, false));
        y2(AbstractC2693e0.d(cVar, fVar.b(), AbstractC2695f0.a(2)), fVar, j10, c2714w, i10, z10);
        c2714w.f40345s = i11;
    }

    private final void z2(androidx.compose.ui.e.c cVar, f fVar, long j10, C2714w c2714w, int i10, boolean z10, float f10) {
        if (cVar == null) {
            B2(fVar, j10, c2714w, i10, z10);
            return;
        }
        int i11 = c2714w.f40345s;
        c2714w.H(c2714w.f40345s + 1, c2714w.size());
        c2714w.f40345s++;
        c2714w.f40343q.k(cVar);
        c2714w.f40344r.d(AbstractC2715x.a(f10, z10, false));
        P2(AbstractC2693e0.d(cVar, fVar.b(), AbstractC2695f0.a(2)), fVar, j10, c2714w, i10, z10, f10, true);
        c2714w.f40345s = i11;
    }

    public final void A2(f fVar, long j10, C2714w c2714w, int i10, boolean z10) {
        boolean z11;
        androidx.compose.ui.e.c cVarW2 = w2(fVar.b());
        boolean z12 = false;
        if (!l3(j10)) {
            if (L.g(i10, L.f37405a.d())) {
                float fX1 = X1(j10, n2());
                if ((Float.floatToRawIntBits(fX1) & Integer.MAX_VALUE) >= 2139095040 || !c2714w.E(fX1, false)) {
                    return;
                }
                z2(cVarW2, fVar, j10, c2714w, i10, false, fX1);
                return;
            }
            return;
        }
        if (cVarW2 == null) {
            B2(fVar, j10, c2714w, i10, z10);
            return;
        }
        if (E2(j10)) {
            y2(cVarW2, fVar, j10, c2714w, i10, z10);
            return;
        }
        float fX2 = !L.g(i10, L.f37405a.d()) ? Float.POSITIVE_INFINITY : X1(j10, n2());
        if ((Float.floatToRawIntBits(fX2) & Integer.MAX_VALUE) < 2139095040) {
            z11 = z10;
            if (c2714w.E(fX2, z11)) {
                z12 = true;
            }
        } else {
            z11 = z10;
        }
        P2(cVarW2, fVar, j10, c2714w, i10, z11, fX2, z12);
    }

    public void B2(f fVar, long j10, C2714w c2714w, int i10, boolean z10) {
        AbstractC2691d0 abstractC2691d0 = this.f40234J;
        if (abstractC2691d0 != null) {
            abstractC2691d0.A2(fVar, e2(abstractC2691d0, j10, false, 2, null), c2714w, i10, z10);
        }
    }

    @Override // p198o0.S
    public void C1() {
        C2331c c2331c = this.f40254d0;
        if (c2331c != null) {
            I0(t1(), this.f40245U, c2331c);
        } else {
            J0(t1(), this.f40245U, this.f40238N);
        }
    }

    public void C2() {
        m0 m0Var = this.f40253c0;
        if (m0Var != null) {
            m0Var.invalidate();
            return;
        }
        AbstractC2691d0 abstractC2691d0 = this.f40235K;
        if (abstractC2691d0 != null) {
            abstractC2691d0.C2();
        }
    }

    protected final boolean E2(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < ((float) A0()) && fIntBitsToFloat2 < ((float) v0());
    }

    public final boolean F2() {
        if (this.f40253c0 != null && this.f40241Q <= 0.0f) {
            return true;
        }
        AbstractC2691d0 abstractC2691d0 = this.f40235K;
        if (abstractC2691d0 != null) {
            return abstractC2691d0.F2();
        }
        return false;
    }

    public final void H2() {
        p1().b0().H();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m
    public void I0(long j10, float f10, C2331c c2331c) {
        if (!this.f40232H) {
            R2(j10, f10, null, c2331c);
            return;
        }
        T tM2 = m2();
        p026bb.n.d(tM2);
        R2(tM2.t1(), f10, null, c2331c);
    }

    public void I2() {
        m0 m0Var = this.f40253c0;
        if (m0Var != null) {
            m0Var.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m
    public void J0(long j10, float f10, Function1 function1) {
        if (!this.f40232H) {
            R2(j10, f10, function1, null);
            return;
        }
        T tM2 = m2();
        p026bb.n.d(tM2);
        R2(tM2.t1(), f10, function1, null);
    }

    public final void J2() {
        V2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [I.c] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    protected void K2(int i10, int i11) {
        AbstractC2691d0 abstractC2691d0;
        m0 m0Var = this.f40253c0;
        if (m0Var != null) {
            m0Var.d(K0.r.c((((long) i10) << 32) | (((long) i11) & 4294967295L)));
        } else if (p1().o() && (abstractC2691d0 = this.f40235K) != null) {
            abstractC2691d0.C2();
        }
        K0(K0.r.c((((long) i11) & 4294967295L) | (((long) i10) << 32)));
        if (this.f40238N != null) {
            j3(false);
        }
        int iA = AbstractC2695f0.a(4);
        boolean zI = AbstractC2697g0.i(iA);
        androidx.compose.ui.e.c cVarR2 = r2();
        if (zI || (cVarR2 = cVarR2.q1()) != null) {
            for (androidx.compose.ui.e.c cVarX2 = x2(zI); cVarX2 != null && (cVarX2.j1() & iA) != 0; cVarX2 = cVarX2.k1()) {
                if ((cVarX2.o1() & iA) != 0) {
                    ?? H10 = cVarX2;
                    ?? cVar = 0;
                    while (H10 != 0) {
                        if (H10 instanceof InterfaceC2711t) {
                            ((InterfaceC2711t) H10).K0();
                        } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                            androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                            int i12 = 0;
                            H10 = H10;
                            cVar = cVar;
                            while (cVarN1 != null) {
                                if ((cVarN1.o1() & iA) != 0) {
                                    i12++;
                                    cVar = cVar;
                                    if (i12 == 1) {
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
                            if (i12 == 1) {
                            }
                        }
                        H10 = AbstractC2703k.h(cVar);
                    }
                }
                if (cVarX2 == cVarR2) {
                    break;
                }
            }
        }
        n0 n0VarV0 = p1().v0();
        if (n0VarV0 != null) {
            n0VarV0.o(p1());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r8v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [I.c] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void L2() {
        androidx.compose.ui.e.c cVarQ1;
        if (v2(AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT))) {
            AbstractC1231l.a aVar = AbstractC1231l.f13229e;
            AbstractC1231l abstractC1231lD = aVar.d();
            Function1 function1G = abstractC1231lD != null ? abstractC1231lD.g() : null;
            AbstractC1231l abstractC1231lE = aVar.e(abstractC1231lD);
            try {
                int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                boolean zI = AbstractC2697g0.i(iA);
                if (!zI) {
                    cVarQ1 = r2().q1();
                    if (cVarQ1 == null) {
                    }
                    D d10 = D.f10906a;
                }
                cVarQ1 = r2();
                for (androidx.compose.ui.e.c cVarX2 = x2(zI); cVarX2 != null && (cVarX2.j1() & iA) != 0; cVarX2 = cVarX2.k1()) {
                    if ((cVarX2.o1() & iA) != 0) {
                        ?? cVar = 0;
                        ?? H10 = cVarX2;
                        while (H10 != 0) {
                            if (H10 instanceof C) {
                                ((C) H10).L(x0());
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
                    if (cVarX2 == cVarQ1) {
                        break;
                    }
                }
                D d11 = D.f10906a;
            } finally {
                aVar.l(abstractC1231lD, abstractC1231lE, function1G);
            }
        }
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
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void M2() {
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        boolean zI = AbstractC2697g0.i(iA);
        androidx.compose.ui.e.c cVarR2 = r2();
        if (!zI && (cVarR2 = cVarR2.q1()) == null) {
            return;
        }
        for (androidx.compose.ui.e.c cVarX2 = x2(zI); cVarX2 != null && (cVarX2.j1() & iA) != 0; cVarX2 = cVarX2.k1()) {
            if ((cVarX2.o1() & iA) != 0) {
                ?? H10 = cVarX2;
                ?? cVar = 0;
                while (H10 != 0) {
                    if (H10 instanceof C) {
                        ((C) H10).N0(this);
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

    public final void N2() {
        this.f40236L = true;
        this.f40251a0.invoke();
        V2();
    }

    public final void O2() {
        if (v2(AbstractC2695f0.a(1048576))) {
            int iA = AbstractC2695f0.a(1048576);
            boolean zI = AbstractC2697g0.i(iA);
            androidx.compose.ui.e.c cVarR2 = r2();
            if (!zI && (cVarR2 = cVarR2.q1()) == null) {
                return;
            }
            for (androidx.compose.ui.e.c cVarX2 = x2(zI); cVarX2 != null && (cVarX2.j1() & iA) != 0; cVarX2 = cVarX2.k1()) {
                if ((cVarX2.o1() & iA) != 0) {
                    androidx.compose.ui.e.c cVarH = cVarX2;
                    I.c cVar = null;
                    while (cVarH != null) {
                        if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                            int i10 = 0;
                            for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                if ((cVarN1.o1() & iA) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVarH = cVarN1;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                        }
                                        if (cVarH != null) {
                                            cVar.b(cVarH);
                                            cVarH = null;
                                        }
                                        cVar.b(cVarN1);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        cVarH = AbstractC2703k.h(cVar);
                    }
                }
                if (cVarX2 == cVarR2) {
                    return;
                }
            }
        }
    }

    @Override // p170m0.i
    public long P(p170m0.i iVar, long j10, boolean z10) {
        if (iVar instanceof p170m0.p) {
            p170m0.p pVar = (p170m0.p) iVar;
            pVar.b().H2();
            return Z.e.e(pVar.P(this, Z.e.e(j10 ^ (-9223372034707292160L)), z10) ^ (-9223372034707292160L));
        }
        AbstractC2691d0 abstractC2691d0D3 = d3(iVar);
        abstractC2691d0D3.H2();
        AbstractC2691d0 abstractC2691d0C2 = c2(abstractC2691d0D3);
        while (abstractC2691d0D3 != abstractC2691d0C2) {
            j10 = abstractC2691d0D3.e3(j10, z10);
            abstractC2691d0D3 = abstractC2691d0D3.f40235K;
            p026bb.n.d(abstractC2691d0D3);
        }
        return V1(abstractC2691d0C2, j10, z10);
    }

    @Override // K0.l
    public float P0() {
        return p1().Q().P0();
    }

    @Override // p170m0.i
    public long Q(long j10) {
        return M.b(p1()).g(d0(j10));
    }

    public abstract void Q2(S s10, C2331c c2331c);

    public final void S2(long j10, float f10, Function1 function1, C2331c c2331c) {
        R2(n.k(j10, s0()), f10, function1, c2331c);
    }

    public final void T2(Z.c cVar, boolean z10, boolean z11) {
        m0 m0Var = this.f40253c0;
        if (m0Var != null) {
            if (this.f40237M) {
                if (z11) {
                    long jN2 = n2();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jN2 >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jN2 & 4294967295L)) / 2.0f;
                    cVar.e(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (g() >> 32)) + fIntBitsToFloat, ((int) (4294967295L & g())) + fIntBitsToFloat2);
                } else if (z10) {
                    cVar.e(0.0f, 0.0f, (int) (g() >> 32), (int) (4294967295L & g()));
                }
                if (cVar.f()) {
                    return;
                }
            }
            m0Var.b(cVar, false);
        }
        float fG = n.g(t1());
        cVar.i(cVar.b() + fG);
        cVar.j(cVar.c() + fG);
        float fH = n.h(t1());
        cVar.k(cVar.d() + fH);
        cVar.h(cVar.a() + fH);
    }

    @Override // p170m0.i
    public Z.g V(p170m0.i iVar, boolean z10) {
        if (!a()) {
            p156l0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!iVar.a()) {
            p156l0.a.b("LayoutCoordinates " + iVar + " is not attached!");
        }
        AbstractC2691d0 abstractC2691d0D3 = d3(iVar);
        abstractC2691d0D3.H2();
        AbstractC2691d0 abstractC2691d0C2 = c2(abstractC2691d0D3);
        Z.c cVarP2 = p2();
        cVarP2.i(0.0f);
        cVarP2.k(0.0f);
        cVarP2.j((int) (iVar.g() >> 32));
        cVarP2.h((int) (iVar.g() & 4294967295L));
        AbstractC2691d0 abstractC2691d0 = abstractC2691d0D3;
        while (abstractC2691d0 != abstractC2691d0C2) {
            boolean z11 = z10;
            U2(abstractC2691d0, cVarP2, z11, false, 4, null);
            if (cVarP2.f()) {
                return Z.g.f19054e.a();
            }
            abstractC2691d0 = abstractC2691d0.f40235K;
            p026bb.n.d(abstractC2691d0);
            z10 = z11;
        }
        U1(abstractC2691d0C2, cVarP2, z10);
        return Z.d.a(cVarP2);
    }

    public final void V2() {
        if (this.f40253c0 != null) {
            if (this.f40254d0 != null) {
                this.f40254d0 = null;
            }
            i3(this, null, false, 2, null);
            I.u1(p1(), false, 1, null);
        }
    }

    protected final long W1(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - A0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - v0();
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        return Z.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    public final void W2(boolean z10) {
        this.f40232H = z10;
    }

    @Override // p170m0.i
    public final p170m0.i X() {
        if (!a()) {
            p156l0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        H2();
        return p1().s0().f40235K;
    }

    protected final float X1(long j10, long j11) {
        if (A0() >= Float.intBitsToFloat((int) (j11 >> 32)) && v0() >= Float.intBitsToFloat((int) (j11 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jW1 = W1(j11);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jW1 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jW1 & 4294967295L));
        long jG2 = G2(j10);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jG2 >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (jG2 & 4294967295L)) <= fIntBitsToFloat2) {
            return Z.e.l(jG2);
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public void X2(t tVar) {
        t tVar2 = this.f40242R;
        if (tVar != tVar2) {
            this.f40242R = tVar;
            if (tVar2 == null || tVar.getWidth() != tVar2.getWidth() || tVar.getHeight() != tVar2.getHeight()) {
                K2(tVar.getWidth(), tVar.getHeight());
            }
            K k10 = this.f40243S;
            if (k10 != null) {
                p026bb.n.d(k10);
                if (!k10.h()) {
                    if (tVar.y().isEmpty()) {
                        return;
                    }
                }
            } else if (tVar.y().isEmpty()) {
                return;
            }
            if (AbstractC2693e0.c(this.f40243S, tVar.y())) {
                return;
            }
            g2().y().m();
            K kB = this.f40243S;
            if (kB == null) {
                kB = T.b();
                this.f40243S = kB;
            }
            kB.j();
            for (Map.Entry entry : tVar.y().entrySet()) {
                kB.u(entry.getKey(), ((Number) entry.getValue()).intValue());
            }
        }
    }

    @Override // p170m0.i
    public long Y(p170m0.i iVar, long j10) {
        return P(iVar, j10, true);
    }

    public final void Y1(S s10, C2331c c2331c) {
        m0 m0Var = this.f40253c0;
        if (m0Var != null) {
            m0Var.e(s10, c2331c);
            return;
        }
        float fG = n.g(t1());
        float fH = n.h(t1());
        s10.f(fG, fH);
        a2(s10, c2331c);
        s10.f(-fG, -fH);
    }

    protected void Y2(long j10) {
        this.f40244T = j10;
    }

    protected final void Z1(S s10, m0 m0Var) {
        s10.j(0.5f, 0.5f, ((int) (x0() >> 32)) - 0.5f, ((int) (x0() & 4294967295L)) - 0.5f, m0Var);
    }

    public final void Z2(AbstractC2691d0 abstractC2691d0) {
        this.f40234J = abstractC2691d0;
    }

    @Override // p170m0.i
    public boolean a() {
        return r2().t1();
    }

    public final void a3(AbstractC2691d0 abstractC2691d0) {
        this.f40235K = abstractC2691d0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // p170m0.u, p170m0.g
    public Object b() {
        if (!p1().q0().p(AbstractC2695f0.a(64))) {
            return null;
        }
        r2();
        p026bb.D d10 = new p026bb.D();
        for (androidx.compose.ui.e.c cVarO = p1().q0().o(); cVarO != null; cVarO = cVarO.q1()) {
            if ((AbstractC2695f0.a(64) & cVarO.o1()) != 0) {
                int iA = AbstractC2695f0.a(64);
                ?? cVar = 0;
                ?? H10 = cVarO;
                while (H10 != 0) {
                    if (H10 instanceof q0) {
                        d10.f27317q = ((q0) H10).y(p1().Q(), d10.f27317q);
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
        return d10.f27317q;
    }

    public abstract void b2();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final boolean b3() {
        androidx.compose.ui.e.c cVarX2 = x2(AbstractC2697g0.i(AbstractC2695f0.a(16)));
        if (cVarX2 != null && cVarX2.t1()) {
            int iA = AbstractC2695f0.a(16);
            if (!cVarX2.e0().t1()) {
                p156l0.a.b("visitLocalDescendants called on an unattached node");
            }
            androidx.compose.ui.e.c cVarE0 = cVarX2.e0();
            if ((cVarE0.j1() & iA) != 0) {
                while (cVarE0 != null) {
                    if ((cVarE0.o1() & iA) != 0) {
                        ?? H10 = cVarE0;
                        ?? cVar = 0;
                        while (H10 != 0) {
                            if (H10 instanceof t0) {
                                if (((t0) H10).Y0()) {
                                    return true;
                                }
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
                    cVarE0 = cVarE0.k1();
                }
            }
        }
        return false;
    }

    public final AbstractC2691d0 c2(AbstractC2691d0 abstractC2691d0) {
        I iP1 = abstractC2691d0.p1();
        I iP2 = p1();
        if (iP1 == iP2) {
            androidx.compose.ui.e.c cVarR2 = abstractC2691d0.r2();
            androidx.compose.ui.e.c cVarR3 = r2();
            int iA = AbstractC2695f0.a(2);
            if (!cVarR3.e0().t1()) {
                p156l0.a.b("visitLocalAncestors called on an unattached node");
            }
            for (androidx.compose.ui.e.c cVarQ1 = cVarR3.e0().q1(); cVarQ1 != null; cVarQ1 = cVarQ1.q1()) {
                if ((cVarQ1.o1() & iA) != 0 && cVarQ1 == cVarR2) {
                    return abstractC2691d0;
                }
            }
            return this;
        }
        while (iP1.R() > iP2.R()) {
            iP1 = iP1.w0();
            p026bb.n.d(iP1);
        }
        while (iP2.R() > iP1.R()) {
            iP2 = iP2.w0();
            p026bb.n.d(iP2);
        }
        while (iP1 != iP2) {
            iP1 = iP1.w0();
            iP2 = iP2.w0();
            if (iP1 == null || iP2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (iP2 != p1()) {
            if (iP1 != abstractC2691d0.p1()) {
                return iP1.W();
            }
            return abstractC2691d0;
        }
        return this;
    }

    @Override // p170m0.i
    public long d0(long j10) {
        if (!a()) {
            p156l0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        H2();
        long jF3 = j10;
        for (AbstractC2691d0 abstractC2691d0 = this; abstractC2691d0 != null; abstractC2691d0 = abstractC2691d0.f40235K) {
            jF3 = f3(abstractC2691d0, jF3, false, 2, null);
        }
        return jF3;
    }

    public long d2(long j10, boolean z10) {
        if (z10 || !x1()) {
            j10 = o.b(j10, t1());
        }
        m0 m0Var = this.f40253c0;
        return m0Var != null ? m0Var.c(j10, true) : j10;
    }

    public long e3(long j10, boolean z10) {
        m0 m0Var = this.f40253c0;
        if (m0Var != null) {
            j10 = m0Var.c(j10, false);
        }
        return (z10 || !x1()) ? o.c(j10, t1()) : j10;
    }

    @Override // p170m0.i
    public final long g() {
        return x0();
    }

    public InterfaceC2686b g2() {
        return p1().b0().b();
    }

    public final Z.g g3() {
        if (!a()) {
            return Z.g.f19054e.a();
        }
        p170m0.i iVarD = p170m0.j.d(this);
        Z.c cVarP2 = p2();
        long jW1 = W1(n2());
        int i10 = (int) (jW1 >> 32);
        cVarP2.i(-Float.intBitsToFloat(i10));
        int i11 = (int) (jW1 & 4294967295L);
        cVarP2.k(-Float.intBitsToFloat(i11));
        cVarP2.j(A0() + Float.intBitsToFloat(i10));
        cVarP2.h(v0() + Float.intBitsToFloat(i11));
        AbstractC2691d0 abstractC2691d0 = this;
        while (abstractC2691d0 != iVarD) {
            abstractC2691d0.T2(cVarP2, false, true);
            if (cVarP2.f()) {
                return Z.g.f19054e.a();
            }
            abstractC2691d0 = abstractC2691d0.f40235K;
            p026bb.n.d(abstractC2691d0);
        }
        return Z.d.a(cVarP2);
    }

    @Override // K0.d
    public float getDensity() {
        return p1().Q().getDensity();
    }

    @Override // p170m0.h
    public K0.t getLayoutDirection() {
        return p1().getLayoutDirection();
    }

    public final void h3(Function1 function1, boolean z10) {
        n0 n0VarV0;
        if (!(function1 == null || this.f40254d0 == null)) {
            p156l0.a.a("layerBlock can't be provided when explicitLayer is provided");
        }
        I iP1 = p1();
        boolean z11 = (!z10 && this.f40238N == function1 && p026bb.n.c(this.f40239O, iP1.Q()) && this.f40240P == iP1.getLayoutDirection()) ? false : true;
        this.f40239O = iP1.Q();
        this.f40240P = iP1.getLayoutDirection();
        if (!iP1.a() || function1 == null) {
            this.f40238N = null;
            m0 m0Var = this.f40253c0;
            if (m0Var != null) {
                m0Var.destroy();
                iP1.D1(true);
                this.f40251a0.invoke();
                if (a() && iP1.o() && (n0VarV0 = iP1.v0()) != null) {
                    n0VarV0.o(iP1);
                }
            }
            this.f40253c0 = null;
            this.f40252b0 = false;
            return;
        }
        this.f40238N = function1;
        if (this.f40253c0 != null) {
            if (z11 && k3(this, false, 1, null)) {
                M.b(iP1).getRectManager().j(iP1);
                return;
            }
            return;
        }
        m0 m0VarV = n0.v(M.b(iP1), h2(), this.f40251a0, null, 4, null);
        m0VarV.d(x0());
        m0VarV.i(t1());
        this.f40253c0 = m0VarV;
        k3(this, false, 1, null);
        iP1.D1(true);
        this.f40251a0.invoke();
    }

    public final boolean i2() {
        return this.f40233I;
    }

    public final boolean j2() {
        return this.f40252b0;
    }

    public final long k2() {
        return B0();
    }

    public final m0 l2() {
        return this.f40253c0;
    }

    protected final boolean l3(long j10) {
        if ((((9187343241974906880L ^ (j10 & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        m0 m0Var = this.f40253c0;
        return m0Var == null || !this.f40237M || m0Var.f(j10);
    }

    public abstract T m2();

    @Override // p198o0.S
    public S n1() {
        return this.f40234J;
    }

    public final long n2() {
        return this.f40239O.Z0(p1().B0().d());
    }

    @Override // p198o0.S
    public boolean o1() {
        return this.f40242R != null;
    }

    public final p170m0.i o2() {
        if (!a()) {
            p156l0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        H2();
        return this.f40235K;
    }

    @Override // p198o0.S
    public I p1() {
        return this.f40231G;
    }

    protected final Z.c p2() {
        Z.c cVar = this.f40246V;
        if (cVar != null) {
            return cVar;
        }
        Z.c cVar2 = new Z.c(0.0f, 0.0f, 0.0f, 0.0f);
        this.f40246V = cVar2;
        return cVar2;
    }

    @Override // p198o0.S
    public t q1() {
        t tVar = this.f40242R;
        if (tVar != null) {
            return tVar;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // p198o0.S
    public S r1() {
        return this.f40235K;
    }

    public abstract androidx.compose.ui.e.c r2();

    public final AbstractC2691d0 s2() {
        return this.f40234J;
    }

    @Override // p198o0.S
    public long t1() {
        return this.f40244T;
    }

    public final AbstractC2691d0 t2() {
        return this.f40235K;
    }

    public final float u2() {
        return this.f40245U;
    }

    public final androidx.compose.ui.e.c w2(int i10) {
        boolean zI = AbstractC2697g0.i(i10);
        androidx.compose.ui.e.c cVarR2 = r2();
        if (!zI && (cVarR2 = cVarR2.q1()) == null) {
            return null;
        }
        for (androidx.compose.ui.e.c cVarX2 = x2(zI); cVarX2 != null && (cVarX2.j1() & i10) != 0; cVarX2 = cVarX2.k1()) {
            if ((cVarX2.o1() & i10) != 0) {
                return cVarX2;
            }
            if (cVarX2 == cVarR2) {
                return null;
            }
        }
        return null;
    }

    @Override // p198o0.o0
    public boolean y0() {
        return (this.f40253c0 == null || this.f40236L || !p1().a()) ? false : true;
    }

    @Override // p170m0.i
    public long z(long j10) {
        if (!a()) {
            p156l0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return M.b(p1()).z(d0(j10));
    }

    @Override // p198o0.S
    public p170m0.i v() {
        return this;
    }
}
