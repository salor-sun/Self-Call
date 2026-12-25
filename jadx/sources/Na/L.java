package Na;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class L implements Iterable, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p012ab.a f11651q;

    public L(p012ab.a aVar) {
        p026bb.n.g(aVar, "iteratorFactory");
        this.f11651q = aVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new M((Iterator) this.f11651q.invoke());
    }
}
