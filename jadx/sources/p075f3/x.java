package p075f3;

import Wc.AbstractC1580o;
import Wc.InterfaceC1575j;
import Wc.Q;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static final w a(InterfaceC1575j interfaceC1575j, AbstractC1580o abstractC1580o, w.a aVar) {
        return new z(interfaceC1575j, abstractC1580o, aVar);
    }

    public static final w b(Q q10, AbstractC1580o abstractC1580o, String str, AutoCloseable autoCloseable, w.a aVar) {
        return new v(q10, abstractC1580o, str, autoCloseable, aVar);
    }

    public static /* synthetic */ w c(InterfaceC1575j interfaceC1575j, AbstractC1580o abstractC1580o, w.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return a(interfaceC1575j, abstractC1580o, aVar);
    }

    public static /* synthetic */ w d(Q q10, AbstractC1580o abstractC1580o, String str, AutoCloseable autoCloseable, w.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            autoCloseable = null;
        }
        if ((i10 & 16) != 0) {
            aVar = null;
        }
        return b(q10, abstractC1580o, str, autoCloseable, aVar);
    }
}
