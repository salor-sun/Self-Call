package U3;

import Z3.j;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17358a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2856a f17359b = new C2856a();

    public List a(Class cls, Class cls2, Class cls3) {
        List list;
        j jVar = (j) this.f17358a.getAndSet(null);
        if (jVar == null) {
            jVar = new j(cls, cls2, cls3);
        } else {
            jVar.a(cls, cls2, cls3);
        }
        synchronized (this.f17359b) {
            list = (List) this.f17359b.get(jVar);
        }
        this.f17358a.set(jVar);
        return list;
    }

    public void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f17359b) {
            this.f17359b.put(new j(cls, cls2, cls3), list);
        }
    }
}
