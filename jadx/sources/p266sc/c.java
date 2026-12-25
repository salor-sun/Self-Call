package p266sc;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final boolean a(Throwable th) {
        n.g(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!n.c(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static final RuntimeException b(Throwable th) throws Throwable {
        n.g(th, "e");
        throw th;
    }
}
