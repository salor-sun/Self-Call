package p028c;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p012ab.a;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f27517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f27518b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f27519c;

    public v(boolean z10) {
        this.f27517a = z10;
    }

    public final void a(c cVar) {
        n.g(cVar, "cancellable");
        this.f27518b.add(cVar);
    }

    public final a b() {
        return this.f27519c;
    }

    public abstract void d();

    public void e(C1957b c1957b) {
        n.g(c1957b, "backEvent");
    }

    public void f(C1957b c1957b) {
        n.g(c1957b, "backEvent");
    }

    public final boolean g() {
        return this.f27517a;
    }

    public final void h() {
        Iterator it = this.f27518b.iterator();
        while (it.hasNext()) {
            ((c) it.next()).cancel();
        }
    }

    public final void i(c cVar) {
        n.g(cVar, "cancellable");
        this.f27518b.remove(cVar);
    }

    public final void j(boolean z10) {
        this.f27517a = z10;
        a aVar = this.f27519c;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void k(a aVar) {
        this.f27519c = aVar;
    }

    public void c() {
    }
}
