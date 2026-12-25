package p170m0;

import G.AbstractC0823h;
import G.AbstractC0867w;
import G.C0875y1;
import G.InterfaceC0838m;
import G.g2;
import Ma.D;
import O.g;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.p;
import p198o0.InterfaceC2696g;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    static final class a extends p implements o {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ e f39211r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e eVar) {
            super(3);
            this.f39211r = eVar;
        }

        public final void a(InterfaceC0838m interfaceC0838m, InterfaceC0838m interfaceC0838m2, int i10) {
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-2123382363, i10, -1, "androidx.compose.ui.layout.materializerOfWithCompositionLocalInjection.<anonymous> (Layout.kt:219)");
            }
            int iHashCode = Integer.hashCode(AbstractC0823h.a(interfaceC0838m2, 0));
            e eVarF = c.f(interfaceC0838m2, this.f39211r);
            interfaceC0838m.B(509942095);
            InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838m);
            InterfaceC2696g.a aVar = InterfaceC2696g.f40281k;
            g2.b(interfaceC0838mA, eVarF, aVar.f());
            Function2 function2B = aVar.b();
            if (interfaceC0838mA.g() || !p026bb.n.c(interfaceC0838mA.C(), Integer.valueOf(iHashCode))) {
                interfaceC0838mA.u(Integer.valueOf(iHashCode));
                interfaceC0838mA.n(Integer.valueOf(iHashCode), function2B);
            }
            interfaceC0838m.V();
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            a(((C0875y1) obj).f(), (InterfaceC0838m) obj2, ((Number) obj3).intValue());
            return D.f10906a;
        }
    }

    public static final o a(e eVar) {
        return g.c(-2123382363, true, new a(eVar));
    }
}
