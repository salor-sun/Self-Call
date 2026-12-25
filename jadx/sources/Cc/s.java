package Cc;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import p336xc.G0;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f2653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G0 f2654b;

    static {
        s sVar = new s();
        f2653a = sVar;
        E.f("kotlinx.coroutines.fast.service.loader", true);
        f2654b = sVar.a();
    }

    private s() {
    }

    private final G0 a() {
        Object next;
        G0 g0E;
        try {
            List listR = p294uc.l.R(p294uc.l.g(ServiceLoader.load(r.class, r.class.getClassLoader()).iterator()));
            Iterator it = listR.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((r) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((r) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            r rVar = (r) next;
            if (rVar != null && (g0E = t.e(rVar, listR)) != null) {
                return g0E;
            }
            t.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            t.b(th, null, 2, null);
            return null;
        }
    }
}
