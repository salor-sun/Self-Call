package E;

import G.AbstractC0823h;
import G.C0875y1;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.X0;
import G.g2;
import androidx.compose.ui.platform.AbstractC1716q0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function2;
import p001a0.x0;
import p198o0.InterfaceC2696g;
import p296v0.C3040g;
import p337y.AbstractC3185f;
import p337y.C3181b;
import p337y.C3190k;

/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f3799a = K0.h.j(56);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f3800b = K0.h.j(48);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f3801c = K0.h.j(12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f3802d = K0.h.j(20);

    static final class a extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2 f3803r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2 f3804s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f3805t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, Function2 function3, int i10) {
            super(2);
            this.f3803r = function2;
            this.f3804s = function3;
            this.f3805t = i10;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (((i10 & 11) ^ 2) == 0 && interfaceC0838m.k()) {
                interfaceC0838m.M();
                return;
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.f21722a;
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.layout.h.j(aVar, E.f3802d, 0.0f, E.f3802d, 0.0f, 10, null);
            T.d.a aVar2 = T.d.f16442a;
            T.d dVarD = aVar2.d();
            Function2 function2 = this.f3803r;
            Function2 function3 = this.f3804s;
            int i11 = this.f3805t;
            interfaceC0838m.B(-1990474327);
            p170m0.s sVarK = AbstractC3185f.k(dVarD, false, interfaceC0838m, 0);
            interfaceC0838m.B(1376089335);
            K0.d dVar = (K0.d) interfaceC0838m.R(AbstractC1716q0.d());
            K0.t tVar = (K0.t) interfaceC0838m.R(AbstractC1716q0.h());
            InterfaceC2696g.a aVar3 = InterfaceC2696g.f40281k;
            p012ab.a aVarA = aVar3.a();
            p012ab.o oVarA = p170m0.n.a(eVarJ);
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
            interfaceC0838m.B(-1435223726);
            if (function2 == null) {
                interfaceC0838m.B(-1435223708);
                function3.w(interfaceC0838m, Integer.valueOf(i11 & 14));
                interfaceC0838m.V();
            } else {
                interfaceC0838m.B(-1435223664);
                T.d.c cVarH = aVar2.h();
                interfaceC0838m.B(-1989997546);
                p170m0.s sVarB = p337y.J.b(C3181b.f45431a.b(), cVarH, interfaceC0838m, 0);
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
                g2.b(interfaceC0838mA2, sVarB, aVar3.e());
                g2.b(interfaceC0838mA2, dVar2, aVar3.c());
                g2.b(interfaceC0838mA2, tVar2, aVar3.d());
                interfaceC0838m.d();
                oVarA2.r(C0875y1.a(C0875y1.b(interfaceC0838m)), interfaceC0838m, 0);
                interfaceC0838m.B(2058660585);
                interfaceC0838m.B(-326682743);
                p337y.N n10 = p337y.N.f45419a;
                interfaceC0838m.B(586134669);
                function2.w(interfaceC0838m, Integer.valueOf((i11 >> 9) & 14));
                p337y.O.a(androidx.compose.foundation.layout.m.h(aVar, E.f3801c), interfaceC0838m, 6);
                function3.w(interfaceC0838m, Integer.valueOf(i11 & 14));
                interfaceC0838m.V();
                interfaceC0838m.V();
                interfaceC0838m.V();
                interfaceC0838m.w();
                interfaceC0838m.V();
                interfaceC0838m.V();
                interfaceC0838m.V();
            }
            interfaceC0838m.V();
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

    static final class b extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ int f3806A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ int f3807B;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2 f3808r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p012ab.a f3809s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f3810t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function2 f3811u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.k f3812v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ x0 f3813w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f3814x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ long f3815y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ D f3816z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function2 function2, p012ab.a aVar, androidx.compose.ui.e eVar, Function2 function3, p309w.k kVar, x0 x0Var, long j10, long j11, D d10, int i10, int i11) {
            super(2);
            this.f3808r = function2;
            this.f3809s = aVar;
            this.f3810t = eVar;
            this.f3811u = function3;
            this.f3812v = kVar;
            this.f3813w = x0Var;
            this.f3814x = j10;
            this.f3815y = j11;
            this.f3816z = d10;
            this.f3806A = i10;
            this.f3807B = i11;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            E.a(this.f3808r, this.f3809s, this.f3810t, this.f3811u, this.f3812v, this.f3813w, this.f3814x, this.f3815y, this.f3816z, interfaceC0838m, this.f3806A | 1, this.f3807B);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    static final class c extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f3817r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2 f3818s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f3819t;

        static final class a extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Function2 f3820r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ int f3821s;

            /* JADX INFO: renamed from: E.E$c$a$a, reason: collision with other inner class name */
            static final class C0036a extends p026bb.p implements Function2 {

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ Function2 f3822r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ int f3823s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0036a(Function2 function2, int i10) {
                    super(2);
                    this.f3822r = function2;
                    this.f3823s = i10;
                }

                public final void a(InterfaceC0838m interfaceC0838m, int i10) {
                    if (((i10 & 11) ^ 2) == 0 && interfaceC0838m.k()) {
                        interfaceC0838m.M();
                        return;
                    }
                    androidx.compose.ui.e eVarA = androidx.compose.foundation.layout.m.a(androidx.compose.ui.e.f21722a, E.f3799a, E.f3799a);
                    T.d dVarD = T.d.f16442a.d();
                    Function2 function2 = this.f3822r;
                    int i11 = this.f3823s;
                    interfaceC0838m.B(-1990474327);
                    p170m0.s sVarK = AbstractC3185f.k(dVarD, false, interfaceC0838m, 0);
                    interfaceC0838m.B(1376089335);
                    K0.d dVar = (K0.d) interfaceC0838m.R(AbstractC1716q0.d());
                    K0.t tVar = (K0.t) interfaceC0838m.R(AbstractC1716q0.h());
                    InterfaceC2696g.a aVar = InterfaceC2696g.f40281k;
                    p012ab.a aVarA = aVar.a();
                    p012ab.o oVarA = p170m0.n.a(eVarA);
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
                    interfaceC0838m.B(638020661);
                    function2.w(interfaceC0838m, Integer.valueOf((i11 >> 21) & 14));
                    interfaceC0838m.V();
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
            a(Function2 function2, int i10) {
                super(2);
                this.f3820r = function2;
                this.f3821s = i10;
            }

            public final void a(InterfaceC0838m interfaceC0838m, int i10) {
                if (((i10 & 11) ^ 2) == 0 && interfaceC0838m.k()) {
                    interfaceC0838m.M();
                } else {
                    Z.a(G.f3835a.c(interfaceC0838m, 0).b(), O.g.b(interfaceC0838m, -819890970, true, new C0036a(this.f3820r, this.f3821s)), interfaceC0838m, 48);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                a((InterfaceC0838m) obj, ((Number) obj2).intValue());
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j10, Function2 function2, int i10) {
            super(2);
            this.f3817r = j10;
            this.f3818s = function2;
            this.f3819t = i10;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (((i10 & 11) ^ 2) == 0 && interfaceC0838m.k()) {
                interfaceC0838m.M();
            } else {
                G.H.d(new X0[]{AbstractC0755j.a().d(Float.valueOf(p001a0.Z.n(this.f3817r)))}, O.g.b(interfaceC0838m, -819891034, true, new a(this.f3818s, this.f3819t)), interfaceC0838m, 56);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    static final class d extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ int f3824A;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p012ab.a f3825r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f3826s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ p309w.k f3827t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x0 f3828u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ long f3829v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ long f3830w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ D f3831x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Function2 f3832y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ int f3833z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(p012ab.a aVar, androidx.compose.ui.e eVar, p309w.k kVar, x0 x0Var, long j10, long j11, D d10, Function2 function2, int i10, int i11) {
            super(2);
            this.f3825r = aVar;
            this.f3826s = eVar;
            this.f3827t = kVar;
            this.f3828u = x0Var;
            this.f3829v = j10;
            this.f3830w = j11;
            this.f3831x = d10;
            this.f3832y = function2;
            this.f3833z = i10;
            this.f3824A = i11;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            E.b(this.f3825r, this.f3826s, this.f3827t, this.f3828u, this.f3829v, this.f3830w, this.f3831x, this.f3832y, interfaceC0838m, this.f3833z | 1, this.f3824A);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0142  */
    /* JADX WARN: Code duplicated, block: B:107:0x0152  */
    /* JADX WARN: Code duplicated, block: B:123:0x017e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0183  */
    /* JADX WARN: Code duplicated, block: B:126:0x0186  */
    /* JADX WARN: Code duplicated, block: B:128:0x0189  */
    /* JADX WARN: Code duplicated, block: B:129:0x018b  */
    /* JADX WARN: Code duplicated, block: B:131:0x018e  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:151:0x020e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0275 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x0276  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x0116  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public static final void a(Function2 function2, p012ab.a aVar, androidx.compose.ui.e eVar, Function2 function3, p309w.k kVar, x0 x0Var, long j10, long j11, D d10, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        int i12;
        androidx.compose.ui.e eVar2;
        int i13;
        Function2 function4;
        int i14;
        int i15;
        int i16;
        x0 x0Var2;
        long j12;
        int i17;
        D d11;
        int i18;
        androidx.compose.ui.e eVar3;
        Function2 function5;
        p309w.k kVar2;
        x0 x0VarB;
        long j13;
        long jB;
        D dA;
        Function2 function6;
        p309w.k kVar3;
        long j14;
        long j15;
        Object objC;
        D d12;
        androidx.compose.ui.e eVar4;
        long j16;
        long j17;
        x0 x0Var3;
        p309w.k kVar4;
        Function2 function7;
        InterfaceC0869w1 interfaceC0869w1M;
        int i19;
        p026bb.n.g(function2, "text");
        p026bb.n.g(aVar, "onClick");
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(223642380);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 14) == 0) {
            i12 = (interfaceC0838mJ.W(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 112) == 0) {
            i12 |= interfaceC0838mJ.W(aVar) ? 32 : 16;
        }
        int i20 = i11 & 4;
        if (i20 == 0) {
            if ((i10 & 896) == 0) {
                eVar2 = eVar;
                i12 |= interfaceC0838mJ.W(eVar2) ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER : IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 7168) == 0) {
                    function4 = function3;
                    if (interfaceC0838mJ.W(function4)) {
                        i14 = 2048;
                    } else {
                        i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 57344) == 0) {
                        if (interfaceC0838mJ.W(kVar)) {
                            i16 = 16384;
                        } else {
                            i16 = 8192;
                        }
                        i12 |= i16;
                    }
                    if ((i10 & 458752) == 0) {
                        if ((i11 & 32) == 0) {
                            x0Var2 = x0Var;
                            int i21 = interfaceC0838mJ.W(x0Var2) ? 131072 : 65536;
                            i12 |= i21;
                        } else {
                            x0Var2 = x0Var;
                        }
                        i12 |= i21;
                    } else {
                        x0Var2 = x0Var;
                    }
                    if ((i10 & 3670016) == 0) {
                        j12 = j10;
                        if ((i11 & 64) == 0 || !interfaceC0838mJ.f(j12)) {
                            i19 = 524288;
                        } else {
                            i19 = 1048576;
                        }
                        i12 |= i19;
                    } else {
                        j12 = j10;
                    }
                    if ((i10 & 29360128) == 0) {
                        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                            i17 = 3670016;
                            int i22 = interfaceC0838mJ.f(j11) ? 8388608 : 4194304;
                            i12 |= i22;
                        } else {
                            i17 = 3670016;
                        }
                        i12 |= i22;
                    } else {
                        i17 = 3670016;
                    }
                    if ((i10 & 234881024) == 0) {
                        i18 = i11;
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                            d11 = d10;
                            int i23 = interfaceC0838mJ.W(d11) ? 67108864 : 33554432;
                            i12 |= i23;
                        } else {
                            d11 = d10;
                        }
                        i12 |= i23;
                    } else {
                        d11 = d10;
                        i18 = i11;
                    }
                    if (((i12 & 191739611) ^ 38347922) == 0 || !interfaceC0838mJ.k()) {
                        if ((i10 & 1) != 0 || interfaceC0838mJ.O()) {
                            interfaceC0838mJ.H();
                            if (i20 != 0) {
                                eVar3 = androidx.compose.ui.e.f21722a;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            } else {
                                function5 = function4;
                            }
                            if (i15 != 0) {
                                interfaceC0838mJ.B(-3687241);
                                objC = interfaceC0838mJ.C();
                                if (objC == InterfaceC0838m.f5942a.a()) {
                                    objC = p309w.j.a();
                                    interfaceC0838mJ.u(objC);
                                }
                                interfaceC0838mJ.V();
                                kVar2 = (p309w.k) objC;
                            } else {
                                kVar2 = kVar;
                            }
                            if ((i18 & 32) != 0) {
                                x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                                i12 &= -458753;
                            } else {
                                x0VarB = x0Var2;
                            }
                            if ((i18 & 64) != 0) {
                                j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                                i12 &= -3670017;
                            } else {
                                j13 = j12;
                            }
                            if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                                jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                                i12 &= -29360129;
                            } else {
                                jB = j11;
                            }
                            if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                                dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                                i12 &= -234881025;
                            } else {
                                dA = d11;
                            }
                            interfaceC0838mJ.x();
                            function6 = function5;
                            x0Var2 = x0VarB;
                            eVar2 = eVar3;
                            kVar3 = kVar2;
                            j14 = j13;
                            j15 = jB;
                        } else {
                            interfaceC0838mJ.i();
                            if ((i18 & 32) != 0) {
                                i12 &= -458753;
                            }
                            if ((i18 & 64) != 0) {
                                i12 &= -3670017;
                            }
                            if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                                i12 &= -29360129;
                            }
                            if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                                i12 &= -234881025;
                            }
                            D d13 = d11;
                            function6 = function4;
                            j14 = j12;
                            dA = d13;
                            kVar3 = kVar;
                            j15 = j11;
                        }
                        float f10 = f3800b;
                        androidx.compose.ui.e eVar5 = eVar2;
                        int i24 = i12 >> 6;
                        x0 x0Var4 = x0Var2;
                        b(aVar, androidx.compose.foundation.layout.m.g(eVar5, f10, f10, 0.0f, 0.0f, 12, null), kVar3, x0Var4, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i24 & 896) | (i24 & 7168) | (i24 & 57344) | (i24 & 458752) | (i24 & i17), 0);
                        d12 = dA;
                        eVar4 = eVar5;
                        j16 = j15;
                        j17 = j14;
                        x0Var3 = x0Var4;
                        kVar4 = kVar3;
                        function7 = function6;
                    } else {
                        interfaceC0838mJ.M();
                        eVar4 = eVar2;
                        function7 = function4;
                        j17 = j12;
                        x0Var3 = x0Var2;
                        d12 = d11;
                        kVar4 = kVar;
                        j16 = j11;
                    }
                    interfaceC0869w1M = interfaceC0838mJ.m();
                    if (interfaceC0869w1M == null) {
                        return;
                    }
                    interfaceC0869w1M.a(new b(function2, aVar, eVar4, function7, kVar4, x0Var3, j17, j16, d12, i10, i11));
                }
                i12 |= 24576;
                if ((i10 & 458752) == 0) {
                    if ((i11 & 32) == 0) {
                        x0Var2 = x0Var;
                        if (interfaceC0838mJ.W(x0Var2)) {
                        }
                        i12 |= i21;
                    } else {
                        x0Var2 = x0Var;
                    }
                    i12 |= i21;
                } else {
                    x0Var2 = x0Var;
                }
                if ((i10 & 3670016) == 0) {
                    j12 = j10;
                    if ((i11 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i12 |= i19;
                } else {
                    j12 = j10;
                }
                if ((i10 & 29360128) == 0) {
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                        i17 = 3670016;
                        if (interfaceC0838mJ.f(j11)) {
                        }
                        i12 |= i22;
                    } else {
                        i17 = 3670016;
                    }
                    i12 |= i22;
                } else {
                    i17 = 3670016;
                }
                if ((i10 & 234881024) == 0) {
                    i18 = i11;
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                        d11 = d10;
                        if (interfaceC0838mJ.W(d11)) {
                        }
                        i12 |= i23;
                    } else {
                        d11 = d10;
                    }
                    i12 |= i23;
                } else {
                    d11 = d10;
                    i18 = i11;
                }
                if (((i12 & 191739611) ^ 38347922) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    } else {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    }
                    float f11 = f3800b;
                    androidx.compose.ui.e eVar6 = eVar2;
                    int i25 = i12 >> 6;
                    x0 x0Var5 = x0Var2;
                    b(aVar, androidx.compose.foundation.layout.m.g(eVar6, f11, f11, 0.0f, 0.0f, 12, null), kVar3, x0Var5, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i25 & 896) | (i25 & 7168) | (i25 & 57344) | (i25 & 458752) | (i25 & i17), 0);
                    d12 = dA;
                    eVar4 = eVar6;
                    j16 = j15;
                    j17 = j14;
                    x0Var3 = x0Var5;
                    kVar4 = kVar3;
                    function7 = function6;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    } else {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    }
                    float f12 = f3800b;
                    androidx.compose.ui.e eVar7 = eVar2;
                    int i26 = i12 >> 6;
                    x0 x0Var6 = x0Var2;
                    b(aVar, androidx.compose.foundation.layout.m.g(eVar7, f12, f12, 0.0f, 0.0f, 12, null), kVar3, x0Var6, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i26 & 896) | (i26 & 7168) | (i26 & 57344) | (i26 & 458752) | (i26 & i17), 0);
                    d12 = dA;
                    eVar4 = eVar7;
                    j16 = j15;
                    j17 = j14;
                    x0Var3 = x0Var6;
                    kVar4 = kVar3;
                    function7 = function6;
                }
                interfaceC0869w1M = interfaceC0838mJ.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new b(function2, aVar, eVar4, function7, kVar4, x0Var3, j17, j16, d12, i10, i11));
            }
            i12 |= 3072;
            function4 = function3;
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 57344) == 0) {
                    if (interfaceC0838mJ.W(kVar)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                if ((i10 & 458752) == 0) {
                    if ((i11 & 32) == 0) {
                        x0Var2 = x0Var;
                        if (interfaceC0838mJ.W(x0Var2)) {
                        }
                        i12 |= i21;
                    } else {
                        x0Var2 = x0Var;
                    }
                    i12 |= i21;
                } else {
                    x0Var2 = x0Var;
                }
                if ((i10 & 3670016) == 0) {
                    j12 = j10;
                    if ((i11 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i12 |= i19;
                } else {
                    j12 = j10;
                }
                if ((i10 & 29360128) == 0) {
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                        i17 = 3670016;
                        if (interfaceC0838mJ.f(j11)) {
                        }
                        i12 |= i22;
                    } else {
                        i17 = 3670016;
                    }
                    i12 |= i22;
                } else {
                    i17 = 3670016;
                }
                if ((i10 & 234881024) == 0) {
                    i18 = i11;
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                        d11 = d10;
                        if (interfaceC0838mJ.W(d11)) {
                        }
                        i12 |= i23;
                    } else {
                        d11 = d10;
                    }
                    i12 |= i23;
                } else {
                    d11 = d10;
                    i18 = i11;
                }
                if (((i12 & 191739611) ^ 38347922) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    } else {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    }
                    float f13 = f3800b;
                    androidx.compose.ui.e eVar8 = eVar2;
                    int i27 = i12 >> 6;
                    x0 x0Var7 = x0Var2;
                    b(aVar, androidx.compose.foundation.layout.m.g(eVar8, f13, f13, 0.0f, 0.0f, 12, null), kVar3, x0Var7, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i27 & 896) | (i27 & 7168) | (i27 & 57344) | (i27 & 458752) | (i27 & i17), 0);
                    d12 = dA;
                    eVar4 = eVar8;
                    j16 = j15;
                    j17 = j14;
                    x0Var3 = x0Var7;
                    kVar4 = kVar3;
                    function7 = function6;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    } else {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    }
                    float f14 = f3800b;
                    androidx.compose.ui.e eVar9 = eVar2;
                    int i28 = i12 >> 6;
                    x0 x0Var8 = x0Var2;
                    b(aVar, androidx.compose.foundation.layout.m.g(eVar9, f14, f14, 0.0f, 0.0f, 12, null), kVar3, x0Var8, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i28 & 896) | (i28 & 7168) | (i28 & 57344) | (i28 & 458752) | (i28 & i17), 0);
                    d12 = dA;
                    eVar4 = eVar9;
                    j16 = j15;
                    j17 = j14;
                    x0Var3 = x0Var8;
                    kVar4 = kVar3;
                    function7 = function6;
                }
                interfaceC0869w1M = interfaceC0838mJ.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new b(function2, aVar, eVar4, function7, kVar4, x0Var3, j17, j16, d12, i10, i11));
            }
            i12 |= 24576;
            if ((i10 & 458752) == 0) {
                if ((i11 & 32) == 0) {
                    x0Var2 = x0Var;
                    if (interfaceC0838mJ.W(x0Var2)) {
                    }
                    i12 |= i21;
                } else {
                    x0Var2 = x0Var;
                }
                i12 |= i21;
            } else {
                x0Var2 = x0Var;
            }
            if ((i10 & 3670016) == 0) {
                j12 = j10;
                if ((i11 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i12 |= i19;
            } else {
                j12 = j10;
            }
            if ((i10 & 29360128) == 0) {
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                    i17 = 3670016;
                    if (interfaceC0838mJ.f(j11)) {
                    }
                    i12 |= i22;
                } else {
                    i17 = 3670016;
                }
                i12 |= i22;
            } else {
                i17 = 3670016;
            }
            if ((i10 & 234881024) == 0) {
                i18 = i11;
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                    d11 = d10;
                    if (interfaceC0838mJ.W(d11)) {
                    }
                    i12 |= i23;
                } else {
                    d11 = d10;
                }
                i12 |= i23;
            } else {
                d11 = d10;
                i18 = i11;
            }
            if (((i12 & 191739611) ^ 38347922) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                } else {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                }
                float f15 = f3800b;
                androidx.compose.ui.e eVar10 = eVar2;
                int i29 = i12 >> 6;
                x0 x0Var9 = x0Var2;
                b(aVar, androidx.compose.foundation.layout.m.g(eVar10, f15, f15, 0.0f, 0.0f, 12, null), kVar3, x0Var9, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i29 & 896) | (i29 & 7168) | (i29 & 57344) | (i29 & 458752) | (i29 & i17), 0);
                d12 = dA;
                eVar4 = eVar10;
                j16 = j15;
                j17 = j14;
                x0Var3 = x0Var9;
                kVar4 = kVar3;
                function7 = function6;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                } else {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                }
                float f16 = f3800b;
                androidx.compose.ui.e eVar11 = eVar2;
                int i210 = i12 >> 6;
                x0 x0Var10 = x0Var2;
                b(aVar, androidx.compose.foundation.layout.m.g(eVar11, f16, f16, 0.0f, 0.0f, 12, null), kVar3, x0Var10, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i210 & 896) | (i210 & 7168) | (i210 & 57344) | (i210 & 458752) | (i210 & i17), 0);
                d12 = dA;
                eVar4 = eVar11;
                j16 = j15;
                j17 = j14;
                x0Var3 = x0Var10;
                kVar4 = kVar3;
                function7 = function6;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new b(function2, aVar, eVar4, function7, kVar4, x0Var3, j17, j16, d12, i10, i11));
        }
        i12 |= 384;
        eVar2 = eVar;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 7168) == 0) {
                function4 = function3;
                if (interfaceC0838mJ.W(function4)) {
                    i14 = 2048;
                } else {
                    i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 57344) == 0) {
                    if (interfaceC0838mJ.W(kVar)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                if ((i10 & 458752) == 0) {
                    if ((i11 & 32) == 0) {
                        x0Var2 = x0Var;
                        if (interfaceC0838mJ.W(x0Var2)) {
                        }
                        i12 |= i21;
                    } else {
                        x0Var2 = x0Var;
                    }
                    i12 |= i21;
                } else {
                    x0Var2 = x0Var;
                }
                if ((i10 & 3670016) == 0) {
                    j12 = j10;
                    if ((i11 & 64) == 0) {
                        i19 = 524288;
                    } else {
                        i19 = 524288;
                    }
                    i12 |= i19;
                } else {
                    j12 = j10;
                }
                if ((i10 & 29360128) == 0) {
                    if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                        i17 = 3670016;
                        if (interfaceC0838mJ.f(j11)) {
                        }
                        i12 |= i22;
                    } else {
                        i17 = 3670016;
                    }
                    i12 |= i22;
                } else {
                    i17 = 3670016;
                }
                if ((i10 & 234881024) == 0) {
                    i18 = i11;
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                        d11 = d10;
                        if (interfaceC0838mJ.W(d11)) {
                        }
                        i12 |= i23;
                    } else {
                        d11 = d10;
                    }
                    i12 |= i23;
                } else {
                    d11 = d10;
                    i18 = i11;
                }
                if (((i12 & 191739611) ^ 38347922) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    } else {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    }
                    float f17 = f3800b;
                    androidx.compose.ui.e eVar12 = eVar2;
                    int i211 = i12 >> 6;
                    x0 x0Var11 = x0Var2;
                    b(aVar, androidx.compose.foundation.layout.m.g(eVar12, f17, f17, 0.0f, 0.0f, 12, null), kVar3, x0Var11, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i211 & 896) | (i211 & 7168) | (i211 & 57344) | (i211 & 458752) | (i211 & i17), 0);
                    d12 = dA;
                    eVar4 = eVar12;
                    j16 = j15;
                    j17 = j14;
                    x0Var3 = x0Var11;
                    kVar4 = kVar3;
                    function7 = function6;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    } else {
                        interfaceC0838mJ.H();
                        if (i20 != 0) {
                            eVar3 = androidx.compose.ui.e.f21722a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        } else {
                            function5 = function4;
                        }
                        if (i15 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        } else {
                            kVar2 = kVar;
                        }
                        if ((i18 & 32) != 0) {
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            i12 &= -458753;
                        } else {
                            x0VarB = x0Var2;
                        }
                        if ((i18 & 64) != 0) {
                            j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -3670017;
                        } else {
                            j13 = j12;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                            jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                            i12 &= -29360129;
                        } else {
                            jB = j11;
                        }
                        if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            i12 &= -234881025;
                        } else {
                            dA = d11;
                        }
                        interfaceC0838mJ.x();
                        function6 = function5;
                        x0Var2 = x0VarB;
                        eVar2 = eVar3;
                        kVar3 = kVar2;
                        j14 = j13;
                        j15 = jB;
                    }
                    float f18 = f3800b;
                    androidx.compose.ui.e eVar13 = eVar2;
                    int i212 = i12 >> 6;
                    x0 x0Var12 = x0Var2;
                    b(aVar, androidx.compose.foundation.layout.m.g(eVar13, f18, f18, 0.0f, 0.0f, 12, null), kVar3, x0Var12, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i212 & 896) | (i212 & 7168) | (i212 & 57344) | (i212 & 458752) | (i212 & i17), 0);
                    d12 = dA;
                    eVar4 = eVar13;
                    j16 = j15;
                    j17 = j14;
                    x0Var3 = x0Var12;
                    kVar4 = kVar3;
                    function7 = function6;
                }
                interfaceC0869w1M = interfaceC0838mJ.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new b(function2, aVar, eVar4, function7, kVar4, x0Var3, j17, j16, d12, i10, i11));
            }
            i12 |= 24576;
            if ((i10 & 458752) == 0) {
                if ((i11 & 32) == 0) {
                    x0Var2 = x0Var;
                    if (interfaceC0838mJ.W(x0Var2)) {
                    }
                    i12 |= i21;
                } else {
                    x0Var2 = x0Var;
                }
                i12 |= i21;
            } else {
                x0Var2 = x0Var;
            }
            if ((i10 & 3670016) == 0) {
                j12 = j10;
                if ((i11 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i12 |= i19;
            } else {
                j12 = j10;
            }
            if ((i10 & 29360128) == 0) {
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                    i17 = 3670016;
                    if (interfaceC0838mJ.f(j11)) {
                    }
                    i12 |= i22;
                } else {
                    i17 = 3670016;
                }
                i12 |= i22;
            } else {
                i17 = 3670016;
            }
            if ((i10 & 234881024) == 0) {
                i18 = i11;
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                    d11 = d10;
                    if (interfaceC0838mJ.W(d11)) {
                    }
                    i12 |= i23;
                } else {
                    d11 = d10;
                }
                i12 |= i23;
            } else {
                d11 = d10;
                i18 = i11;
            }
            if (((i12 & 191739611) ^ 38347922) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                } else {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                }
                float f19 = f3800b;
                androidx.compose.ui.e eVar14 = eVar2;
                int i213 = i12 >> 6;
                x0 x0Var13 = x0Var2;
                b(aVar, androidx.compose.foundation.layout.m.g(eVar14, f19, f19, 0.0f, 0.0f, 12, null), kVar3, x0Var13, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i213 & 896) | (i213 & 7168) | (i213 & 57344) | (i213 & 458752) | (i213 & i17), 0);
                d12 = dA;
                eVar4 = eVar14;
                j16 = j15;
                j17 = j14;
                x0Var3 = x0Var13;
                kVar4 = kVar3;
                function7 = function6;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                } else {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                }
                float f110 = f3800b;
                androidx.compose.ui.e eVar15 = eVar2;
                int i214 = i12 >> 6;
                x0 x0Var14 = x0Var2;
                b(aVar, androidx.compose.foundation.layout.m.g(eVar15, f110, f110, 0.0f, 0.0f, 12, null), kVar3, x0Var14, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i214 & 896) | (i214 & 7168) | (i214 & 57344) | (i214 & 458752) | (i214 & i17), 0);
                d12 = dA;
                eVar4 = eVar15;
                j16 = j15;
                j17 = j14;
                x0Var3 = x0Var14;
                kVar4 = kVar3;
                function7 = function6;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new b(function2, aVar, eVar4, function7, kVar4, x0Var3, j17, j16, d12, i10, i11));
        }
        i12 |= 3072;
        function4 = function3;
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 57344) == 0) {
                if (interfaceC0838mJ.W(kVar)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i12 |= i16;
            }
            if ((i10 & 458752) == 0) {
                if ((i11 & 32) == 0) {
                    x0Var2 = x0Var;
                    if (interfaceC0838mJ.W(x0Var2)) {
                    }
                    i12 |= i21;
                } else {
                    x0Var2 = x0Var;
                }
                i12 |= i21;
            } else {
                x0Var2 = x0Var;
            }
            if ((i10 & 3670016) == 0) {
                j12 = j10;
                if ((i11 & 64) == 0) {
                    i19 = 524288;
                } else {
                    i19 = 524288;
                }
                i12 |= i19;
            } else {
                j12 = j10;
            }
            if ((i10 & 29360128) == 0) {
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                    i17 = 3670016;
                    if (interfaceC0838mJ.f(j11)) {
                    }
                    i12 |= i22;
                } else {
                    i17 = 3670016;
                }
                i12 |= i22;
            } else {
                i17 = 3670016;
            }
            if ((i10 & 234881024) == 0) {
                i18 = i11;
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                    d11 = d10;
                    if (interfaceC0838mJ.W(d11)) {
                    }
                    i12 |= i23;
                } else {
                    d11 = d10;
                }
                i12 |= i23;
            } else {
                d11 = d10;
                i18 = i11;
            }
            if (((i12 & 191739611) ^ 38347922) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                } else {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                }
                float f111 = f3800b;
                androidx.compose.ui.e eVar16 = eVar2;
                int i215 = i12 >> 6;
                x0 x0Var15 = x0Var2;
                b(aVar, androidx.compose.foundation.layout.m.g(eVar16, f111, f111, 0.0f, 0.0f, 12, null), kVar3, x0Var15, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i215 & 896) | (i215 & 7168) | (i215 & 57344) | (i215 & 458752) | (i215 & i17), 0);
                d12 = dA;
                eVar4 = eVar16;
                j16 = j15;
                j17 = j14;
                x0Var3 = x0Var15;
                kVar4 = kVar3;
                function7 = function6;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                } else {
                    interfaceC0838mJ.H();
                    if (i20 != 0) {
                        eVar3 = androidx.compose.ui.e.f21722a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    } else {
                        function5 = function4;
                    }
                    if (i15 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    } else {
                        kVar2 = kVar;
                    }
                    if ((i18 & 32) != 0) {
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        i12 &= -458753;
                    } else {
                        x0VarB = x0Var2;
                    }
                    if ((i18 & 64) != 0) {
                        j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -3670017;
                    } else {
                        j13 = j12;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                        jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                        i12 &= -29360129;
                    } else {
                        jB = j11;
                    }
                    if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        i12 &= -234881025;
                    } else {
                        dA = d11;
                    }
                    interfaceC0838mJ.x();
                    function6 = function5;
                    x0Var2 = x0VarB;
                    eVar2 = eVar3;
                    kVar3 = kVar2;
                    j14 = j13;
                    j15 = jB;
                }
                float f112 = f3800b;
                androidx.compose.ui.e eVar17 = eVar2;
                int i216 = i12 >> 6;
                x0 x0Var16 = x0Var2;
                b(aVar, androidx.compose.foundation.layout.m.g(eVar17, f112, f112, 0.0f, 0.0f, 12, null), kVar3, x0Var16, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i216 & 896) | (i216 & 7168) | (i216 & 57344) | (i216 & 458752) | (i216 & i17), 0);
                d12 = dA;
                eVar4 = eVar17;
                j16 = j15;
                j17 = j14;
                x0Var3 = x0Var16;
                kVar4 = kVar3;
                function7 = function6;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new b(function2, aVar, eVar4, function7, kVar4, x0Var3, j17, j16, d12, i10, i11));
        }
        i12 |= 24576;
        if ((i10 & 458752) == 0) {
            if ((i11 & 32) == 0) {
                x0Var2 = x0Var;
                if (interfaceC0838mJ.W(x0Var2)) {
                }
                i12 |= i21;
            } else {
                x0Var2 = x0Var;
            }
            i12 |= i21;
        } else {
            x0Var2 = x0Var;
        }
        if ((i10 & 3670016) == 0) {
            j12 = j10;
            if ((i11 & 64) == 0) {
                i19 = 524288;
            } else {
                i19 = 524288;
            }
            i12 |= i19;
        } else {
            j12 = j10;
        }
        if ((i10 & 29360128) == 0) {
            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                i17 = 3670016;
                if (interfaceC0838mJ.f(j11)) {
                }
                i12 |= i22;
            } else {
                i17 = 3670016;
            }
            i12 |= i22;
        } else {
            i17 = 3670016;
        }
        if ((i10 & 234881024) == 0) {
            i18 = i11;
            if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0) {
                d11 = d10;
                if (interfaceC0838mJ.W(d11)) {
                }
                i12 |= i23;
            } else {
                d11 = d10;
            }
            i12 |= i23;
        } else {
            d11 = d10;
            i18 = i11;
        }
        if (((i12 & 191739611) ^ 38347922) == 0) {
            if ((i10 & 1) != 0) {
                interfaceC0838mJ.H();
                if (i20 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if (i13 != 0) {
                    function5 = null;
                } else {
                    function5 = function4;
                }
                if (i15 != 0) {
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    interfaceC0838mJ.V();
                    kVar2 = (p309w.k) objC;
                } else {
                    kVar2 = kVar;
                }
                if ((i18 & 32) != 0) {
                    x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    i12 &= -458753;
                } else {
                    x0VarB = x0Var2;
                }
                if ((i18 & 64) != 0) {
                    j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                    i12 &= -3670017;
                } else {
                    j13 = j12;
                }
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                    i12 &= -29360129;
                } else {
                    jB = j11;
                }
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                    dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    i12 &= -234881025;
                } else {
                    dA = d11;
                }
                interfaceC0838mJ.x();
                function6 = function5;
                x0Var2 = x0VarB;
                eVar2 = eVar3;
                kVar3 = kVar2;
                j14 = j13;
                j15 = jB;
            } else {
                interfaceC0838mJ.H();
                if (i20 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if (i13 != 0) {
                    function5 = null;
                } else {
                    function5 = function4;
                }
                if (i15 != 0) {
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    interfaceC0838mJ.V();
                    kVar2 = (p309w.k) objC;
                } else {
                    kVar2 = kVar;
                }
                if ((i18 & 32) != 0) {
                    x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    i12 &= -458753;
                } else {
                    x0VarB = x0Var2;
                }
                if ((i18 & 64) != 0) {
                    j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                    i12 &= -3670017;
                } else {
                    j13 = j12;
                }
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                    i12 &= -29360129;
                } else {
                    jB = j11;
                }
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                    dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    i12 &= -234881025;
                } else {
                    dA = d11;
                }
                interfaceC0838mJ.x();
                function6 = function5;
                x0Var2 = x0VarB;
                eVar2 = eVar3;
                kVar3 = kVar2;
                j14 = j13;
                j15 = jB;
            }
            float f113 = f3800b;
            androidx.compose.ui.e eVar18 = eVar2;
            int i217 = i12 >> 6;
            x0 x0Var17 = x0Var2;
            b(aVar, androidx.compose.foundation.layout.m.g(eVar18, f113, f113, 0.0f, 0.0f, 12, null), kVar3, x0Var17, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i217 & 896) | (i217 & 7168) | (i217 & 57344) | (i217 & 458752) | (i217 & i17), 0);
            d12 = dA;
            eVar4 = eVar18;
            j16 = j15;
            j17 = j14;
            x0Var3 = x0Var17;
            kVar4 = kVar3;
            function7 = function6;
        } else {
            if ((i10 & 1) != 0) {
                interfaceC0838mJ.H();
                if (i20 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if (i13 != 0) {
                    function5 = null;
                } else {
                    function5 = function4;
                }
                if (i15 != 0) {
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    interfaceC0838mJ.V();
                    kVar2 = (p309w.k) objC;
                } else {
                    kVar2 = kVar;
                }
                if ((i18 & 32) != 0) {
                    x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    i12 &= -458753;
                } else {
                    x0VarB = x0Var2;
                }
                if ((i18 & 64) != 0) {
                    j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                    i12 &= -3670017;
                } else {
                    j13 = j12;
                }
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                    i12 &= -29360129;
                } else {
                    jB = j11;
                }
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                    dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    i12 &= -234881025;
                } else {
                    dA = d11;
                }
                interfaceC0838mJ.x();
                function6 = function5;
                x0Var2 = x0VarB;
                eVar2 = eVar3;
                kVar3 = kVar2;
                j14 = j13;
                j15 = jB;
            } else {
                interfaceC0838mJ.H();
                if (i20 != 0) {
                    eVar3 = androidx.compose.ui.e.f21722a;
                } else {
                    eVar3 = eVar2;
                }
                if (i13 != 0) {
                    function5 = null;
                } else {
                    function5 = function4;
                }
                if (i15 != 0) {
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    interfaceC0838mJ.V();
                    kVar2 = (p309w.k) objC;
                } else {
                    kVar2 = kVar;
                }
                if ((i18 & 32) != 0) {
                    x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    i12 &= -458753;
                } else {
                    x0VarB = x0Var2;
                }
                if ((i18 & 64) != 0) {
                    j13 = G.f3835a.a(interfaceC0838mJ, 0).j();
                    i12 &= -3670017;
                } else {
                    j13 = j12;
                }
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    jB = AbstractC0751f.b(j13, interfaceC0838mJ, (i12 >> 18) & 14);
                    i12 &= -29360129;
                } else {
                    jB = j11;
                }
                if ((i18 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                    dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    i12 &= -234881025;
                } else {
                    dA = d11;
                }
                interfaceC0838mJ.x();
                function6 = function5;
                x0Var2 = x0VarB;
                eVar2 = eVar3;
                kVar3 = kVar2;
                j14 = j13;
                j15 = jB;
            }
            float f114 = f3800b;
            androidx.compose.ui.e eVar19 = eVar2;
            int i218 = i12 >> 6;
            x0 x0Var18 = x0Var2;
            b(aVar, androidx.compose.foundation.layout.m.g(eVar19, f114, f114, 0.0f, 0.0f, 12, null), kVar3, x0Var18, j14, j15, dA, O.g.b(interfaceC0838mJ, -819890049, true, new a(function6, function2, i12)), interfaceC0838mJ, ((i12 >> 3) & 14) | 12582912 | (i218 & 896) | (i218 & 7168) | (i218 & 57344) | (i218 & 458752) | (i218 & i17), 0);
            d12 = dA;
            eVar4 = eVar19;
            j16 = j15;
            j17 = j14;
            x0Var3 = x0Var18;
            kVar4 = kVar3;
            function7 = function6;
        }
        interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M == null) {
            return;
        }
        interfaceC0869w1M.a(new b(function2, aVar, eVar4, function7, kVar4, x0Var3, j17, j16, d12, i10, i11));
    }

    /* JADX WARN: Code duplicated, block: B:112:0x014b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0150  */
    /* JADX WARN: Code duplicated, block: B:116:0x0155  */
    /* JADX WARN: Code duplicated, block: B:118:0x0167  */
    /* JADX WARN: Code duplicated, block: B:122:0x0179  */
    /* JADX WARN: Code duplicated, block: B:125:0x0194  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:136:0x024f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x0250  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x0122  */
    public static final void b(p012ab.a aVar, androidx.compose.ui.e eVar, p309w.k kVar, x0 x0Var, long j10, long j11, D d10, Function2 function2, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        int i12;
        androidx.compose.ui.e eVar2;
        int i13;
        p309w.k kVar2;
        int i14;
        x0 x0VarB;
        long j12;
        long jB;
        D dA;
        int i15;
        Object objC;
        long j13;
        long j14;
        p309w.k kVar3;
        D d11;
        x0 x0Var2;
        androidx.compose.ui.e eVar3;
        InterfaceC0869w1 interfaceC0869w1M;
        int i16;
        int i17;
        p026bb.n.g(aVar, "onClick");
        p026bb.n.g(function2, "content");
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-2057936914);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 14) == 0) {
            i12 = (interfaceC0838mJ.W(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 112) == 0) {
                eVar2 = eVar;
                i12 |= interfaceC0838mJ.W(eVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 896) == 0) {
                    kVar2 = kVar;
                    if (interfaceC0838mJ.W(kVar2)) {
                        i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                    } else {
                        i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                    }
                    i12 |= i14;
                }
                if ((i10 & 7168) == 0) {
                    if ((i11 & 8) == 0) {
                        x0VarB = x0Var;
                        if (interfaceC0838mJ.W(x0VarB)) {
                            i17 = 2048;
                        }
                        i12 |= i17;
                    } else {
                        x0VarB = x0Var;
                    }
                    i17 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                    i12 |= i17;
                } else {
                    x0VarB = x0Var;
                }
                if ((i10 & 57344) == 0) {
                    if ((i11 & 16) == 0) {
                        j12 = j10;
                        int i19 = interfaceC0838mJ.f(j12) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        j12 = j10;
                    }
                    i12 |= i19;
                } else {
                    j12 = j10;
                }
                if ((458752 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        jB = j11;
                        int i20 = interfaceC0838mJ.f(jB) ? 131072 : 65536;
                        i12 |= i20;
                    } else {
                        jB = j11;
                    }
                    i12 |= i20;
                } else {
                    jB = j11;
                }
                if ((i10 & 3670016) == 0) {
                    dA = d10;
                    if ((i11 & 64) == 0 || !interfaceC0838mJ.W(dA)) {
                        i16 = 524288;
                    } else {
                        i16 = 1048576;
                    }
                    i12 |= i16;
                } else {
                    dA = d10;
                }
                if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                    if ((i10 & 29360128) == 0) {
                        if (interfaceC0838mJ.W(function2)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                    }
                    if (((23967451 & i12) ^ 4793490) == 0 || !interfaceC0838mJ.k()) {
                        if ((i10 & 1) != 0 || interfaceC0838mJ.O()) {
                            interfaceC0838mJ.H();
                            if (i18 != 0) {
                                eVar2 = androidx.compose.ui.e.f21722a;
                            }
                            if (i13 != 0) {
                                interfaceC0838mJ.B(-3687241);
                                objC = interfaceC0838mJ.C();
                                if (objC == InterfaceC0838m.f5942a.a()) {
                                    objC = p309w.j.a();
                                    interfaceC0838mJ.u(objC);
                                }
                                interfaceC0838mJ.V();
                                kVar2 = (p309w.k) objC;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                                x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                            }
                            if ((i11 & 16) != 0) {
                                j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                                i12 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                                i12 &= -458753;
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                                dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                            }
                            interfaceC0838mJ.x();
                        } else {
                            interfaceC0838mJ.i();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                            }
                        }
                        int i21 = i12;
                        x0 x0Var3 = x0VarB;
                        D d12 = dA;
                        long j15 = j12;
                        p309w.k kVar4 = kVar2;
                        float fP = ((K0.h) d12.a(kVar4, interfaceC0838mJ, ((i21 >> 6) & 14) | ((i21 >> 15) & 112)).getValue()).p();
                        int iA = C3040g.f44400b.a();
                        p281u.m mVarE = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                        C3040g c3040gJ = C3040g.j(iA);
                        O.b bVarB = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i21));
                        int i22 = i21 >> 3;
                        int i23 = (i22 & 896) | (i21 & 126) | (i22 & 7168) | (i22 & 57344) | ((i21 << 15) & 29360128);
                        androidx.compose.ui.e eVar4 = eVar2;
                        long j16 = jB;
                        V.a(aVar, eVar4, x0Var3, j15, j16, null, fP, kVar4, mVarE, false, null, c3040gJ, bVarB, interfaceC0838mJ, i23, 384, 1568);
                        j13 = j16;
                        j14 = j15;
                        kVar3 = kVar4;
                        d11 = d12;
                        x0Var2 = x0Var3;
                        eVar3 = eVar4;
                    } else {
                        interfaceC0838mJ.M();
                        eVar3 = eVar2;
                        kVar3 = kVar2;
                        x0Var2 = x0VarB;
                        d11 = dA;
                        j14 = j12;
                        j13 = jB;
                    }
                    interfaceC0869w1M = interfaceC0838mJ.m();
                    if (interfaceC0869w1M == null) {
                        return;
                    }
                    interfaceC0869w1M.a(new d(aVar, eVar3, kVar3, x0Var2, j14, j13, d11, function2, i10, i11));
                }
                i15 = 12582912;
                i12 |= i15;
                if (((23967451 & i12) ^ 4793490) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    } else {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    }
                    int i24 = i12;
                    x0 x0Var4 = x0VarB;
                    D d13 = dA;
                    long j17 = j12;
                    p309w.k kVar5 = kVar2;
                    float fP2 = ((K0.h) d13.a(kVar5, interfaceC0838mJ, ((i24 >> 6) & 14) | ((i24 >> 15) & 112)).getValue()).p();
                    int iA2 = C3040g.f44400b.a();
                    p281u.m mVarE2 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                    C3040g c3040gJ2 = C3040g.j(iA2);
                    O.b bVarB2 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i24));
                    int i25 = i24 >> 3;
                    int i26 = (i25 & 896) | (i24 & 126) | (i25 & 7168) | (i25 & 57344) | ((i24 << 15) & 29360128);
                    androidx.compose.ui.e eVar5 = eVar2;
                    long j18 = jB;
                    V.a(aVar, eVar5, x0Var4, j17, j18, null, fP2, kVar5, mVarE2, false, null, c3040gJ2, bVarB2, interfaceC0838mJ, i26, 384, 1568);
                    j13 = j18;
                    j14 = j17;
                    kVar3 = kVar5;
                    d11 = d13;
                    x0Var2 = x0Var4;
                    eVar3 = eVar5;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    } else {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    }
                    int i27 = i12;
                    x0 x0Var5 = x0VarB;
                    D d14 = dA;
                    long j19 = j12;
                    p309w.k kVar6 = kVar2;
                    float fP3 = ((K0.h) d14.a(kVar6, interfaceC0838mJ, ((i27 >> 6) & 14) | ((i27 >> 15) & 112)).getValue()).p();
                    int iA3 = C3040g.f44400b.a();
                    p281u.m mVarE3 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                    C3040g c3040gJ3 = C3040g.j(iA3);
                    O.b bVarB3 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i27));
                    int i28 = i27 >> 3;
                    int i29 = (i28 & 896) | (i27 & 126) | (i28 & 7168) | (i28 & 57344) | ((i27 << 15) & 29360128);
                    androidx.compose.ui.e eVar6 = eVar2;
                    long j110 = jB;
                    V.a(aVar, eVar6, x0Var5, j19, j110, null, fP3, kVar6, mVarE3, false, null, c3040gJ3, bVarB3, interfaceC0838mJ, i29, 384, 1568);
                    j13 = j110;
                    j14 = j19;
                    kVar3 = kVar6;
                    d11 = d14;
                    x0Var2 = x0Var5;
                    eVar3 = eVar6;
                }
                interfaceC0869w1M = interfaceC0838mJ.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new d(aVar, eVar3, kVar3, x0Var2, j14, j13, d11, function2, i10, i11));
            }
            i12 |= 384;
            kVar2 = kVar;
            if ((i10 & 7168) == 0) {
                if ((i11 & 8) == 0) {
                    x0VarB = x0Var;
                    if (interfaceC0838mJ.W(x0VarB)) {
                        i17 = 2048;
                    }
                    i12 |= i17;
                } else {
                    x0VarB = x0Var;
                }
                i17 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                i12 |= i17;
            } else {
                x0VarB = x0Var;
            }
            if ((i10 & 57344) == 0) {
                if ((i11 & 16) == 0) {
                    j12 = j10;
                    if (interfaceC0838mJ.f(j12)) {
                    }
                    i12 |= i19;
                } else {
                    j12 = j10;
                }
                i12 |= i19;
            } else {
                j12 = j10;
            }
            if ((458752 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    jB = j11;
                    if (interfaceC0838mJ.f(jB)) {
                    }
                    i12 |= i20;
                } else {
                    jB = j11;
                }
                i12 |= i20;
            } else {
                jB = j11;
            }
            if ((i10 & 3670016) == 0) {
                dA = d10;
                if ((i11 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i12 |= i16;
            } else {
                dA = d10;
            }
            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                if ((i10 & 29360128) == 0) {
                    if (interfaceC0838mJ.W(function2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                }
                if (((23967451 & i12) ^ 4793490) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    } else {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    }
                    int i210 = i12;
                    x0 x0Var6 = x0VarB;
                    D d15 = dA;
                    long j111 = j12;
                    p309w.k kVar7 = kVar2;
                    float fP4 = ((K0.h) d15.a(kVar7, interfaceC0838mJ, ((i210 >> 6) & 14) | ((i210 >> 15) & 112)).getValue()).p();
                    int iA4 = C3040g.f44400b.a();
                    p281u.m mVarE4 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                    C3040g c3040gJ4 = C3040g.j(iA4);
                    O.b bVarB4 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i210));
                    int i211 = i210 >> 3;
                    int i212 = (i211 & 896) | (i210 & 126) | (i211 & 7168) | (i211 & 57344) | ((i210 << 15) & 29360128);
                    androidx.compose.ui.e eVar7 = eVar2;
                    long j112 = jB;
                    V.a(aVar, eVar7, x0Var6, j111, j112, null, fP4, kVar7, mVarE4, false, null, c3040gJ4, bVarB4, interfaceC0838mJ, i212, 384, 1568);
                    j13 = j112;
                    j14 = j111;
                    kVar3 = kVar7;
                    d11 = d15;
                    x0Var2 = x0Var6;
                    eVar3 = eVar7;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    } else {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    }
                    int i213 = i12;
                    x0 x0Var7 = x0VarB;
                    D d16 = dA;
                    long j113 = j12;
                    p309w.k kVar8 = kVar2;
                    float fP5 = ((K0.h) d16.a(kVar8, interfaceC0838mJ, ((i213 >> 6) & 14) | ((i213 >> 15) & 112)).getValue()).p();
                    int iA5 = C3040g.f44400b.a();
                    p281u.m mVarE5 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                    C3040g c3040gJ5 = C3040g.j(iA5);
                    O.b bVarB5 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i213));
                    int i214 = i213 >> 3;
                    int i215 = (i214 & 896) | (i213 & 126) | (i214 & 7168) | (i214 & 57344) | ((i213 << 15) & 29360128);
                    androidx.compose.ui.e eVar8 = eVar2;
                    long j114 = jB;
                    V.a(aVar, eVar8, x0Var7, j113, j114, null, fP5, kVar8, mVarE5, false, null, c3040gJ5, bVarB5, interfaceC0838mJ, i215, 384, 1568);
                    j13 = j114;
                    j14 = j113;
                    kVar3 = kVar8;
                    d11 = d16;
                    x0Var2 = x0Var7;
                    eVar3 = eVar8;
                }
                interfaceC0869w1M = interfaceC0838mJ.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new d(aVar, eVar3, kVar3, x0Var2, j14, j13, d11, function2, i10, i11));
            }
            i15 = 12582912;
            i12 |= i15;
            if (((23967451 & i12) ^ 4793490) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                } else {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                }
                int i216 = i12;
                x0 x0Var8 = x0VarB;
                D d17 = dA;
                long j115 = j12;
                p309w.k kVar9 = kVar2;
                float fP6 = ((K0.h) d17.a(kVar9, interfaceC0838mJ, ((i216 >> 6) & 14) | ((i216 >> 15) & 112)).getValue()).p();
                int iA6 = C3040g.f44400b.a();
                p281u.m mVarE6 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                C3040g c3040gJ6 = C3040g.j(iA6);
                O.b bVarB6 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i216));
                int i217 = i216 >> 3;
                int i218 = (i217 & 896) | (i216 & 126) | (i217 & 7168) | (i217 & 57344) | ((i216 << 15) & 29360128);
                androidx.compose.ui.e eVar9 = eVar2;
                long j116 = jB;
                V.a(aVar, eVar9, x0Var8, j115, j116, null, fP6, kVar9, mVarE6, false, null, c3040gJ6, bVarB6, interfaceC0838mJ, i218, 384, 1568);
                j13 = j116;
                j14 = j115;
                kVar3 = kVar9;
                d11 = d17;
                x0Var2 = x0Var8;
                eVar3 = eVar9;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                } else {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                }
                int i219 = i12;
                x0 x0Var9 = x0VarB;
                D d18 = dA;
                long j117 = j12;
                p309w.k kVar10 = kVar2;
                float fP7 = ((K0.h) d18.a(kVar10, interfaceC0838mJ, ((i219 >> 6) & 14) | ((i219 >> 15) & 112)).getValue()).p();
                int iA7 = C3040g.f44400b.a();
                p281u.m mVarE7 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                C3040g c3040gJ7 = C3040g.j(iA7);
                O.b bVarB7 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i219));
                int i2110 = i219 >> 3;
                int i2111 = (i2110 & 896) | (i219 & 126) | (i2110 & 7168) | (i2110 & 57344) | ((i219 << 15) & 29360128);
                androidx.compose.ui.e eVar10 = eVar2;
                long j118 = jB;
                V.a(aVar, eVar10, x0Var9, j117, j118, null, fP7, kVar10, mVarE7, false, null, c3040gJ7, bVarB7, interfaceC0838mJ, i2111, 384, 1568);
                j13 = j118;
                j14 = j117;
                kVar3 = kVar10;
                d11 = d18;
                x0Var2 = x0Var9;
                eVar3 = eVar10;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new d(aVar, eVar3, kVar3, x0Var2, j14, j13, d11, function2, i10, i11));
        }
        i12 |= 48;
        eVar2 = eVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 896) == 0) {
                kVar2 = kVar;
                if (interfaceC0838mJ.W(kVar2)) {
                    i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                } else {
                    i14 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                }
                i12 |= i14;
            }
            if ((i10 & 7168) == 0) {
                if ((i11 & 8) == 0) {
                    x0VarB = x0Var;
                    if (interfaceC0838mJ.W(x0VarB)) {
                        i17 = 2048;
                    }
                    i12 |= i17;
                } else {
                    x0VarB = x0Var;
                }
                i17 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                i12 |= i17;
            } else {
                x0VarB = x0Var;
            }
            if ((i10 & 57344) == 0) {
                if ((i11 & 16) == 0) {
                    j12 = j10;
                    if (interfaceC0838mJ.f(j12)) {
                    }
                    i12 |= i19;
                } else {
                    j12 = j10;
                }
                i12 |= i19;
            } else {
                j12 = j10;
            }
            if ((458752 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    jB = j11;
                    if (interfaceC0838mJ.f(jB)) {
                    }
                    i12 |= i20;
                } else {
                    jB = j11;
                }
                i12 |= i20;
            } else {
                jB = j11;
            }
            if ((i10 & 3670016) == 0) {
                dA = d10;
                if ((i11 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i12 |= i16;
            } else {
                dA = d10;
            }
            if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                if ((i10 & 29360128) == 0) {
                    if (interfaceC0838mJ.W(function2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                }
                if (((23967451 & i12) ^ 4793490) == 0) {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    } else {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    }
                    int i2112 = i12;
                    x0 x0Var10 = x0VarB;
                    D d19 = dA;
                    long j119 = j12;
                    p309w.k kVar11 = kVar2;
                    float fP8 = ((K0.h) d19.a(kVar11, interfaceC0838mJ, ((i2112 >> 6) & 14) | ((i2112 >> 15) & 112)).getValue()).p();
                    int iA8 = C3040g.f44400b.a();
                    p281u.m mVarE8 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                    C3040g c3040gJ8 = C3040g.j(iA8);
                    O.b bVarB8 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i2112));
                    int i2113 = i2112 >> 3;
                    int i2114 = (i2113 & 896) | (i2112 & 126) | (i2113 & 7168) | (i2113 & 57344) | ((i2112 << 15) & 29360128);
                    androidx.compose.ui.e eVar11 = eVar2;
                    long j1110 = jB;
                    V.a(aVar, eVar11, x0Var10, j119, j1110, null, fP8, kVar11, mVarE8, false, null, c3040gJ8, bVarB8, interfaceC0838mJ, i2114, 384, 1568);
                    j13 = j1110;
                    j14 = j119;
                    kVar3 = kVar11;
                    d11 = d19;
                    x0Var2 = x0Var10;
                    eVar3 = eVar11;
                } else {
                    if ((i10 & 1) != 0) {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    } else {
                        interfaceC0838mJ.H();
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.f21722a;
                        }
                        if (i13 != 0) {
                            interfaceC0838mJ.B(-3687241);
                            objC = interfaceC0838mJ.C();
                            if (objC == InterfaceC0838m.f5942a.a()) {
                                objC = p309w.j.a();
                                interfaceC0838mJ.u(objC);
                            }
                            interfaceC0838mJ.V();
                            kVar2 = (p309w.k) objC;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                        }
                        if ((i11 & 16) != 0) {
                            j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                            dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                        }
                        interfaceC0838mJ.x();
                    }
                    int i2115 = i12;
                    x0 x0Var11 = x0VarB;
                    D d110 = dA;
                    long j1111 = j12;
                    p309w.k kVar12 = kVar2;
                    float fP9 = ((K0.h) d110.a(kVar12, interfaceC0838mJ, ((i2115 >> 6) & 14) | ((i2115 >> 15) & 112)).getValue()).p();
                    int iA9 = C3040g.f44400b.a();
                    p281u.m mVarE9 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                    C3040g c3040gJ9 = C3040g.j(iA9);
                    O.b bVarB9 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i2115));
                    int i2116 = i2115 >> 3;
                    int i2117 = (i2116 & 896) | (i2115 & 126) | (i2116 & 7168) | (i2116 & 57344) | ((i2115 << 15) & 29360128);
                    androidx.compose.ui.e eVar12 = eVar2;
                    long j1112 = jB;
                    V.a(aVar, eVar12, x0Var11, j1111, j1112, null, fP9, kVar12, mVarE9, false, null, c3040gJ9, bVarB9, interfaceC0838mJ, i2117, 384, 1568);
                    j13 = j1112;
                    j14 = j1111;
                    kVar3 = kVar12;
                    d11 = d110;
                    x0Var2 = x0Var11;
                    eVar3 = eVar12;
                }
                interfaceC0869w1M = interfaceC0838mJ.m();
                if (interfaceC0869w1M == null) {
                    return;
                }
                interfaceC0869w1M.a(new d(aVar, eVar3, kVar3, x0Var2, j14, j13, d11, function2, i10, i11));
            }
            i15 = 12582912;
            i12 |= i15;
            if (((23967451 & i12) ^ 4793490) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                } else {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                }
                int i2118 = i12;
                x0 x0Var12 = x0VarB;
                D d111 = dA;
                long j1113 = j12;
                p309w.k kVar13 = kVar2;
                float fP10 = ((K0.h) d111.a(kVar13, interfaceC0838mJ, ((i2118 >> 6) & 14) | ((i2118 >> 15) & 112)).getValue()).p();
                int iA10 = C3040g.f44400b.a();
                p281u.m mVarE10 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                C3040g c3040gJ10 = C3040g.j(iA10);
                O.b bVarB10 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i2118));
                int i2119 = i2118 >> 3;
                int i21110 = (i2119 & 896) | (i2118 & 126) | (i2119 & 7168) | (i2119 & 57344) | ((i2118 << 15) & 29360128);
                androidx.compose.ui.e eVar13 = eVar2;
                long j1114 = jB;
                V.a(aVar, eVar13, x0Var12, j1113, j1114, null, fP10, kVar13, mVarE10, false, null, c3040gJ10, bVarB10, interfaceC0838mJ, i21110, 384, 1568);
                j13 = j1114;
                j14 = j1113;
                kVar3 = kVar13;
                d11 = d111;
                x0Var2 = x0Var12;
                eVar3 = eVar13;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                } else {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                }
                int i21111 = i12;
                x0 x0Var13 = x0VarB;
                D d112 = dA;
                long j1115 = j12;
                p309w.k kVar14 = kVar2;
                float fP11 = ((K0.h) d112.a(kVar14, interfaceC0838mJ, ((i21111 >> 6) & 14) | ((i21111 >> 15) & 112)).getValue()).p();
                int iA11 = C3040g.f44400b.a();
                p281u.m mVarE11 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                C3040g c3040gJ11 = C3040g.j(iA11);
                O.b bVarB11 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i21111));
                int i21112 = i21111 >> 3;
                int i21113 = (i21112 & 896) | (i21111 & 126) | (i21112 & 7168) | (i21112 & 57344) | ((i21111 << 15) & 29360128);
                androidx.compose.ui.e eVar14 = eVar2;
                long j1116 = jB;
                V.a(aVar, eVar14, x0Var13, j1115, j1116, null, fP11, kVar14, mVarE11, false, null, c3040gJ11, bVarB11, interfaceC0838mJ, i21113, 384, 1568);
                j13 = j1116;
                j14 = j1115;
                kVar3 = kVar14;
                d11 = d112;
                x0Var2 = x0Var13;
                eVar3 = eVar14;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new d(aVar, eVar3, kVar3, x0Var2, j14, j13, d11, function2, i10, i11));
        }
        i12 |= 384;
        kVar2 = kVar;
        if ((i10 & 7168) == 0) {
            if ((i11 & 8) == 0) {
                x0VarB = x0Var;
                if (interfaceC0838mJ.W(x0VarB)) {
                    i17 = 2048;
                }
                i12 |= i17;
            } else {
                x0VarB = x0Var;
            }
            i17 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            i12 |= i17;
        } else {
            x0VarB = x0Var;
        }
        if ((i10 & 57344) == 0) {
            if ((i11 & 16) == 0) {
                j12 = j10;
                if (interfaceC0838mJ.f(j12)) {
                }
                i12 |= i19;
            } else {
                j12 = j10;
            }
            i12 |= i19;
        } else {
            j12 = j10;
        }
        if ((458752 & i10) == 0) {
            if ((i11 & 32) == 0) {
                jB = j11;
                if (interfaceC0838mJ.f(jB)) {
                }
                i12 |= i20;
            } else {
                jB = j11;
            }
            i12 |= i20;
        } else {
            jB = j11;
        }
        if ((i10 & 3670016) == 0) {
            dA = d10;
            if ((i11 & 64) == 0) {
                i16 = 524288;
            } else {
                i16 = 524288;
            }
            i12 |= i16;
        } else {
            dA = d10;
        }
        if ((i11 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            if ((i10 & 29360128) == 0) {
                if (interfaceC0838mJ.W(function2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
            }
            if (((23967451 & i12) ^ 4793490) == 0) {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                } else {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                }
                int i21114 = i12;
                x0 x0Var14 = x0VarB;
                D d113 = dA;
                long j1117 = j12;
                p309w.k kVar15 = kVar2;
                float fP12 = ((K0.h) d113.a(kVar15, interfaceC0838mJ, ((i21114 >> 6) & 14) | ((i21114 >> 15) & 112)).getValue()).p();
                int iA12 = C3040g.f44400b.a();
                p281u.m mVarE12 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                C3040g c3040gJ12 = C3040g.j(iA12);
                O.b bVarB12 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i21114));
                int i21115 = i21114 >> 3;
                int i21116 = (i21115 & 896) | (i21114 & 126) | (i21115 & 7168) | (i21115 & 57344) | ((i21114 << 15) & 29360128);
                androidx.compose.ui.e eVar15 = eVar2;
                long j1118 = jB;
                V.a(aVar, eVar15, x0Var14, j1117, j1118, null, fP12, kVar15, mVarE12, false, null, c3040gJ12, bVarB12, interfaceC0838mJ, i21116, 384, 1568);
                j13 = j1118;
                j14 = j1117;
                kVar3 = kVar15;
                d11 = d113;
                x0Var2 = x0Var14;
                eVar3 = eVar15;
            } else {
                if ((i10 & 1) != 0) {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                } else {
                    interfaceC0838mJ.H();
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.f21722a;
                    }
                    if (i13 != 0) {
                        interfaceC0838mJ.B(-3687241);
                        objC = interfaceC0838mJ.C();
                        if (objC == InterfaceC0838m.f5942a.a()) {
                            objC = p309w.j.a();
                            interfaceC0838mJ.u(objC);
                        }
                        interfaceC0838mJ.V();
                        kVar2 = (p309w.k) objC;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                    }
                    if ((i11 & 16) != 0) {
                        j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                    }
                    interfaceC0838mJ.x();
                }
                int i21117 = i12;
                x0 x0Var15 = x0VarB;
                D d114 = dA;
                long j1119 = j12;
                p309w.k kVar16 = kVar2;
                float fP13 = ((K0.h) d114.a(kVar16, interfaceC0838mJ, ((i21117 >> 6) & 14) | ((i21117 >> 15) & 112)).getValue()).p();
                int iA13 = C3040g.f44400b.a();
                p281u.m mVarE13 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
                C3040g c3040gJ13 = C3040g.j(iA13);
                O.b bVarB13 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i21117));
                int i21118 = i21117 >> 3;
                int i21119 = (i21118 & 896) | (i21117 & 126) | (i21118 & 7168) | (i21118 & 57344) | ((i21117 << 15) & 29360128);
                androidx.compose.ui.e eVar16 = eVar2;
                long j11110 = jB;
                V.a(aVar, eVar16, x0Var15, j1119, j11110, null, fP13, kVar16, mVarE13, false, null, c3040gJ13, bVarB13, interfaceC0838mJ, i21119, 384, 1568);
                j13 = j11110;
                j14 = j1119;
                kVar3 = kVar16;
                d11 = d114;
                x0Var2 = x0Var15;
                eVar3 = eVar16;
            }
            interfaceC0869w1M = interfaceC0838mJ.m();
            if (interfaceC0869w1M == null) {
                return;
            }
            interfaceC0869w1M.a(new d(aVar, eVar3, kVar3, x0Var2, j14, j13, d11, function2, i10, i11));
        }
        i15 = 12582912;
        i12 |= i15;
        if (((23967451 & i12) ^ 4793490) == 0) {
            if ((i10 & 1) != 0) {
                interfaceC0838mJ.H();
                if (i18 != 0) {
                    eVar2 = androidx.compose.ui.e.f21722a;
                }
                if (i13 != 0) {
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    interfaceC0838mJ.V();
                    kVar2 = (p309w.k) objC;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                }
                if ((i11 & 16) != 0) {
                    j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                    dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                }
                interfaceC0838mJ.x();
            } else {
                interfaceC0838mJ.H();
                if (i18 != 0) {
                    eVar2 = androidx.compose.ui.e.f21722a;
                }
                if (i13 != 0) {
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    interfaceC0838mJ.V();
                    kVar2 = (p309w.k) objC;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                }
                if ((i11 & 16) != 0) {
                    j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                    dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                }
                interfaceC0838mJ.x();
            }
            int i211110 = i12;
            x0 x0Var16 = x0VarB;
            D d115 = dA;
            long j11111 = j12;
            p309w.k kVar17 = kVar2;
            float fP14 = ((K0.h) d115.a(kVar17, interfaceC0838mJ, ((i211110 >> 6) & 14) | ((i211110 >> 15) & 112)).getValue()).p();
            int iA14 = C3040g.f44400b.a();
            p281u.m mVarE14 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
            C3040g c3040gJ14 = C3040g.j(iA14);
            O.b bVarB14 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i211110));
            int i211111 = i211110 >> 3;
            int i211112 = (i211111 & 896) | (i211110 & 126) | (i211111 & 7168) | (i211111 & 57344) | ((i211110 << 15) & 29360128);
            androidx.compose.ui.e eVar17 = eVar2;
            long j11112 = jB;
            V.a(aVar, eVar17, x0Var16, j11111, j11112, null, fP14, kVar17, mVarE14, false, null, c3040gJ14, bVarB14, interfaceC0838mJ, i211112, 384, 1568);
            j13 = j11112;
            j14 = j11111;
            kVar3 = kVar17;
            d11 = d115;
            x0Var2 = x0Var16;
            eVar3 = eVar17;
        } else {
            if ((i10 & 1) != 0) {
                interfaceC0838mJ.H();
                if (i18 != 0) {
                    eVar2 = androidx.compose.ui.e.f21722a;
                }
                if (i13 != 0) {
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    interfaceC0838mJ.V();
                    kVar2 = (p309w.k) objC;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                }
                if ((i11 & 16) != 0) {
                    j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                    dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                }
                interfaceC0838mJ.x();
            } else {
                interfaceC0838mJ.H();
                if (i18 != 0) {
                    eVar2 = androidx.compose.ui.e.f21722a;
                }
                if (i13 != 0) {
                    interfaceC0838mJ.B(-3687241);
                    objC = interfaceC0838mJ.C();
                    if (objC == InterfaceC0838m.f5942a.a()) {
                        objC = p309w.j.a();
                        interfaceC0838mJ.u(objC);
                    }
                    interfaceC0838mJ.V();
                    kVar2 = (p309w.k) objC;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    x0VarB = G.f3835a.b(interfaceC0838mJ, 0).b().b(A.c.a(50));
                }
                if ((i11 & 16) != 0) {
                    j12 = G.f3835a.a(interfaceC0838mJ, 0).j();
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    jB = AbstractC0751f.b(j12, interfaceC0838mJ, (i12 >> 12) & 14);
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                    dA = C.f3798a.a(0.0f, 0.0f, interfaceC0838mJ, 0, 3);
                }
                interfaceC0838mJ.x();
            }
            int i211113 = i12;
            x0 x0Var17 = x0VarB;
            D d116 = dA;
            long j11113 = j12;
            p309w.k kVar18 = kVar2;
            float fP15 = ((K0.h) d116.a(kVar18, interfaceC0838mJ, ((i211113 >> 6) & 14) | ((i211113 >> 15) & 112)).getValue()).p();
            int iA15 = C3040g.f44400b.a();
            p281u.m mVarE15 = F.m.e(false, 0.0f, 0L, interfaceC0838mJ, 0, 7);
            C3040g c3040gJ15 = C3040g.j(iA15);
            O.b bVarB15 = O.g.b(interfaceC0838mJ, -819890344, true, new c(jB, function2, i211113));
            int i211114 = i211113 >> 3;
            int i211115 = (i211114 & 896) | (i211113 & 126) | (i211114 & 7168) | (i211114 & 57344) | ((i211113 << 15) & 29360128);
            androidx.compose.ui.e eVar18 = eVar2;
            long j11114 = jB;
            V.a(aVar, eVar18, x0Var17, j11113, j11114, null, fP15, kVar18, mVarE15, false, null, c3040gJ15, bVarB15, interfaceC0838mJ, i211115, 384, 1568);
            j13 = j11114;
            j14 = j11113;
            kVar3 = kVar18;
            d11 = d116;
            x0Var2 = x0Var17;
            eVar3 = eVar18;
        }
        interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M == null) {
            return;
        }
        interfaceC0869w1M.a(new d(aVar, eVar3, kVar3, x0Var2, j14, j13, d11, function2, i10, i11));
    }
}
