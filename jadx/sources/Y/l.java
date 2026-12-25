package Y;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final void a(k kVar) {
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        if (!kVar.e0().t1()) {
            p156l0.a.b("visitChildren called on an unattached node");
        }
        I.c cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
        androidx.compose.ui.e.c cVarK1 = kVar.e0().k1();
        if (cVarK1 == null) {
            AbstractC2703k.c(cVar, kVar.e0(), false);
        } else {
            cVar.b(cVarK1);
        }
        while (cVar.o() != 0) {
            androidx.compose.ui.e.c cVarH = (androidx.compose.ui.e.c) cVar.t(cVar.o() - 1);
            if ((cVarH.j1() & iA) == 0) {
                AbstractC2703k.c(cVar, cVarH, false);
            } else {
                while (cVarH != null) {
                    if ((cVarH.o1() & iA) != 0) {
                        I.c cVar2 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof androidx.compose.ui.focus.k) {
                                p.a((androidx.compose.ui.focus.k) cVarH);
                            } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                int i10 = 0;
                                for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                    if ((cVarN1.o1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarH = cVarN1;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar2.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar2.b(cVarN1);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarH = AbstractC2703k.h(cVar2);
                        }
                        break;
                    }
                    cVarH = cVarH.k1();
                }
            }
        }
    }
}
