package p167lb;

import Ma.q;
import Ma.r;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: renamed from: lb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2609b {
    static {
        Object objB;
        try {
            q.a aVar = q.f10928r;
            objB = q.b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            q.a aVar2 = q.f10928r;
            objB = q.b(r.a(th));
        }
        if (q.g(objB)) {
            objB = Boolean.TRUE;
        }
        Object objB2 = q.b(objB);
        Boolean bool = Boolean.FALSE;
        if (q.f(objB2)) {
            objB2 = bool;
        }
        ((Boolean) objB2).getClass();
    }

    public static final AbstractC2607a a(Function1 function1) {
        n.g(function1, "compute");
        return new C2623i(function1);
    }
}
