package p294uc;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f44081a;

    public a(i iVar) {
        n.g(iVar, "sequence");
        this.f44081a = new AtomicReference(iVar);
    }

    @Override // p294uc.i
    public Iterator iterator() {
        i iVar = (i) this.f44081a.getAndSet(null);
        if (iVar != null) {
            return iVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
