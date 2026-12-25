package p184n0;

import I.c;
import androidx.compose.ui.e;
import p156l0.a;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;
import p198o0.InterfaceC2702j;

/* JADX INFO: loaded from: classes.dex */
public interface g extends InterfaceC2702j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    default Object Q(c cVar) {
        C2687b0 c2687b0Q0;
        if (!e0().t1()) {
            a.a("ModifierLocal accessed from an unattached node");
        }
        int iA = AbstractC2695f0.a(32);
        if (!e0().t1()) {
            a.b("visitAncestors called on an unattached node");
        }
        e.c cVarQ1 = e0().q1();
        I iL = AbstractC2703k.l(this);
        while (iL != null) {
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        ?? H10 = cVarQ1;
                        ?? cVar2 = 0;
                        while (H10 != 0) {
                            if (H10 instanceof g) {
                                g gVar = (g) H10;
                                if (gVar.Y().a(cVar)) {
                                    return gVar.Y().b(cVar);
                                }
                            } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                int i10 = 0;
                                H10 = H10;
                                cVar2 = cVar2;
                                while (cVarN1 != null) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        cVar2 = cVar2;
                                        if (i10 == 1) {
                                            H10 = cVarN1;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new c(new e.c[16], 0);
                                            }
                                            if (H10 != 0) {
                                                cVar2.b(H10);
                                                H10 = 0;
                                            }
                                            cVar2.b(cVarN1);
                                        }
                                    }
                                    cVarN1 = cVarN1.k1();
                                    H10 = H10;
                                    cVar2 = cVar2;
                                }
                                if (i10 == 1) {
                                }
                            }
                            H10 = AbstractC2703k.h(cVar2);
                        }
                    }
                    cVarQ1 = cVarQ1.q1();
                }
            }
            iL = iL.w0();
            cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
        return cVar.a().invoke();
    }

    default f Y() {
        return b.f39597a;
    }
}
