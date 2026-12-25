package p023b8;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: b8.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1923f implements D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient Collection f27223q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private transient Set f27224r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private transient Collection f27225s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private transient Map f27226t;

    /* JADX INFO: renamed from: b8.f$a */
    class a extends F.b {
        a() {
        }

        @Override // b8.F.b
        D a() {
            return AbstractC1923f.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1923f.this.h();
        }
    }

    /* JADX INFO: renamed from: b8.f$b */
    class b extends AbstractCollection {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC1923f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC1923f.this.c(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1923f.this.j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC1923f.this.size();
        }
    }

    AbstractC1923f() {
    }

    @Override // p023b8.D
    public Collection a() {
        Collection collection = this.f27223q;
        if (collection != null) {
            return collection;
        }
        Collection collectionE = e();
        this.f27223q = collectionE;
        return collectionE;
    }

    @Override // p023b8.D
    public Map asMap() {
        Map map = this.f27226t;
        if (map != null) {
            return map;
        }
        Map mapD = d();
        this.f27226t = mapD;
        return mapD;
    }

    @Override // p023b8.D
    public boolean b(Object obj, Object obj2) {
        Collection collection = (Collection) asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean c(Object obj) {
        Iterator it = asMap().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Map d();

    abstract Collection e();

    public boolean equals(Object obj) {
        return F.a(this, obj);
    }

    abstract Set f();

    abstract Collection g();

    abstract Iterator h();

    public int hashCode() {
        return asMap().hashCode();
    }

    public Set i() {
        Set set = this.f27224r;
        if (set != null) {
            return set;
        }
        Set setF = f();
        this.f27224r = setF;
        return setF;
    }

    abstract Iterator j();

    @Override // p023b8.D
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    @Override // p023b8.D
    public Collection values() {
        Collection collection = this.f27225s;
        if (collection != null) {
            return collection;
        }
        Collection collectionG = g();
        this.f27225s = collectionG;
        return collectionG;
    }
}
