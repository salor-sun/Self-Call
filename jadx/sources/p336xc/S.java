package p336xc;

import Cc.C0710h;
import Ma.q;
import Ma.r;
import Qa.e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class S {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(e eVar) {
        Object objB;
        if (eVar instanceof C0710h) {
            return ((C0710h) eVar).toString();
        }
        try {
            q.a aVar = q.f10928r;
            objB = q.b(eVar + '@' + b(eVar));
        } catch (Throwable th) {
            q.a aVar2 = q.f10928r;
            objB = q.b(r.a(th));
        }
        if (q.d(objB) != null) {
            objB = eVar.getClass().getName() + '@' + b(eVar);
        }
        return (String) objB;
    }
}
