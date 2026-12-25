package L9;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Iterator f8612q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final j f8613r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f8614s;

    public k(Iterator it, j jVar) {
        p026bb.n.g(it, "iterator");
        p026bb.n.g(jVar, "filter");
        this.f8612q = it;
        this.f8613r = jVar;
        a();
    }

    private final void a() {
        while (this.f8612q.hasNext()) {
            Object next = this.f8612q.next();
            this.f8614s = next;
            if (this.f8613r.apply(next)) {
                return;
            }
        }
        this.f8614s = null;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8614s != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        Object obj = this.f8614s;
        p026bb.n.d(obj);
        a();
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
