package L9;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Iterator f8605q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Iterator f8606r;

    public d(Iterator it, Iterator it2) {
        p026bb.n.g(it, "first");
        p026bb.n.g(it2, "second");
        this.f8605q = it;
        this.f8606r = it2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8605q.hasNext() || this.f8606r.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.f8605q.hasNext() ? this.f8605q.next() : this.f8606r.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
