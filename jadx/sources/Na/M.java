package Na;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class M implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Iterator f11652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11653r;

    public M(Iterator it) {
        p026bb.n.g(it, "iterator");
        this.f11652q = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final K next() {
        int i10 = this.f11653r;
        this.f11653r = i10 + 1;
        if (i10 < 0) {
            AbstractC1201w.v();
        }
        return new K(i10, this.f11652q.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11652q.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
