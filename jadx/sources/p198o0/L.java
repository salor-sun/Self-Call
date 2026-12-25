package p198o0;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {
    /* JADX INFO: Access modifiers changed from: private */
    public static final e.c b(InterfaceC2702j interfaceC2702j) {
        int iA = AbstractC2695f0.a(4);
        int iA2 = AbstractC2695f0.a(2);
        e.c cVarK1 = interfaceC2702j.e0().k1();
        if (cVarK1 == null || (cVarK1.j1() & iA) == 0) {
            return null;
        }
        while (cVarK1 != null && (cVarK1.o1() & iA2) == 0) {
            if ((cVarK1.o1() & iA) != 0) {
                return cVarK1;
            }
            cVarK1 = cVarK1.k1();
        }
        return null;
    }
}
