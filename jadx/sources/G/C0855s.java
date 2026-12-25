package G;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Q.AbstractC1222c;
import Q.AbstractC1241w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: G.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0855s implements InterfaceC0838m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f5982A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f5984C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f5985D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f5986E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final c f5987F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final ArrayList f5988G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f5989H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f5990I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private C0878z1 f5991J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private A1 f5992K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private D1 f5993L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f5994M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private R0 f5995N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private H.a f5996O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final H.b f5997P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private C0805b f5998Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private H.c f5999R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private InterfaceC0872x1 f6000S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final S.h f6001T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final Qa.i f6002U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f6003V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private long f6004W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private S.e f6005X;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0811d f6006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC0873y f6007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A1 f6008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f6009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private H.a f6010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private H.a f6011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final K f6012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final B f6013i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Q0 f6015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6017m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6018n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f6020p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p225q.D f6021q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6022r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6023s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6024t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p225q.F f6028x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6029y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayList f6014j = b2.c(null, 1, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C0827i0 f6019o = new C0827i0();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f6025u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C0827i0 f6026v = new C0827i0();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private R0 f6027w = O.l.a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C0827i0 f6030z = new C0827i0();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f5983B = -1;

    /* JADX INFO: renamed from: G.s$b */
    public final class b extends AbstractC0873y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f6032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f6033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f6034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final K f6035d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set f6036e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Set f6037f = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InterfaceC0877z0 f6038g = Q1.e(O.l.a(), Q1.h());

        public b(long j10, boolean z10, boolean z11, K k10) {
            this.f6032a = j10;
            this.f6033b = z10;
            this.f6034c = z11;
            this.f6035d = k10;
        }

        private final R0 y() {
            return (R0) this.f6038g.getValue();
        }

        private final void z(R0 r10) {
            this.f6038g.setValue(r10);
        }

        public final void A(R0 r10) {
            z(r10);
        }

        @Override // G.AbstractC0873y
        public void a(Q q10, Function2 function2) {
            C0855s.this.f6007c.a(q10, function2);
        }

        @Override // G.AbstractC0873y
        public p225q.b0 b(Q q10, InterfaceC0872x1 interfaceC0872x1, Function2 function2) {
            return C0855s.this.f6007c.b(q10, interfaceC0872x1, function2);
        }

        @Override // G.AbstractC0873y
        public void c() {
            C0855s.this.f5984C--;
        }

        @Override // G.AbstractC0873y
        public boolean d() {
            return C0855s.this.f6007c.d();
        }

        @Override // G.AbstractC0873y
        public boolean e() {
            return this.f6033b;
        }

        @Override // G.AbstractC0873y
        public boolean f() {
            return this.f6034c;
        }

        @Override // G.AbstractC0873y
        public long g() {
            return this.f6032a;
        }

        @Override // G.AbstractC0873y
        public InterfaceC0870x h() {
            return C0855s.this.J0();
        }

        @Override // G.AbstractC0873y
        public R0 i() {
            return y();
        }

        @Override // G.AbstractC0873y
        public Qa.i j() {
            return C0855s.this.f6007c.j();
        }

        @Override // G.AbstractC0873y
        public K k() {
            return this.f6035d;
        }

        @Override // G.AbstractC0873y
        public void l(C0865v0 c0865v0) {
            C0855s.this.f6007c.l(c0865v0);
        }

        @Override // G.AbstractC0873y
        public void m(Q q10) {
            C0855s.this.f6007c.m(C0855s.this.J0());
            C0855s.this.f6007c.m(q10);
        }

        @Override // G.AbstractC0873y
        public AbstractC0862u0 n(C0865v0 c0865v0) {
            return C0855s.this.f6007c.n(c0865v0);
        }

        @Override // G.AbstractC0873y
        public p225q.b0 o(Q q10, InterfaceC0872x1 interfaceC0872x1, p225q.b0 b0Var) {
            return C0855s.this.f6007c.o(q10, interfaceC0872x1, b0Var);
        }

        @Override // G.AbstractC0873y
        public void p(Set set) {
            Set hashSet = this.f6036e;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f6036e = hashSet;
            }
            hashSet.add(set);
        }

        @Override // G.AbstractC0873y
        public void q(InterfaceC0838m interfaceC0838m) {
            p026bb.n.e(interfaceC0838m, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.q((C0855s) interfaceC0838m);
            this.f6037f.add(interfaceC0838m);
        }

        @Override // G.AbstractC0873y
        public void r(C0804a1 c0804a1) {
            C0855s.this.f6007c.r(c0804a1);
        }

        @Override // G.AbstractC0873y
        public void s(Q q10) {
            C0855s.this.f6007c.s(q10);
        }

        @Override // G.AbstractC0873y
        public void t() {
            C0855s.this.f5984C++;
        }

        @Override // G.AbstractC0873y
        public void u(InterfaceC0838m interfaceC0838m) {
            Set<Set> set = this.f6036e;
            if (set != null) {
                for (Set set2 : set) {
                    p026bb.n.e(interfaceC0838m, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((C0855s) interfaceC0838m).f6008d);
                }
            }
            p026bb.J.a(this.f6037f).remove(interfaceC0838m);
        }

        @Override // G.AbstractC0873y
        public void v(Q q10) {
            C0855s.this.f6007c.v(q10);
        }

        public final void w() {
            if (this.f6037f.isEmpty()) {
                return;
            }
            Set set = this.f6036e;
            if (set != null) {
                for (C0855s c0855s : this.f6037f) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(c0855s.f6008d);
                    }
                }
            }
            this.f6037f.clear();
        }

        public final Set x() {
            return this.f6037f;
        }
    }

    /* JADX INFO: renamed from: G.s$c */
    public static final class c implements V {
        c() {
        }

        @Override // G.V
        public void a(U u10) {
            C0855s.this.f5984C--;
        }

        @Override // G.V
        public void b(U u10) {
            C0855s.this.f5984C++;
        }
    }

    /* JADX INFO: renamed from: G.s$d */
    static final class d implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f6041q;

        d(AbstractC0859t0 abstractC0859t0, Object obj) {
            this.f6041q = obj;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
            } else {
                if (AbstractC0867w.L()) {
                    AbstractC0867w.U(316014703, i10, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3477)");
                }
                throw null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    public C0855s(InterfaceC0811d interfaceC0811d, AbstractC0873y abstractC0873y, A1 a10, Set set, H.a aVar, H.a aVar2, K k10, B b10) {
        this.f6006b = interfaceC0811d;
        this.f6007c = abstractC0873y;
        this.f6008d = a10;
        this.f6009e = set;
        this.f6010f = aVar;
        this.f6011g = aVar2;
        this.f6012h = k10;
        this.f6013i = b10;
        this.f5986E = abstractC0873y.f() || abstractC0873y.d();
        this.f5987F = new c();
        this.f5988G = b2.c(null, 1, null);
        C0878z1 c0878z1J = a10.J();
        c0878z1J.d();
        this.f5991J = c0878z1J;
        A1 a11 = new A1();
        if (abstractC0873y.f()) {
            a11.q();
        }
        if (abstractC0873y.d()) {
            a11.p();
        }
        this.f5992K = a11;
        D1 d1L = a11.L();
        d1L.J(true);
        this.f5993L = d1L;
        this.f5997P = new H.b(this, this.f6010f);
        C0878z1 c0878z1J2 = this.f5992K.J();
        try {
            C0805b c0805bA = c0878z1J2.a(0);
            c0878z1J2.d();
            this.f5998Q = c0805bA;
            this.f5999R = new H.c();
            this.f6001T = new S.h(this);
            Qa.i iVarJ = abstractC0873y.j();
            Qa.i iVarM0 = M0();
            this.f6002U = iVarJ.R0(iVarM0 == null ? Qa.j.f13810q : iVarM0);
        } catch (Throwable th) {
            c0878z1J2.d();
            throw th;
        }
    }

    private final void A0() {
        y0();
        this.f6007c.c();
        y0();
        this.f5997P.k();
        G0();
        this.f5991J.d();
        this.f6023s = false;
        this.f6029y = AbstractC0867w.p(this.f6030z.g());
    }

    private final void B0() {
        if (this.f5993L.Y()) {
            D1 d1L = this.f5992K.L();
            this.f5993L = d1L;
            d1L.U0();
            this.f5994M = false;
            this.f5995N = null;
        }
    }

    private final void B1() {
        this.f6018n = 0;
        this.f5991J = this.f6008d.J();
        x1(100);
        this.f6007c.t();
        R0 r0I = this.f6007c.i();
        this.f6030z.h(AbstractC0867w.q(this.f6029y));
        this.f6029y = W(r0I);
        this.f5995N = null;
        if (!this.f6022r) {
            this.f6022r = this.f6007c.e();
        }
        if (!this.f5986E) {
            this.f5986E = this.f6007c.f();
        }
        if (this.f5986E) {
            D dC = S.j.c();
            p026bb.n.e(dC, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            r0I = r0I.j(dC, new e2(M0()));
        }
        this.f6027w = r0I;
        Set set = (Set) J.b(r0I, S.o.c());
        if (set != null) {
            set.add(D());
            this.f6007c.p(set);
        }
        x1(Long.hashCode(this.f6007c.g()));
    }

    private final void C0(boolean z10, Q0 q10) {
        b2.j(this.f6014j, this.f6015k);
        this.f6015k = q10;
        this.f6019o.h(this.f6017m);
        this.f6019o.h(this.f6018n);
        this.f6019o.h(this.f6016l);
        if (z10) {
            this.f6016l = 0;
        }
        this.f6017m = 0;
        this.f6018n = 0;
    }

    private final void D0(C0804a1 c0804a1) {
        c0804a1.P(this.f5985D);
        this.f6012h.a();
    }

    private final void E0(int i10, boolean z10) {
        Q0 q10 = (Q0) b2.i(this.f6014j);
        if (q10 != null && !z10) {
            q10.l(q10.a() + 1);
        }
        this.f6015k = q10;
        this.f6016l = this.f6019o.g() + i10;
        this.f6018n = this.f6019o.g();
        this.f6017m = this.f6019o.g() + i10;
    }

    private final Function1 F0(C0804a1 c0804a1) {
        this.f6012h.a();
        return c0804a1.f(this.f5985D);
    }

    private final void F1(int i10, int i11) {
        if (K1(i10) != i11) {
            if (i10 < 0) {
                p225q.D d10 = this.f6021q;
                if (d10 == null) {
                    d10 = new p225q.D(0, 1, null);
                    this.f6021q = d10;
                }
                d10.r(i10, i11);
                return;
            }
            int[] iArr = this.f6020p;
            if (iArr == null) {
                int[] iArr2 = new int[this.f5991J.x()];
                AbstractC1193n.w(iArr2, -1, 0, 0, 6, null);
                this.f6020p = iArr2;
                iArr = iArr2;
            }
            iArr[i10] = i11;
        }
    }

    private final void G0() {
        this.f5997P.n();
        if (!b2.e(this.f6014j)) {
            AbstractC0867w.t("Start/end imbalance");
        }
        k0();
    }

    private final void G1(int i10, int i11) {
        int iK1 = K1(i10);
        if (iK1 != i11) {
            int i12 = i11 - iK1;
            int iD = b2.d(this.f6014j) - 1;
            while (i10 != -1) {
                int iK2 = K1(i10) + i12;
                F1(i10, iK2);
                for (int i13 = iD; -1 < i13; i13--) {
                    Q0 q10 = (Q0) b2.h(this.f6014j, i13);
                    if (q10 != null && q10.n(i10, iK2)) {
                        iD = i13 - 1;
                        break;
                    }
                }
                if (i10 < 0) {
                    i10 = this.f5991J.u();
                } else if (this.f5991J.K(i10)) {
                    return;
                } else {
                    i10 = this.f5991J.Q(i10);
                }
            }
        }
    }

    private final void H0() {
        A1 a10 = new A1();
        if (this.f5986E) {
            a10.q();
        }
        if (this.f6007c.d()) {
            a10.p();
        }
        this.f5992K = a10;
        D1 d1L = a10.L();
        d1L.J(true);
        this.f5993L = d1L;
    }

    private final R0 H1(R0 r10, R0 r11) {
        R0.a aVarBuilder = r10.builder();
        aVarBuilder.putAll(r11);
        R0 r0Build = aVarBuilder.build();
        y1(204, AbstractC0867w.G());
        I1(r0Build);
        I1(r11);
        y0();
        return r0Build;
    }

    private final void I1(Object obj) {
        Y0();
        J1(obj);
    }

    private final int K1(int i10) {
        int i11;
        if (i10 >= 0) {
            int[] iArr = this.f6020p;
            return (iArr == null || (i11 = iArr[i10]) < 0) ? this.f5991J.O(i10) : i11;
        }
        p225q.D d10 = this.f6021q;
        if (d10 == null || !d10.a(i10)) {
            return 0;
        }
        return d10.c(i10);
    }

    private final void L1() {
        if (!this.f6024t) {
            AbstractC0867w.t("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f6024t = false;
    }

    private final void M1() {
        if (this.f6024t) {
            AbstractC0867w.t("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    private final Object N0(C0878z1 c0878z1) {
        return c0878z1.M(c0878z1.u());
    }

    private final int P0(C0878z1 c0878z1, int i10) {
        Object objA;
        if (!c0878z1.H(i10)) {
            int iD = c0878z1.D(i10);
            return (iD != 207 || (objA = c0878z1.A(i10)) == null || p026bb.n.c(objA, InterfaceC0838m.f5942a.a())) ? iD : objA.hashCode();
        }
        Object objE = c0878z1.E(i10);
        if (objE != null) {
            return objE instanceof Enum ? ((Enum) objE).ordinal() : objE.hashCode();
        }
        return 0;
    }

    private final void Q0(List list) throws Throwable {
        H.b bVar;
        H.a aVar;
        C0878z1 c0878z1;
        H.b bVar2;
        H.a aVar2;
        H.b bVar3 = this.f5997P;
        H.a aVar3 = this.f6011g;
        H.a aVarO = bVar3.o();
        try {
            bVar3.T(aVar3);
            this.f5997P.R();
            int size = list.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                try {
                    Pair pair = (Pair) list.get(i11);
                    final C0865v0 c0865v0 = (C0865v0) pair.getFirst();
                    C0865v0 c0865v1 = (C0865v0) pair.getSecond();
                    C0805b c0805bA = c0865v0.a();
                    int iB = c0865v0.g().b(c0805bA);
                    O.i iVar = new O.i(i10, 1, null);
                    this.f5997P.e(iVar, c0805bA);
                    if (c0865v1 == null) {
                        if (p026bb.n.c(c0865v0.g(), this.f5992K)) {
                            o0();
                        }
                        final C0878z1 c0878z1J = c0865v0.g().J();
                        try {
                            c0878z1J.R(iB);
                            this.f5997P.z(iB);
                            final H.a aVar4 = new H.a();
                            h1(this, null, null, null, null, new p012ab.a() { // from class: G.n
                                @Override // p012ab.a
                                public final Object invoke() {
                                    return C0855s.R0(this.f5955q, aVar4, c0878z1J, c0865v0);
                                }
                            }, 15, null);
                            this.f5997P.s(aVar4, iVar);
                            Ma.D d10 = Ma.D.f10906a;
                            c0878z1J.d();
                        } catch (Throwable th) {
                            c0878z1J.d();
                            throw th;
                        }
                    } else {
                        AbstractC0862u0 abstractC0862u0N = this.f6007c.n(c0865v1);
                        A1 a1G = c0865v1.g();
                        C0805b c0805bA2 = c0865v1.a();
                        List listR = AbstractC0867w.r(a1G, c0805bA2);
                        if (!listR.isEmpty()) {
                            this.f5997P.b(listR, iVar);
                            if (p026bb.n.c(c0865v0.g(), this.f6008d)) {
                                int iB2 = this.f6008d.b(c0805bA);
                                F1(iB2, K1(iB2) + listR.size());
                            }
                        }
                        this.f5997P.c(abstractC0862u0N, this.f6007c, c0865v1, c0865v0);
                        C0878z1 c0878z1J2 = a1G.J();
                        try {
                            C0878z1 c0878z2 = this.f5991J;
                            int[] iArr = this.f6020p;
                            p225q.F f10 = this.f6028x;
                            this.f6020p = null;
                            this.f6028x = null;
                            try {
                                this.f5991J = c0878z1J2;
                                int iB3 = a1G.b(c0805bA2);
                                c0878z1J2.R(iB3);
                                this.f5997P.z(iB3);
                                H.a aVar5 = new H.a();
                                H.b bVar4 = this.f5997P;
                                H.a aVarO2 = bVar4.o();
                                try {
                                    bVar4.T(aVar5);
                                    c0878z1 = c0878z1J2;
                                    try {
                                        H.b bVar5 = this.f5997P;
                                        boolean zP = bVar5.p();
                                        try {
                                            bVar5.U(false);
                                            c0865v1.h();
                                            try {
                                                f10 = f10;
                                                aVar2 = aVarO2;
                                                bVar2 = bVar4;
                                                try {
                                                    g1(c0865v1.b(), c0865v0.b(), Integer.valueOf(c0878z1.k()), c0865v1.d(), new p012ab.a() { // from class: G.o
                                                        @Override // p012ab.a
                                                        public final Object invoke() {
                                                            return C0855s.S0(this.f5966q, c0865v0);
                                                        }
                                                    });
                                                    try {
                                                        bVar5.U(zP);
                                                        try {
                                                            bVar2.T(aVar2);
                                                            this.f5997P.s(aVar5, iVar);
                                                            Ma.D d11 = Ma.D.f10906a;
                                                            try {
                                                                this.f5991J = c0878z2;
                                                                this.f6020p = iArr;
                                                                this.f6028x = f10;
                                                                c0878z1.d();
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                c0878z1.d();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            this.f5991J = c0878z2;
                                                            this.f6020p = iArr;
                                                            this.f6028x = f10;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        bVar2.T(aVar2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    bVar5.U(zP);
                                                    throw th;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                f10 = f10;
                                                aVar2 = aVarO2;
                                                bVar2 = bVar4;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            f10 = f10;
                                            bVar2 = bVar4;
                                            aVar2 = aVarO2;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        bVar2 = bVar4;
                                        aVar2 = aVarO2;
                                        bVar2.T(aVar2);
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    c0878z1 = c0878z1J2;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                f10 = f10;
                                c0878z1 = c0878z1J2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            c0878z1 = c0878z1J2;
                        }
                    }
                    try {
                        this.f5997P.W();
                        i11++;
                        size = size;
                        bVar3 = bVar3;
                        aVarO = aVarO;
                        i10 = 0;
                    } catch (Throwable th12) {
                        th = th12;
                        bVar = bVar3;
                        aVar = aVarO;
                        bVar.T(aVar);
                        throw th;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    bVar3 = bVar3;
                    aVarO = aVarO;
                }
            }
            H.b bVar6 = bVar3;
            H.a aVar6 = aVarO;
            this.f5997P.h();
            this.f5997P.z(0);
            bVar6.T(aVar6);
        } catch (Throwable th14) {
            th = th14;
            bVar = bVar3;
            aVar = aVarO;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D R0(C0855s c0855s, H.a aVar, C0878z1 c0878z1, C0865v0 c0865v0) {
        H.b bVar = c0855s.f5997P;
        H.a aVarO = bVar.o();
        try {
            bVar.T(aVar);
            C0878z1 c0878z2 = c0855s.f5991J;
            int[] iArr = c0855s.f6020p;
            p225q.F f10 = c0855s.f6028x;
            c0855s.f6020p = null;
            c0855s.f6028x = null;
            try {
                c0855s.f5991J = c0878z1;
                H.b bVar2 = c0855s.f5997P;
                boolean zP = bVar2.p();
                try {
                    bVar2.U(false);
                    c0865v0.c();
                    c0855s.V0(null, c0865v0.e(), c0865v0.f(), true);
                    bVar2.U(zP);
                    Ma.D d10 = Ma.D.f10906a;
                    c0855s.f5991J = c0878z2;
                    c0855s.f6020p = iArr;
                    c0855s.f6028x = f10;
                    bVar.T(aVarO);
                    return Ma.D.f10906a;
                } catch (Throwable th) {
                    bVar2.U(zP);
                    throw th;
                }
            } catch (Throwable th2) {
                c0855s.f5991J = c0878z2;
                c0855s.f6020p = iArr;
                c0855s.f6028x = f10;
                throw th2;
            }
        } catch (Throwable th3) {
            bVar.T(aVarO);
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D S0(C0855s c0855s, C0865v0 c0865v0) {
        c0865v0.c();
        c0855s.V0(null, c0865v0.e(), c0865v0.f(), true);
        return Ma.D.f10906a;
    }

    private final int U0(int i10) {
        return (-2) - i10;
    }

    private final void V0(AbstractC0859t0 abstractC0859t0, R0 r10, Object obj, boolean z10) {
        I(126665345, abstractC0859t0);
        I1(obj);
        long jO = o();
        try {
            this.f6004W = 126665345;
            boolean z11 = false;
            if (g()) {
                D1.r0(this.f5993L, 0, 1, null);
            }
            if (!g() && !p026bb.n.c(this.f5991J.l(), r10)) {
                z11 = true;
            }
            if (z11) {
                l1(r10);
            }
            w1(202, AbstractC0867w.C(), AbstractC0821g0.f5829a.a(), r10);
            this.f5995N = null;
            if (!g() || z10) {
                boolean z12 = this.f6029y;
                this.f6029y = z11;
                O.h.a(this, O.g.c(316014703, true, new d(abstractC0859t0, obj)));
                this.f6029y = z12;
            } else {
                this.f5994M = true;
                D1 d10 = this.f5993L;
                this.f6007c.l(new C0865v0(abstractC0859t0, obj, J0(), this.f5992K, d10.B(d10.C0(d10.a0())), AbstractC1199u.l(), p0(), null));
            }
            y0();
            this.f5995N = null;
            this.f6004W = jO;
            U();
        } catch (Throwable th) {
            try {
                throw S.d.b(th, new p012ab.a() { // from class: G.r
                    @Override // p012ab.a
                    public final Object invoke() {
                        return C0855s.W0(this.f5977q);
                    }
                });
            } catch (Throwable th2) {
                y0();
                this.f5995N = null;
                this.f6004W = jO;
                U();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W0(C0855s c0855s) {
        return c0855s.r0();
    }

    private final Object a1(C0878z1 c0878z1, int i10) {
        return c0878z1.M(i10);
    }

    private final int b1(int i10, int i11, int i12, int i13) {
        int iQ = this.f5991J.Q(i11);
        while (iQ != i12 && !this.f5991J.K(iQ)) {
            iQ = this.f5991J.Q(iQ);
        }
        if (this.f5991J.K(iQ)) {
            i13 = 0;
        }
        if (iQ == i11) {
            return i13;
        }
        int iK1 = (K1(iQ) - this.f5991J.O(i11)) + i13;
        loop1: while (i13 < iK1 && iQ != i10) {
            iQ++;
            while (iQ < i10) {
                int iF = this.f5991J.F(iQ) + iQ;
                if (i10 >= iF) {
                    i13 += this.f5991J.K(iQ) ? 1 : K1(iQ);
                    iQ = iF;
                }
            }
            break loop1;
        }
        return i13;
    }

    private final void d0() {
        k0();
        b2.a(this.f6014j);
        this.f6019o.a();
        this.f6026v.a();
        this.f6030z.a();
        this.f6028x = null;
        this.f5999R.a();
        this.f6004W = 0;
        this.f5984C = 0;
        this.f6024t = false;
        this.f6003V = false;
        this.f5982A = false;
        this.f5989H = false;
        this.f6023s = false;
        this.f5983B = -1;
        if (!this.f5991J.i()) {
            this.f5991J.d();
        }
        if (this.f5993L.Y()) {
            return;
        }
        H0();
    }

    private final int e1(int i10) {
        int iQ = this.f5991J.Q(i10) + 1;
        int i11 = 0;
        while (iQ < i10) {
            if (!this.f5991J.H(iQ)) {
                i11++;
            }
            iQ += this.f5991J.F(iQ);
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0022, B:11:0x002c, B:10:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x003f), top: B:23:0x0005 }] */
    private final Object g1(Q q10, Q q11, Integer num, List list, p012ab.a aVar) {
        Object objInvoke;
        boolean z10 = this.f5989H;
        int i10 = this.f6016l;
        try {
            this.f5989H = true;
            this.f6016l = 0;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Pair pair = (Pair) list.get(i11);
                C0804a1 c0804a1 = (C0804a1) pair.getFirst();
                Object second = pair.getSecond();
                if (second != null) {
                    C1(c0804a1, second);
                } else {
                    C1(c0804a1, null);
                }
            }
            if (q10 == null) {
                objInvoke = aVar.invoke();
            } else {
                objInvoke = q10.m(q11, num != null ? num.intValue() : -1, aVar);
                if (objInvoke == null) {
                    objInvoke = aVar.invoke();
                }
            }
            return objInvoke;
        } finally {
            this.f5989H = z10;
            this.f6016l = i10;
        }
    }

    static /* synthetic */ Object h1(C0855s c0855s, Q q10, Q q11, Integer num, List list, p012ab.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            q10 = null;
        }
        if ((i10 & 2) != 0) {
            q11 = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            list = AbstractC1199u.l();
        }
        return c0855s.g1(q10, q11, num, list, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    private final void i0() {
        C0804a1 c0804a1;
        boolean z10;
        if (g()) {
            B bJ0 = J0();
            p026bb.n.e(bJ0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C0804a1 c0804a2 = new C0804a1(bJ0);
            b2.j(this.f5988G, c0804a2);
            J1(c0804a2);
            D0(c0804a2);
            return;
        }
        C0830j0 c0830j0R = AbstractC0867w.R(this.f6025u, this.f5991J.u());
        Object objL = this.f5991J.L();
        if (p026bb.n.c(objL, InterfaceC0838m.f5942a.a())) {
            B bJ1 = J0();
            p026bb.n.e(bJ1, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            c0804a1 = new C0804a1(bJ1);
            J1(c0804a1);
        } else {
            p026bb.n.e(objL, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            c0804a1 = (C0804a1) objL;
        }
        if (c0830j0R != null) {
            z10 = true;
        } else {
            boolean zL = c0804a1.l();
            if (zL) {
                c0804a1.G(false);
            }
            if (zL) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        c0804a1.I(z10);
        b2.j(this.f5988G, c0804a1);
        D0(c0804a1);
        if (c0804a1.m()) {
            c0804a1.H(false);
            c0804a1.L(true);
            this.f5997P.X(c0804a1);
            if (this.f5982A || !c0804a1.r()) {
                return;
            }
            this.f5982A = true;
            c0804a1.K(true);
        }
    }

    private final void i1() {
        boolean z10 = this.f5989H;
        this.f5989H = true;
        int iU = this.f5991J.u();
        int iF = this.f5991J.F(iU) + iU;
        int i10 = this.f6016l;
        long jO = o();
        int i11 = this.f6017m;
        int i12 = this.f6018n;
        C0830j0 c0830j0A = AbstractC0867w.A(this.f6025u, this.f5991J.k(), iF);
        boolean z11 = false;
        int i13 = iU;
        while (c0830j0A != null) {
            int iB = c0830j0A.b();
            C0804a1 c0804a1C = c0830j0A.c();
            AbstractC0867w.R(this.f6025u, iB);
            if (c0830j0A.d()) {
                this.f5991J.R(iB);
                int iK = this.f5991J.k();
                m1(i13, iK, iU);
                this.f6016l = b1(iB, iK, iU, i10);
                this.f6018n = e1(iK);
                this.f6004W = n0(this.f5991J.Q(iK), iU, jO);
                this.f5995N = null;
                c0804a1C.e(this);
                this.f5995N = null;
                this.f5991J.S(iU);
                z11 = true;
                i13 = iK;
            } else {
                b2.j(this.f5988G, c0804a1C);
                this.f6012h.a();
                c0804a1C.B();
                b2.i(this.f5988G);
            }
            c0830j0A = AbstractC0867w.A(this.f6025u, this.f5991J.k(), iF);
        }
        if (z11) {
            m1(i13, iU, iU);
            this.f5991J.U();
            int iK1 = K1(iU);
            this.f6016l = i10 + iK1;
            this.f6017m = i11 + iK1;
            this.f6018n = i12;
        } else {
            s1();
        }
        this.f6004W = jO;
        this.f5989H = z10;
    }

    private final void j1() {
        p1(this.f5991J.k());
        this.f5997P.P();
    }

    private final void k0() {
        this.f6015k = null;
        this.f6016l = 0;
        this.f6017m = 0;
        this.f6004W = 0L;
        this.f6024t = false;
        this.f5997P.S();
        b2.a(this.f5988G);
        l0();
    }

    private final void k1(C0805b c0805b) {
        if (this.f5999R.e()) {
            this.f5997P.t(c0805b, this.f5992K);
        } else {
            this.f5997P.u(c0805b, this.f5992K, this.f5999R);
            this.f5999R = new H.c();
        }
    }

    private final void l0() {
        this.f6020p = null;
        this.f6021q = null;
    }

    private final void l1(R0 r10) {
        p225q.F f10 = this.f6028x;
        if (f10 == null) {
            f10 = new p225q.F(0, 1, null);
            this.f6028x = f10;
        }
        f10.q(this.f5991J.k(), r10);
    }

    private final void m1(int i10, int i11, int i12) {
        C0878z1 c0878z1 = this.f5991J;
        int iN = AbstractC0867w.N(c0878z1, i10, i11, i12);
        while (i10 > 0 && i10 != iN) {
            if (c0878z1.K(i10)) {
                this.f5997P.A();
            }
            i10 = c0878z1.Q(i10);
        }
        w0(i11, iN);
    }

    private final long n0(int i10, int i11, long j10) {
        long jRotateLeft;
        long jRotateLeft2 = 0;
        int i12 = 3;
        int i13 = 0;
        while (i10 >= 0) {
            if (i10 == i11) {
                jRotateLeft = Long.rotateLeft(j10, i13);
            } else {
                int iP0 = P0(this.f5991J, i10);
                if (iP0 == 126665345) {
                    jRotateLeft = Long.rotateLeft(iP0, i13);
                } else {
                    jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iP0, i12)) ^ Long.rotateLeft(this.f5991J.H(i10) ? 0 : e1(i10), i13);
                    i12 = (i12 + 6) % 64;
                    i13 = (i13 + 6) % 64;
                    i10 = this.f5991J.Q(i10);
                }
            }
            return jRotateLeft ^ jRotateLeft2;
        }
        return jRotateLeft2;
    }

    private final C0805b n1() {
        int i10;
        int i11;
        if (g()) {
            if (!AbstractC0867w.K(this.f5993L)) {
                return null;
            }
            int iZ = this.f5993L.Z() - 1;
            int iC0 = this.f5993L.C0(iZ);
            while (true) {
                int i12 = iC0;
                i11 = iZ;
                iZ = i12;
                if (iZ == this.f5993L.a0() || iZ < 0) {
                    break;
                }
                iC0 = this.f5993L.C0(iZ);
            }
            return this.f5993L.B(i11);
        }
        if (!AbstractC0867w.J(this.f5991J)) {
            return null;
        }
        int iK = this.f5991J.k() - 1;
        int iQ = this.f5991J.Q(iK);
        while (true) {
            int i13 = iQ;
            i10 = iK;
            iK = i13;
            if (iK == this.f5991J.u() || iK < 0) {
                break;
            }
            iQ = this.f5991J.Q(iK);
        }
        return this.f5991J.a(i10);
    }

    private final void o0() {
        if (!this.f5993L.Y()) {
            AbstractC0867w.t("Check failed");
        }
        H0();
    }

    private final void o1() {
        if (this.f6008d.r()) {
            J0().Z();
            H.a aVar = new H.a();
            this.f5996O = aVar;
            C0878z1 c0878z1J = this.f6008d.J();
            try {
                this.f5991J = c0878z1J;
                H.b bVar = this.f5997P;
                H.a aVarO = bVar.o();
                try {
                    bVar.T(aVar);
                    p1(0);
                    this.f5997P.M();
                    bVar.T(aVarO);
                    Ma.D d10 = Ma.D.f10906a;
                    c0878z1J.d();
                } catch (Throwable th) {
                    bVar.T(aVarO);
                    throw th;
                }
            } catch (Throwable th2) {
                c0878z1J.d();
                throw th2;
            }
        }
    }

    private final R0 p0() {
        R0 r10 = this.f5995N;
        return r10 != null ? r10 : q0(this.f5991J.u());
    }

    private final void p1(int i10) {
        boolean zK = this.f5991J.K(i10);
        if (zK) {
            this.f5997P.i();
            this.f5997P.w(this.f5991J.M(i10));
        }
        q1(this, i10, i10, zK, 0);
        this.f5997P.i();
        if (zK) {
            this.f5997P.A();
        }
    }

    private final R0 q0(int i10) {
        R0 r10;
        if (g() && this.f5994M) {
            int iA0 = this.f5993L.a0();
            while (iA0 > 0) {
                if (this.f5993L.f0(iA0) == 202 && p026bb.n.c(this.f5993L.g0(iA0), AbstractC0867w.C())) {
                    Object objD0 = this.f5993L.d0(iA0);
                    p026bb.n.e(objD0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    R0 r11 = (R0) objD0;
                    this.f5995N = r11;
                    return r11;
                }
                iA0 = this.f5993L.C0(iA0);
            }
        }
        if (this.f5991J.x() > 0) {
            while (i10 > 0) {
                if (this.f5991J.D(i10) == 202 && p026bb.n.c(this.f5991J.E(i10), AbstractC0867w.C())) {
                    p225q.F f10 = this.f6028x;
                    if (f10 == null || (r10 = (R0) f10.b(i10)) == null) {
                        Object objA = this.f5991J.A(i10);
                        p026bb.n.e(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        r10 = (R0) objA;
                    }
                    this.f5995N = r10;
                    return r10;
                }
                i10 = this.f5991J.Q(i10);
            }
        }
        R0 r12 = this.f6027w;
        this.f5995N = r12;
        return r12;
    }

    private static final int q1(C0855s c0855s, int i10, int i11, boolean z10, int i12) {
        C0878z1 c0878z1 = c0855s.f5991J;
        if (c0878z1.G(i11)) {
            int iD = c0878z1.D(i11);
            Object objE = c0878z1.E(i11);
            if (iD != 206 || !p026bb.n.c(objE, AbstractC0867w.H())) {
                if (c0878z1.K(i11)) {
                    return 1;
                }
                return c0878z1.O(i11);
            }
            Object objC = c0878z1.C(i11, 0);
            a aVar = objC instanceof a ? (a) objC : null;
            if (aVar != null) {
                for (C0855s c0855s2 : aVar.b().x()) {
                    c0855s2.o1();
                    c0855s.f6007c.s(c0855s2.J0());
                }
            }
            return c0878z1.O(i11);
        }
        if (!c0878z1.e(i11)) {
            if (c0878z1.K(i11)) {
                return 1;
            }
            return c0878z1.O(i11);
        }
        int iF = c0878z1.F(i11) + i11;
        int iQ1 = 0;
        for (int iF2 = i11 + 1; iF2 < iF; iF2 += c0878z1.F(iF2)) {
            boolean zK = c0878z1.K(iF2);
            if (zK) {
                c0855s.f5997P.i();
                c0855s.f5997P.w(c0878z1.M(iF2));
            }
            iQ1 += q1(c0855s, i10, iF2, zK || z10, zK ? 0 : i12 + iQ1);
            if (zK) {
                c0855s.f5997P.i();
                c0855s.f5997P.A();
            }
        }
        if (c0878z1.K(i11)) {
            return 1;
        }
        return iQ1;
    }

    private final List r0() {
        if (!this.f5986E) {
            return AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(S.b.c(this.f5993L, null, 0, null, 7, null));
        arrayList.addAll(S.b.a(this.f5991J));
        arrayList.addAll(c1());
        return arrayList;
    }

    private final void r1() {
        this.f6017m += this.f5991J.T();
    }

    private final void s1() {
        this.f6017m = this.f5991J.v();
        this.f5991J.U();
    }

    private final List t1(int i10, Integer num) {
        if (!this.f5986E) {
            return AbstractC1199u.l();
        }
        C0878z1 c0878z1J = this.f6008d.J();
        try {
            return S.b.g(c0878z1J, i10, num);
        } finally {
            c0878z1J.d();
        }
    }

    private final void u0(p225q.O o10, Function2 function2) {
        if (this.f5989H) {
            AbstractC0867w.t("Reentrant composition is not supported");
        }
        this.f6012h.a();
        O.v vVar = O.v.f11819a;
        Object objA = vVar.a("Compose:recompose");
        try {
            this.f5985D = Long.hashCode(AbstractC1241w.M().i());
            this.f6028x = null;
            E1(o10);
            this.f6016l = 0;
            this.f5989H = true;
            try {
                B1();
                Object objY0 = Y0();
                if (objY0 != function2 && function2 != null) {
                    J1(function2);
                }
                c cVar = this.f5987F;
                I.c cVarA = Q1.a();
                try {
                    cVarA.b(cVar);
                    if (function2 != null) {
                        y1(200, AbstractC0867w.D());
                        O.h.a(this, function2);
                        y0();
                    } else if ((!this.f6023s && !this.f6029y) || objY0 == null || p026bb.n.c(objY0, InterfaceC0838m.f5942a.a())) {
                        i();
                    } else {
                        y1(200, AbstractC0867w.D());
                        O.h.a(this, (Function2) p026bb.J.e(objY0, 2));
                        y0();
                    }
                    cVarA.t(cVarA.o() - 1);
                    A0();
                    this.f5989H = false;
                    this.f6025u.clear();
                    o0();
                    Ma.D d10 = Ma.D.f10906a;
                    vVar.b(objA);
                } catch (Throwable th) {
                    cVarA.t(cVarA.o() - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw S.d.b(th2, new p012ab.a() { // from class: G.p
                        @Override // p012ab.a
                        public final Object invoke() {
                            return C0855s.v0(this.f5974q);
                        }
                    });
                } catch (Throwable th3) {
                    this.f5989H = false;
                    this.f6025u.clear();
                    d0();
                    o0();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            O.v.f11819a.b(objA);
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u1(Object obj, Object obj2) {
        if (obj2 == obj) {
            return true;
        }
        C0854r1 c0854r1 = obj2 instanceof C0854r1 ? (C0854r1) obj2 : null;
        return (c0854r1 != null ? c0854r1.b() : null) == obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List v0(C0855s c0855s) {
        return c0855s.r0();
    }

    private final void w0(int i10, int i11) {
        if (i10 <= 0 || i10 == i11) {
            return;
        }
        w0(this.f5991J.Q(i10), i11);
        if (this.f5991J.K(i10)) {
            this.f5997P.w(a1(this.f5991J, i10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0177  */
    /* JADX WARN: Code duplicated, block: B:71:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0185  */
    /* JADX WARN: Code duplicated, block: B:74:0x0189  */
    /* JADX WARN: Code duplicated, block: B:76:0x0193  */
    /* JADX WARN: Code duplicated, block: B:78:0x0197  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ca  */
    private final void w1(int i10, Object obj, int i11, Object obj2) {
        long jRotateLeft;
        AbstractC0821g0.a aVar;
        boolean z10;
        Q0 q10;
        boolean z11;
        Q0 q11;
        int iZ;
        Q0 q12;
        M1();
        int i12 = this.f6018n;
        if (obj == null) {
            if (obj2 == null || i10 != 207 || p026bb.n.c(obj2, InterfaceC0838m.f5942a.a())) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(o(), 3) ^ ((long) i10), 3) ^ ((long) i12);
            } else {
                this.f6004W = Long.rotateLeft(Long.rotateLeft(o(), 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i12);
            }
            if (obj == null) {
                this.f6018n++;
            }
            aVar = AbstractC0821g0.f5829a;
            if (i11 != aVar.a()) {
                z10 = true;
            } else {
                z10 = false;
            }
            q10 = null;
            if (g()) {
                this.f5991J.c();
                iZ = this.f5993L.Z();
                if (z10) {
                    this.f5993L.g1(i10, InterfaceC0838m.f5942a.a());
                } else if (obj2 != null) {
                    D1 d10 = this.f5993L;
                    if (obj == null) {
                        obj = InterfaceC0838m.f5942a.a();
                    }
                    d10.c1(i10, obj, obj2);
                } else {
                    D1 d11 = this.f5993L;
                    if (obj == null) {
                        obj = InterfaceC0838m.f5942a.a();
                    }
                    d11.e1(i10, obj);
                }
                q12 = this.f6015k;
                if (q12 != null) {
                    C0839m0 c0839m0 = new C0839m0(i10, -1, U0(iZ), -1, 0);
                    q12.i(c0839m0, this.f6016l - q12.e());
                    q12.h(c0839m0);
                }
                C0(z10, null);
                return;
            }
            if (i11 != aVar.b() && this.f5982A) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.f6015k == null) {
                int iN = this.f5991J.n();
                if (z11 && iN == i10 && p026bb.n.c(obj, this.f5991J.o())) {
                    z1(z10, obj2);
                } else {
                    this.f6015k = new Q0(this.f5991J.h(), this.f6016l);
                }
            }
            q11 = this.f6015k;
            if (q11 != null) {
                C0839m0 c0839m0D = q11.d(i10, obj);
                if (!z11 || c0839m0D == null) {
                    this.f5991J.c();
                    this.f6003V = true;
                    this.f5995N = null;
                    B0();
                    this.f5993L.F();
                    int iZ2 = this.f5993L.Z();
                    if (z10) {
                        this.f5993L.g1(i10, InterfaceC0838m.f5942a.a());
                    } else if (obj2 != null) {
                        D1 d12 = this.f5993L;
                        if (obj == null) {
                            obj = InterfaceC0838m.f5942a.a();
                        }
                        d12.c1(i10, obj, obj2);
                    } else {
                        D1 d13 = this.f5993L;
                        if (obj == null) {
                            obj = InterfaceC0838m.f5942a.a();
                        }
                        d13.e1(i10, obj);
                    }
                    this.f5998Q = this.f5993L.B(iZ2);
                    C0839m0 c0839m1 = new C0839m0(i10, -1, U0(iZ2), -1, 0);
                    q11.i(c0839m1, this.f6016l - q11.e());
                    q11.h(c0839m1);
                    q10 = new Q0(new ArrayList(), z10 ? 0 : this.f6016l);
                } else {
                    q11.h(c0839m0D);
                    int iB = c0839m0D.b();
                    this.f6016l = q11.g(c0839m0D) + q11.e();
                    int iM = q11.m(c0839m0D);
                    int iA = iM - q11.a();
                    q11.k(iM, q11.a());
                    this.f5997P.y(iB);
                    this.f5991J.R(iB);
                    if (iA > 0) {
                        this.f5997P.v(iA);
                    }
                    z1(z10, obj2);
                }
            }
            C0(z10, q10);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(o(), 3) ^ ((long) (obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode())), 3) ^ ((long) 0);
        this.f6004W = jRotateLeft;
        if (obj == null) {
            this.f6018n++;
        }
        aVar = AbstractC0821g0.f5829a;
        if (i11 != aVar.a()) {
            z10 = true;
        } else {
            z10 = false;
        }
        q10 = null;
        if (g()) {
            this.f5991J.c();
            iZ = this.f5993L.Z();
            if (z10) {
                this.f5993L.g1(i10, InterfaceC0838m.f5942a.a());
            } else if (obj2 != null) {
                D1 d14 = this.f5993L;
                if (obj == null) {
                    obj = InterfaceC0838m.f5942a.a();
                }
                d14.c1(i10, obj, obj2);
            } else {
                D1 d15 = this.f5993L;
                if (obj == null) {
                    obj = InterfaceC0838m.f5942a.a();
                }
                d15.e1(i10, obj);
            }
            q12 = this.f6015k;
            if (q12 != null) {
                C0839m0 c0839m2 = new C0839m0(i10, -1, U0(iZ), -1, 0);
                q12.i(c0839m2, this.f6016l - q12.e());
                q12.h(c0839m2);
            }
            C0(z10, null);
            return;
        }
        if (i11 != aVar.b()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (this.f6015k == null) {
            int iN2 = this.f5991J.n();
            if (z11) {
                this.f6015k = new Q0(this.f5991J.h(), this.f6016l);
            } else {
                this.f6015k = new Q0(this.f5991J.h(), this.f6016l);
            }
        }
        q11 = this.f6015k;
        if (q11 != null) {
            C0839m0 c0839m0D2 = q11.d(i10, obj);
            if (z11) {
                this.f5991J.c();
                this.f6003V = true;
                this.f5995N = null;
                B0();
                this.f5993L.F();
                int iZ3 = this.f5993L.Z();
                if (z10) {
                    this.f5993L.g1(i10, InterfaceC0838m.f5942a.a());
                } else if (obj2 != null) {
                    D1 d16 = this.f5993L;
                    if (obj == null) {
                        obj = InterfaceC0838m.f5942a.a();
                    }
                    d16.c1(i10, obj, obj2);
                } else {
                    D1 d17 = this.f5993L;
                    if (obj == null) {
                        obj = InterfaceC0838m.f5942a.a();
                    }
                    d17.e1(i10, obj);
                }
                this.f5998Q = this.f5993L.B(iZ3);
                C0839m0 c0839m3 = new C0839m0(i10, -1, U0(iZ3), -1, 0);
                q11.i(c0839m3, this.f6016l - q11.e());
                q11.h(c0839m3);
                q10 = new Q0(new ArrayList(), z10 ? 0 : this.f6016l);
            } else {
                this.f5991J.c();
                this.f6003V = true;
                this.f5995N = null;
                B0();
                this.f5993L.F();
                int iZ4 = this.f5993L.Z();
                if (z10) {
                    this.f5993L.g1(i10, InterfaceC0838m.f5942a.a());
                } else if (obj2 != null) {
                    D1 d18 = this.f5993L;
                    if (obj == null) {
                        obj = InterfaceC0838m.f5942a.a();
                    }
                    d18.c1(i10, obj, obj2);
                } else {
                    D1 d19 = this.f5993L;
                    if (obj == null) {
                        obj = InterfaceC0838m.f5942a.a();
                    }
                    d19.e1(i10, obj);
                }
                this.f5998Q = this.f5993L.B(iZ4);
                C0839m0 c0839m4 = new C0839m0(i10, -1, U0(iZ4), -1, 0);
                q11.i(c0839m4, this.f6016l - q11.e());
                q11.h(c0839m4);
                q10 = new Q0(new ArrayList(), z10 ? 0 : this.f6016l);
            }
        }
        C0(z10, q10);
    }

    private final void x0(boolean z10) {
        long jRotateRight;
        long j10;
        int iW;
        List list;
        long jRotateRight2;
        long j11;
        int iE = this.f6019o.e() - 1;
        if (g()) {
            int iA0 = this.f5993L.a0();
            int iF0 = this.f5993L.f0(iA0);
            Object objG0 = this.f5993L.g0(iA0);
            Object objD0 = this.f5993L.d0(iA0);
            if (objG0 != null) {
                int iOrdinal = objG0 instanceof Enum ? ((Enum) objG0).ordinal() : objG0.hashCode();
                jRotateRight2 = Long.rotateRight(o() ^ ((long) 0), 3);
                j11 = iOrdinal;
            } else if (objD0 == null || iF0 != 207 || p026bb.n.c(objD0, InterfaceC0838m.f5942a.a())) {
                jRotateRight2 = Long.rotateRight(o() ^ ((long) iE), 3);
                j11 = iF0;
            } else {
                this.f6004W = Long.rotateRight(((long) objD0.hashCode()) ^ Long.rotateRight(o() ^ ((long) iE), 3), 3);
            }
            this.f6004W = Long.rotateRight(jRotateRight2 ^ j11, 3);
        } else {
            int iU = this.f5991J.u();
            int iD = this.f5991J.D(iU);
            Object objE = this.f5991J.E(iU);
            Object objA = this.f5991J.A(iU);
            if (objE != null) {
                int iOrdinal2 = objE instanceof Enum ? ((Enum) objE).ordinal() : objE.hashCode();
                jRotateRight = Long.rotateRight(o() ^ ((long) 0), 3);
                j10 = iOrdinal2;
            } else if (objA == null || iD != 207 || p026bb.n.c(objA, InterfaceC0838m.f5942a.a())) {
                jRotateRight = Long.rotateRight(o() ^ ((long) iE), 3);
                j10 = iD;
            } else {
                this.f6004W = Long.rotateRight(((long) objA.hashCode()) ^ Long.rotateRight(o() ^ ((long) iE), 3), 3);
            }
            this.f6004W = Long.rotateRight(jRotateRight ^ j10, 3);
        }
        int i10 = this.f6017m;
        Q0 q10 = this.f6015k;
        if (q10 != null && q10.b().size() > 0) {
            List listB = q10.b();
            List listF = q10.f();
            Set setE = AbstractC1222c.e(listF);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listF.size();
            int size2 = listB.size();
            int i11 = 0;
            int i12 = 0;
            int iO = 0;
            while (i11 < size2) {
                C0839m0 c0839m0 = (C0839m0) listB.get(i11);
                if (setE.contains(c0839m0)) {
                    list = listB;
                    if (!linkedHashSet.contains(c0839m0)) {
                        if (i12 < size) {
                            C0839m0 c0839m1 = (C0839m0) listF.get(i12);
                            if (c0839m1 != c0839m0) {
                                int iG = q10.g(c0839m1);
                                linkedHashSet.add(c0839m1);
                                if (iG != iO) {
                                    int iO2 = q10.o(c0839m1);
                                    this.f5997P.x(q10.e() + iG, iO + q10.e(), iO2);
                                    q10.j(iG, iO, iO2);
                                }
                            } else {
                                i11++;
                            }
                            i12++;
                            iO += q10.o(c0839m1);
                            listB = list;
                            listF = listF;
                        }
                    }
                    listB = list;
                } else {
                    this.f5997P.Q(q10.g(c0839m0) + q10.e(), c0839m0.c());
                    q10.n(c0839m0.b(), 0);
                    this.f5997P.y(c0839m0.b());
                    this.f5991J.R(c0839m0.b());
                    j1();
                    this.f5991J.T();
                    list = listB;
                    AbstractC0867w.S(this.f6025u, c0839m0.b(), c0839m0.b() + this.f5991J.F(c0839m0.b()));
                }
                i11++;
                listB = list;
            }
            this.f5997P.i();
            if (listB.size() > 0) {
                this.f5997P.y(this.f5991J.m());
                this.f5991J.U();
            }
        }
        boolean zG = g();
        if (!zG && (iW = this.f5991J.w()) > 0) {
            this.f5997P.Y(iW);
        }
        int i13 = this.f6016l;
        while (!this.f5991J.I()) {
            int iK = this.f5991J.k();
            j1();
            this.f5997P.Q(i13, this.f5991J.T());
            AbstractC0867w.S(this.f6025u, iK, this.f5991J.k());
        }
        if (zG) {
            if (z10) {
                this.f5999R.c();
                i10 = 1;
            }
            this.f5991J.f();
            int iA1 = this.f5993L.a0();
            this.f5993L.R();
            if (!this.f5991J.t()) {
                int iU0 = U0(iA1);
                this.f5993L.S();
                this.f5993L.J(true);
                k1(this.f5998Q);
                this.f6003V = false;
                if (!this.f6008d.isEmpty()) {
                    F1(iU0, 0);
                    G1(iU0, i10);
                }
            }
        } else {
            if (z10) {
                this.f5997P.A();
            }
            this.f5997P.g();
            int iU2 = this.f5991J.u();
            if (i10 != K1(iU2)) {
                G1(iU2, i10);
            }
            if (z10) {
                i10 = 1;
            }
            this.f5991J.g();
            this.f5997P.i();
        }
        E0(i10, zG);
    }

    private final void x1(int i10) {
        w1(i10, null, AbstractC0821g0.f5829a.a(), null);
    }

    private final void y0() {
        x0(false);
    }

    private final void y1(int i10, Object obj) {
        w1(i10, obj, AbstractC0821g0.f5829a.a(), null);
    }

    private final void z1(boolean z10, Object obj) {
        if (z10) {
            this.f5991J.X();
            return;
        }
        if (obj != null && this.f5991J.l() != obj) {
            this.f5997P.a0(obj);
        }
        this.f5991J.W();
    }

    @Override // G.InterfaceC0838m
    public void A() {
        if (this.f5982A && this.f5991J.u() == this.f5983B) {
            this.f5983B = -1;
            this.f5982A = false;
        }
        x0(false);
    }

    public final void A1() {
        this.f5983B = 100;
        this.f5982A = true;
    }

    @Override // G.InterfaceC0838m
    public void B(int i10) {
        w1(i10, null, AbstractC0821g0.f5829a.a(), null);
    }

    @Override // G.InterfaceC0838m
    public Object C() {
        return Z0();
    }

    public final boolean C1(C0804a1 c0804a1, Object obj) {
        C0805b c0805bH = c0804a1.h();
        if (c0805bH == null) {
            return false;
        }
        int iD = c0805bH.d(this.f5991J.z());
        if (!this.f5989H || iD < this.f5991J.k()) {
            return false;
        }
        AbstractC0867w.I(this.f6025u, iD, c0804a1, obj);
        return true;
    }

    @Override // G.InterfaceC0838m
    public S.e D() {
        S.e eVar = this.f6005X;
        if (eVar != null) {
            return eVar;
        }
        A a10 = new A(J0());
        this.f6005X = a10;
        return a10;
    }

    public final void D1(Object obj) {
        if (obj instanceof InterfaceC0852q1) {
            C0854r1 c0854r1 = new C0854r1((InterfaceC0852q1) obj, n1());
            if (g()) {
                this.f5997P.N(c0854r1);
            }
            this.f6009e.add(obj);
            obj = c0854r1;
        }
        J1(obj);
    }

    @Override // G.InterfaceC0838m
    public boolean E(Object obj) {
        if (Y0() == obj) {
            return false;
        }
        J1(obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[LOOP:1: B:17:0x004b->B:32:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[EDGE_INSN: B:40:0x00a2->B:33:0x00a2 BREAK  A[LOOP:1: B:17:0x004b->B:32:0x009f], SYNTHETIC] */
    public final void E1(p225q.O o10) {
        for (int iN = AbstractC1199u.n(this.f6025u); -1 < iN; iN--) {
            C0830j0 c0830j0 = (C0830j0) this.f6025u.get(iN);
            C0805b c0805bH = c0830j0.c().h();
            if (c0805bH == null || !c0805bH.b()) {
                this.f6025u.remove(iN);
            } else if (c0830j0.b() != c0805bH.a()) {
                c0830j0.f(c0805bH.a());
            }
        }
        Object[] objArr = o10.f41701b;
        Object[] objArr2 = o10.f41702c;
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
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            p026bb.n.e(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                            C0804a1 c0804a1 = (C0804a1) obj;
                            C0805b c0805bH2 = c0804a1.h();
                            if (c0805bH2 != null) {
                                int iA = c0805bH2.a();
                                List list = this.f6025u;
                                if (obj2 == C0866v1.f6061a) {
                                    obj2 = null;
                                }
                                list.add(new C0830j0(c0804a1, iA, obj2));
                            }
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
        AbstractC1199u.A(this.f6025u, AbstractC0867w.f6069h);
    }

    @Override // G.InterfaceC0838m
    public void F(Y0 y10) {
        C0804a1 c0804a1 = y10 instanceof C0804a1 ? (C0804a1) y10 : null;
        if (c0804a1 != null) {
            c0804a1.O(true);
        }
    }

    @Override // G.InterfaceC0838m
    public void G(X0[] x0Arr) {
        R0 r0H1;
        R0 r0P0 = p0();
        y1(201, AbstractC0867w.F());
        boolean z10 = true;
        boolean z11 = false;
        if (g()) {
            r0H1 = H1(r0P0, J.d(x0Arr, r0P0, null, 4, null));
            this.f5994M = true;
        } else {
            Object objB = this.f5991J.B(0);
            p026bb.n.e(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            R0 r10 = (R0) objB;
            Object objB2 = this.f5991J.B(1);
            p026bb.n.e(objB2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            R0 r11 = (R0) objB2;
            R0 r0C = J.c(x0Arr, r0P0, r11);
            if (k() && !this.f5982A && p026bb.n.c(r11, r0C)) {
                r1();
                r0H1 = r10;
            } else {
                r0H1 = H1(r0P0, r0C);
                if (!this.f5982A && p026bb.n.c(r0H1, r10)) {
                    z10 = false;
                }
                z11 = z10;
            }
        }
        if (z11 && !g()) {
            l1(r0H1);
        }
        this.f6030z.h(AbstractC0867w.q(this.f6029y));
        this.f6029y = z11;
        this.f5995N = r0H1;
        w1(202, AbstractC0867w.C(), AbstractC0821g0.f5829a.a(), r0H1);
    }

    @Override // G.InterfaceC0838m
    public void H() {
        w1(-127, null, AbstractC0821g0.f5829a.a(), null);
    }

    @Override // G.InterfaceC0838m
    public void I(int i10, Object obj) {
        w1(i10, obj, AbstractC0821g0.f5829a.a(), null);
    }

    public final boolean I0() {
        return this.f5984C > 0;
    }

    @Override // G.InterfaceC0838m
    public void J() {
        w1(125, null, AbstractC0821g0.f5829a.c(), null);
        this.f6024t = true;
    }

    public B J0() {
        return this.f6013i;
    }

    public final void J1(Object obj) {
        if (g()) {
            this.f5993L.j1(obj);
            return;
        }
        if (!this.f5991J.r()) {
            H.b bVar = this.f5997P;
            C0878z1 c0878z1 = this.f5991J;
            bVar.a(c0878z1.a(c0878z1.u()), obj);
            return;
        }
        int iQ = this.f5991J.q() - 1;
        if (!this.f5997P.q()) {
            this.f5997P.c0(obj, iQ);
            return;
        }
        H.b bVar2 = this.f5997P;
        C0878z1 c0878z2 = this.f5991J;
        bVar2.Z(obj, c0878z2.a(c0878z2.u()), iQ);
    }

    @Override // G.InterfaceC0838m
    public void K() {
        this.f5982A = false;
    }

    public final C0804a1 K0() {
        ArrayList arrayList = this.f5988G;
        if (this.f5984C == 0 && b2.f(arrayList)) {
            return (C0804a1) b2.g(arrayList);
        }
        return null;
    }

    @Override // G.InterfaceC0838m
    public void L(int i10, Object obj) {
        if (!g() && this.f5991J.n() == i10 && !p026bb.n.c(this.f5991J.l(), obj) && this.f5983B < 0) {
            this.f5983B = this.f5991J.k();
            this.f5982A = true;
        }
        w1(i10, null, AbstractC0821g0.f5829a.a(), obj);
    }

    public final H.a L0() {
        return this.f5996O;
    }

    @Override // G.InterfaceC0838m
    public void M() {
        if (!(this.f6017m == 0)) {
            AbstractC0867w.t("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (g()) {
            return;
        }
        C0804a1 c0804a1K0 = K0();
        if (c0804a1K0 != null) {
            c0804a1K0.C();
        }
        if (this.f6025u.isEmpty()) {
            s1();
        } else {
            i1();
        }
    }

    public final S.h M0() {
        if (this.f5986E) {
            return this.f6001T;
        }
        return null;
    }

    @Override // G.InterfaceC0838m
    public void N() {
        y0();
        y0();
        this.f6029y = AbstractC0867w.p(this.f6030z.g());
        this.f5995N = null;
    }

    @Override // G.InterfaceC0838m
    public boolean O() {
        C0804a1 c0804a1K0;
        return !k() || this.f6029y || ((c0804a1K0 = K0()) != null && c0804a1K0.k());
    }

    public final C0878z1 O0() {
        return this.f5991J;
    }

    @Override // G.InterfaceC0838m
    public void P() {
        y0();
    }

    @Override // G.InterfaceC0838m
    public void Q(X0 x10) {
        h2 h2Var;
        R0 r0P0 = p0();
        y1(201, AbstractC0867w.F());
        Object objC = C();
        if (p026bb.n.c(objC, InterfaceC0838m.f5942a.a())) {
            h2Var = null;
        } else {
            p026bb.n.e(objC, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            h2Var = (h2) objC;
        }
        D dB = x10.b();
        p026bb.n.e(dB, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        h2 h2VarB = dB.b(x10, h2Var);
        boolean zC = p026bb.n.c(h2VarB, h2Var);
        if (!zC) {
            u(h2VarB);
        }
        boolean z10 = true;
        boolean z11 = false;
        if (g()) {
            if (x10.a() || !J.a(r0P0, dB)) {
                r0P0 = r0P0.j(dB, h2VarB);
            }
            this.f5994M = true;
        } else {
            C0878z1 c0878z1 = this.f5991J;
            Object objA = c0878z1.A(c0878z1.k());
            p026bb.n.e(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            R0 r10 = (R0) objA;
            if (!(k() && zC) && (x10.a() || !J.a(r0P0, dB))) {
                r0P0 = r0P0.j(dB, h2VarB);
            } else if ((zC && !this.f6029y) || !this.f6029y) {
                r0P0 = r10;
            }
            if (!this.f5982A && r10 == r0P0) {
                z10 = false;
            }
            z11 = z10;
        }
        if (z11 && !g()) {
            l1(r0P0);
        }
        this.f6030z.h(AbstractC0867w.q(this.f6029y));
        this.f6029y = z11;
        this.f5995N = r0P0;
        w1(202, AbstractC0867w.C(), AbstractC0821g0.f5829a.a(), r0P0);
    }

    @Override // G.InterfaceC0838m
    public Object R(D d10) {
        return J.b(p0(), d10);
    }

    @Override // G.InterfaceC0838m
    public AbstractC0873y T() {
        y1(206, AbstractC0867w.H());
        if (g()) {
            D1.r0(this.f5993L, 0, 1, null);
        }
        Object objY0 = Y0();
        a aVar = objY0 instanceof a ? (a) objY0 : null;
        if (aVar == null) {
            long jO = o();
            boolean z10 = this.f6022r;
            boolean z11 = this.f5986E;
            B bJ0 = J0();
            if (bJ0 == null) {
                bJ0 = null;
            }
            aVar = new a(new b(jO, z10, z11, bJ0 != null ? bJ0.P() : null));
            J1(aVar);
        }
        aVar.b().A(p0());
        y0();
        return aVar.b();
    }

    public void T0(List list) {
        try {
            Q0(list);
            k0();
        } catch (Throwable th) {
            d0();
            throw th;
        }
    }

    @Override // G.InterfaceC0838m
    public void U() {
        y0();
    }

    @Override // G.InterfaceC0838m
    public void V() {
        y0();
    }

    @Override // G.InterfaceC0838m
    public boolean W(Object obj) {
        if (p026bb.n.c(Y0(), obj)) {
            return false;
        }
        J1(obj);
        return true;
    }

    @Override // G.InterfaceC0838m
    public void X(int i10) {
        if (this.f6015k != null) {
            w1(i10, null, AbstractC0821g0.f5829a.a(), null);
            return;
        }
        M1();
        this.f6004W = Long.rotateLeft(Long.rotateLeft(o(), 3) ^ ((long) i10), 3) ^ ((long) this.f6018n);
        this.f6018n++;
        C0878z1 c0878z1 = this.f5991J;
        if (g()) {
            c0878z1.c();
            this.f5993L.e1(i10, InterfaceC0838m.f5942a.a());
            C0(false, null);
            return;
        }
        if (c0878z1.n() == i10 && !c0878z1.s()) {
            c0878z1.W();
            C0(false, null);
            return;
        }
        if (!c0878z1.I()) {
            int i11 = this.f6016l;
            int iK = c0878z1.k();
            j1();
            this.f5997P.Q(i11, c0878z1.T());
            AbstractC0867w.S(this.f6025u, iK, c0878z1.k());
        }
        c0878z1.c();
        this.f6003V = true;
        this.f5995N = null;
        B0();
        D1 d10 = this.f5993L;
        d10.F();
        int iZ = d10.Z();
        d10.e1(i10, InterfaceC0838m.f5942a.a());
        this.f5998Q = d10.B(iZ);
        C0(false, null);
    }

    public final boolean X0() {
        return this.f5989H;
    }

    public final Object Y0() {
        if (g()) {
            M1();
            return InterfaceC0838m.f5942a.a();
        }
        Object objL = this.f5991J.L();
        return (!this.f5982A || (objL instanceof InterfaceC0863u1)) ? objL : InterfaceC0838m.f5942a.a();
    }

    public final Object Z0() {
        if (g()) {
            M1();
            return InterfaceC0838m.f5942a.a();
        }
        Object objL = this.f5991J.L();
        if (!this.f5982A || (objL instanceof InterfaceC0863u1)) {
            return objL instanceof C0854r1 ? ((C0854r1) objL).b() : objL;
        }
        return InterfaceC0838m.f5942a.a();
    }

    @Override // G.InterfaceC0838m
    public boolean a(boolean z10) {
        Object objY0 = Y0();
        if ((objY0 instanceof Boolean) && z10 == ((Boolean) objY0).booleanValue()) {
            return false;
        }
        J1(Boolean.valueOf(z10));
        return true;
    }

    @Override // G.InterfaceC0838m
    public void b(p012ab.a aVar) {
        L1();
        if (!g()) {
            AbstractC0867w.t("createNode() can only be called when inserting");
        }
        int iC = this.f6019o.c();
        D1 d10 = this.f5993L;
        C0805b c0805bB = d10.B(d10.a0());
        this.f6017m++;
        this.f5999R.b(aVar, iC, c0805bB);
    }

    @Override // G.InterfaceC0838m
    public boolean c(float f10) {
        Object objY0 = Y0();
        if ((objY0 instanceof Float) && f10 == ((Number) objY0).floatValue()) {
            return false;
        }
        J1(Float.valueOf(f10));
        return true;
    }

    public final List c1() {
        InterfaceC0870x interfaceC0870xH = this.f6007c.h();
        B b10 = interfaceC0870xH instanceof B ? (B) interfaceC0870xH : null;
        if (b10 == null) {
            return AbstractC1199u.l();
        }
        Integer numE = S.b.e(b10.Q(), this.f6007c);
        if (numE == null) {
            return AbstractC1199u.l();
        }
        C0878z1 c0878z1J = b10.Q().J();
        try {
            return S.b.g(c0878z1J, numE.intValue(), 0);
        } finally {
            c0878z1J.d();
        }
    }

    @Override // G.InterfaceC0838m
    public void d() {
        this.f5982A = this.f5983B >= 0;
    }

    public final void d1(p012ab.a aVar) {
        if (this.f5989H) {
            AbstractC0867w.t("Preparing a composition while composing is not supported");
        }
        this.f5989H = true;
        try {
            aVar.invoke();
        } finally {
            this.f5989H = false;
        }
    }

    @Override // G.InterfaceC0838m
    public boolean e(int i10) {
        Object objY0 = Y0();
        if ((objY0 instanceof Integer) && i10 == ((Number) objY0).intValue()) {
            return false;
        }
        J1(Integer.valueOf(i10));
        return true;
    }

    @Override // G.InterfaceC0838m
    public boolean f(long j10) {
        Object objY0 = Y0();
        if ((objY0 instanceof Long) && j10 == ((Number) objY0).longValue()) {
            return false;
        }
        J1(Long.valueOf(j10));
        return true;
    }

    public final boolean f1(p225q.O o10, InterfaceC0872x1 interfaceC0872x1) {
        if (!this.f6010f.c()) {
            AbstractC0867w.t("Expected applyChanges() to have been called");
        }
        if (I.g.f(o10) <= 0 && this.f6025u.isEmpty() && !this.f6023s) {
            return false;
        }
        this.f6000S = interfaceC0872x1;
        try {
            u0(o10, null);
            return this.f6010f.d();
        } finally {
            this.f6000S = null;
        }
    }

    @Override // G.InterfaceC0838m
    public boolean g() {
        return this.f6003V;
    }

    @Override // G.InterfaceC0838m
    public void h(boolean z10) {
        if (!(this.f6017m == 0)) {
            AbstractC0867w.t("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (g()) {
            return;
        }
        if (!z10) {
            s1();
            return;
        }
        int iK = this.f5991J.k();
        int iJ = this.f5991J.j();
        this.f5997P.d();
        AbstractC0867w.S(this.f6025u, iK, iJ);
        this.f5991J.U();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e7  */
    @Override // G.InterfaceC0838m
    public void i() {
        long jRotateLeft;
        long j10;
        if (this.f6025u.isEmpty()) {
            r1();
            return;
        }
        C0878z1 c0878z1 = this.f5991J;
        int iN = c0878z1.n();
        Object objO = c0878z1.o();
        Object objL = c0878z1.l();
        int i10 = this.f6018n;
        if (objO == null) {
            if (objL == null || iN != 207 || p026bb.n.c(objL, InterfaceC0838m.f5942a.a())) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(o(), 3) ^ ((long) iN), 3);
                j10 = i10;
            } else {
                this.f6004W = Long.rotateLeft(Long.rotateLeft(o(), 3) ^ ((long) objL.hashCode()), 3) ^ ((long) i10);
            }
            z1(c0878z1.J(), null);
            i1();
            c0878z1.g();
            if (objO != null) {
                if (objO instanceof Enum) {
                    this.f6004W = Long.rotateRight(Long.rotateRight(o() ^ ((long) 0), 3) ^ ((long) ((Enum) objO).ordinal()), 3);
                } else {
                    this.f6004W = Long.rotateRight(Long.rotateRight(o() ^ ((long) 0), 3) ^ ((long) objO.hashCode()), 3);
                }
            }
            if (objL == null && iN == 207 && !p026bb.n.c(objL, InterfaceC0838m.f5942a.a())) {
                this.f6004W = Long.rotateRight(Long.rotateRight(o() ^ ((long) i10), 3) ^ ((long) objL.hashCode()), 3);
                return;
            } else {
                this.f6004W = Long.rotateRight(((long) iN) ^ Long.rotateRight(o() ^ ((long) i10), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(o(), 3) ^ ((long) (objO instanceof Enum ? ((Enum) objO).ordinal() : objO.hashCode())), 3);
        j10 = 0;
        this.f6004W = jRotateLeft ^ j10;
        z1(c0878z1.J(), null);
        i1();
        c0878z1.g();
        if (objO != null) {
            if (objL == null) {
            }
            this.f6004W = Long.rotateRight(((long) iN) ^ Long.rotateRight(o() ^ ((long) i10), 3), 3);
        } else if (objO instanceof Enum) {
            this.f6004W = Long.rotateRight(Long.rotateRight(o() ^ ((long) 0), 3) ^ ((long) ((Enum) objO).ordinal()), 3);
        } else {
            this.f6004W = Long.rotateRight(Long.rotateRight(o() ^ ((long) 0), 3) ^ ((long) objO.hashCode()), 3);
        }
    }

    @Override // G.InterfaceC0838m
    public InterfaceC0838m j(int i10) {
        X(i10);
        i0();
        return this;
    }

    public final void j0() {
        this.f6028x = null;
    }

    @Override // G.InterfaceC0838m
    public boolean k() {
        C0804a1 c0804a1K0;
        return (g() || this.f5982A || this.f6029y || (c0804a1K0 = K0()) == null || c0804a1K0.n() || this.f6023s) ? false : true;
    }

    @Override // G.InterfaceC0838m
    public InterfaceC0811d l() {
        return this.f6006b;
    }

    @Override // G.InterfaceC0838m
    public InterfaceC0869w1 m() {
        C0805b c0805bA;
        C0804a1 c0804a1 = null;
        C0804a1 c0804a2 = b2.f(this.f5988G) ? (C0804a1) b2.i(this.f5988G) : null;
        if (c0804a2 != null) {
            c0804a2.I(false);
            Function1 function1F0 = F0(c0804a2);
            if (function1F0 != null) {
                this.f5997P.f(function1F0, J0());
            }
            if (c0804a2.q()) {
                c0804a2.L(false);
                this.f5997P.j(c0804a2);
                c0804a2.M(false);
                if (c0804a2.p()) {
                    c0804a2.K(false);
                    this.f5982A = false;
                }
            }
        }
        if (c0804a2 != null && !c0804a2.s() && (c0804a2.t() || this.f6022r)) {
            if (c0804a2.h() == null) {
                if (g()) {
                    D1 d10 = this.f5993L;
                    c0805bA = d10.B(d10.a0());
                } else {
                    C0878z1 c0878z1 = this.f5991J;
                    c0805bA = c0878z1.a(c0878z1.u());
                }
                c0804a2.D(c0805bA);
            }
            c0804a2.F(false);
            c0804a1 = c0804a2;
        }
        x0(false);
        return c0804a1;
    }

    public final void m0(p225q.O o10, Function2 function2, InterfaceC0872x1 interfaceC0872x1) {
        if (!this.f6010f.c()) {
            AbstractC0867w.t("Expected applyChanges() to have been called");
        }
        this.f6000S = interfaceC0872x1;
        try {
            u0(o10, function2);
        } finally {
            this.f6000S = null;
        }
    }

    @Override // G.InterfaceC0838m
    public void n(Object obj, Function2 function2) {
        if (g()) {
            this.f5999R.f(obj, function2);
        } else {
            this.f5997P.b0(obj, function2);
        }
    }

    @Override // G.InterfaceC0838m
    public long o() {
        return this.f6004W;
    }

    @Override // G.InterfaceC0838m
    public boolean p(boolean z10, int i10) {
        C0804a1 c0804a1K0;
        if ((i10 & 1) != 0 || (!g() && !this.f5982A)) {
            return z10 || !k();
        }
        InterfaceC0872x1 interfaceC0872x1 = this.f6000S;
        if (interfaceC0872x1 == null || (c0804a1K0 = K0()) == null || !interfaceC0872x1.a()) {
            return true;
        }
        c0804a1K0.O(true);
        c0804a1K0.M(this.f5982A);
        c0804a1K0.H(true);
        this.f5997P.O(c0804a1K0);
        this.f6007c.r(c0804a1K0);
        return false;
    }

    @Override // G.InterfaceC0838m
    public void q(p012ab.a aVar) {
        this.f5997P.V(aVar);
    }

    @Override // G.InterfaceC0838m
    public Qa.i r() {
        return this.f6002U;
    }

    @Override // G.InterfaceC0838m
    public I s() {
        return p0();
    }

    public final void s0() {
        b2.a(this.f5988G);
        this.f6025u.clear();
        this.f6010f.a();
        this.f6028x = null;
    }

    @Override // G.InterfaceC0838m
    public void t() {
        L1();
        if (g()) {
            AbstractC0867w.t("useNode() called while inserting");
        }
        Object objN0 = N0(this.f5991J);
        this.f5997P.w(objN0);
        if (this.f5982A && (objN0 instanceof InterfaceC0826i)) {
            this.f5997P.d0(objN0);
        }
    }

    public final void t0() {
        Object objA = O.v.f11819a.a("Compose:Composer.dispose");
        try {
            this.f6007c.u(this);
            s0();
            l().clear();
            this.f5990I = true;
            Ma.D d10 = Ma.D.f10906a;
        } finally {
            O.v.f11819a.b(objA);
        }
    }

    @Override // G.InterfaceC0838m
    public void u(Object obj) {
        D1(obj);
    }

    @Override // G.InterfaceC0838m
    public void v() {
        y0();
        y0();
        this.f6029y = AbstractC0867w.p(this.f6030z.g());
        this.f5995N = null;
    }

    public final List v1(final Object obj) {
        List listF0;
        if (!this.f5986E) {
            return AbstractC1199u.l();
        }
        S.q qVarD = S.b.d(this.f6008d, new Function1() { // from class: G.q
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj2) {
                return Boolean.valueOf(C0855s.u1(obj, obj2));
            }
        });
        return (qVarD == null || (listF0 = AbstractC1199u.F0(t1(qVarD.a(), qVarD.b()), c1())) == null) ? AbstractC1199u.l() : listF0;
    }

    @Override // G.InterfaceC0838m
    public void w() {
        x0(true);
    }

    @Override // G.InterfaceC0838m
    public void x() {
        y0();
        C0804a1 c0804a1K0 = K0();
        if (c0804a1K0 == null || !c0804a1K0.t()) {
            return;
        }
        c0804a1K0.E(true);
    }

    @Override // G.InterfaceC0838m
    public void y() {
        this.f6022r = true;
        this.f5986E = true;
        this.f6008d.q();
        this.f5992K.q();
        this.f5993L.s1();
    }

    @Override // G.InterfaceC0838m
    public Y0 z() {
        return K0();
    }

    public final void z0() {
        if (!(!this.f5989H && this.f5983B == 100)) {
            S0.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.f5983B = -1;
        this.f5982A = false;
    }

    /* JADX INFO: renamed from: G.s$a */
    public static final class a implements InterfaceC0863u1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final b f6031q;

        public a(b bVar) {
            this.f6031q = bVar;
        }

        public final b b() {
            return this.f6031q;
        }

        @Override // G.InterfaceC0852q1
        public void c() {
            this.f6031q.w();
        }

        @Override // G.InterfaceC0852q1
        public void d() {
            this.f6031q.w();
        }

        @Override // G.InterfaceC0852q1
        public void a() {
        }
    }
}
