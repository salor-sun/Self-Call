package Na;

import java.util.Collection;
import java.util.Iterator;
import p026bb.AbstractC1945c;
import p026bb.AbstractC1949g;

/* JADX INFO: renamed from: Na.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1191l implements Collection, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object[] f11673q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f11674r;

    public C1191l(Object[] objArr, boolean z10) {
        p026bb.n.g(objArr, "values");
        this.f11673q = objArr;
        this.f11674r = z10;
    }

    public int a() {
        return this.f11673q.length;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return AbstractC1197s.M(this.f11673q, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        p026bb.n.g(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f11673q.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return AbstractC1945c.a(this.f11673q);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        p026bb.n.g(objArr, "array");
        return AbstractC1949g.b(this, objArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC1200v.b(this.f11673q, this.f11674r);
    }
}
