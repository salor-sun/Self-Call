package androidx.compose.ui.focus;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Object a(k kVar, int i10, Function1 function1) {
        androidx.compose.ui.e.c cVarH;
        C2687b0 c2687b0Q0;
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        if (!kVar.e0().t1()) {
            p156l0.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c cVarQ1 = kVar.e0().q1();
        I iL = AbstractC2703k.l(kVar);
        loop0: while (true) {
            if (iL == null) {
                cVarH = null;
                break;
            }
            if ((iL.q0().k().j1() & iA) != 0) {
                while (cVarQ1 != null) {
                    if ((cVarQ1.o1() & iA) != 0) {
                        cVarH = cVarQ1;
                        I.c cVar = null;
                        while (cVarH != null) {
                            if (cVarH instanceof k) {
                                break loop0;
                            }
                            if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i11 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarH = cVarN1;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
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
                    }
                    cVarQ1 = cVarQ1.q1();
                }
            }
            iL = iL.w0();
            cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
        }
        k kVar2 = (k) cVarH;
        if (kVar2 != null) {
            kVar2.S1();
            kVar.S1();
            if (p026bb.n.c(null, null)) {
                return null;
            }
        }
        kVar.S1();
        return null;
    }
}
