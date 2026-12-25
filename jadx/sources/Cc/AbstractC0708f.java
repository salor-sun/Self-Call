package Cc;

import Ma.AbstractC1151c;
import java.util.Iterator;

/* JADX INFO: renamed from: Cc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0708f {
    public static final void a(Qa.i iVar, Throwable th) {
        Iterator it = AbstractC0707e.a().iterator();
        while (it.hasNext()) {
            try {
                ((p336xc.K) it.next()).a0(iVar, th);
            } catch (Throwable th2) {
                AbstractC0707e.b(p336xc.L.b(th, th2));
            }
        }
        try {
            AbstractC1151c.a(th, new C0709g(iVar));
        } catch (Throwable unused) {
        }
        AbstractC0707e.b(th);
    }
}
