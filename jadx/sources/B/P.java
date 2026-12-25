package B;

import G.AbstractC0806b0;
import G.AbstractC0807b1;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.InterfaceC0877z0;
import G.Q1;
import G.W1;
import G.Y;
import Na.AbstractC1199u;
import androidx.compose.ui.platform.AbstractC1716q0;
import androidx.compose.ui.platform.a1;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p001a0.k0;
import p001a0.o0;
import p001a0.x0;
import p337y.AbstractC3185f;
import p338y0.AbstractC3216i;
import p338y0.C3206d;
import p338y0.H0;
import p338y0.M0;
import p338y0.N0;
import p338y0.O0;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3206d f841a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C3206d f843c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0877z0 f842b = W1.d(null, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Q.F f844d = Q1.c();

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f845u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C0679v f846v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C0679v c0679v, Qa.e eVar) {
            super(2, eVar);
            this.f846v = c0679v;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f846v, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f845u;
            if (i10 == 0) {
                Ma.r.b(obj);
                C0679v c0679v = this.f846v;
                this.f845u = 1;
                if (c0679v.e(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    public static final class b implements G.X {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f848b;

        public b(Function1 function1) {
            this.f848b = function1;
        }

        @Override // G.X
        public void a() {
            P.this.f844d.remove(this.f848b);
        }
    }

    public static final class c implements x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f849a;

        c(o0 o0Var) {
            this.f849a = o0Var;
        }

        @Override // p001a0.x0
        public k0 a(long j10, K0.t tVar, K0.d dVar) {
            return new k0.a(this.f849a);
        }
    }

    public P(C3206d c3206d) {
        this.f841a = c3206d;
        this.f843c = c3206d.a(new Function1() { // from class: B.C
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return P.w((C3206d.C0618d) obj);
            }
        });
    }

    private final androidx.compose.ui.e A(androidx.compose.ui.e eVar, final C3206d.C0618d c0618d) {
        return androidx.compose.ui.graphics.e.a(eVar, new Function1() { // from class: B.L
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return P.B(this.f831q, c0618d, (androidx.compose.ui.graphics.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D B(P p10, C3206d.C0618d c0618d, androidx.compose.ui.graphics.f fVar) {
        x0 x0VarI = p10.I(c0618d);
        if (x0VarI != null) {
            fVar.Z(x0VarI);
            fVar.m(true);
        }
        return Ma.D.f10906a;
    }

    private final void E(AbstractC3216i abstractC3216i, a1 a1Var) {
        if (abstractC3216i instanceof AbstractC3216i.b) {
            ((AbstractC3216i.b) abstractC3216i).a();
            try {
                a1Var.a(((AbstractC3216i.b) abstractC3216i).c());
            } catch (IllegalArgumentException unused) {
            }
        } else if (abstractC3216i instanceof AbstractC3216i.a) {
            ((AbstractC3216i.a) abstractC3216i).a();
        }
    }

    private final H0 F(H0 h10, H0 h11) {
        H0 h0X;
        return (h10 == null || (h0X = h10.x(h11)) == null) ? h11 : h0X;
    }

    private final o0 G(C3206d.C0618d c0618d) {
        o0 o0VarX = null;
        if (!((Boolean) C().invoke()).booleanValue()) {
            return null;
        }
        N0 n0D = D();
        if (n0D != null) {
            C3206d.C0618d c0618dZ = z(c0618d, n0D);
            if (c0618dZ == null) {
                return null;
            }
            o0VarX = n0D.x(c0618dZ.h(), c0618dZ.f());
            Z.g gVarD = n0D.d(c0618dZ.h());
            o0VarX.e(Z.e.e(Z.e.e((((long) Float.floatToRawIntBits(n0D.p(c0618dZ.h()) == n0D.p(c0618dZ.f() + (-1)) ? Math.min(n0D.d(c0618dZ.f() - 1).e(), gVarD.e()) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(gVarD.h())) & 4294967295L)) ^ (-9223372034707292160L)));
        }
        return o0VarX;
    }

    private final x0 I(C3206d.C0618d c0618d) {
        o0 o0VarG = G(c0618d);
        if (o0VarG != null) {
            return new c(o0VarG);
        }
        return null;
    }

    private final androidx.compose.ui.e J(androidx.compose.ui.e eVar, final C3206d.C0618d c0618d) {
        return eVar.c(new W(new X() { // from class: B.O
            @Override // B.X
            public final U a(V v10) {
                return P.K(this.f839a, c0618d, v10);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U K(P p10, C3206d.C0618d c0618d, V v10) {
        N0 n0D = p10.D();
        if (n0D == null) {
            return v10.a(0, 0, new p012ab.a() { // from class: B.D
                @Override // p012ab.a
                public final Object invoke() {
                    return P.L();
                }
            });
        }
        C3206d.C0618d c0618dZ = p10.z(c0618d, n0D);
        if (c0618dZ == null) {
            return v10.a(0, 0, new p012ab.a() { // from class: B.E
                @Override // p012ab.a
                public final Object invoke() {
                    return P.M();
                }
            });
        }
        final K0.p pVarA = K0.q.a(n0D.x(c0618dZ.h(), c0618dZ.f()).getBounds());
        return v10.a(pVarA.j(), pVarA.e(), new p012ab.a() { // from class: B.F
            @Override // p012ab.a
            public final Object invoke() {
                return P.N(pVarA);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final K0.n L() {
        return K0.n.c(K0.n.f8087b.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final K0.n M() {
        return K0.n.c(K0.n.f8087b.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final K0.n N(K0.p pVar) {
        return K0.n.c(pVar.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D o(p296v0.C c10) {
        p296v0.B bU = p296v0.x.f44485a.u();
        Ma.D d10 = Ma.D.f10906a;
        c10.a(bU, d10);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D p(P p10, C3206d.C0618d c0618d, a1 a1Var) {
        p10.E((AbstractC3216i) c0618d.g(), a1Var);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D q(P p10, C3206d.C0618d c0618d, C0679v c0679v, z zVar) {
        O0 o0B;
        O0 o0B2;
        O0 o0B3;
        O0 o0B4 = ((AbstractC3216i) c0618d.g()).b();
        H0 h0C = null;
        H0 h0F = p10.F(p10.F(o0B4 != null ? o0B4.d() : null, (!c0679v.f() || (o0B3 = ((AbstractC3216i) c0618d.g()).b()) == null) ? null : o0B3.a()), (!c0679v.g() || (o0B2 = ((AbstractC3216i) c0618d.g()).b()) == null) ? null : o0B2.b());
        if (c0679v.h() && (o0B = ((AbstractC3216i) c0618d.g()).b()) != null) {
            h0C = o0B.c();
        }
        zVar.c(c0618d, p10.F(h0F, h0C));
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D r(P p10, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        p10.n(interfaceC0838m, AbstractC0807b1.a(i10 | 1));
        return Ma.D.f10906a;
    }

    private final void s(final Object[] objArr, final Function1 function1, InterfaceC0838m interfaceC0838m, final int i10) {
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-2083052099);
        int i11 = (i10 & 48) == 0 ? (interfaceC0838mJ.E(function1) ? 32 : 16) | i10 : i10;
        if ((i10 & 384) == 0) {
            i11 |= interfaceC0838mJ.E(this) ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER : IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        interfaceC0838mJ.I(-358305778, Integer.valueOf(objArr.length));
        int i12 = i11 | (interfaceC0838mJ.e(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i12 |= interfaceC0838mJ.E(obj) ? 4 : 0;
        }
        interfaceC0838mJ.U();
        if ((i12 & 14) == 0) {
            i12 |= 2;
        }
        if (interfaceC0838mJ.p((i12 & 147) != 146, i12 & 1)) {
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-2083052099, i12, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:315)");
            }
            p026bb.H h10 = new p026bb.H(2);
            h10.a(function1);
            h10.b(objArr);
            Object[] objArrD = h10.d(new Object[h10.c()]);
            boolean zE = interfaceC0838mJ.E(this) | ((i12 & 112) == 32);
            Object objC = interfaceC0838mJ.C();
            if (zE || objC == InterfaceC0838m.f5942a.a()) {
                objC = new Function1() { // from class: B.M
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj2) {
                        return P.t(this.f833q, function1, (Y) obj2);
                    }
                };
                interfaceC0838mJ.u(objC);
            }
            AbstractC0806b0.b(objArrD, (Function1) objC, interfaceC0838mJ, 0);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: B.N
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj2, Object obj3) {
                    return P.u(this.f835q, objArr, function1, i10, (InterfaceC0838m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G.X t(P p10, Function1 function1, Y y10) {
        p10.f844d.add(function1);
        return p10.new b(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D u(P p10, Object[] objArr, Function1 function1, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        p10.s(objArr, function1, interfaceC0838m, AbstractC0807b1.a(i10 | 1));
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(P p10) {
        M0 m0K;
        C3206d c3206d = p10.f843c;
        N0 n0D = p10.D();
        return p026bb.n.c(c3206d, (n0D == null || (m0K = n0D.k()) == null) ? null : m0K.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(C3206d.C0618d c0618d) {
        H0 h10;
        if (c0618d.g() instanceof AbstractC3216i) {
            Object objG = c0618d.g();
            p026bb.n.e(objG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
            if (!Q.b(((AbstractC3216i) objG).b())) {
                Object objG2 = c0618d.g();
                p026bb.n.e(objG2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                O0 o0B = ((AbstractC3216i) objG2).b();
                if (o0B == null || (h10 = o0B.d()) == null) {
                    h10 = new H0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65535, null);
                }
                return AbstractC1199u.g(c0618d, new C3206d.C0618d(h10, c0618d.h(), c0618d.f()));
            }
        }
        return AbstractC1199u.g(c0618d);
    }

    private final C3206d.C0618d z(C3206d.C0618d c0618d, N0 n10) {
        int iO = N0.o(n10, n10.m() - 1, false, 2, null);
        if (c0618d.h() < iO) {
            return C3206d.C0618d.e(c0618d, null, 0, Math.min(c0618d.f(), iO), null, 11, null);
        }
        return null;
    }

    public final p012ab.a C() {
        return new p012ab.a() { // from class: B.K
            @Override // p012ab.a
            public final Object invoke() {
                return Boolean.valueOf(P.v(this.f830q));
            }
        };
    }

    public final N0 D() {
        return (N0) this.f842b.getValue();
    }

    public final void H(N0 n10) {
        this.f842b.setValue(n10);
    }

    public final void n(InterfaceC0838m interfaceC0838m, final int i10) {
        int i11;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(1154651354);
        if ((i10 & 6) == 0) {
            i11 = (interfaceC0838mJ.E(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = 1;
        if (interfaceC0838mJ.p((i11 & 3) != 2, i11 & 1)) {
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(1154651354, i11, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:214)");
            }
            final a1 a1Var = (a1) interfaceC0838mJ.R(AbstractC1716q0.l());
            C3206d c3206d = this.f843c;
            List listE = c3206d.e(0, c3206d.length());
            int size = listE.size();
            int i13 = 0;
            while (i13 < size) {
                final C3206d.C0618d c0618d = (C3206d.C0618d) listE.get(i13);
                if (c0618d.h() != c0618d.f()) {
                    interfaceC0838mJ.X(725478935);
                    Object objC = interfaceC0838mJ.C();
                    InterfaceC0838m.a aVar = InterfaceC0838m.f5942a;
                    if (objC == aVar.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    p309w.k kVar = (p309w.k) objC;
                    androidx.compose.ui.e eVarA = A(androidx.compose.ui.e.f21722a, c0618d);
                    Object objC2 = interfaceC0838mJ.C();
                    if (objC2 == aVar.a()) {
                        objC2 = new Function1() { // from class: B.G
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj) {
                                return P.o((p296v0.C) obj);
                            }
                        };
                        interfaceC0838mJ.u(objC2);
                    }
                    androidx.compose.ui.e eVarB = p114i0.y.b(androidx.compose.foundation.n.b(J(p296v0.r.c(eVarA, false, (Function1) objC2, i12, null), c0618d), kVar, false, 2, null), p114i0.x.f37509a.b(), false, 2, null);
                    boolean zE = interfaceC0838mJ.E(this) | interfaceC0838mJ.W(c0618d) | interfaceC0838mJ.E(a1Var);
                    Object objC3 = interfaceC0838mJ.C();
                    if (zE || objC3 == aVar.a()) {
                        objC3 = new p012ab.a() { // from class: B.H
                            @Override // p012ab.a
                            public final Object invoke() {
                                return P.p(this.f822q, c0618d, a1Var);
                            }
                        };
                        interfaceC0838mJ.u(objC3);
                    }
                    AbstractC3185f.b(androidx.compose.foundation.e.g(eVarB, kVar, null, false, null, null, null, null, null, false, (p012ab.a) objC3, 508, null), interfaceC0838mJ, 0);
                    if (Q.b(((AbstractC3216i) c0618d.g()).b())) {
                        interfaceC0838mJ.X(728331710);
                        interfaceC0838mJ.P();
                    } else {
                        interfaceC0838mJ.X(726303039);
                        Object objC4 = interfaceC0838mJ.C();
                        if (objC4 == aVar.a()) {
                            objC4 = new C0679v(kVar);
                            interfaceC0838mJ.u(objC4);
                        }
                        final C0679v c0679v = (C0679v) objC4;
                        Ma.D d10 = Ma.D.f10906a;
                        Object objC5 = interfaceC0838mJ.C();
                        if (objC5 == aVar.a()) {
                            objC5 = new a(c0679v, null);
                            interfaceC0838mJ.u(objC5);
                        }
                        AbstractC0806b0.d(d10, (Function2) objC5, interfaceC0838mJ, 6);
                        Boolean boolValueOf = Boolean.valueOf(c0679v.g());
                        Boolean boolValueOf2 = Boolean.valueOf(c0679v.f());
                        Boolean boolValueOf3 = Boolean.valueOf(c0679v.h());
                        O0 o0B = ((AbstractC3216i) c0618d.g()).b();
                        H0 h0D = o0B != null ? o0B.d() : null;
                        O0 o0B2 = ((AbstractC3216i) c0618d.g()).b();
                        H0 h0A = o0B2 != null ? o0B2.a() : null;
                        O0 o0B3 = ((AbstractC3216i) c0618d.g()).b();
                        H0 h0B = o0B3 != null ? o0B3.b() : null;
                        O0 o0B4 = ((AbstractC3216i) c0618d.g()).b();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, h0D, h0A, h0B, o0B4 != null ? o0B4.c() : null};
                        boolean zE2 = interfaceC0838mJ.E(this) | interfaceC0838mJ.W(c0618d);
                        Object objC6 = interfaceC0838mJ.C();
                        if (zE2 || objC6 == aVar.a()) {
                            objC6 = new Function1() { // from class: B.I
                                @Override // kotlin.jvm.functions.Function1
                                public final Object c(Object obj) {
                                    return P.q(this.f825q, c0618d, c0679v, (z) obj);
                                }
                            };
                            interfaceC0838mJ.u(objC6);
                        }
                        s(objArr, (Function1) objC6, interfaceC0838mJ, (i11 << 6) & 896);
                        interfaceC0838mJ.P();
                    }
                    interfaceC0838mJ.P();
                } else {
                    interfaceC0838mJ.X(728345598);
                    interfaceC0838mJ.P();
                }
                i13++;
                i12 = 1;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: B.J
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return P.r(this.f828q, i10, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final C3206d y() {
        C3206d c3206dB;
        if (this.f844d.isEmpty()) {
            c3206dB = this.f843c;
        } else {
            z zVar = new z(this.f843c);
            Q.F f10 = this.f844d;
            int size = f10.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Function1) f10.get(i10)).c(zVar);
            }
            c3206dB = zVar.b();
        }
        this.f843c = c3206dB;
        return c3206dB;
    }
}
