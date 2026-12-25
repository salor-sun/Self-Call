package Oa;

import Na.AbstractC1186g;
import java.util.Collection;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends AbstractC1186g implements Collection, p040cb.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f12399q;

    public g(d dVar) {
        n.g(dVar, "backing");
        this.f12399q = dVar;
    }

    @Override // Na.AbstractC1186g
    public int a() {
        return this.f12399q.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        n.g(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f12399q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f12399q.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f12399q.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f12399q.W();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.f12399q.U(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        n.g(collection, "elements");
        this.f12399q.r();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        n.g(collection, "elements");
        this.f12399q.r();
        return super.retainAll(collection);
    }
}
