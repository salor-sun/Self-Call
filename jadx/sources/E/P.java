package E;

import G.AbstractC0806b0;
import G.AbstractC0823h;
import G.C0875y1;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.Y0;
import G.c2;
import G.g2;
import Na.AbstractC1199u;
import androidx.compose.ui.platform.AbstractC1716q0;
import androidx.compose.ui.platform.InterfaceC1699i;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p198o0.InterfaceC2696g;
import p253s.AbstractC2954c;
import p253s.AbstractC2961j;
import p253s.AbstractC2975y;
import p253s.C2953b;
import p253s.InterfaceC2960i;
import p296v0.C3037d;
import p337y.AbstractC3185f;
import p337y.C3190k;

/* JADX INFO: loaded from: classes.dex */
public abstract class P {

    static final class a extends p026bb.p implements p012ab.o {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ List f3938r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ A f3939s;

        /* JADX INFO: renamed from: E.P$a$a, reason: collision with other inner class name */
        static final class C0039a extends p026bb.p implements Function1 {

            /* JADX INFO: renamed from: E.P$a$a$a, reason: collision with other inner class name */
            static final class C0040a extends p026bb.p implements p012ab.a {
                C0040a(N n10) {
                    super(0);
                }

                public final boolean a() {
                    throw null;
                }

                @Override // p012ab.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    return Boolean.valueOf(a());
                }
            }

            C0039a(N n10) {
                super(1);
            }

            public final void a(p296v0.C c10) {
                p026bb.n.g(c10, "$this$semantics");
                p296v0.A.o(c10, C3037d.f44390b.b());
                p296v0.A.e(c10, null, new C0040a(null), 1, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((p296v0.C) obj);
                return Ma.D.f10906a;
            }
        }

        static final class b extends p026bb.p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ A f3940r;

            /* JADX INFO: renamed from: E.P$a$b$a, reason: collision with other inner class name */
            static final class C0041a extends p026bb.p implements Function1 {
                C0041a(N n10) {
                    super(1);
                }

                public final boolean a(C0770z c0770z) {
                    p026bb.n.g(c0770z, "it");
                    return p026bb.n.c(c0770z.c(), null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object c(Object obj) {
                    return Boolean.valueOf(a((C0770z) obj));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(N n10, A a10) {
                super(0);
                this.f3940r = a10;
            }

            public final void a() {
                if (p026bb.n.c(null, this.f3940r.a())) {
                    return;
                }
                AbstractC1199u.I(this.f3940r.b(), new C0041a(null));
                Y0 y0C = this.f3940r.c();
                if (y0C == null) {
                    return;
                }
                y0C.invalidate();
            }

            @Override // p012ab.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(N n10, N n11, List list, A a10) {
            super(3);
            this.f3938r = list;
            this.f3939s = a10;
        }

        public final void a(Function2 function2, InterfaceC0838m interfaceC0838m, int i10) {
            int i11;
            p026bb.n.g(function2, "children");
            if ((i10 & 14) == 0) {
                i11 = i10 | (interfaceC0838m.W(function2) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (((i11 & 91) ^ 18) == 0 && interfaceC0838m.k()) {
                interfaceC0838m.M();
                return;
            }
            boolean zC = p026bb.n.c(null, null);
            int i12 = zC ? 150 : 75;
            int i13 = (!zC || AbstractC1199u.g0(this.f3938r).size() == 1) ? 0 : 75;
            c2 c2VarF = P.f(AbstractC2961j.c(i12, i13, AbstractC2975y.d()), zC, new b(null, this.f3939s), interfaceC0838m, 0, 0);
            c2 c2VarG = P.g(AbstractC2961j.c(i12, i13, AbstractC2975y.c()), zC, interfaceC0838m, 0);
            androidx.compose.ui.e eVarC = p296v0.r.c(androidx.compose.ui.graphics.e.e(androidx.compose.ui.e.f21722a, ((Number) c2VarG.getValue()).floatValue(), ((Number) c2VarG.getValue()).floatValue(), ((Number) c2VarF.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, 8184, null), false, new C0039a(null), 1, null);
            interfaceC0838m.B(-1990474327);
            p170m0.s sVarK = AbstractC3185f.k(T.d.f16442a.n(), false, interfaceC0838m, 0);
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
            g2.b(interfaceC0838mA, sVarK, aVar.e());
            g2.b(interfaceC0838mA, dVar, aVar.c());
            g2.b(interfaceC0838mA, tVar, aVar.d());
            interfaceC0838m.d();
            oVarA.r(C0875y1.a(C0875y1.b(interfaceC0838m)), interfaceC0838m, 0);
            interfaceC0838m.B(2058660585);
            interfaceC0838m.B(-1253629305);
            C3190k c3190k = C3190k.f45465a;
            interfaceC0838m.B(1863798444);
            function2.w(interfaceC0838m, Integer.valueOf(i11 & 14));
            interfaceC0838m.V();
            interfaceC0838m.V();
            interfaceC0838m.V();
            interfaceC0838m.w();
            interfaceC0838m.V();
            interfaceC0838m.V();
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
            return Ma.D.f10906a;
        }
    }

    static final class b extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p012ab.o f3941r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f3942s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p012ab.o oVar, N n10, int i10) {
            super(2);
            this.f3941r = oVar;
            this.f3942s = i10;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (((i10 & 11) ^ 2) == 0 && interfaceC0838m.k()) {
                interfaceC0838m.M();
                return;
            }
            p012ab.o oVar = this.f3941r;
            p026bb.n.d(null);
            oVar.r(null, interfaceC0838m, Integer.valueOf((this.f3942s >> 3) & 112));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    static final class c extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f3943r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p012ab.o f3944s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f3945t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f3946u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(N n10, androidx.compose.ui.e eVar, p012ab.o oVar, int i10, int i11) {
            super(2);
            this.f3943r = eVar;
            this.f3944s = oVar;
            this.f3945t = i10;
            this.f3946u = i11;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            P.a(null, this.f3943r, this.f3944s, interfaceC0838m, this.f3945t | 1, this.f3946u);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    static final class d extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f3947u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ InterfaceC1699i f3948v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(N n10, InterfaceC1699i interfaceC1699i, Qa.e eVar) {
            super(2, eVar);
            this.f3948v = interfaceC1699i;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new d(null, this.f3948v, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            int i10 = this.f3947u;
            if (i10 == 0) {
                Ma.r.b(obj);
                return Ma.D.f10906a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((d) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    static final class e extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Q f3949r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f3950s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ p012ab.o f3951t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f3952u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f3953v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Q q10, androidx.compose.ui.e eVar, p012ab.o oVar, int i10, int i11) {
            super(2);
            this.f3949r = q10;
            this.f3950s = eVar;
            this.f3951t = oVar;
            this.f3952u = i10;
            this.f3953v = i11;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            P.b(this.f3949r, this.f3950s, this.f3951t, interfaceC0838m, this.f3952u | 1, this.f3953v);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    static final class g extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f3955u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C2953b f3956v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f3957w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ InterfaceC2960i f3958x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p012ab.a f3959y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(C2953b c2953b, boolean z10, InterfaceC2960i interfaceC2960i, p012ab.a aVar, Qa.e eVar) {
            super(2, eVar);
            this.f3956v = c2953b;
            this.f3957w = z10;
            this.f3958x = interfaceC2960i;
            this.f3959y = aVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new g(this.f3956v, this.f3957w, this.f3958x, this.f3959y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            g gVar;
            Object objE = Ra.b.e();
            int i10 = this.f3955u;
            if (i10 == 0) {
                Ma.r.b(obj);
                C2953b c2953b = this.f3956v;
                Float fB = Sa.b.b(this.f3957w ? 1.0f : 0.0f);
                InterfaceC2960i interfaceC2960i = this.f3958x;
                this.f3955u = 1;
                gVar = this;
                if (C2953b.f(c2953b, fB, interfaceC2960i, null, null, gVar, 12, null) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                gVar = this;
            }
            gVar.f3959y.invoke();
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((g) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    static final class h extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f3960u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C2953b f3961v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f3962w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ InterfaceC2960i f3963x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(C2953b c2953b, boolean z10, InterfaceC2960i interfaceC2960i, Qa.e eVar) {
            super(2, eVar);
            this.f3961v = c2953b;
            this.f3962w = z10;
            this.f3963x = interfaceC2960i;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new h(this.f3961v, this.f3962w, this.f3963x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f3960u;
            if (i10 == 0) {
                Ma.r.b(obj);
                C2953b c2953b = this.f3961v;
                Float fB = Sa.b.b(this.f3962w ? 1.0f : 0.8f);
                InterfaceC2960i interfaceC2960i = this.f3963x;
                this.f3960u = 1;
                if (C2953b.f(c2953b, fB, interfaceC2960i, null, null, this, 12, null) == objE) {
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
            return ((h) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8 A[LOOP:0: B:49:0x00b2->B:51:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ef A[LOOP:1: B:56:0x00e9->B:58:0x00ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0146  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:65:0x0156  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ae A[LOOP:2: B:68:0x01ae->B:71:0x01e2, LOOP_START, PHI: r10
      0x01ae: PHI (r10v1 int) = (r10v0 int), (r10v5 int) binds: [B:67:0x01ac, B:71:0x01e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e2 A[LOOP:2: B:68:0x01ae->B:71:0x01e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x01fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e4 A[EDGE_INSN: B:80:0x01e4->B:72:0x01e4 BREAK  A[LOOP:2: B:68:0x01ae->B:71:0x01e2], SYNTHETIC] */
    public static final void a(N n10, androidx.compose.ui.e eVar, p012ab.o oVar, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        int i12;
        androidx.compose.ui.e eVar2;
        int i13;
        androidx.compose.ui.e eVar3;
        Object objC;
        A a10;
        int i14;
        p012ab.a aVarA;
        List listB;
        int size;
        androidx.compose.ui.e eVar4;
        int i15;
        ArrayList arrayList;
        Iterator it;
        List listW0;
        List listB2;
        Iterator it2;
        InterfaceC0869w1 interfaceC0869w1M;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-1656515806);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 14) == 0) {
            i12 = (interfaceC0838mJ.W(n10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 112) == 0) {
                eVar2 = eVar;
                i12 |= interfaceC0838mJ.W(eVar2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 896) == 0) {
                if (interfaceC0838mJ.W(oVar)) {
                    i13 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                } else {
                    i13 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                }
                i12 |= i13;
            }
            if (((i12 & 731) ^ 146) == 0 || !interfaceC0838mJ.k()) {
                if (i16 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                interfaceC0838mJ.B(-3687241);
                objC = interfaceC0838mJ.C();
                if (objC == InterfaceC0838m.f5942a.a()) {
                    objC = new A();
                    interfaceC0838mJ.u(objC);
                }
                interfaceC0838mJ.V();
                a10 = (A) objC;
                if (!p026bb.n.c(n10, a10.a())) {
                    a10.d(n10);
                    List listB3 = a10.b();
                    arrayList = new ArrayList(AbstractC1199u.w(listB3, 10));
                    it = listB3.iterator();
                    while (it.hasNext()) {
                        android.support.v4.media.session.b.a(((C0770z) it.next()).c());
                        arrayList.add(null);
                    }
                    listW0 = AbstractC1199u.W0(arrayList);
                    if (!listW0.contains(n10)) {
                        listW0.add(n10);
                    }
                    a10.b().clear();
                    List listG0 = AbstractC1199u.g0(listW0);
                    listB2 = a10.b();
                    it2 = listG0.iterator();
                    while (it2.hasNext()) {
                        android.support.v4.media.session.b.a(it2.next());
                        listB2.add(new C0770z(null, O.g.c(-985541570, true, new a(null, n10, listW0, a10))));
                    }
                }
                interfaceC0838mJ.B(-1990474327);
                i14 = 0;
                p170m0.s sVarK = AbstractC3185f.k(T.d.f16442a.n(), false, interfaceC0838mJ, 0);
                interfaceC0838mJ.B(1376089335);
                K0.d dVar = (K0.d) interfaceC0838mJ.R(AbstractC1716q0.d());
                K0.t tVar = (K0.t) interfaceC0838mJ.R(AbstractC1716q0.h());
                InterfaceC2696g.a aVar = InterfaceC2696g.f40281k;
                aVarA = aVar.a();
                p012ab.o oVarA = p170m0.n.a(eVar3);
                if (interfaceC0838mJ.l() == null) {
                    AbstractC0823h.d();
                }
                interfaceC0838mJ.J();
                if (interfaceC0838mJ.g()) {
                    interfaceC0838mJ.b(aVarA);
                } else {
                    interfaceC0838mJ.t();
                }
                interfaceC0838mJ.K();
                InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838mJ);
                g2.b(interfaceC0838mA, sVarK, aVar.e());
                g2.b(interfaceC0838mA, dVar, aVar.c());
                g2.b(interfaceC0838mA, tVar, aVar.d());
                interfaceC0838mJ.d();
                oVarA.r(C0875y1.a(C0875y1.b(interfaceC0838mJ)), interfaceC0838mJ, 0);
                interfaceC0838mJ.B(2058660585);
                interfaceC0838mJ.B(-1253629305);
                C3190k c3190k = C3190k.f45465a;
                interfaceC0838mJ.B(-1050268607);
                a10.e(AbstractC0823h.c(interfaceC0838mJ, 0));
                listB = a10.b();
                size = listB.size() - 1;
                if (size >= 0) {
                    while (true) {
                        i15 = i14 + 1;
                        C0770z c0770z = (C0770z) listB.get(i14);
                        android.support.v4.media.session.b.a(c0770z.a());
                        p012ab.o oVarB = c0770z.b();
                        interfaceC0838mJ.I(-208579897, null);
                        oVarB.r(O.g.b(interfaceC0838mJ, -819901460, true, new b(oVar, null, i12)), interfaceC0838mJ, 6);
                        interfaceC0838mJ.U();
                        if (i15 > size) {
                            break;
                        } else {
                            i14 = i15;
                        }
                    }
                }
                interfaceC0838mJ.V();
                interfaceC0838mJ.V();
                interfaceC0838mJ.V();
                interfaceC0838mJ.w();
                interfaceC0838mJ.V();
                interfaceC0838mJ.V();
                eVar4 = eVar3;
            } else {
                interfaceC0838mJ.M();
                eVar4 = eVar2;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new c(n10, eVar4, oVar, i10, i11));
        }
        i12 |= 48;
        eVar2 = eVar;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 896) == 0) {
            if (interfaceC0838mJ.W(oVar)) {
                i13 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            } else {
                i13 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            }
            i12 |= i13;
        }
        if (((i12 & 731) ^ 146) == 0) {
            if (i16 != 0) {
                eVar3 = androidx.compose.ui.e.f21722a;
            } else {
                eVar3 = eVar2;
            }
            interfaceC0838mJ.B(-3687241);
            objC = interfaceC0838mJ.C();
            if (objC == InterfaceC0838m.f5942a.a()) {
                objC = new A();
                interfaceC0838mJ.u(objC);
            }
            interfaceC0838mJ.V();
            a10 = (A) objC;
            if (!p026bb.n.c(n10, a10.a())) {
                a10.d(n10);
                List listB4 = a10.b();
                arrayList = new ArrayList(AbstractC1199u.w(listB4, 10));
                it = listB4.iterator();
                while (it.hasNext()) {
                    android.support.v4.media.session.b.a(((C0770z) it.next()).c());
                    arrayList.add(null);
                }
                listW0 = AbstractC1199u.W0(arrayList);
                if (!listW0.contains(n10)) {
                    listW0.add(n10);
                }
                a10.b().clear();
                List listG1 = AbstractC1199u.g0(listW0);
                listB2 = a10.b();
                it2 = listG1.iterator();
                while (it2.hasNext()) {
                    android.support.v4.media.session.b.a(it2.next());
                    listB2.add(new C0770z(null, O.g.c(-985541570, true, new a(null, n10, listW0, a10))));
                }
            }
            interfaceC0838mJ.B(-1990474327);
            i14 = 0;
            p170m0.s sVarK2 = AbstractC3185f.k(T.d.f16442a.n(), false, interfaceC0838mJ, 0);
            interfaceC0838mJ.B(1376089335);
            K0.d dVar2 = (K0.d) interfaceC0838mJ.R(AbstractC1716q0.d());
            K0.t tVar2 = (K0.t) interfaceC0838mJ.R(AbstractC1716q0.h());
            InterfaceC2696g.a aVar2 = InterfaceC2696g.f40281k;
            aVarA = aVar2.a();
            p012ab.o oVarA2 = p170m0.n.a(eVar3);
            if (interfaceC0838mJ.l() == null) {
                AbstractC0823h.d();
            }
            interfaceC0838mJ.J();
            if (interfaceC0838mJ.g()) {
                interfaceC0838mJ.b(aVarA);
            } else {
                interfaceC0838mJ.t();
            }
            interfaceC0838mJ.K();
            InterfaceC0838m interfaceC0838mA2 = g2.a(interfaceC0838mJ);
            g2.b(interfaceC0838mA2, sVarK2, aVar2.e());
            g2.b(interfaceC0838mA2, dVar2, aVar2.c());
            g2.b(interfaceC0838mA2, tVar2, aVar2.d());
            interfaceC0838mJ.d();
            oVarA2.r(C0875y1.a(C0875y1.b(interfaceC0838mJ)), interfaceC0838mJ, 0);
            interfaceC0838mJ.B(2058660585);
            interfaceC0838mJ.B(-1253629305);
            C3190k c3190k2 = C3190k.f45465a;
            interfaceC0838mJ.B(-1050268607);
            a10.e(AbstractC0823h.c(interfaceC0838mJ, 0));
            listB = a10.b();
            size = listB.size() - 1;
            if (size >= 0) {
                while (true) {
                    i15 = i14 + 1;
                    C0770z c0770z2 = (C0770z) listB.get(i14);
                    android.support.v4.media.session.b.a(c0770z2.a());
                    p012ab.o oVarB2 = c0770z2.b();
                    interfaceC0838mJ.I(-208579897, null);
                    oVarB2.r(O.g.b(interfaceC0838mJ, -819901460, true, new b(oVar, null, i12)), interfaceC0838mJ, 6);
                    interfaceC0838mJ.U();
                    if (i15 > size) {
                        break;
                        break;
                    }
                    i14 = i15;
                }
            }
            interfaceC0838mJ.V();
            interfaceC0838mJ.V();
            interfaceC0838mJ.V();
            interfaceC0838mJ.w();
            interfaceC0838mJ.V();
            interfaceC0838mJ.V();
            eVar4 = eVar3;
        } else {
            if (i16 != 0) {
                eVar3 = androidx.compose.ui.e.f21722a;
            } else {
                eVar3 = eVar2;
            }
            interfaceC0838mJ.B(-3687241);
            objC = interfaceC0838mJ.C();
            if (objC == InterfaceC0838m.f5942a.a()) {
                objC = new A();
                interfaceC0838mJ.u(objC);
            }
            interfaceC0838mJ.V();
            a10 = (A) objC;
            if (!p026bb.n.c(n10, a10.a())) {
                a10.d(n10);
                List listB5 = a10.b();
                arrayList = new ArrayList(AbstractC1199u.w(listB5, 10));
                it = listB5.iterator();
                while (it.hasNext()) {
                    android.support.v4.media.session.b.a(((C0770z) it.next()).c());
                    arrayList.add(null);
                }
                listW0 = AbstractC1199u.W0(arrayList);
                if (!listW0.contains(n10)) {
                    listW0.add(n10);
                }
                a10.b().clear();
                List listG2 = AbstractC1199u.g0(listW0);
                listB2 = a10.b();
                it2 = listG2.iterator();
                while (it2.hasNext()) {
                    android.support.v4.media.session.b.a(it2.next());
                    listB2.add(new C0770z(null, O.g.c(-985541570, true, new a(null, n10, listW0, a10))));
                }
            }
            interfaceC0838mJ.B(-1990474327);
            i14 = 0;
            p170m0.s sVarK3 = AbstractC3185f.k(T.d.f16442a.n(), false, interfaceC0838mJ, 0);
            interfaceC0838mJ.B(1376089335);
            K0.d dVar3 = (K0.d) interfaceC0838mJ.R(AbstractC1716q0.d());
            K0.t tVar3 = (K0.t) interfaceC0838mJ.R(AbstractC1716q0.h());
            InterfaceC2696g.a aVar3 = InterfaceC2696g.f40281k;
            aVarA = aVar3.a();
            p012ab.o oVarA3 = p170m0.n.a(eVar3);
            if (interfaceC0838mJ.l() == null) {
                AbstractC0823h.d();
            }
            interfaceC0838mJ.J();
            if (interfaceC0838mJ.g()) {
                interfaceC0838mJ.b(aVarA);
            } else {
                interfaceC0838mJ.t();
            }
            interfaceC0838mJ.K();
            InterfaceC0838m interfaceC0838mA3 = g2.a(interfaceC0838mJ);
            g2.b(interfaceC0838mA3, sVarK3, aVar3.e());
            g2.b(interfaceC0838mA3, dVar3, aVar3.c());
            g2.b(interfaceC0838mA3, tVar3, aVar3.d());
            interfaceC0838mJ.d();
            oVarA3.r(C0875y1.a(C0875y1.b(interfaceC0838mJ)), interfaceC0838mJ, 0);
            interfaceC0838mJ.B(2058660585);
            interfaceC0838mJ.B(-1253629305);
            C3190k c3190k3 = C3190k.f45465a;
            interfaceC0838mJ.B(-1050268607);
            a10.e(AbstractC0823h.c(interfaceC0838mJ, 0));
            listB = a10.b();
            size = listB.size() - 1;
            if (size >= 0) {
                while (true) {
                    i15 = i14 + 1;
                    C0770z c0770z3 = (C0770z) listB.get(i14);
                    android.support.v4.media.session.b.a(c0770z3.a());
                    p012ab.o oVarB3 = c0770z3.b();
                    interfaceC0838mJ.I(-208579897, null);
                    oVarB3.r(O.g.b(interfaceC0838mJ, -819901460, true, new b(oVar, null, i12)), interfaceC0838mJ, 6);
                    interfaceC0838mJ.U();
                    if (i15 > size) {
                        break;
                        break;
                    }
                    i14 = i15;
                }
            }
            interfaceC0838mJ.V();
            interfaceC0838mJ.V();
            interfaceC0838mJ.V();
            interfaceC0838mJ.w();
            interfaceC0838mJ.V();
            interfaceC0838mJ.V();
            eVar4 = eVar3;
        }
        interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M == null) {
            return;
        }
        interfaceC0869w1M.a(new c(n10, eVar4, oVar, i10, i11));
    }

    public static final void b(Q q10, androidx.compose.ui.e eVar, p012ab.o oVar, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        int i12;
        androidx.compose.ui.e eVar2;
        p012ab.o oVar2;
        p026bb.n.g(q10, "hostState");
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(1627730774);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 14) == 0) {
            i12 = (interfaceC0838mJ.W(q10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 112) == 0) {
            i12 |= interfaceC0838mJ.W(eVar) ? 32 : 16;
        }
        if ((i10 & 896) == 0) {
            i12 |= ((i11 & 4) == 0 && interfaceC0838mJ.W(oVar)) ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER : IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        if (((i12 & 731) ^ 146) == 0 && interfaceC0838mJ.k()) {
            interfaceC0838mJ.M();
            oVar2 = oVar;
            eVar2 = eVar;
        } else {
            if ((i10 & 1) == 0 || interfaceC0838mJ.O()) {
                interfaceC0838mJ.H();
                if (i13 != 0) {
                    eVar = androidx.compose.ui.e.f21722a;
                }
                if ((i11 & 4) != 0) {
                    oVar = C0753h.f4292a.a();
                    i12 &= -897;
                }
                interfaceC0838mJ.x();
            } else {
                interfaceC0838mJ.i();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            }
            androidx.compose.ui.e eVar3 = eVar;
            p012ab.o oVar3 = oVar;
            q10.a();
            AbstractC0806b0.d(null, new d(null, (InterfaceC1699i) interfaceC0838mJ.R(AbstractC1716q0.c()), null), interfaceC0838mJ, 0);
            q10.a();
            a(null, eVar3, oVar3, interfaceC0838mJ, i12 & 1008, 0);
            eVar2 = eVar3;
            oVar2 = oVar3;
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M == null) {
            return;
        }
        interfaceC0869w1M.a(new e(q10, eVar2, oVar2, i10, i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c2 f(InterfaceC2960i interfaceC2960i, boolean z10, p012ab.a aVar, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        interfaceC0838m.B(-731820156);
        if ((i11 & 4) != 0) {
            aVar = f.f3954r;
        }
        p012ab.a aVar2 = aVar;
        interfaceC0838m.B(-3687241);
        Object objC = interfaceC0838m.C();
        if (objC == InterfaceC0838m.f5942a.a()) {
            objC = AbstractC2954c.b(!z10 ? 1.0f : 0.0f, 0.0f, 2, null);
            interfaceC0838m.u(objC);
        }
        interfaceC0838m.V();
        C2953b c2953b = (C2953b) objC;
        AbstractC0806b0.d(Boolean.valueOf(z10), new g(c2953b, z10, interfaceC2960i, aVar2, null), interfaceC0838m, (i10 >> 3) & 14);
        c2 c2VarG = c2953b.g();
        interfaceC0838m.V();
        return c2VarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c2 g(InterfaceC2960i interfaceC2960i, boolean z10, InterfaceC0838m interfaceC0838m, int i10) {
        interfaceC0838m.B(-684820976);
        interfaceC0838m.B(-3687241);
        Object objC = interfaceC0838m.C();
        if (objC == InterfaceC0838m.f5942a.a()) {
            objC = AbstractC2954c.b(!z10 ? 1.0f : 0.8f, 0.0f, 2, null);
            interfaceC0838m.u(objC);
        }
        interfaceC0838m.V();
        C2953b c2953b = (C2953b) objC;
        AbstractC0806b0.d(Boolean.valueOf(z10), new h(c2953b, z10, interfaceC2960i, null), interfaceC0838m, (i10 >> 3) & 14);
        c2 c2VarG = c2953b.g();
        interfaceC0838m.V();
        return c2VarG;
    }

    static final class f extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final f f3954r = new f();

        f() {
            super(0);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }

        public final void a() {
        }
    }
}
