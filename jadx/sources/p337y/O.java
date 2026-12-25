package p337y;

import G.AbstractC0823h;
import G.AbstractC0867w;
import G.I;
import G.InterfaceC0838m;
import G.g2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import kotlin.jvm.functions.Function2;
import p012ab.a;
import p026bb.n;
import p198o0.InterfaceC2696g;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {
    public static final void a(e eVar, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-72882467, i10, -1, "androidx.compose.foundation.layout.Spacer (Spacer.kt:37)");
        }
        Q q10 = Q.f45420a;
        int iHashCode = Long.hashCode(AbstractC0823h.b(interfaceC0838m, 0));
        e eVarE = c.e(interfaceC0838m, eVar);
        I iS = interfaceC0838m.s();
        InterfaceC2696g.a aVar = InterfaceC2696g.f40281k;
        a aVarA = aVar.a();
        if (interfaceC0838m.l() == null) {
            AbstractC0823h.d();
        }
        interfaceC0838m.J();
        if (interfaceC0838m.g()) {
            interfaceC0838m.b(aVarA);
        } else {
            interfaceC0838m.t();
        }
        InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838m);
        g2.b(interfaceC0838mA, q10, aVar.e());
        g2.b(interfaceC0838mA, iS, aVar.g());
        g2.b(interfaceC0838mA, eVarE, aVar.f());
        Function2 function2B = aVar.b();
        if (interfaceC0838mA.g() || !n.c(interfaceC0838mA.C(), Integer.valueOf(iHashCode))) {
            interfaceC0838mA.u(Integer.valueOf(iHashCode));
            interfaceC0838mA.n(Integer.valueOf(iHashCode), function2B);
        }
        interfaceC0838m.w();
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
    }
}
