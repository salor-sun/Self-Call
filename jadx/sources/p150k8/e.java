package p150k8;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends f implements Iterable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList f38525q = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof e) && ((e) obj).f38525q.equals(this.f38525q);
        }
        return true;
    }

    public int hashCode() {
        return this.f38525q.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f38525q.iterator();
    }

    public void q(f fVar) {
        if (fVar == null) {
            fVar = h.f38526q;
        }
        this.f38525q.add(fVar);
    }
}
