package L;

import Na.AbstractC1189j;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC1189j implements Set, p040cb.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f8435q;

    public j(f fVar) {
        this.f8435q = fVar;
    }

    @Override // Na.AbstractC1189j
    public int a() {
        return this.f8435q.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f8435q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f8435q.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new k(this.f8435q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (!this.f8435q.containsKey(obj)) {
            return false;
        }
        this.f8435q.remove(obj);
        return true;
    }
}
