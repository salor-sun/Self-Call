package p296v0;

import I.c;
import androidx.compose.ui.e;
import p026bb.n;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;
import p198o0.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:5:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x007a A[EDGE_INSN: B:44:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:5:0x0016->B:36:0x0075], SYNTHETIC] */
    public static final s a(I i10, boolean z10) {
        C2687b0 c2687b0Q0 = i10.q0();
        int iA = AbstractC2695f0.a(8);
        Object obj = null;
        if ((c2687b0Q0.i() & iA) != 0) {
            loop0: for (e.c cVarK = c2687b0Q0.k(); cVarK != null; cVarK = cVarK.k1()) {
                if ((cVarK.o1() & iA) == 0) {
                    if ((cVarK.j1() & iA) != 0) {
                        break;
                        break;
                    }
                } else {
                    e.c cVarH = cVarK;
                    c cVar = null;
                    while (cVarH != null) {
                        if (cVarH instanceof x0) {
                            obj = cVarH;
                            break loop0;
                        }
                        if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                            int i11 = 0;
                            for (e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                if ((cVarN1.o1() & iA) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        cVarH = cVarN1;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new c(new e.c[16], 0);
                                        }
                                        if (cVarH != null) {
                                            cVar.b(cVarH);
                                            cVarH = null;
                                        }
                                        cVar.b(cVarN1);
                                    }
                                }
                            }
                            if (i11 == 1) {
                            }
                        }
                        cVarH = AbstractC2703k.h(cVar);
                    }
                    if ((cVarK.j1() & iA) != 0) {
                        break;
                    }
                }
            }
        }
        n.d(obj);
        e.c cVarE0 = ((x0) obj).e0();
        l lVarD = i10.d();
        if (lVarD == null) {
            lVarD = new l();
        }
        return new s(cVarE0, z10, i10, lVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(s sVar) {
        return sVar.q() + 2000000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3040g f(s sVar) {
        return (C3040g) m.a(sVar.y(), x.f44485a.A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(s sVar) {
        return sVar.q() + 1000000000;
    }
}
