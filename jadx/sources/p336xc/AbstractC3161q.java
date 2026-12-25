package p336xc;

import Cc.C0710h;
import Qa.e;

/* JADX INFO: renamed from: xc.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3161q {
    public static final void a(InterfaceC3153m interfaceC3153m, InterfaceC3136d0 interfaceC3136d0) {
        c(interfaceC3153m, new C3138e0(interfaceC3136d0));
    }

    public static final C3157o b(e eVar) {
        if (!(eVar instanceof C0710h)) {
            return new C3157o(eVar, 1);
        }
        C3157o c3157oL = ((C0710h) eVar).l();
        if (c3157oL != null) {
            if (!c3157oL.S()) {
                c3157oL = null;
            }
            if (c3157oL != null) {
                return c3157oL;
            }
        }
        return new C3157o(eVar, 2);
    }

    public static final void c(InterfaceC3153m interfaceC3153m, InterfaceC3151l interfaceC3151l) {
        if (!(interfaceC3153m instanceof C3157o)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C3157o) interfaceC3153m).G(interfaceC3151l);
    }
}
