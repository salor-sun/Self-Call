package p225q;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p026bb.AbstractC1949g;
import p026bb.n;
import p040cb.a;

/* JADX INFO: loaded from: classes.dex */
abstract class d0 implements Set, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b0 f41729q;

    public d0(b0 b0Var) {
        n.g(b0Var, "parent");
        this.f41729q = b0Var;
    }

    public int a() {
        return this.f41729q.f41726d;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f41729q.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        n.g(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f41729q.a(it.next())) {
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
        return n.c(this.f41729q, ((d0) obj).f41729q);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f41729q.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f41729q.d();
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
        return this.f41729q.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        n.g(objArr, "array");
        return AbstractC1949g.b(this, objArr);
    }
}
