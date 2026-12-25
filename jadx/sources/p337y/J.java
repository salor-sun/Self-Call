package p337y;

import G.AbstractC0867w;
import G.InterfaceC0838m;
import K0.b;
import K0.c;
import T.d;
import p026bb.n;
import p170m0.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f45411a = new L(C3181b.f45431a.b(), d.f16442a.k());

    public static final long a(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 ? c.a(i10, i12, i11, i13) : b.f8068b.b(i10, i12, i11, i13);
    }

    public static final s b(C3181b.d dVar, d.c cVar, InterfaceC0838m interfaceC0838m, int i10) {
        s sVar;
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-837807694, i10, -1, "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:118)");
        }
        if (n.c(dVar, C3181b.f45431a.b()) && n.c(cVar, d.f16442a.k())) {
            interfaceC0838m.X(-1073795767);
            interfaceC0838m.P();
            sVar = f45411a;
        } else {
            interfaceC0838m.X(-1073744896);
            boolean z10 = ((((i10 & 14) ^ 6) > 4 && interfaceC0838m.W(dVar)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && interfaceC0838m.W(cVar)) || (i10 & 48) == 32);
            Object objC = interfaceC0838m.C();
            if (z10 || objC == InterfaceC0838m.f5942a.a()) {
                objC = new L(dVar, cVar);
                interfaceC0838m.u(objC);
            }
            sVar = (L) objC;
            interfaceC0838m.P();
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return sVar;
    }
}
