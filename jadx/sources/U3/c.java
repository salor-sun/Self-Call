package U3;

import F3.i;
import F3.t;
import R3.g;
import Z3.j;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t f17355c = new t(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2856a f17356a = new C2856a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f17357b = new AtomicReference();

    private j b(Class cls, Class cls2, Class cls3) {
        j jVar = (j) this.f17357b.getAndSet(null);
        if (jVar == null) {
            jVar = new j();
        }
        jVar.a(cls, cls2, cls3);
        return jVar;
    }

    public t a(Class cls, Class cls2, Class cls3) {
        t tVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.f17356a) {
            tVar = (t) this.f17356a.get(jVarB);
        }
        this.f17357b.set(jVarB);
        return tVar;
    }

    public boolean c(t tVar) {
        return f17355c.equals(tVar);
    }

    public void d(Class cls, Class cls2, Class cls3, t tVar) {
        synchronized (this.f17356a) {
            C2856a c2856a = this.f17356a;
            j jVar = new j(cls, cls2, cls3);
            if (tVar == null) {
                tVar = f17355c;
            }
            c2856a.put(jVar, tVar);
        }
    }
}
