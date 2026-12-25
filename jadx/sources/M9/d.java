package M9;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f10901a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference f10902b = new WeakReference(null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(e eVar, androidx.appcompat.app.c cVar) {
        eVar.a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(d dVar, androidx.appcompat.app.c cVar) {
        Iterator it = dVar.f10901a.iterator();
        n.f(it, "iterator(...)");
        while (it.hasNext()) {
            ((e) it.next()).a(cVar);
        }
    }

    @Override // M9.a
    public void a(final e eVar) {
        n.g(eVar, "listener");
        this.f10901a.add(eVar);
        final androidx.appcompat.app.c cVar = (androidx.appcompat.app.c) this.f10902b.get();
        if (cVar != null) {
            cVar.runOnUiThread(new Runnable() { // from class: M9.b
                @Override // java.lang.Runnable
                public final void run() {
                    d.e(eVar, cVar);
                }
            });
        }
    }

    @Override // M9.a
    public void b(e eVar) {
        n.g(eVar, "listener");
        this.f10901a.remove(eVar);
    }

    public final void f(final androidx.appcompat.app.c cVar) {
        n.g(cVar, "activity");
        this.f10902b = new WeakReference(cVar);
        cVar.runOnUiThread(new Runnable() { // from class: M9.c
            @Override // java.lang.Runnable
            public final void run() {
                d.g(this.f10899q, cVar);
            }
        });
    }
}
