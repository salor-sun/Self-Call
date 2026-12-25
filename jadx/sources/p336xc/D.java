package p336xc;

import Ma.q;
import Ma.r;
import Qa.e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D {
    public static final Object a(Object obj, e eVar) {
        if (!(obj instanceof B)) {
            return q.b(obj);
        }
        q.a aVar = q.f10928r;
        return q.b(r.a(((B) obj).f45272a));
    }

    public static final Object b(Object obj) {
        Throwable thD = q.d(obj);
        return thD == null ? obj : new B(thD, false, 2, null);
    }

    public static final Object c(Object obj, InterfaceC3153m interfaceC3153m) {
        Throwable thD = q.d(obj);
        return thD == null ? obj : new B(thD, false, 2, null);
    }
}
