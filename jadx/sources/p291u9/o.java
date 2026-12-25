package p291u9;

import L9.s;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    public static final void a(s sVar, String str, String str2, Throwable th) {
        n.g(sVar, "<this>");
        n.g(str, "code");
        try {
            sVar.reject(str, str2, th);
        } catch (RuntimeException e10) {
            g.f43627a.a("Already consumed " + e10.getMessage());
        }
    }

    public static final void b(s sVar, Object obj) {
        n.g(sVar, "<this>");
        try {
            sVar.resolve(obj);
        } catch (RuntimeException e10) {
            g.f43627a.a("Already consumed " + e10.getMessage());
        }
    }
}
