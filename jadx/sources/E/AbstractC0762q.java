package E;

import G.AbstractC0806b0;
import G.AbstractC0823h;
import G.C0875y1;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.g2;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.AbstractC1716q0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p001a0.x0;
import p198o0.InterfaceC2696g;
import p336xc.AbstractC3149k;
import p337y.AbstractC3185f;
import p337y.AbstractC3193n;
import p337y.AbstractC3196q;
import p337y.C3181b;
import p337y.C3190k;
import p337y.C3199u;
import p337y.InterfaceC3194o;

/* JADX INFO: renamed from: E.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0762q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f4333a = K0.h.j(56);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f4334b = K0.h.j(400);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p253s.U f4335c = new p253s.U(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, 0, null, 6, null);

    /* JADX INFO: renamed from: E.q$a */
    static final class a extends p026bb.p implements p012ab.o {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ p336xc.N f4336A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ p012ab.o f4337B;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ r f4338r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f4339s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f4340t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f4341u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x0 f4342v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ long f4343w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f4344x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ float f4345y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ Function2 f4346z;

        /* JADX INFO: renamed from: E.q$a$a, reason: collision with other inner class name */
        static final class C0050a extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final C0050a f4347r = new C0050a();

            C0050a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final a0 w(EnumC0763s enumC0763s, EnumC0763s enumC0763s2) {
                p026bb.n.g(enumC0763s, "$noName_0");
                p026bb.n.g(enumC0763s2, "$noName_1");
                return new F(0.5f);
            }
        }

        /* JADX INFO: renamed from: E.q$a$b */
        static final class b extends p026bb.p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ boolean f4348r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ r f4349s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p336xc.N f4350t;

            /* JADX INFO: renamed from: E.q$a$b$a, reason: collision with other inner class name */
            static final class C0051a extends Sa.m implements Function2 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f4351u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ r f4352v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0051a(r rVar, Qa.e eVar) {
                    super(2, eVar);
                    this.f4352v = rVar;
                }

                @Override // Sa.a
                public final Qa.e m(Object obj, Qa.e eVar) {
                    return new C0051a(this.f4352v, eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    Object objE = Ra.b.e();
                    int i10 = this.f4351u;
                    if (i10 == 0) {
                        Ma.r.b(obj);
                        r rVar = this.f4352v;
                        this.f4351u = 1;
                        if (rVar.b(this) == objE) {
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
                    return ((C0051a) m(n10, eVar)).t(Ma.D.f10906a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(boolean z10, r rVar, p336xc.N n10) {
                super(0);
                this.f4348r = z10;
                this.f4349s = rVar;
                this.f4350t = n10;
            }

            public final void a() {
                if (this.f4348r && ((Boolean) this.f4349s.e().n().c(EnumC0763s.Closed)).booleanValue()) {
                    AbstractC3149k.d(this.f4350t, null, null, new C0051a(this.f4349s, null), 3, null);
                }
            }

            @Override // p012ab.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: E.q$a$c */
        static final class c extends p026bb.p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ float f4353r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ float f4354s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ r f4355t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(float f10, float f11, r rVar) {
                super(0);
                this.f4353r = f10;
                this.f4354s = f11;
                this.f4355t = rVar;
            }

            public final float a() {
                return AbstractC0762q.h(this.f4353r, this.f4354s, ((Number) this.f4355t.d().getValue()).floatValue());
            }

            @Override // p012ab.a
            public /* bridge */ /* synthetic */ Object invoke() {
                return Float.valueOf(a());
            }
        }

        /* JADX INFO: renamed from: E.q$a$d */
        static final class d extends p026bb.p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ r f4356r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(r rVar) {
                super(1);
                this.f4356r = rVar;
            }

            public final long a(K0.d dVar) {
                p026bb.n.g(dVar, "$this$offset");
                return K0.o.a(p055db.a.c(((Number) this.f4356r.d().getValue()).floatValue()), 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                return K0.n.c(a((K0.d) obj));
            }
        }

        /* JADX INFO: renamed from: E.q$a$e */
        static final class e extends p026bb.p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ String f4357r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ r f4358s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p336xc.N f4359t;

            /* JADX INFO: renamed from: E.q$a$e$a, reason: collision with other inner class name */
            static final class C0052a extends p026bb.p implements p012ab.a {

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ r f4360r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ p336xc.N f4361s;

                /* JADX INFO: renamed from: E.q$a$e$a$a, reason: collision with other inner class name */
                static final class C0053a extends Sa.m implements Function2 {

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    int f4362u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    final /* synthetic */ r f4363v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0053a(r rVar, Qa.e eVar) {
                        super(2, eVar);
                        this.f4363v = rVar;
                    }

                    @Override // Sa.a
                    public final Qa.e m(Object obj, Qa.e eVar) {
                        return new C0053a(this.f4363v, eVar);
                    }

                    @Override // Sa.a
                    public final Object t(Object obj) {
                        Object objE = Ra.b.e();
                        int i10 = this.f4362u;
                        if (i10 == 0) {
                            Ma.r.b(obj);
                            r rVar = this.f4363v;
                            this.f4362u = 1;
                            if (rVar.b(this) == objE) {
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
                        return ((C0053a) m(n10, eVar)).t(Ma.D.f10906a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0052a(r rVar, p336xc.N n10) {
                    super(0);
                    this.f4360r = rVar;
                    this.f4361s = n10;
                }

                public final boolean a() {
                    if (!((Boolean) this.f4360r.e().n().c(EnumC0763s.Closed)).booleanValue()) {
                        return true;
                    }
                    AbstractC3149k.d(this.f4361s, null, null, new C0053a(this.f4360r, null), 3, null);
                    return true;
                }

                @Override // p012ab.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    return Boolean.valueOf(a());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(String str, r rVar, p336xc.N n10) {
                super(1);
                this.f4357r = str;
                this.f4358s = rVar;
                this.f4359t = n10;
            }

            public final void a(p296v0.C c10) {
                p026bb.n.g(c10, "$this$semantics");
                p296v0.A.p(c10, this.f4357r);
                if (this.f4358s.f()) {
                    p296v0.A.e(c10, null, new C0052a(this.f4358s, this.f4359t), 1, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((p296v0.C) obj);
                return Ma.D.f10906a;
            }
        }

        /* JADX INFO: renamed from: E.q$a$f */
        static final class f extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ p012ab.o f4364r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ int f4365s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(p012ab.o oVar, int i10) {
                super(2);
                this.f4364r = oVar;
                this.f4365s = i10;
            }

            public final void a(InterfaceC0838m interfaceC0838m, int i10) {
                if (((i10 & 11) ^ 2) == 0 && interfaceC0838m.k()) {
                    interfaceC0838m.M();
                    return;
                }
                androidx.compose.ui.e eVarC = androidx.compose.foundation.layout.m.c(androidx.compose.ui.e.f21722a, 0.0f, 1, null);
                p012ab.o oVar = this.f4364r;
                int i11 = ((this.f4365s << 9) & 7168) | 6;
                interfaceC0838m.B(-1113031299);
                p170m0.s sVarA = AbstractC3196q.a(C3181b.f45431a.c(), T.d.f16442a.j(), interfaceC0838m, 0);
                interfaceC0838m.B(1376089335);
                K0.d dVar = (K0.d) interfaceC0838m.R(AbstractC1716q0.d());
                K0.t tVar = (K0.t) interfaceC0838m.R(AbstractC1716q0.h());
                InterfaceC2696g.a aVar = InterfaceC2696g.f40281k;
                p012ab.a aVarA = aVar.a();
                p012ab.o oVarA = p170m0.n.a(eVarC);
                if (interfaceC0838m.l() == null) {
                    AbstractC0823h.d();
                }
                interfaceC0838m.J();
                if (interfaceC0838m.g()) {
                    interfaceC0838m.b(aVarA);
                } else {
                    interfaceC0838m.t();
                }
                interfaceC0838m.K();
                InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838m);
                g2.b(interfaceC0838mA, sVarA, aVar.e());
                g2.b(interfaceC0838mA, dVar, aVar.c());
                g2.b(interfaceC0838mA, tVar, aVar.d());
                interfaceC0838m.d();
                oVarA.r(C0875y1.a(C0875y1.b(interfaceC0838m)), interfaceC0838m, 0);
                interfaceC0838m.B(2058660585);
                interfaceC0838m.B(276693241);
                oVar.r(C3199u.f45488a, interfaceC0838m, Integer.valueOf(((i11 >> 6) & 112) | 6));
                interfaceC0838m.V();
                interfaceC0838m.V();
                interfaceC0838m.w();
                interfaceC0838m.V();
                interfaceC0838m.V();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                a((InterfaceC0838m) obj, ((Number) obj2).intValue());
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(r rVar, boolean z10, int i10, long j10, x0 x0Var, long j11, long j12, float f10, Function2 function2, p336xc.N n10, p012ab.o oVar) {
            super(3);
            this.f4338r = rVar;
            this.f4339s = z10;
            this.f4340t = i10;
            this.f4341u = j10;
            this.f4342v = x0Var;
            this.f4343w = j11;
            this.f4344x = j12;
            this.f4345y = f10;
            this.f4346z = function2;
            this.f4336A = n10;
            this.f4337B = oVar;
        }

        public final void a(InterfaceC3194o interfaceC3194o, InterfaceC0838m interfaceC0838m, int i10) {
            int i11;
            p026bb.n.g(interfaceC3194o, "$this$BoxWithConstraints");
            if ((i10 & 14) == 0) {
                i11 = i10 | (interfaceC0838m.W(interfaceC3194o) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (((i11 & 91) ^ 18) == 0 && interfaceC0838m.k()) {
                interfaceC0838m.M();
                return;
            }
            long jA = interfaceC3194o.a();
            if (!K0.b.h(jA)) {
                throw new IllegalStateException("Drawer shouldn't have infinite width");
            }
            float f10 = -K0.b.l(jA);
            Map mapL = Na.O.l(Ma.v.a(Float.valueOf(f10), EnumC0763s.Closed), Ma.v.a(Float.valueOf(0.0f), EnumC0763s.Open));
            boolean z10 = interfaceC0838m.R(AbstractC1716q0.h()) == K0.t.Rtl;
            Y yE = this.f4338r.e();
            p295v.s sVar = p295v.s.Horizontal;
            float f11 = AbstractC0762q.f4334b;
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.f21722a;
            androidx.compose.ui.e eVarF = X.f(aVar, yE, mapL, sVar, (32 & 8) != 0 ? true : this.f4339s, (32 & 16) != 0 ? false : z10, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? X.a.f4076r : C0050a.f4347r, (32 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? W.c(W.f4073a, mapL.keySet(), 0.0f, 0.0f, 6, null) : null, (32 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? W.f4073a.a() : f11);
            r rVar = this.f4338r;
            int i12 = this.f4340t;
            long j10 = this.f4341u;
            x0 x0Var = this.f4342v;
            long j11 = this.f4343w;
            long j12 = this.f4344x;
            float f12 = this.f4345y;
            Function2 function2 = this.f4346z;
            boolean z11 = this.f4339s;
            p336xc.N n10 = this.f4336A;
            p012ab.o oVar = this.f4337B;
            interfaceC0838m.B(-1990474327);
            T.d.a aVar2 = T.d.f16442a;
            p170m0.s sVarK = AbstractC3185f.k(aVar2.n(), false, interfaceC0838m, 0);
            interfaceC0838m.B(1376089335);
            K0.d dVar = (K0.d) interfaceC0838m.R(AbstractC1716q0.d());
            K0.t tVar = (K0.t) interfaceC0838m.R(AbstractC1716q0.h());
            InterfaceC2696g.a aVar3 = InterfaceC2696g.f40281k;
            p012ab.a aVarA = aVar3.a();
            p012ab.o oVarA = p170m0.n.a(eVarF);
            if (interfaceC0838m.l() == null) {
                AbstractC0823h.d();
            }
            interfaceC0838m.J();
            if (interfaceC0838m.g()) {
                interfaceC0838m.b(aVarA);
            } else {
                interfaceC0838m.t();
            }
            interfaceC0838m.K();
            InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838m);
            g2.b(interfaceC0838mA, sVarK, aVar3.e());
            g2.b(interfaceC0838mA, dVar, aVar3.c());
            g2.b(interfaceC0838mA, tVar, aVar3.d());
            interfaceC0838m.d();
            oVarA.r(C0875y1.a(C0875y1.b(interfaceC0838m)), interfaceC0838m, 0);
            interfaceC0838m.B(2058660585);
            interfaceC0838m.B(-1253629305);
            C3190k c3190k = C3190k.f45465a;
            interfaceC0838m.B(413823778);
            interfaceC0838m.B(-1990474327);
            p170m0.s sVarK2 = AbstractC3185f.k(aVar2.n(), false, interfaceC0838m, 0);
            interfaceC0838m.B(1376089335);
            K0.d dVar2 = (K0.d) interfaceC0838m.R(AbstractC1716q0.d());
            K0.t tVar2 = (K0.t) interfaceC0838m.R(AbstractC1716q0.h());
            p012ab.a aVarA2 = aVar3.a();
            p012ab.o oVarA2 = p170m0.n.a(aVar);
            if (interfaceC0838m.l() == null) {
                AbstractC0823h.d();
            }
            interfaceC0838m.J();
            if (interfaceC0838m.g()) {
                interfaceC0838m.b(aVarA2);
            } else {
                interfaceC0838m.t();
            }
            interfaceC0838m.K();
            InterfaceC0838m interfaceC0838mA2 = g2.a(interfaceC0838m);
            g2.b(interfaceC0838mA2, sVarK2, aVar3.e());
            g2.b(interfaceC0838mA2, dVar2, aVar3.c());
            g2.b(interfaceC0838mA2, tVar2, aVar3.d());
            interfaceC0838m.d();
            oVarA2.r(C0875y1.a(C0875y1.b(interfaceC0838m)), interfaceC0838m, 0);
            interfaceC0838m.B(2058660585);
            interfaceC0838m.B(-1253629305);
            interfaceC0838m.B(392275545);
            function2.w(interfaceC0838m, Integer.valueOf((i12 >> 27) & 14));
            interfaceC0838m.V();
            interfaceC0838m.V();
            interfaceC0838m.V();
            interfaceC0838m.w();
            interfaceC0838m.V();
            interfaceC0838m.V();
            boolean zF = rVar.f();
            b bVar = new b(z11, rVar, n10);
            Object objValueOf = Float.valueOf(f10);
            Object objValueOf2 = Float.valueOf(0.0f);
            interfaceC0838m.B(-3686095);
            boolean zW = interfaceC0838m.W(objValueOf) | interfaceC0838m.W(objValueOf2) | interfaceC0838m.W(rVar);
            Object objC = interfaceC0838m.C();
            if (zW || objC == InterfaceC0838m.f5942a.a()) {
                objC = new c(f10, 0.0f, rVar);
                interfaceC0838m.u(objC);
            }
            interfaceC0838m.V();
            AbstractC0762q.b(zF, bVar, (p012ab.a) objC, j10, interfaceC0838m, (i12 >> 15) & 7168);
            String strA = U.a(T.f4028a.d(), interfaceC0838m, 0);
            K0.d dVar3 = (K0.d) interfaceC0838m.R(AbstractC1716q0.d());
            androidx.compose.ui.e eVarF2 = androidx.compose.foundation.layout.m.f(aVar, dVar3.L0(K0.b.n(jA)), dVar3.L0(K0.b.m(jA)), dVar3.L0(K0.b.l(jA)), dVar3.L0(K0.b.k(jA)));
            interfaceC0838m.B(-3686930);
            boolean zW2 = interfaceC0838m.W(rVar);
            Object objC2 = interfaceC0838m.C();
            if (zW2 || objC2 == InterfaceC0838m.f5942a.a()) {
                objC2 = new d(rVar);
                interfaceC0838m.u(objC2);
            }
            interfaceC0838m.V();
            int i13 = i12 >> 12;
            V.c(p296v0.r.c(androidx.compose.foundation.layout.h.j(androidx.compose.foundation.layout.e.b(eVarF2, (Function1) objC2), 0.0f, 0.0f, AbstractC0762q.f4333a, 0.0f, 11, null), false, new e(strA, rVar, n10), 1, null), x0Var, j11, j12, null, f12, O.g.b(interfaceC0838m, -819898026, true, new f(oVar, i12)), interfaceC0838m, ((i12 >> 9) & 112) | 1572864 | (i13 & 896) | (i13 & 7168) | (458752 & i12), 16);
            interfaceC0838m.V();
            interfaceC0838m.V();
            interfaceC0838m.V();
            interfaceC0838m.w();
            interfaceC0838m.V();
            interfaceC0838m.V();
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            a((InterfaceC3194o) obj, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: E.q$b */
    static final class b extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ Function2 f4366A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ int f4367B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        final /* synthetic */ int f4368C;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p012ab.o f4369r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f4370s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ r f4371t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f4372u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x0 f4373v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ float f4374w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f4375x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ long f4376y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ long f4377z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p012ab.o oVar, androidx.compose.ui.e eVar, r rVar, boolean z10, x0 x0Var, float f10, long j10, long j11, long j12, Function2 function2, int i10, int i11) {
            super(2);
            this.f4369r = oVar;
            this.f4370s = eVar;
            this.f4371t = rVar;
            this.f4372u = z10;
            this.f4373v = x0Var;
            this.f4374w = f10;
            this.f4375x = j10;
            this.f4376y = j11;
            this.f4377z = j12;
            this.f4366A = function2;
            this.f4367B = i10;
            this.f4368C = i11;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            AbstractC0762q.a(this.f4369r, this.f4370s, this.f4371t, this.f4372u, this.f4373v, this.f4374w, this.f4375x, this.f4376y, this.f4377z, this.f4366A, interfaceC0838m, this.f4367B | 1, this.f4368C);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: E.q$c */
    static final class c extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f4378r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p012ab.a f4379s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j10, p012ab.a aVar) {
            super(1);
            this.f4378r = j10;
            this.f4379s = aVar;
        }

        public final void a(p029c0.f fVar) {
            p026bb.n.g(fVar, "$this$Canvas");
            p029c0.f.h1(fVar, this.f4378r, 0L, 0L, ((Number) this.f4379s.invoke()).floatValue(), null, null, 0, 118, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((p029c0.f) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: E.q$d */
    static final class d extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f4380r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p012ab.a f4381s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ p012ab.a f4382t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f4383u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f4384v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z10, p012ab.a aVar, p012ab.a aVar2, long j10, int i10) {
            super(2);
            this.f4380r = z10;
            this.f4381s = aVar;
            this.f4382t = aVar2;
            this.f4383u = j10;
            this.f4384v = i10;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            AbstractC0762q.b(this.f4380r, this.f4381s, this.f4382t, this.f4383u, interfaceC0838m, this.f4384v | 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: E.q$e */
    static final class e extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4385u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f4386v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p012ab.a f4387w;

        /* JADX INFO: renamed from: E.q$e$a */
        static final class a extends p026bb.p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ p012ab.a f4388r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p012ab.a aVar) {
                super(1);
                this.f4388r = aVar;
            }

            public final void a(long j10) {
                this.f4388r.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a(((Z.e) obj).t());
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p012ab.a aVar, Qa.e eVar) {
            super(2, eVar);
            this.f4387w = aVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            e eVar2 = new e(this.f4387w, eVar);
            eVar2.f4386v = obj;
            return eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4385u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p114i0.J j10 = (p114i0.J) this.f4386v;
                a aVar = new a(this.f4387w);
                this.f4385u = 1;
                if (p295v.w.k(j10, null, null, null, aVar, this, 7, null) == objE) {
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
        public final Object w(p114i0.J j10, Qa.e eVar) {
            return ((e) m(j10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: E.q$f */
    static final class f extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f4389r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p012ab.a f4390s;

        /* JADX INFO: renamed from: E.q$f$a */
        static final class a extends p026bb.p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ p012ab.a f4391r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p012ab.a aVar) {
                super(0);
                this.f4391r = aVar;
            }

            public final boolean a() {
                this.f4391r.invoke();
                return true;
            }

            @Override // p012ab.a
            public /* bridge */ /* synthetic */ Object invoke() {
                return Boolean.valueOf(a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, p012ab.a aVar) {
            super(1);
            this.f4389r = str;
            this.f4390s = aVar;
        }

        public final void a(p296v0.C c10) {
            p026bb.n.g(c10, "$this$semantics");
            p296v0.A.m(c10, this.f4389r);
            p296v0.A.i(c10, null, new a(this.f4390s), 1, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((p296v0.C) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: E.q$g */
    static final class g extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final g f4392r = new g();

        g() {
            super(1);
        }

        public final boolean a(EnumC0763s enumC0763s) {
            p026bb.n.g(enumC0763s, "it");
            return true;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            return Boolean.valueOf(a((EnumC0763s) obj));
        }
    }

    /* JADX INFO: renamed from: E.q$h */
    static final class h extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ EnumC0763s f4393r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function1 f4394s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(EnumC0763s enumC0763s, Function1 function1) {
            super(0);
            this.f4393r = enumC0763s;
            this.f4394s = function1;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r invoke() {
            return new r(this.f4393r, this.f4394s);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x011b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0122  */
    /* JADX WARN: Code duplicated, block: B:107:0x0127  */
    /* JADX WARN: Code duplicated, block: B:109:0x012d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0130  */
    /* JADX WARN: Code duplicated, block: B:113:0x013f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0155  */
    /* JADX WARN: Code duplicated, block: B:119:0x0168  */
    /* JADX WARN: Code duplicated, block: B:141:0x019e  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:150:0x01be  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:158:0x01df  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:166:0x0201  */
    /* JADX WARN: Code duplicated, block: B:169:0x0207  */
    /* JADX WARN: Code duplicated, block: B:170:0x0210  */
    /* JADX WARN: Code duplicated, block: B:174:0x0238  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:179:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
    public static final void a(p012ab.o oVar, androidx.compose.ui.e eVar, r rVar, boolean z10, x0 x0Var, float f10, long j10, long j11, long j12, Function2 function2, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        int i12;
        androidx.compose.ui.e eVar2;
        r rVar2;
        int i13;
        boolean z11;
        int i14;
        x0 x0Var2;
        float f11;
        long j13;
        int i15;
        long j14;
        int i16;
        int i17;
        androidx.compose.ui.e eVar3;
        r rVarI;
        x0 x0VarA;
        float fA;
        long jL;
        long jB;
        long jB2;
        int i18;
        androidx.compose.ui.e eVar4;
        x0 x0Var3;
        long j15;
        Object objC;
        InterfaceC0838m interfaceC0838m2;
        long j16;
        long j17;
        x0 x0Var4;
        float f12;
        long j18;
        r rVar3;
        boolean z12;
        androidx.compose.ui.e eVar5;
        InterfaceC0869w1 interfaceC0869w1M;
        int i19;
        int i20;
        p026bb.n.g(oVar, "drawerContent");
        p026bb.n.g(function2, "content");
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-73332208);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 14) == 0) {
            i12 = (interfaceC0838mJ.W(oVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 == 0) {
            if ((i10 & 112) == 0) {
                eVar2 = eVar;
                i12 |= interfaceC0838mJ.W(eVar2) ? 32 : 16;
            }
            if ((i10 & 896) == 0) {
                if ((i11 & 4) == 0) {
                    rVar2 = rVar;
                    if (interfaceC0838mJ.W(rVar2)) {
                        i20 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                    }
                    i12 |= i20;
                } else {
                    rVar2 = rVar;
                }
                i20 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                i12 |= i20;
            } else {
                rVar2 = rVar;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 7168) == 0) {
                    z11 = z10;
                    if (interfaceC0838mJ.a(z11)) {
                        i14 = 2048;
                    } else {
                        i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                    }
                    i12 |= i14;
                }
                if ((57344 & i10) == 0) {
                    if ((i11 & 16) == 0) {
                        x0Var2 = x0Var;
                        int i22 = interfaceC0838mJ.W(x0Var2) ? 16384 : 8192;
                        i12 |= i22;
                    } else {
                        x0Var2 = x0Var;
                    }
                    i12 |= i22;
                } else {
                    x0Var2 = x0Var;
                }
                if ((458752 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        f11 = f10;
                        int i23 = interfaceC0838mJ.c(f11) ? 131072 : 65536;
                        i12 |= i23;
                    } else {
                        f11 = f10;
                    }
                    i12 |= i23;
                } else {
                    f11 = f10;
                }
                if ((3670016 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        j13 = j10;
                        int i24 = interfaceC0838mJ.f(j13) ? 1048576 : 524288;
                        i12 |= i24;
                    } else {
                        j13 = j10;
                    }
                    i12 |= i24;
                } else {
                    j13 = j10;
                }
                if ((i10 & 29360128) == 0) {
                    i15 = i12 | (((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0 || !interfaceC0838mJ.f(j11)) ? 4194304 : 8388608);
                } else {
                    i15 = i12;
                }
                if ((i10 & 234881024) == 0) {
                    j14 = j12;
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0 || !interfaceC0838mJ.f(j14)) {
                        i19 = 33554432;
                    } else {
                        i19 = 67108864;
                    }
                    i15 |= i19;
                } else {
                    j14 = j12;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
                    if ((1879048192 & i10) == 0) {
                        if (interfaceC0838mJ.W(function2)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                    }
                    i17 = i15;
                    if (((i17 & 1533916891) ^ 306783378) == 0 || !interfaceC0838mJ.k()) {
                        if ((i10 & 1) != 0 || interfaceC0838mJ.O()) {
                            interfaceC0838mJ.H();
                            if (i21 != 0) {
                                eVar3 = androidx.compose.ui.e.f21722a;
                            } else {
                                eVar3 = eVar2;
                            }
                            if ((i11 & 4) != 0) {
                                rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                                i17 &= -897;
                            } else {
                                rVarI = rVar2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                                i17 &= -57345;
                            } else {
                                x0VarA = x0Var2;
                            }
                            if ((i11 & 32) != 0) {
                                fA = C0761p.f4331a.a();
                                i17 &= -458753;
                            } else {
                                fA = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                                i17 &= -3670017;
                            } else {
                                jL = j13;
                            }
                            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                                jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jB = j11;
                            }
                            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                                jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                                i17 &= -234881025;
                            } else {
                                jB2 = j12;
                            }
                            interfaceC0838mJ.x();
                            androidx.compose.ui.e eVar6 = eVar3;
                            i18 = i17;
                            eVar4 = eVar6;
                            x0Var3 = x0VarA;
                            float f13 = fA;
                            rVar2 = rVarI;
                            j15 = jB;
                            j13 = jL;
                            f11 = f13;
                        } else {
                            interfaceC0838mJ.i();
                            if ((i11 & 4) != 0) {
                                i17 &= -897;
                            }
                            if ((i11 & 16) != 0) {
                                i17 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                i17 &= -458753;
                            }
                            if ((i11 & 64) != 0) {
                                i17 &= -3670017;
                            }
                            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                                i17 &= -29360129;
                            }
                            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                                i17 &= -234881025;
                            }
                            j15 = j11;
                            jB2 = j12;
                            i18 = i17;
                            eVar4 = eVar2;
                            x0Var3 = x0Var2;
                        }
                        interfaceC0838mJ.B(-723524056);
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            G.L l10 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                            interfaceC0838mJ.u(l10);
                            objC = l10;
                        }
                        interfaceC0838mJ.V();
                        p336xc.N nB = ((G.L) objC).b();
                        interfaceC0838mJ.V();
                        androidx.compose.ui.e eVarC = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                        interfaceC0838m2 = interfaceC0838mJ;
                        boolean z13 = z11;
                        j16 = j15;
                        long j19 = jB2;
                        androidx.compose.ui.e eVar7 = eVar4;
                        r rVar4 = rVar2;
                        j17 = j13;
                        AbstractC3193n.c(eVarC, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar4, z13, i18, j19, x0Var3, j17, j16, f11, function2, nB, oVar)), interfaceC0838m2, 3072, 6);
                        x0Var4 = x0Var3;
                        f12 = f11;
                        j18 = j19;
                        rVar3 = rVar4;
                        z12 = z13;
                        eVar5 = eVar7;
                    } else {
                        interfaceC0838mJ.M();
                        interfaceC0838m2 = interfaceC0838mJ;
                        eVar5 = eVar2;
                        x0Var4 = x0Var2;
                        f12 = f11;
                        j18 = j14;
                        rVar3 = rVar2;
                        z12 = z11;
                        j17 = j13;
                        j16 = j11;
                    }
                    interfaceC0869w1M = interfaceC0838m2.m();
                    if (interfaceC0869w1M == null) {
                        return;
                    }
                    interfaceC0869w1M.a(new b(oVar, eVar5, rVar3, z12, x0Var4, f12, j17, j16, j18, function2, i10, i11));
                }
                i16 = 805306368;
                i15 |= i16;
                i17 = i15;
                if (((i17 & 1533916891) ^ 306783378) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar8 = eVar3;
                        i18 = i17;
                        eVar4 = eVar8;
                        x0Var3 = x0VarA;
                        float f14 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f14;
                    } else {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar9 = eVar3;
                        i18 = i17;
                        eVar4 = eVar9;
                        x0Var3 = x0VarA;
                        float f15 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f15;
                    }
                    interfaceC0838mJ.B(-723524056);
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        G.L l11 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                        interfaceC0838mJ.u(l11);
                        objC = l11;
                    }
                    interfaceC0838mJ.V();
                    p336xc.N nB2 = ((G.L) objC).b();
                    interfaceC0838mJ.V();
                    androidx.compose.ui.e eVarC2 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                    interfaceC0838m2 = interfaceC0838mJ;
                    boolean z14 = z11;
                    j16 = j15;
                    long j110 = jB2;
                    androidx.compose.ui.e eVar10 = eVar4;
                    r rVar5 = rVar2;
                    j17 = j13;
                    AbstractC3193n.c(eVarC2, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar5, z14, i18, j110, x0Var3, j17, j16, f11, function2, nB2, oVar)), interfaceC0838m2, 3072, 6);
                    x0Var4 = x0Var3;
                    f12 = f11;
                    j18 = j110;
                    rVar3 = rVar5;
                    z12 = z14;
                    eVar5 = eVar10;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar11 = eVar3;
                        i18 = i17;
                        eVar4 = eVar11;
                        x0Var3 = x0VarA;
                        float f16 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f16;
                    } else {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar12 = eVar3;
                        i18 = i17;
                        eVar4 = eVar12;
                        x0Var3 = x0VarA;
                        float f17 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f17;
                    }
                    interfaceC0838mJ.B(-723524056);
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        G.L l12 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                        interfaceC0838mJ.u(l12);
                        objC = l12;
                    }
                    interfaceC0838mJ.V();
                    p336xc.N nB3 = ((G.L) objC).b();
                    interfaceC0838mJ.V();
                    androidx.compose.ui.e eVarC3 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                    interfaceC0838m2 = interfaceC0838mJ;
                    boolean z15 = z11;
                    j16 = j15;
                    long j111 = jB2;
                    androidx.compose.ui.e eVar13 = eVar4;
                    r rVar6 = rVar2;
                    j17 = j13;
                    AbstractC3193n.c(eVarC3, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar6, z15, i18, j111, x0Var3, j17, j16, f11, function2, nB3, oVar)), interfaceC0838m2, 3072, 6);
                    x0Var4 = x0Var3;
                    f12 = f11;
                    j18 = j111;
                    rVar3 = rVar6;
                    z12 = z15;
                    eVar5 = eVar13;
                }
                interfaceC0869w1M = interfaceC0838m2.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new b(oVar, eVar5, rVar3, z12, x0Var4, f12, j17, j16, j18, function2, i10, i11));
            }
            i12 |= 3072;
            z11 = z10;
            if ((57344 & i10) == 0) {
                if ((i11 & 16) == 0) {
                    x0Var2 = x0Var;
                    if (interfaceC0838mJ.W(x0Var2)) {
                    }
                    i12 |= i22;
                } else {
                    x0Var2 = x0Var;
                }
                i12 |= i22;
            } else {
                x0Var2 = x0Var;
            }
            if ((458752 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    f11 = f10;
                    if (interfaceC0838mJ.c(f11)) {
                    }
                    i12 |= i23;
                } else {
                    f11 = f10;
                }
                i12 |= i23;
            } else {
                f11 = f10;
            }
            if ((3670016 & i10) == 0) {
                if ((i11 & 64) == 0) {
                    j13 = j10;
                    if (interfaceC0838mJ.f(j13)) {
                    }
                    i12 |= i24;
                } else {
                    j13 = j10;
                }
                i12 |= i24;
            } else {
                j13 = j10;
            }
            if ((i10 & 29360128) == 0) {
                i15 = i12 | (((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0 || !interfaceC0838mJ.f(j11)) ? 4194304 : 8388608);
            } else {
                i15 = i12;
            }
            if ((i10 & 234881024) == 0) {
                j14 = j12;
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                    i19 = 33554432;
                } else {
                    i19 = 33554432;
                }
                i15 |= i19;
            } else {
                j14 = j12;
            }
            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
                if ((1879048192 & i10) == 0) {
                    if (interfaceC0838mJ.W(function2)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                }
                i17 = i15;
                if (((i17 & 1533916891) ^ 306783378) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar14 = eVar3;
                        i18 = i17;
                        eVar4 = eVar14;
                        x0Var3 = x0VarA;
                        float f18 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f18;
                    } else {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar15 = eVar3;
                        i18 = i17;
                        eVar4 = eVar15;
                        x0Var3 = x0VarA;
                        float f19 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f19;
                    }
                    interfaceC0838mJ.B(-723524056);
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        G.L l13 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                        interfaceC0838mJ.u(l13);
                        objC = l13;
                    }
                    interfaceC0838mJ.V();
                    p336xc.N nB4 = ((G.L) objC).b();
                    interfaceC0838mJ.V();
                    androidx.compose.ui.e eVarC4 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                    interfaceC0838m2 = interfaceC0838mJ;
                    boolean z16 = z11;
                    j16 = j15;
                    long j112 = jB2;
                    androidx.compose.ui.e eVar16 = eVar4;
                    r rVar7 = rVar2;
                    j17 = j13;
                    AbstractC3193n.c(eVarC4, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar7, z16, i18, j112, x0Var3, j17, j16, f11, function2, nB4, oVar)), interfaceC0838m2, 3072, 6);
                    x0Var4 = x0Var3;
                    f12 = f11;
                    j18 = j112;
                    rVar3 = rVar7;
                    z12 = z16;
                    eVar5 = eVar16;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar17 = eVar3;
                        i18 = i17;
                        eVar4 = eVar17;
                        x0Var3 = x0VarA;
                        float f110 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f110;
                    } else {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar18 = eVar3;
                        i18 = i17;
                        eVar4 = eVar18;
                        x0Var3 = x0VarA;
                        float f111 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f111;
                    }
                    interfaceC0838mJ.B(-723524056);
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        G.L l14 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                        interfaceC0838mJ.u(l14);
                        objC = l14;
                    }
                    interfaceC0838mJ.V();
                    p336xc.N nB5 = ((G.L) objC).b();
                    interfaceC0838mJ.V();
                    androidx.compose.ui.e eVarC5 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                    interfaceC0838m2 = interfaceC0838mJ;
                    boolean z17 = z11;
                    j16 = j15;
                    long j113 = jB2;
                    androidx.compose.ui.e eVar19 = eVar4;
                    r rVar8 = rVar2;
                    j17 = j13;
                    AbstractC3193n.c(eVarC5, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar8, z17, i18, j113, x0Var3, j17, j16, f11, function2, nB5, oVar)), interfaceC0838m2, 3072, 6);
                    x0Var4 = x0Var3;
                    f12 = f11;
                    j18 = j113;
                    rVar3 = rVar8;
                    z12 = z17;
                    eVar5 = eVar19;
                }
                interfaceC0869w1M = interfaceC0838m2.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new b(oVar, eVar5, rVar3, z12, x0Var4, f12, j17, j16, j18, function2, i10, i11));
            }
            i16 = 805306368;
            i15 |= i16;
            i17 = i15;
            if (((i17 & 1533916891) ^ 306783378) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar110 = eVar3;
                    i18 = i17;
                    eVar4 = eVar110;
                    x0Var3 = x0VarA;
                    float f112 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f112;
                } else {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar111 = eVar3;
                    i18 = i17;
                    eVar4 = eVar111;
                    x0Var3 = x0VarA;
                    float f113 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f113;
                }
                interfaceC0838mJ.B(-723524056);
                interfaceC0838mJ.B(-3687241);
                objC = interfaceC0838mJ.C();
                if (objC == InterfaceC0838m.f5942a.a()) {
                    G.L l15 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                    interfaceC0838mJ.u(l15);
                    objC = l15;
                }
                interfaceC0838mJ.V();
                p336xc.N nB6 = ((G.L) objC).b();
                interfaceC0838mJ.V();
                androidx.compose.ui.e eVarC6 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                interfaceC0838m2 = interfaceC0838mJ;
                boolean z18 = z11;
                j16 = j15;
                long j114 = jB2;
                androidx.compose.ui.e eVar112 = eVar4;
                r rVar9 = rVar2;
                j17 = j13;
                AbstractC3193n.c(eVarC6, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar9, z18, i18, j114, x0Var3, j17, j16, f11, function2, nB6, oVar)), interfaceC0838m2, 3072, 6);
                x0Var4 = x0Var3;
                f12 = f11;
                j18 = j114;
                rVar3 = rVar9;
                z12 = z18;
                eVar5 = eVar112;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar113 = eVar3;
                    i18 = i17;
                    eVar4 = eVar113;
                    x0Var3 = x0VarA;
                    float f114 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f114;
                } else {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar114 = eVar3;
                    i18 = i17;
                    eVar4 = eVar114;
                    x0Var3 = x0VarA;
                    float f115 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f115;
                }
                interfaceC0838mJ.B(-723524056);
                interfaceC0838mJ.B(-3687241);
                objC = interfaceC0838mJ.C();
                if (objC == InterfaceC0838m.f5942a.a()) {
                    G.L l16 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                    interfaceC0838mJ.u(l16);
                    objC = l16;
                }
                interfaceC0838mJ.V();
                p336xc.N nB7 = ((G.L) objC).b();
                interfaceC0838mJ.V();
                androidx.compose.ui.e eVarC7 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                interfaceC0838m2 = interfaceC0838mJ;
                boolean z19 = z11;
                j16 = j15;
                long j115 = jB2;
                androidx.compose.ui.e eVar115 = eVar4;
                r rVar10 = rVar2;
                j17 = j13;
                AbstractC3193n.c(eVarC7, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar10, z19, i18, j115, x0Var3, j17, j16, f11, function2, nB7, oVar)), interfaceC0838m2, 3072, 6);
                x0Var4 = x0Var3;
                f12 = f11;
                j18 = j115;
                rVar3 = rVar10;
                z12 = z19;
                eVar5 = eVar115;
            }
            interfaceC0869w1M = interfaceC0838m2.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new b(oVar, eVar5, rVar3, z12, x0Var4, f12, j17, j16, j18, function2, i10, i11));
        }
        i12 |= 48;
        eVar2 = eVar;
        if ((i10 & 896) == 0) {
            if ((i11 & 4) == 0) {
                rVar2 = rVar;
                if (interfaceC0838mJ.W(rVar2)) {
                    i20 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                }
                i12 |= i20;
            } else {
                rVar2 = rVar;
            }
            i20 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            i12 |= i20;
        } else {
            rVar2 = rVar;
        }
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 7168) == 0) {
                z11 = z10;
                if (interfaceC0838mJ.a(z11)) {
                    i14 = 2048;
                } else {
                    i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                }
                i12 |= i14;
            }
            if ((57344 & i10) == 0) {
                if ((i11 & 16) == 0) {
                    x0Var2 = x0Var;
                    if (interfaceC0838mJ.W(x0Var2)) {
                    }
                    i12 |= i22;
                } else {
                    x0Var2 = x0Var;
                }
                i12 |= i22;
            } else {
                x0Var2 = x0Var;
            }
            if ((458752 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    f11 = f10;
                    if (interfaceC0838mJ.c(f11)) {
                    }
                    i12 |= i23;
                } else {
                    f11 = f10;
                }
                i12 |= i23;
            } else {
                f11 = f10;
            }
            if ((3670016 & i10) == 0) {
                if ((i11 & 64) == 0) {
                    j13 = j10;
                    if (interfaceC0838mJ.f(j13)) {
                    }
                    i12 |= i24;
                } else {
                    j13 = j10;
                }
                i12 |= i24;
            } else {
                j13 = j10;
            }
            if ((i10 & 29360128) == 0) {
                i15 = i12 | (((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0 || !interfaceC0838mJ.f(j11)) ? 4194304 : 8388608);
            } else {
                i15 = i12;
            }
            if ((i10 & 234881024) == 0) {
                j14 = j12;
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                    i19 = 33554432;
                } else {
                    i19 = 33554432;
                }
                i15 |= i19;
            } else {
                j14 = j12;
            }
            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
                if ((1879048192 & i10) == 0) {
                    if (interfaceC0838mJ.W(function2)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                }
                i17 = i15;
                if (((i17 & 1533916891) ^ 306783378) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar116 = eVar3;
                        i18 = i17;
                        eVar4 = eVar116;
                        x0Var3 = x0VarA;
                        float f116 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f116;
                    } else {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar117 = eVar3;
                        i18 = i17;
                        eVar4 = eVar117;
                        x0Var3 = x0VarA;
                        float f117 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f117;
                    }
                    interfaceC0838mJ.B(-723524056);
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        G.L l17 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                        interfaceC0838mJ.u(l17);
                        objC = l17;
                    }
                    interfaceC0838mJ.V();
                    p336xc.N nB8 = ((G.L) objC).b();
                    interfaceC0838mJ.V();
                    androidx.compose.ui.e eVarC8 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                    interfaceC0838m2 = interfaceC0838mJ;
                    boolean z110 = z11;
                    j16 = j15;
                    long j116 = jB2;
                    androidx.compose.ui.e eVar118 = eVar4;
                    r rVar11 = rVar2;
                    j17 = j13;
                    AbstractC3193n.c(eVarC8, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar11, z110, i18, j116, x0Var3, j17, j16, f11, function2, nB8, oVar)), interfaceC0838m2, 3072, 6);
                    x0Var4 = x0Var3;
                    f12 = f11;
                    j18 = j116;
                    rVar3 = rVar11;
                    z12 = z110;
                    eVar5 = eVar118;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar119 = eVar3;
                        i18 = i17;
                        eVar4 = eVar119;
                        x0Var3 = x0VarA;
                        float f118 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f118;
                    } else {
                        interfaceC0838mJ.H();
                        if (i21 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((i11 & 4) != 0) {
                            rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                            i17 &= -897;
                        } else {
                            rVarI = rVar2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                            i17 &= -57345;
                        } else {
                            x0VarA = x0Var2;
                        }
                        if ((i11 & 32) != 0) {
                            fA = C0761p.f4331a.a();
                            i17 &= -458753;
                        } else {
                            fA = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                            i17 &= -3670017;
                        } else {
                            jL = j13;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                            i17 &= -234881025;
                        } else {
                            jB2 = j12;
                        }
                        interfaceC0838mJ.x();
                        androidx.compose.ui.e eVar1110 = eVar3;
                        i18 = i17;
                        eVar4 = eVar1110;
                        x0Var3 = x0VarA;
                        float f119 = fA;
                        rVar2 = rVarI;
                        j15 = jB;
                        j13 = jL;
                        f11 = f119;
                    }
                    interfaceC0838mJ.B(-723524056);
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        G.L l18 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                        interfaceC0838mJ.u(l18);
                        objC = l18;
                    }
                    interfaceC0838mJ.V();
                    p336xc.N nB9 = ((G.L) objC).b();
                    interfaceC0838mJ.V();
                    androidx.compose.ui.e eVarC9 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                    interfaceC0838m2 = interfaceC0838mJ;
                    boolean z111 = z11;
                    j16 = j15;
                    long j117 = jB2;
                    androidx.compose.ui.e eVar1111 = eVar4;
                    r rVar12 = rVar2;
                    j17 = j13;
                    AbstractC3193n.c(eVarC9, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar12, z111, i18, j117, x0Var3, j17, j16, f11, function2, nB9, oVar)), interfaceC0838m2, 3072, 6);
                    x0Var4 = x0Var3;
                    f12 = f11;
                    j18 = j117;
                    rVar3 = rVar12;
                    z12 = z111;
                    eVar5 = eVar1111;
                }
                interfaceC0869w1M = interfaceC0838m2.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new b(oVar, eVar5, rVar3, z12, x0Var4, f12, j17, j16, j18, function2, i10, i11));
            }
            i16 = 805306368;
            i15 |= i16;
            i17 = i15;
            if (((i17 & 1533916891) ^ 306783378) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar1112 = eVar3;
                    i18 = i17;
                    eVar4 = eVar1112;
                    x0Var3 = x0VarA;
                    float f1110 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f1110;
                } else {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar1113 = eVar3;
                    i18 = i17;
                    eVar4 = eVar1113;
                    x0Var3 = x0VarA;
                    float f1111 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f1111;
                }
                interfaceC0838mJ.B(-723524056);
                interfaceC0838mJ.B(-3687241);
                objC = interfaceC0838mJ.C();
                if (objC == InterfaceC0838m.f5942a.a()) {
                    G.L l19 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                    interfaceC0838mJ.u(l19);
                    objC = l19;
                }
                interfaceC0838mJ.V();
                p336xc.N nB10 = ((G.L) objC).b();
                interfaceC0838mJ.V();
                androidx.compose.ui.e eVarC10 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                interfaceC0838m2 = interfaceC0838mJ;
                boolean z112 = z11;
                j16 = j15;
                long j118 = jB2;
                androidx.compose.ui.e eVar1114 = eVar4;
                r rVar13 = rVar2;
                j17 = j13;
                AbstractC3193n.c(eVarC10, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar13, z112, i18, j118, x0Var3, j17, j16, f11, function2, nB10, oVar)), interfaceC0838m2, 3072, 6);
                x0Var4 = x0Var3;
                f12 = f11;
                j18 = j118;
                rVar3 = rVar13;
                z12 = z112;
                eVar5 = eVar1114;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar1115 = eVar3;
                    i18 = i17;
                    eVar4 = eVar1115;
                    x0Var3 = x0VarA;
                    float f1112 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f1112;
                } else {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar1116 = eVar3;
                    i18 = i17;
                    eVar4 = eVar1116;
                    x0Var3 = x0VarA;
                    float f1113 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f1113;
                }
                interfaceC0838mJ.B(-723524056);
                interfaceC0838mJ.B(-3687241);
                objC = interfaceC0838mJ.C();
                if (objC == InterfaceC0838m.f5942a.a()) {
                    G.L l110 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                    interfaceC0838mJ.u(l110);
                    objC = l110;
                }
                interfaceC0838mJ.V();
                p336xc.N nB11 = ((G.L) objC).b();
                interfaceC0838mJ.V();
                androidx.compose.ui.e eVarC11 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                interfaceC0838m2 = interfaceC0838mJ;
                boolean z113 = z11;
                j16 = j15;
                long j119 = jB2;
                androidx.compose.ui.e eVar1117 = eVar4;
                r rVar14 = rVar2;
                j17 = j13;
                AbstractC3193n.c(eVarC11, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar14, z113, i18, j119, x0Var3, j17, j16, f11, function2, nB11, oVar)), interfaceC0838m2, 3072, 6);
                x0Var4 = x0Var3;
                f12 = f11;
                j18 = j119;
                rVar3 = rVar14;
                z12 = z113;
                eVar5 = eVar1117;
            }
            interfaceC0869w1M = interfaceC0838m2.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new b(oVar, eVar5, rVar3, z12, x0Var4, f12, j17, j16, j18, function2, i10, i11));
        }
        i12 |= 3072;
        z11 = z10;
        if ((57344 & i10) == 0) {
            if ((i11 & 16) == 0) {
                x0Var2 = x0Var;
                if (interfaceC0838mJ.W(x0Var2)) {
                }
                i12 |= i22;
            } else {
                x0Var2 = x0Var;
            }
            i12 |= i22;
        } else {
            x0Var2 = x0Var;
        }
        if ((458752 & i10) == 0) {
            if ((i11 & 32) == 0) {
                f11 = f10;
                if (interfaceC0838mJ.c(f11)) {
                }
                i12 |= i23;
            } else {
                f11 = f10;
            }
            i12 |= i23;
        } else {
            f11 = f10;
        }
        if ((3670016 & i10) == 0) {
            if ((i11 & 64) == 0) {
                j13 = j10;
                if (interfaceC0838mJ.f(j13)) {
                }
                i12 |= i24;
            } else {
                j13 = j10;
            }
            i12 |= i24;
        } else {
            j13 = j10;
        }
        if ((i10 & 29360128) == 0) {
            i15 = i12 | (((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0 || !interfaceC0838mJ.f(j11)) ? 4194304 : 8388608);
        } else {
            i15 = i12;
        }
        if ((i10 & 234881024) == 0) {
            j14 = j12;
            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                i19 = 33554432;
            } else {
                i19 = 33554432;
            }
            i15 |= i19;
        } else {
            j14 = j12;
        }
        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
            if ((1879048192 & i10) == 0) {
                if (interfaceC0838mJ.W(function2)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
            }
            i17 = i15;
            if (((i17 & 1533916891) ^ 306783378) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar1118 = eVar3;
                    i18 = i17;
                    eVar4 = eVar1118;
                    x0Var3 = x0VarA;
                    float f1114 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f1114;
                } else {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar1119 = eVar3;
                    i18 = i17;
                    eVar4 = eVar1119;
                    x0Var3 = x0VarA;
                    float f1115 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f1115;
                }
                interfaceC0838mJ.B(-723524056);
                interfaceC0838mJ.B(-3687241);
                objC = interfaceC0838mJ.C();
                if (objC == InterfaceC0838m.f5942a.a()) {
                    G.L l111 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                    interfaceC0838mJ.u(l111);
                    objC = l111;
                }
                interfaceC0838mJ.V();
                p336xc.N nB12 = ((G.L) objC).b();
                interfaceC0838mJ.V();
                androidx.compose.ui.e eVarC12 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                interfaceC0838m2 = interfaceC0838mJ;
                boolean z114 = z11;
                j16 = j15;
                long j1110 = jB2;
                androidx.compose.ui.e eVar11110 = eVar4;
                r rVar15 = rVar2;
                j17 = j13;
                AbstractC3193n.c(eVarC12, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar15, z114, i18, j1110, x0Var3, j17, j16, f11, function2, nB12, oVar)), interfaceC0838m2, 3072, 6);
                x0Var4 = x0Var3;
                f12 = f11;
                j18 = j1110;
                rVar3 = rVar15;
                z12 = z114;
                eVar5 = eVar11110;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar11111 = eVar3;
                    i18 = i17;
                    eVar4 = eVar11111;
                    x0Var3 = x0VarA;
                    float f1116 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f1116;
                } else {
                    interfaceC0838mJ.H();
                    if (i21 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i11 & 4) != 0) {
                        rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                        i17 &= -897;
                    } else {
                        rVarI = rVar2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                        i17 &= -57345;
                    } else {
                        x0VarA = x0Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fA = C0761p.f4331a.a();
                        i17 &= -458753;
                    } else {
                        fA = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                        i17 &= -3670017;
                    } else {
                        jL = j13;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                        i17 &= -234881025;
                    } else {
                        jB2 = j12;
                    }
                    interfaceC0838mJ.x();
                    androidx.compose.ui.e eVar11112 = eVar3;
                    i18 = i17;
                    eVar4 = eVar11112;
                    x0Var3 = x0VarA;
                    float f1117 = fA;
                    rVar2 = rVarI;
                    j15 = jB;
                    j13 = jL;
                    f11 = f1117;
                }
                interfaceC0838mJ.B(-723524056);
                interfaceC0838mJ.B(-3687241);
                objC = interfaceC0838mJ.C();
                if (objC == InterfaceC0838m.f5942a.a()) {
                    G.L l112 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                    interfaceC0838mJ.u(l112);
                    objC = l112;
                }
                interfaceC0838mJ.V();
                p336xc.N nB13 = ((G.L) objC).b();
                interfaceC0838mJ.V();
                androidx.compose.ui.e eVarC13 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
                interfaceC0838m2 = interfaceC0838mJ;
                boolean z115 = z11;
                j16 = j15;
                long j1111 = jB2;
                androidx.compose.ui.e eVar11113 = eVar4;
                r rVar16 = rVar2;
                j17 = j13;
                AbstractC3193n.c(eVarC13, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar16, z115, i18, j1111, x0Var3, j17, j16, f11, function2, nB13, oVar)), interfaceC0838m2, 3072, 6);
                x0Var4 = x0Var3;
                f12 = f11;
                j18 = j1111;
                rVar3 = rVar16;
                z12 = z115;
                eVar5 = eVar11113;
            }
            interfaceC0869w1M = interfaceC0838m2.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new b(oVar, eVar5, rVar3, z12, x0Var4, f12, j17, j16, j18, function2, i10, i11));
        }
        i16 = 805306368;
        i15 |= i16;
        i17 = i15;
        if (((i17 & 1533916891) ^ 306783378) == 0) {
            if ((i10 & 1) != 0) {
                interfaceC0838mJ.H();
                if (i21 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i11 & 4) != 0) {
                    rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                    i17 &= -897;
                } else {
                    rVarI = rVar2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                    i17 &= -57345;
                } else {
                    x0VarA = x0Var2;
                }
                if ((i11 & 32) != 0) {
                    fA = C0761p.f4331a.a();
                    i17 &= -458753;
                } else {
                    fA = f11;
                }
                if ((i11 & 64) != 0) {
                    jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                    i17 &= -3670017;
                } else {
                    jL = j13;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                    i17 &= -29360129;
                } else {
                    jB = j11;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                    jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                    i17 &= -234881025;
                } else {
                    jB2 = j12;
                }
                interfaceC0838mJ.x();
                androidx.compose.ui.e eVar11114 = eVar3;
                i18 = i17;
                eVar4 = eVar11114;
                x0Var3 = x0VarA;
                float f1118 = fA;
                rVar2 = rVarI;
                j15 = jB;
                j13 = jL;
                f11 = f1118;
            } else {
                interfaceC0838mJ.H();
                if (i21 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i11 & 4) != 0) {
                    rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                    i17 &= -897;
                } else {
                    rVarI = rVar2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                    i17 &= -57345;
                } else {
                    x0VarA = x0Var2;
                }
                if ((i11 & 32) != 0) {
                    fA = C0761p.f4331a.a();
                    i17 &= -458753;
                } else {
                    fA = f11;
                }
                if ((i11 & 64) != 0) {
                    jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                    i17 &= -3670017;
                } else {
                    jL = j13;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                    i17 &= -29360129;
                } else {
                    jB = j11;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                    jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                    i17 &= -234881025;
                } else {
                    jB2 = j12;
                }
                interfaceC0838mJ.x();
                androidx.compose.ui.e eVar11115 = eVar3;
                i18 = i17;
                eVar4 = eVar11115;
                x0Var3 = x0VarA;
                float f1119 = fA;
                rVar2 = rVarI;
                j15 = jB;
                j13 = jL;
                f11 = f1119;
            }
            interfaceC0838mJ.B(-723524056);
            interfaceC0838mJ.B(-3687241);
            objC = interfaceC0838mJ.C();
            if (objC == InterfaceC0838m.f5942a.a()) {
                G.L l113 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                interfaceC0838mJ.u(l113);
                objC = l113;
            }
            interfaceC0838mJ.V();
            p336xc.N nB14 = ((G.L) objC).b();
            interfaceC0838mJ.V();
            androidx.compose.ui.e eVarC14 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
            interfaceC0838m2 = interfaceC0838mJ;
            boolean z116 = z11;
            j16 = j15;
            long j1112 = jB2;
            androidx.compose.ui.e eVar11116 = eVar4;
            r rVar17 = rVar2;
            j17 = j13;
            AbstractC3193n.c(eVarC14, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar17, z116, i18, j1112, x0Var3, j17, j16, f11, function2, nB14, oVar)), interfaceC0838m2, 3072, 6);
            x0Var4 = x0Var3;
            f12 = f11;
            j18 = j1112;
            rVar3 = rVar17;
            z12 = z116;
            eVar5 = eVar11116;
        } else {
            if ((i10 & 1) != 0) {
                interfaceC0838mJ.H();
                if (i21 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i11 & 4) != 0) {
                    rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                    i17 &= -897;
                } else {
                    rVarI = rVar2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                    i17 &= -57345;
                } else {
                    x0VarA = x0Var2;
                }
                if ((i11 & 32) != 0) {
                    fA = C0761p.f4331a.a();
                    i17 &= -458753;
                } else {
                    fA = f11;
                }
                if ((i11 & 64) != 0) {
                    jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                    i17 &= -3670017;
                } else {
                    jL = j13;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                    i17 &= -29360129;
                } else {
                    jB = j11;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                    jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                    i17 &= -234881025;
                } else {
                    jB2 = j12;
                }
                interfaceC0838mJ.x();
                androidx.compose.ui.e eVar11117 = eVar3;
                i18 = i17;
                eVar4 = eVar11117;
                x0Var3 = x0VarA;
                float f11110 = fA;
                rVar2 = rVarI;
                j15 = jB;
                j13 = jL;
                f11 = f11110;
            } else {
                interfaceC0838mJ.H();
                if (i21 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i11 & 4) != 0) {
                    rVarI = i(EnumC0763s.Closed, null, interfaceC0838mJ, 6, 2);
                    i17 &= -897;
                } else {
                    rVarI = rVar2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    x0VarA = G.f3835a.b(interfaceC0838mJ, 0).a();
                    i17 &= -57345;
                } else {
                    x0VarA = x0Var2;
                }
                if ((i11 & 32) != 0) {
                    fA = C0761p.f4331a.a();
                    i17 &= -458753;
                } else {
                    fA = f11;
                }
                if ((i11 & 64) != 0) {
                    jL = G.f3835a.a(interfaceC0838mJ, 0).l();
                    i17 &= -3670017;
                } else {
                    jL = j13;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    jB = AbstractC0751f.b(jL, interfaceC0838mJ, (i17 >> 18) & 14);
                    i17 &= -29360129;
                } else {
                    jB = j11;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                    jB2 = C0761p.f4331a.b(interfaceC0838mJ, 0);
                    i17 &= -234881025;
                } else {
                    jB2 = j12;
                }
                interfaceC0838mJ.x();
                androidx.compose.ui.e eVar11118 = eVar3;
                i18 = i17;
                eVar4 = eVar11118;
                x0Var3 = x0VarA;
                float f11111 = fA;
                rVar2 = rVarI;
                j15 = jB;
                j13 = jL;
                f11 = f11111;
            }
            interfaceC0838mJ.B(-723524056);
            interfaceC0838mJ.B(-3687241);
            objC = interfaceC0838mJ.C();
            if (objC == InterfaceC0838m.f5942a.a()) {
                G.L l114 = new G.L(AbstractC0806b0.g(Qa.j.f13810q, interfaceC0838mJ));
                interfaceC0838mJ.u(l114);
                objC = l114;
            }
            interfaceC0838mJ.V();
            p336xc.N nB15 = ((G.L) objC).b();
            interfaceC0838mJ.V();
            androidx.compose.ui.e eVarC15 = androidx.compose.foundation.layout.m.c(eVar4, 0.0f, 1, null);
            interfaceC0838m2 = interfaceC0838mJ;
            boolean z117 = z11;
            j16 = j15;
            long j1113 = jB2;
            androidx.compose.ui.e eVar11119 = eVar4;
            r rVar18 = rVar2;
            j17 = j13;
            AbstractC3193n.c(eVarC15, null, false, O.g.b(interfaceC0838m2, -819899029, true, new a(rVar18, z117, i18, j1113, x0Var3, j17, j16, f11, function2, nB15, oVar)), interfaceC0838m2, 3072, 6);
            x0Var4 = x0Var3;
            f12 = f11;
            j18 = j1113;
            rVar3 = rVar18;
            z12 = z117;
            eVar5 = eVar11119;
        }
        interfaceC0869w1M = interfaceC0838m2.m();
        if (interfaceC0869w1M == null) {
            return;
        }
        interfaceC0869w1M.a(new b(oVar, eVar5, rVar3, z12, x0Var4, f12, j17, j16, j18, function2, i10, i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(boolean z10, p012ab.a aVar, p012ab.a aVar2, long j10, InterfaceC0838m interfaceC0838m, int i10) {
        int i11;
        androidx.compose.ui.e eVarB;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(1010553773);
        if ((i10 & 14) == 0) {
            i11 = (interfaceC0838mJ.a(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= interfaceC0838mJ.W(aVar) ? 32 : 16;
        }
        if ((i10 & 896) == 0) {
            i11 |= interfaceC0838mJ.W(aVar2) ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER : IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        if ((i10 & 7168) == 0) {
            i11 |= interfaceC0838mJ.f(j10) ? 2048 : IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        }
        if (((i11 & 5851) ^ 1170) == 0 && interfaceC0838mJ.k()) {
            interfaceC0838mJ.M();
        } else {
            String strA = U.a(T.f4028a.a(), interfaceC0838mJ, 0);
            if (z10) {
                interfaceC0838mJ.B(1010553963);
                androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.f21722a;
                interfaceC0838mJ.B(-3686930);
                boolean zW = interfaceC0838mJ.W(aVar);
                Object objC = interfaceC0838mJ.C();
                if (zW || objC == InterfaceC0838m.f5942a.a()) {
                    objC = new e(aVar, null);
                    interfaceC0838mJ.u(objC);
                }
                interfaceC0838mJ.V();
                androidx.compose.ui.e eVarC = aVar3.c(new SuspendPointerInputElement(aVar, null, null, new i0.O.a((Function2) objC), 6, null));
                interfaceC0838mJ.B(-3686552);
                boolean zW2 = interfaceC0838mJ.W(strA) | interfaceC0838mJ.W(aVar);
                Object objC2 = interfaceC0838mJ.C();
                if (zW2 || objC2 == InterfaceC0838m.f5942a.a()) {
                    objC2 = new f(strA, aVar);
                    interfaceC0838mJ.u(objC2);
                }
                interfaceC0838mJ.V();
                eVarB = p296v0.r.b(eVarC, true, (Function1) objC2);
                interfaceC0838mJ.V();
            } else {
                interfaceC0838mJ.B(1010554221);
                interfaceC0838mJ.V();
                eVarB = androidx.compose.ui.e.f21722a;
            }
            androidx.compose.ui.e eVarC2 = androidx.compose.foundation.layout.m.c(androidx.compose.ui.e.f21722a, 0.0f, 1, null).c(eVarB);
            p001a0.Z zG = p001a0.Z.g(j10);
            interfaceC0838mJ.B(-3686552);
            boolean zW3 = interfaceC0838mJ.W(zG) | interfaceC0838mJ.W(aVar2);
            Object objC3 = interfaceC0838mJ.C();
            if (zW3 || objC3 == InterfaceC0838m.f5942a.a()) {
                objC3 = new c(j10, aVar2);
                interfaceC0838mJ.u(objC3);
            }
            interfaceC0838mJ.V();
            p281u.e.b(eVarC2, (Function1) objC3, interfaceC0838mJ, 0);
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M == null) {
            return;
        }
        interfaceC0869w1M.a(new d(z10, aVar, aVar2, j10, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(float f10, float f11, float f12) {
        return p111hb.g.l((f12 - f10) / (f11 - f10), 0.0f, 1.0f);
    }

    public static final r i(EnumC0763s enumC0763s, Function1 function1, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        p026bb.n.g(enumC0763s, "initialValue");
        interfaceC0838m.B(-1540949640);
        if ((i11 & 2) != 0) {
            function1 = g.f4392r;
        }
        r rVar = (r) P.b.d(new Object[0], r.f4395b.a(function1), null, new h(enumC0763s, function1), interfaceC0838m, 72, 4);
        interfaceC0838m.V();
        return rVar;
    }
}
