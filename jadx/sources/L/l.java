package L;

import Na.AbstractC1186g;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AbstractC1186g implements Collection, p040cb.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f8436q;

    public l(f fVar) {
        this.f8436q = fVar;
    }

    @Override // Na.AbstractC1186g
    public int a() {
        return this.f8436q.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f8436q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f8436q.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new m(this.f8436q);
    }
}
