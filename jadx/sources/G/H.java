package G;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {
    public static final void c(final X0 x10, final Function2 function2, InterfaceC0838m interfaceC0838m, final int i10) {
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-149765515);
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-149765515, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:387)");
        }
        interfaceC0838mJ.Q(x10);
        function2.w(interfaceC0838mJ, Integer.valueOf((i10 >> 3) & 14));
        interfaceC0838mJ.v();
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: G.F
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return H.f(x10, function2, i10, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void d(final X0[] x0Arr, final Function2 function2, InterfaceC0838m interfaceC0838m, final int i10) {
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(415205898);
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(415205898, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:367)");
        }
        interfaceC0838mJ.G(x0Arr);
        function2.w(interfaceC0838mJ, Integer.valueOf((i10 >> 3) & 14));
        interfaceC0838mJ.N();
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: G.G
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return H.e(x0Arr, function2, i10, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D e(X0[] x0Arr, Function2 function2, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        d(x0Arr, function2, interfaceC0838m, AbstractC0807b1.a(i10 | 1));
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D f(X0 x10, Function2 function2, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        c(x10, function2, interfaceC0838m, AbstractC0807b1.a(i10 | 1));
        return Ma.D.f10906a;
    }

    public static final W0 g(P1 p10, p012ab.a aVar) {
        return new Z(p10, aVar);
    }

    public static /* synthetic */ W0 h(P1 p10, p012ab.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            p10 = Q1.k();
        }
        return g(p10, aVar);
    }

    public static final W0 i(Function1 function1) {
        return new O(function1);
    }

    public static final W0 j(p012ab.a aVar) {
        return new d2(aVar);
    }
}
