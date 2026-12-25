package p337y;

import G.AbstractC0867w;
import G.InterfaceC0838m;
import K0.b;
import K0.c;
import T.d;
import p026bb.n;
import p170m0.s;

/* JADX INFO: renamed from: y.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3196q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f45479a = new C3197s(C3181b.f45431a.c(), d.f16442a.j());

    public static final s a(C3181b.k kVar, d.b bVar, InterfaceC0838m interfaceC0838m, int i10) {
        s sVar;
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(1089876336, i10, -1, "androidx.compose.foundation.layout.columnMeasurePolicy (Column.kt:108)");
        }
        if (n.c(kVar, C3181b.f45431a.c()) && n.c(bVar, d.f16442a.j())) {
            interfaceC0838m.X(-1446569784);
            interfaceC0838m.P();
            sVar = f45479a;
        } else {
            interfaceC0838m.X(-1446515937);
            boolean z10 = ((((i10 & 14) ^ 6) > 4 && interfaceC0838m.W(kVar)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && interfaceC0838m.W(bVar)) || (i10 & 48) == 32);
            Object objC = interfaceC0838m.C();
            if (z10 || objC == InterfaceC0838m.f5942a.a()) {
                objC = new C3197s(kVar, bVar);
                interfaceC0838m.u(objC);
            }
            sVar = (C3197s) objC;
            interfaceC0838m.P();
        }
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return sVar;
    }

    public static final long b(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 ? c.a(i11, i13, i10, i12) : b.f8068b.a(i11, i13, i10, i12);
    }
}
