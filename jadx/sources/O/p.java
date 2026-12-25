package O;

import Ma.D;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f11811a = new AtomicReference(q.f11814a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f11812b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f11813c;

    public final Object a() {
        long jA = u.a();
        return jA == t.a() ? this.f11813c : ((s) this.f11811a.get()).b(jA);
    }

    public final void b(Object obj) {
        long jA = u.a();
        if (jA == t.a()) {
            this.f11813c = obj;
            return;
        }
        synchronized (this.f11812b) {
            s sVar = (s) this.f11811a.get();
            if (sVar.d(jA, obj)) {
                return;
            }
            this.f11811a.set(sVar.c(jA, obj));
            D d10 = D.f10906a;
        }
    }
}
