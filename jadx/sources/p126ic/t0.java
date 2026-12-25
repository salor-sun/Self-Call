package p126ic;

import p026bb.n;
import p182mc.i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 {
    public static final InterfaceC2559w a(S s10) {
        n.g(s10, "<this>");
        i iVarX0 = s10.X0();
        InterfaceC2559w interfaceC2559w = iVarX0 instanceof InterfaceC2559w ? (InterfaceC2559w) iVarX0 : null;
        if (interfaceC2559w == null || !interfaceC2559w.J0()) {
            return null;
        }
        return interfaceC2559w;
    }

    public static final boolean b(S s10) {
        n.g(s10, "<this>");
        i iVarX0 = s10.X0();
        InterfaceC2559w interfaceC2559w = iVarX0 instanceof InterfaceC2559w ? (InterfaceC2559w) iVarX0 : null;
        if (interfaceC2559w != null) {
            return interfaceC2559w.J0();
        }
        return false;
    }
}
