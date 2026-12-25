package androidx.compose.ui.layout;

import G.AbstractC0806b0;
import G.AbstractC0807b1;
import G.AbstractC0823h;
import G.AbstractC0867w;
import G.AbstractC0873y;
import G.I;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.g2;
import Ma.D;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function2;
import p198o0.InterfaceC2696g;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f22055a = new a();

    public static final class a {
        a() {
        }

        public String toString() {
            return "ReusedSlotId";
        }
    }

    static final class b extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22056r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2 f22057s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f22058t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f22059u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.e eVar, Function2 function2, int i10, int i11) {
            super(2);
            this.f22056r = eVar;
            this.f22057s = function2;
            this.f22058t = i10;
            this.f22059u = i11;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            v.a(this.f22056r, this.f22057s, interfaceC0838m, AbstractC0807b1.a(this.f22058t | 1), this.f22059u);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    static final class c extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ w f22060r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(w wVar) {
            super(0);
            this.f22060r = wVar;
        }

        public final void a() {
            this.f22060r.d();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    static final class d extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ w f22061r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22062s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2 f22063t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f22064u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f22065v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(w wVar, androidx.compose.ui.e eVar, Function2 function2, int i10, int i11) {
            super(2);
            this.f22061r = wVar;
            this.f22062s = eVar;
            this.f22063t = function2;
            this.f22064u = i10;
            this.f22065v = i11;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            v.b(this.f22061r, this.f22062s, this.f22063t, interfaceC0838m, AbstractC0807b1.a(this.f22064u | 1), this.f22065v);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    public static final void a(androidx.compose.ui.e eVar, Function2 function2, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        int i12;
        Function2 function3;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-1298353104);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (interfaceC0838mJ.W(eVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= interfaceC0838mJ.E(function2) ? 32 : 16;
        }
        if (interfaceC0838mJ.p((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                eVar = androidx.compose.ui.e.f21722a;
            }
            androidx.compose.ui.e eVar2 = eVar;
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-1298353104, i12, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:92)");
            }
            Object objC = interfaceC0838mJ.C();
            if (objC == InterfaceC0838m.f5942a.a()) {
                objC = new w();
                interfaceC0838mJ.u(objC);
            }
            function3 = function2;
            b((w) objC, eVar2, function3, interfaceC0838mJ, (i12 << 3) & 1008, 0);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
            eVar = eVar2;
        } else {
            function3 = function2;
            interfaceC0838mJ.M();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new b(eVar, function3, i10, i11));
        }
    }

    public static final void b(w wVar, androidx.compose.ui.e eVar, Function2 function2, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        int i12;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-511989831);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (interfaceC0838mJ.E(wVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= interfaceC0838mJ.W(eVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= interfaceC0838mJ.E(function2) ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER : IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        if (interfaceC0838mJ.p((i12 & 147) != 146, i12 & 1)) {
            if (i13 != 0) {
                eVar = androidx.compose.ui.e.f21722a;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-511989831, i12, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:125)");
            }
            int iHashCode = Long.hashCode(AbstractC0823h.b(interfaceC0838mJ, 0));
            AbstractC0873y abstractC0873yE = AbstractC0823h.e(interfaceC0838mJ, 0);
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(interfaceC0838mJ, eVar);
            I iS = interfaceC0838mJ.s();
            p012ab.a aVarA = p198o0.I.f39965g0.a();
            if (interfaceC0838mJ.l() == null) {
                AbstractC0823h.d();
            }
            interfaceC0838mJ.J();
            if (interfaceC0838mJ.g()) {
                interfaceC0838mJ.b(aVarA);
            } else {
                interfaceC0838mJ.t();
            }
            InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838mJ);
            g2.b(interfaceC0838mA, wVar, wVar.g());
            g2.b(interfaceC0838mA, abstractC0873yE, wVar.e());
            g2.b(interfaceC0838mA, function2, wVar.f());
            InterfaceC2696g.a aVar = InterfaceC2696g.f40281k;
            g2.b(interfaceC0838mA, iS, aVar.g());
            g2.b(interfaceC0838mA, eVarE, aVar.f());
            Function2 function2B = aVar.b();
            if (interfaceC0838mA.g() || !p026bb.n.c(interfaceC0838mA.C(), Integer.valueOf(iHashCode))) {
                interfaceC0838mA.u(Integer.valueOf(iHashCode));
                interfaceC0838mA.n(Integer.valueOf(iHashCode), function2B);
            }
            interfaceC0838mJ.w();
            if (interfaceC0838mJ.k()) {
                interfaceC0838mJ.X(-1259216055);
                interfaceC0838mJ.P();
            } else {
                interfaceC0838mJ.X(-1259274676);
                boolean zE = interfaceC0838mJ.E(wVar);
                Object objC = interfaceC0838mJ.C();
                if (zE || objC == InterfaceC0838m.f5942a.a()) {
                    objC = new c(wVar);
                    interfaceC0838mJ.u(objC);
                }
                AbstractC0806b0.e((p012ab.a) objC, interfaceC0838mJ, 0);
                interfaceC0838mJ.P();
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
        }
        androidx.compose.ui.e eVar2 = eVar;
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new d(wVar, eVar2, function2, i10, i11));
        }
    }
}
