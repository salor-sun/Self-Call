package S3;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class s implements l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Set f16176q = Collections.newSetFromMap(new WeakHashMap());

    @Override // S3.l
    public void a() {
        Iterator it = Z3.l.k(this.f16176q).iterator();
        while (it.hasNext()) {
            ((W3.d) it.next()).a();
        }
    }

    @Override // S3.l
    public void c() {
        Iterator it = Z3.l.k(this.f16176q).iterator();
        while (it.hasNext()) {
            ((W3.d) it.next()).c();
        }
    }

    @Override // S3.l
    public void d() {
        Iterator it = Z3.l.k(this.f16176q).iterator();
        while (it.hasNext()) {
            ((W3.d) it.next()).d();
        }
    }

    public void i() {
        this.f16176q.clear();
    }

    public List l() {
        return Z3.l.k(this.f16176q);
    }

    public void n(W3.d dVar) {
        this.f16176q.add(dVar);
    }

    public void o(W3.d dVar) {
        this.f16176q.remove(dVar);
    }
}
