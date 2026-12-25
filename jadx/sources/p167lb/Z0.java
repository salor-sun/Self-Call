package p167lb;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p026bb.n;
import p321wb.k;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap f39023a = new ConcurrentHashMap();

    public static final k a(Class cls) {
        n.g(cls, "<this>");
        ClassLoader classLoaderJ = AbstractC3126f.j(cls);
        k1 k1Var = new k1(classLoaderJ);
        ConcurrentMap concurrentMap = f39023a;
        WeakReference weakReference = (WeakReference) concurrentMap.get(k1Var);
        if (weakReference != null) {
            k kVar = (k) weakReference.get();
            if (kVar != null) {
                return kVar;
            }
            concurrentMap.remove(k1Var, weakReference);
        }
        k kVarA = k.f45084c.a(classLoaderJ);
        while (true) {
            try {
                ConcurrentMap concurrentMap2 = f39023a;
                WeakReference weakReference2 = (WeakReference) concurrentMap2.putIfAbsent(k1Var, new WeakReference(kVarA));
                if (weakReference2 == null) {
                    k1Var.a(null);
                    return kVarA;
                }
                k kVar2 = (k) weakReference2.get();
                if (kVar2 != null) {
                    k1Var.a(null);
                    return kVar2;
                }
                concurrentMap2.remove(k1Var, weakReference2);
            } catch (Throwable th) {
                k1Var.a(null);
                throw th;
            }
        }
    }
}
