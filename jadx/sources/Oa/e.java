package Oa;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f12397q;

    public e(d dVar) {
        n.g(dVar, "backing");
        this.f12397q = dVar;
    }

    @Override // Na.AbstractC1189j
    public int a() {
        return this.f12397q.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        n.g(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f12397q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        n.g(collection, "elements");
        return this.f12397q.t(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f12397q.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f12397q.z();
    }

    @Override // Oa.a
    public boolean n(Map.Entry entry) {
        n.g(entry, "element");
        return this.f12397q.v(entry);
    }

    @Override // Oa.a
    public boolean o(Map.Entry entry) {
        n.g(entry, "element");
        return this.f12397q.Q(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry entry) {
        n.g(entry, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        n.g(collection, "elements");
        this.f12397q.r();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        n.g(collection, "elements");
        this.f12397q.r();
        return super.retainAll(collection);
    }
}
