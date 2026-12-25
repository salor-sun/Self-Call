package p024b9;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p067e9.d;
import p067e9.k;
import p067e9.l;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27296a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f27297b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f27298c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f27299d = false;

    public b(Collection collection, Collection collection2) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            e((d) it.next());
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            f((l) it2.next());
        }
    }

    public synchronized void a() {
        if (!this.f27299d) {
            c();
            this.f27299d = true;
        }
    }

    public Object b(Class cls) {
        return this.f27296a.get(cls);
    }

    public void c() {
        ArrayList arrayList = new ArrayList(this.f27296a.values());
        Iterator it = this.f27298c.iterator();
        while (it.hasNext()) {
            k kVar = (k) ((WeakReference) it.next()).get();
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((k) it2.next()).c(this);
        }
    }

    public void d() {
        ArrayList arrayList = new ArrayList(this.f27296a.values());
        Iterator it = this.f27298c.iterator();
        while (it.hasNext()) {
            k kVar = (k) ((WeakReference) it.next()).get();
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((k) it2.next()).d();
        }
    }

    public void e(d dVar) {
        Iterator it = dVar.e().iterator();
        while (it.hasNext()) {
            this.f27296a.put((Class) it.next(), dVar);
        }
    }

    public void f(l lVar) {
        this.f27297b.put(lVar.getName(), lVar);
    }
}
