package androidx.compose.ui.layout;

import G.AbstractC0867w;
import G.AbstractC0873y;
import G.InterfaceC0826i;
import G.InterfaceC0838m;
import G.InterfaceC0860t1;
import G.InterfaceC0872x1;
import G.InterfaceC0877z0;
import G.K0;
import G.N0;
import G.W1;
import Ma.D;
import Na.AbstractC1199u;
import Q.AbstractC1231l;
import androidx.compose.ui.layout.h;
import androidx.compose.ui.platform.X0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p198o0.I;
import p198o0.M;
import p198o0.T;
import p198o0.U;
import p198o0.W;
import p198o0.l0;
import p225q.AbstractC2872q;
import p225q.G;
import p225q.O;
import p225q.a0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC0826i {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f21975D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f21976E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final I f21978q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AbstractC0873y f21979r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private x f21980s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f21981t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f21982u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final O f21983v = a0.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final O f21984w = a0.b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final c f21985x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final a f21986y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final O f21987z = a0.b();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final x.a f21972A = new x.a(null, 1, null);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final O f21973B = a0.b();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final I.c f21974C = new I.c(new Object[16], 0);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final String f21977F = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    private final class a implements p170m0.z, j {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final /* synthetic */ c f21988q;

        public a() {
            this.f21988q = h.this.f21985x;
        }

        @Override // p170m0.z
        public List J(Object obj, Function2 function2) {
            I i10 = (I) h.this.f21984w.e(obj);
            return (i10 == null || h.this.f21978q.S().indexOf(i10) >= h.this.f21981t) ? h.this.q(obj, function2) : i10.N();
        }

        @Override // K0.d
        public float L0(int i10) {
            return this.f21988q.L0(i10);
        }

        @Override // K0.l
        public long M(float f10) {
            return this.f21988q.M(f10);
        }

        @Override // K0.d
        public float M0(float f10) {
            return this.f21988q.M0(f10);
        }

        @Override // K0.l
        public float O(long j10) {
            return this.f21988q.O(j10);
        }

        @Override // K0.l
        public float P0() {
            return this.f21988q.P0();
        }

        @Override // K0.d
        public float S0(float f10) {
            return this.f21988q.S0(f10);
        }

        @Override // K0.d
        public long T(float f10) {
            return this.f21988q.T(f10);
        }

        @Override // androidx.compose.ui.layout.j
        public p170m0.t V0(int i10, int i11, Map map, Function1 function1, Function1 function2) {
            return this.f21988q.V0(i10, i11, map, function1, function2);
        }

        @Override // K0.d
        public long Z0(long j10) {
            return this.f21988q.Z0(j10);
        }

        @Override // p170m0.h
        public boolean c0() {
            return this.f21988q.c0();
        }

        @Override // K0.d
        public float getDensity() {
            return this.f21988q.getDensity();
        }

        @Override // p170m0.h
        public K0.t getLayoutDirection() {
            return this.f21988q.getLayoutDirection();
        }

        @Override // K0.d
        public int i0(float f10) {
            return this.f21988q.i0(f10);
        }

        @Override // K0.d
        public float m0(long j10) {
            return this.f21988q.m0(j10);
        }

        @Override // androidx.compose.ui.layout.j
        public p170m0.t z0(int i10, int i11, Map map, Function1 function1) {
            return this.f21988q.z0(i10, i11, map, function1);
        }
    }

    private final class c implements p170m0.z {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private K0.t f21998q = K0.t.Rtl;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f21999r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private float f22000s;

        public static final class a implements p170m0.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f22002a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f22003b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map f22004c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function1 f22005d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f22006e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ h f22007f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function1 f22008g;

            a(int i10, int i11, Map map, Function1 function1, c cVar, h hVar, Function1 function2) {
                this.f22002a = i10;
                this.f22003b = i11;
                this.f22004c = map;
                this.f22005d = function1;
                this.f22006e = cVar;
                this.f22007f = hVar;
                this.f22008g = function2;
            }

            @Override // p170m0.t
            public Function1 A() {
                return this.f22005d;
            }

            @Override // p170m0.t
            public int getHeight() {
                return this.f22003b;
            }

            @Override // p170m0.t
            public int getWidth() {
                return this.f22002a;
            }

            @Override // p170m0.t
            public Map y() {
                return this.f22004c;
            }

            @Override // p170m0.t
            public void z() {
                T tM2;
                if (!this.f22006e.c0() || (tM2 = this.f22007f.f21978q.W().m2()) == null) {
                    this.f22008g.c(this.f22007f.f21978q.W().s1());
                } else {
                    this.f22008g.c(tM2.s1());
                }
            }
        }

        public c() {
        }

        @Override // p170m0.z
        public List J(Object obj, Function2 function2) {
            return h.this.O(obj, function2);
        }

        @Override // K0.l
        public float P0() {
            return this.f22000s;
        }

        @Override // androidx.compose.ui.layout.j
        public p170m0.t V0(int i10, int i11, Map map, Function1 function1, Function1 function2) {
            if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
                p156l0.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(i10, i11, map, function1, this, h.this, function2);
        }

        public void a(float f10) {
            this.f21999r = f10;
        }

        public void b(float f10) {
            this.f22000s = f10;
        }

        @Override // p170m0.h
        public boolean c0() {
            return h.this.f21978q.d0() == I.e.LookaheadLayingOut || h.this.f21978q.d0() == I.e.LookaheadMeasuring;
        }

        @Override // K0.d
        public float getDensity() {
            return this.f21999r;
        }

        @Override // p170m0.h
        public K0.t getLayoutDirection() {
            return this.f21998q;
        }

        public void o(K0.t tVar) {
            this.f21998q = tVar;
        }
    }

    public static final class d extends I.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f22010c;

        public static final class a implements p170m0.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ p170m0.t f22011a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f22012b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f22013c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ p170m0.t f22014d;

            public a(p170m0.t tVar, h hVar, int i10, p170m0.t tVar2) {
                this.f22012b = hVar;
                this.f22013c = i10;
                this.f22014d = tVar2;
                this.f22011a = tVar;
            }

            @Override // p170m0.t
            public Function1 A() {
                return this.f22011a.A();
            }

            @Override // p170m0.t
            public int getHeight() {
                return this.f22011a.getHeight();
            }

            @Override // p170m0.t
            public int getWidth() {
                return this.f22011a.getWidth();
            }

            @Override // p170m0.t
            public Map y() {
                return this.f22011a.y();
            }

            @Override // p170m0.t
            public void z() {
                this.f22012b.f21982u = this.f22013c;
                this.f22014d.z();
                this.f22012b.z();
            }
        }

        public static final class b implements p170m0.t {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ p170m0.t f22015a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f22016b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f22017c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ p170m0.t f22018d;

            public b(p170m0.t tVar, h hVar, int i10, p170m0.t tVar2) {
                this.f22016b = hVar;
                this.f22017c = i10;
                this.f22018d = tVar2;
                this.f22015a = tVar;
            }

            @Override // p170m0.t
            public Function1 A() {
                return this.f22015a.A();
            }

            @Override // p170m0.t
            public int getHeight() {
                return this.f22015a.getHeight();
            }

            @Override // p170m0.t
            public int getWidth() {
                return this.f22015a.getWidth();
            }

            @Override // p170m0.t
            public Map y() {
                return this.f22015a.y();
            }

            @Override // p170m0.t
            public void z() {
                this.f22016b.f21981t = this.f22017c;
                this.f22018d.z();
                h hVar = this.f22016b;
                hVar.x(hVar.f21981t);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Function2 function2, String str) {
            super(str);
            this.f22010c = function2;
        }

        @Override // p170m0.s
        public p170m0.t d(j jVar, List list, long j10) {
            h.this.f21985x.o(jVar.getLayoutDirection());
            h.this.f21985x.a(jVar.getDensity());
            h.this.f21985x.b(jVar.P0());
            if (jVar.c0() || h.this.f21978q.h0() == null) {
                h.this.f21981t = 0;
                p170m0.t tVar = (p170m0.t) this.f22010c.w(h.this.f21985x, K0.b.a(j10));
                return new b(tVar, h.this, h.this.f21981t, tVar);
            }
            h.this.f21982u = 0;
            p170m0.t tVar2 = (p170m0.t) this.f22010c.w(h.this.f21986y, K0.b.a(j10));
            return new a(tVar2, h.this, h.this.f21982u, tVar2);
        }
    }

    public static final class e implements w.a {
        e() {
        }

        @Override // androidx.compose.ui.layout.w.a
        public void a() {
        }
    }

    public static final class f implements w.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G f22019a = AbstractC2872q.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f22021c;

        f(Object obj) {
            this.f22021c = obj;
        }

        @Override // androidx.compose.ui.layout.w.a
        public void a() {
            h.this.y(this.f22021c);
        }
    }

    static final class g extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b f22022r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(b bVar) {
            super(0);
            this.f22022r = bVar;
        }

        public final void a() {
            InterfaceC0860t1 interfaceC0860t1C;
            if (this.f22022r.a() || (interfaceC0860t1C = this.f22022r.c()) == null) {
                return;
            }
            interfaceC0860t1C.deactivate();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.layout.h$h, reason: collision with other inner class name */
    static final class C0305h extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b f22023r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2 f22024s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0305h(b bVar, Function2 function2) {
            super(2);
            this.f22023r = bVar;
            this.f22024s = function2;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(1524156494, i10, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:683)");
            }
            boolean zA = this.f22023r.a();
            Function2 function2 = this.f22024s;
            interfaceC0838m.L(207, Boolean.valueOf(zA));
            boolean zA2 = interfaceC0838m.a(zA);
            if (zA) {
                function2.w(interfaceC0838m, 0);
            } else {
                interfaceC0838m.h(zA2);
            }
            interfaceC0838m.A();
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    public h(I i10, x xVar) {
        this.f21978q = i10;
        this.f21980s = xVar;
    }

    private final l0 B() {
        if (T.f.f16470h) {
            return M.b(this.f21978q).getOutOfFrameExecutor();
        }
        return null;
    }

    private final Object C(List list, int i10) {
        Object objE = this.f21983v.e((I) list.get(i10));
        p026bb.n.d(objE);
        return ((b) objE).h();
    }

    private final void E(boolean z10) {
        this.f21976E = 0;
        this.f21987z.k();
        List listS = this.f21978q.S();
        int size = listS.size();
        if (this.f21975D != size) {
            this.f21975D = size;
            AbstractC1231l.a aVar = AbstractC1231l.f13229e;
            AbstractC1231l abstractC1231lD = aVar.d();
            Function1 function1G = abstractC1231lD != null ? abstractC1231lD.g() : null;
            AbstractC1231l abstractC1231lE = aVar.e(abstractC1231lD);
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    I i11 = (I) listS.get(i10);
                    b bVar = (b) this.f21983v.e(i11);
                    if (bVar != null && bVar.a()) {
                        K(i11);
                        L(bVar, z10);
                        bVar.q(v.f22055a);
                    }
                } catch (Throwable th) {
                    aVar.l(abstractC1231lD, abstractC1231lE, function1G);
                    throw th;
                }
            }
            D d10 = D.f10906a;
            aVar.l(abstractC1231lD, abstractC1231lE, function1G);
            this.f21984w.k();
        }
        D();
    }

    private final void F(int i10, int i11, int i12) {
        I i13 = this.f21978q;
        i13.f39977G = true;
        this.f21978q.d1(i10, i11, i12);
        D d10 = D.f10906a;
        i13.f39977G = false;
    }

    static /* synthetic */ void G(h hVar, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 1;
        }
        hVar.F(i10, i11, i12);
    }

    private final void J(Object obj, Function2 function2, boolean z10) {
        if (this.f21978q.a()) {
            D();
            if (this.f21984w.c(obj)) {
                return;
            }
            this.f21973B.u(obj);
            O o10 = this.f21987z;
            Object objE = o10.e(obj);
            if (objE == null) {
                objE = R(obj);
                if (objE != null) {
                    F(this.f21978q.S().indexOf(objE), this.f21978q.S().size(), 1);
                    this.f21976E++;
                } else {
                    objE = t(this.f21978q.S().size());
                    this.f21976E++;
                }
                o10.x(obj, objE);
            }
            Q((I) objE, obj, z10, function2);
        }
    }

    private final void K(I i10) {
        W wJ0 = i10.j0();
        I.g gVar = I.g.NotUsed;
        wJ0.S1(gVar);
        U uG0 = i10.g0();
        if (uG0 != null) {
            uG0.Q1(gVar);
        }
    }

    private final void L(b bVar, boolean z10) {
        InterfaceC0860t1 interfaceC0860t1C;
        if (z10 || !bVar.b()) {
            bVar.j(W1.d(Boolean.FALSE, null, 2, null));
        } else {
            bVar.i(false);
        }
        if (bVar.g() != null) {
            r(bVar);
            return;
        }
        if (z10) {
            InterfaceC0860t1 interfaceC0860t1C2 = bVar.c();
            if (interfaceC0860t1C2 != null) {
                interfaceC0860t1C2.deactivate();
                return;
            }
            return;
        }
        l0 l0VarB = B();
        if (l0VarB != null) {
            v(bVar, l0VarB);
        } else {
            if (bVar.b() || (interfaceC0860t1C = bVar.c()) == null) {
                return;
            }
            interfaceC0860t1C.deactivate();
        }
    }

    private final void P(I i10, b bVar, boolean z10) {
        if (!(bVar.g() == null)) {
            p156l0.a.a("new subcompose call while paused composition is still active");
        }
        AbstractC1231l.a aVar = AbstractC1231l.f13229e;
        AbstractC1231l abstractC1231lD = aVar.d();
        Function1 function1G = abstractC1231lD != null ? abstractC1231lD.g() : null;
        AbstractC1231l abstractC1231lE = aVar.e(abstractC1231lD);
        try {
            I i11 = this.f21978q;
            i11.f39977G = true;
            InterfaceC0860t1 interfaceC0860t1C = bVar.c();
            AbstractC0873y abstractC0873y = this.f21979r;
            if (abstractC0873y == null) {
                p156l0.a.c("parent composition reference not set");
                throw new Ma.g();
            }
            if (interfaceC0860t1C == null || interfaceC0860t1C.h()) {
                interfaceC0860t1C = z10 ? X0.a(i10, abstractC0873y) : X0.b(i10, abstractC0873y);
            }
            bVar.l(interfaceC0860t1C);
            Function2 function2D = bVar.d();
            if (B() != null) {
                bVar.k(false);
            } else {
                bVar.k(true);
                function2D = O.g.c(1524156494, true, new C0305h(bVar, function2D));
            }
            if (z10) {
                p026bb.n.e(interfaceC0860t1C, "null cannot be cast to non-null type androidx.compose.runtime.PausableComposition");
                if (bVar.f()) {
                    bVar.p(((K0) interfaceC0860t1C).w(function2D));
                } else {
                    bVar.p(((K0) interfaceC0860t1C).g(function2D));
                }
            } else if (bVar.f()) {
                interfaceC0860t1C.t(function2D);
            } else {
                interfaceC0860t1C.k(function2D);
            }
            bVar.o(false);
            D d10 = D.f10906a;
            i11.f39977G = false;
            aVar.l(abstractC1231lD, abstractC1231lE, function1G);
        } catch (Throwable th) {
            aVar.l(abstractC1231lD, abstractC1231lE, function1G);
            throw th;
        }
    }

    private final void Q(I i10, Object obj, boolean z10, Function2 function2) {
        O o10 = this.f21983v;
        Object objE = o10.e(i10);
        if (objE == null) {
            b bVar = new b(obj, p170m0.e.f39207a.a(), null, 4, null);
            o10.x(i10, bVar);
            objE = bVar;
        }
        b bVar2 = (b) objE;
        boolean z11 = bVar2.d() != function2;
        if (bVar2.g() != null) {
            if (z11) {
                r(bVar2);
            } else if (z10) {
                return;
            } else {
                o(bVar2, true);
            }
        }
        InterfaceC0860t1 interfaceC0860t1C = bVar2.c();
        boolean zV = interfaceC0860t1C != null ? interfaceC0860t1C.v() : true;
        if (z11 || zV || bVar2.e()) {
            bVar2.m(function2);
            P(i10, bVar2, z10);
            bVar2.n(false);
        }
    }

    private final I R(Object obj) {
        int i10;
        if (this.f21975D == 0) {
            return null;
        }
        List listS = this.f21978q.S();
        int size = listS.size() - this.f21976E;
        int i11 = size - this.f21975D;
        int i12 = size - 1;
        int i13 = i12;
        while (true) {
            if (i13 < i11) {
                i10 = -1;
                break;
            }
            if (p026bb.n.c(C(listS, i13), obj)) {
                i10 = i13;
                break;
            }
            i13--;
        }
        if (i10 == -1) {
            while (true) {
                if (i12 < i11) {
                    i13 = i12;
                    break;
                }
                Object objE = this.f21983v.e((I) listS.get(i12));
                p026bb.n.d(objE);
                b bVar = (b) objE;
                if (bVar.h() == v.f22055a || this.f21980s.b(obj, bVar.h())) {
                    bVar.q(obj);
                    i13 = i12;
                    i10 = i13;
                    break;
                }
                i12--;
            }
        }
        if (i10 == -1) {
            return null;
        }
        if (i13 != i11) {
            F(i13, i11, 1);
        }
        this.f21975D--;
        I i14 = (I) listS.get(i11);
        Object objE2 = this.f21983v.e(i14);
        p026bb.n.d(objE2);
        b bVar2 = (b) objE2;
        bVar2.j(W1.d(Boolean.TRUE, null, 2, null));
        bVar2.o(true);
        bVar2.n(true);
        return i14;
    }

    private final void o(b bVar, boolean z10) {
        N0 n0G = bVar.g();
        if (n0G != null) {
            AbstractC1231l.a aVar = AbstractC1231l.f13229e;
            AbstractC1231l abstractC1231lD = aVar.d();
            Function1 function1G = abstractC1231lD != null ? abstractC1231lD.g() : null;
            AbstractC1231l abstractC1231lE = aVar.e(abstractC1231lD);
            try {
                I i10 = this.f21978q;
                i10.f39977G = true;
                if (z10) {
                    while (!n0G.isComplete()) {
                        n0G.a(new InterfaceC0872x1() { // from class: m0.o
                            @Override // G.InterfaceC0872x1
                            public final boolean a() {
                                return h.p();
                            }
                        });
                    }
                }
                n0G.apply();
                bVar.p(null);
                D d10 = D.f10906a;
                i10.f39977G = false;
            } finally {
                aVar.l(abstractC1231lD, abstractC1231lE, function1G);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List q(Object obj, Function2 function2) {
        if (!(this.f21974C.o() >= this.f21982u)) {
            p156l0.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        int iO = this.f21974C.o();
        int i10 = this.f21982u;
        if (iO == i10) {
            this.f21974C.b(obj);
        } else {
            this.f21974C.y(i10, obj);
        }
        this.f21982u++;
        if (this.f21987z.b(obj)) {
            I i11 = (I) this.f21987z.e(obj);
            b bVar = i11 != null ? (b) this.f21983v.e(i11) : null;
            if (bVar != null && bVar.e()) {
                Q(i11, obj, false, function2);
            }
        } else {
            this.f21973B.x(obj, I(obj, function2));
            if (this.f21978q.d0() == I.e.LayingOut) {
                this.f21978q.p1(true);
            } else {
                I.s1(this.f21978q, true, false, false, 6, null);
            }
        }
        I i12 = (I) this.f21987z.e(obj);
        if (i12 != null) {
            List listM1 = i12.j0().m1();
            int size = listM1.size();
            for (int i13 = 0; i13 < size; i13++) {
                ((W) listM1.get(i13)).C1();
            }
            if (listM1 != null) {
                return listM1;
            }
        }
        return AbstractC1199u.l();
    }

    private final void r(b bVar) {
        N0 n0G = bVar.g();
        if (n0G != null) {
            n0G.cancel();
            bVar.p(null);
            InterfaceC0860t1 interfaceC0860t1C = bVar.c();
            if (interfaceC0860t1C != null) {
                interfaceC0860t1C.a();
            }
            bVar.l(null);
        }
    }

    private final I t(int i10) {
        I i11 = new I(true, 0, 2, null);
        I i12 = this.f21978q;
        i12.f39977G = true;
        this.f21978q.K0(i10, i11);
        D d10 = D.f10906a;
        i12.f39977G = false;
        return i11;
    }

    private final w.a u(Object obj) {
        return !this.f21978q.a() ? new e() : new f(obj);
    }

    private final void v(b bVar, l0 l0Var) {
        l0Var.s(new g(bVar));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[LOOP:0: B:5:0x0013->B:17:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0053 A[EDGE_INSN: B:21:0x0053->B:18:0x0053 BREAK  A[LOOP:0: B:5:0x0013->B:17:0x0050], SYNTHETIC] */
    private final void w() {
        InterfaceC0860t1 interfaceC0860t1C;
        I i10 = this.f21978q;
        i10.f39977G = true;
        O o10 = this.f21983v;
        Object[] objArr = o10.f41702c;
        long[] jArr = o10.f41700a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128 && (interfaceC0860t1C = ((b) objArr[(i11 << 3) + i13]).c()) != null) {
                            interfaceC0860t1C.a();
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    } else if (i11 != length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        this.f21978q.m1();
        D d10 = D.f10906a;
        i10.f39977G = false;
        this.f21983v.k();
        this.f21984w.k();
        this.f21976E = 0;
        this.f21975D = 0;
        this.f21987z.k();
        D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(Object obj) {
        D();
        I i10 = (I) this.f21987z.u(obj);
        if (i10 != null) {
            if (!(this.f21976E > 0)) {
                p156l0.a.b("No pre-composed items to dispose");
            }
            int iIndexOf = this.f21978q.S().indexOf(i10);
            if (!(iIndexOf >= this.f21978q.S().size() - this.f21976E)) {
                p156l0.a.b("Item is not in pre-composed item range");
            }
            this.f21975D++;
            this.f21976E--;
            b bVar = (b) this.f21983v.e(i10);
            if (bVar != null) {
                r(bVar);
            }
            int size = (this.f21978q.S().size() - this.f21976E) - this.f21975D;
            F(iIndexOf, size, 1);
            x(size);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        O o10 = this.f21973B;
        long[] jArr = o10.f41700a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = o10.f41701b[i13];
                        w.a aVar = (w.a) o10.f41702c[i13];
                        int iP = this.f21974C.p(obj);
                        if (iP < 0 || iP >= this.f21982u) {
                            aVar.a();
                            o10.v(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:7:0x001b->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0056 A[EDGE_INSN: B:28:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:7:0x001b->B:17:0x0053], SYNTHETIC] */
    public final void A() {
        if (this.f21975D != this.f21978q.S().size()) {
            O o10 = this.f21983v;
            Object[] objArr = o10.f41702c;
            long[] jArr = o10.f41700a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                ((b) objArr[(i10 << 3) + i12]).n(true);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            if (this.f21978q.h0() != null) {
                if (this.f21978q.f0()) {
                    return;
                }
                I.s1(this.f21978q, false, false, false, 7, null);
            } else {
                if (this.f21978q.k0()) {
                    return;
                }
                I.w1(this.f21978q, false, false, false, 7, null);
            }
        }
    }

    public final void D() {
        int size = this.f21978q.S().size();
        if (!(this.f21983v.g() == size)) {
            p156l0.a.a("Inconsistency between the count of nodes tracked by the state (" + this.f21983v.g() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if (!((size - this.f21975D) - this.f21976E >= 0)) {
            p156l0.a.a("Incorrect state. Total children " + size + ". Reusable children " + this.f21975D + ". Precomposed children " + this.f21976E);
        }
        if (this.f21987z.g() == this.f21976E) {
            return;
        }
        p156l0.a.a("Incorrect state. Precomposed children " + this.f21976E + ". Map size " + this.f21987z.g());
    }

    public void H() {
        E(false);
    }

    public final w.a I(Object obj, Function2 function2) {
        J(obj, function2, false);
        return u(obj);
    }

    public final void M(AbstractC0873y abstractC0873y) {
        this.f21979r = abstractC0873y;
    }

    public final void N(x xVar) {
        if (this.f21980s != xVar) {
            this.f21980s = xVar;
            E(false);
            I.w1(this.f21978q, false, false, false, 7, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    public final List O(Object obj, Function2 function2) {
        h hVar;
        D();
        I.e eVarD0 = this.f21978q.d0();
        I.e eVar = I.e.Measuring;
        if (!(eVarD0 == eVar || eVarD0 == I.e.LayingOut || eVarD0 == I.e.LookaheadMeasuring || eVarD0 == I.e.LookaheadLayingOut)) {
            p156l0.a.b("subcompose can only be used inside the measure or layout blocks");
        }
        O o10 = this.f21984w;
        Object objE = o10.e(obj);
        if (objE == null) {
            objE = (I) this.f21987z.u(obj);
            if (objE != null) {
                if (!(this.f21976E > 0)) {
                    p156l0.a.b("Check failed.");
                }
                this.f21976E--;
            } else {
                objE = R(obj);
                if (objE == null) {
                    objE = t(this.f21981t);
                }
            }
            o10.x(obj, objE);
        }
        I i10 = (I) objE;
        if (AbstractC1199u.m0(this.f21978q.S(), this.f21981t) == i10) {
            hVar = this;
        } else {
            int iIndexOf = this.f21978q.S().indexOf(i10);
            if (!(iIndexOf >= this.f21981t)) {
                p156l0.a.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i11 = this.f21981t;
            if (i11 != iIndexOf) {
                hVar = this;
                G(hVar, iIndexOf, i11, 0, 4, null);
            } else {
                hVar = this;
            }
        }
        hVar.f21981t++;
        Q(i10, obj, false, function2);
        return (eVarD0 == eVar || eVarD0 == I.e.LayingOut) ? i10.N() : i10.M();
    }

    @Override // G.InterfaceC0826i
    public void c() {
        w();
    }

    @Override // G.InterfaceC0826i
    public void h() {
        E(true);
    }

    public final p170m0.s s(Function2 function2) {
        return new d(function2, this.f21977F);
    }

    public final void x(int i10) {
        boolean z10 = false;
        this.f21975D = 0;
        List listS = this.f21978q.S();
        int size = (listS.size() - this.f21976E) - 1;
        if (i10 <= size) {
            this.f21972A.clear();
            if (i10 <= size) {
                int i11 = i10;
                while (true) {
                    this.f21972A.add(C(listS, i11));
                    if (i11 == size) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f21980s.a(this.f21972A);
            AbstractC1231l.a aVar = AbstractC1231l.f13229e;
            AbstractC1231l abstractC1231lD = aVar.d();
            Function1 function1G = abstractC1231lD != null ? abstractC1231lD.g() : null;
            AbstractC1231l abstractC1231lE = aVar.e(abstractC1231lD);
            boolean z11 = false;
            while (size >= i10) {
                try {
                    I i12 = (I) listS.get(size);
                    Object objE = this.f21983v.e(i12);
                    p026bb.n.d(objE);
                    b bVar = (b) objE;
                    Object objH = bVar.h();
                    if (this.f21972A.contains(objH)) {
                        this.f21975D++;
                        if (bVar.a()) {
                            K(i12);
                            L(bVar, false);
                            if (bVar.b()) {
                                z11 = true;
                            }
                        }
                    } else {
                        I i13 = this.f21978q;
                        i13.f39977G = true;
                        this.f21983v.u(i12);
                        InterfaceC0860t1 interfaceC0860t1C = bVar.c();
                        if (interfaceC0860t1C != null) {
                            interfaceC0860t1C.a();
                        }
                        this.f21978q.n1(size, 1);
                        D d10 = D.f10906a;
                        i13.f39977G = false;
                    }
                    this.f21984w.u(objH);
                    size--;
                } catch (Throwable th) {
                    aVar.l(abstractC1231lD, abstractC1231lE, function1G);
                    throw th;
                }
            }
            D d11 = D.f10906a;
            aVar.l(abstractC1231lD, abstractC1231lE, function1G);
            z10 = z11;
        }
        if (z10) {
            AbstractC1231l.f13229e.m();
        }
        D();
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f21990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Function2 f21991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC0860t1 f21992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f21993d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f21994e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private N0 f21995f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private InterfaceC0877z0 f21996g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f21997h;

        public b(Object obj, Function2 function2, InterfaceC0860t1 interfaceC0860t1) {
            this.f21990a = obj;
            this.f21991b = function2;
            this.f21992c = interfaceC0860t1;
            this.f21996g = W1.d(Boolean.TRUE, null, 2, null);
        }

        public final boolean a() {
            return ((Boolean) this.f21996g.getValue()).booleanValue();
        }

        public final boolean b() {
            return this.f21997h;
        }

        public final InterfaceC0860t1 c() {
            return this.f21992c;
        }

        public final Function2 d() {
            return this.f21991b;
        }

        public final boolean e() {
            return this.f21993d;
        }

        public final boolean f() {
            return this.f21994e;
        }

        public final N0 g() {
            return this.f21995f;
        }

        public final Object h() {
            return this.f21990a;
        }

        public final void i(boolean z10) {
            this.f21996g.setValue(Boolean.valueOf(z10));
        }

        public final void j(InterfaceC0877z0 interfaceC0877z0) {
            this.f21996g = interfaceC0877z0;
        }

        public final void k(boolean z10) {
            this.f21997h = z10;
        }

        public final void l(InterfaceC0860t1 interfaceC0860t1) {
            this.f21992c = interfaceC0860t1;
        }

        public final void m(Function2 function2) {
            this.f21991b = function2;
        }

        public final void n(boolean z10) {
            this.f21993d = z10;
        }

        public final void o(boolean z10) {
            this.f21994e = z10;
        }

        public final void p(N0 n10) {
            this.f21995f = n10;
        }

        public final void q(Object obj) {
            this.f21990a = obj;
        }

        public /* synthetic */ b(Object obj, Function2 function2, InterfaceC0860t1 interfaceC0860t1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, function2, (i10 & 4) != 0 ? null : interfaceC0860t1);
        }
    }
}
