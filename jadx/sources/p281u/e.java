package p281u;

import G.AbstractC0807b1;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import Ma.D;
import androidx.compose.ui.draw.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p337y.O;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final void b(final androidx.compose.ui.e eVar, final Function1 function1, InterfaceC0838m interfaceC0838m, final int i10) {
        int i11;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-932836462);
        if ((i10 & 6) == 0) {
            i11 = (interfaceC0838mJ.W(eVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= interfaceC0838mJ.E(function1) ? 32 : 16;
        }
        if (interfaceC0838mJ.p((i11 & 19) != 18, i11 & 1)) {
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-932836462, i11, -1, "androidx.compose.foundation.Canvas (Canvas.kt:40)");
            }
            O.a(a.a(eVar, function1), interfaceC0838mJ, 0);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: u.d
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return e.c(eVar, function1, i10, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D c(androidx.compose.ui.e eVar, Function1 function1, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        b(eVar, function1, interfaceC0838m, AbstractC0807b1.a(i10 | 1));
        return D.f10906a;
    }
}
