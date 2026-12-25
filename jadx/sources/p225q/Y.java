package p225q;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p026bb.AbstractC1949g;
import p026bb.n;
import p040cb.a;

/* JADX INFO: loaded from: classes.dex */
abstract class Y implements Set, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final W f41699q;

    public Y(W w10) {
        n.g(w10, "parent");
        this.f41699q = w10;
    }

    public int a() {
        return this.f41699q.f41696g;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f41699q.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        n.g(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f41699q.a(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return n.c(this.f41699q, ((Y) obj).f41699q);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f41699q.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f41699q.d();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return AbstractC1949g.a(this);
    }

    public String toString() {
        return this.f41699q.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        n.g(objArr, "array");
        return AbstractC1949g.b(this, objArr);
    }
}
