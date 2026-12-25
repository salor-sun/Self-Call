package p225q;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import p026bb.n;
import p040cb.a;

/* JADX INFO: loaded from: classes.dex */
class B implements Map, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Z f41638q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C2862g f41639r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private r f41640s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private i0 f41641t;

    public B(Z z10) {
        n.g(z10, "parent");
        this.f41638q = z10;
    }

    public Set a() {
        C2862g c2862g = this.f41639r;
        if (c2862g != null) {
            return c2862g;
        }
        C2862g c2862g2 = new C2862g(this.f41638q);
        this.f41639r = c2862g2;
        return c2862g2;
    }

    public Set b() {
        r rVar = this.f41640s;
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(this.f41638q);
        this.f41640s = rVar2;
        return rVar2;
    }

    public int c() {
        return this.f41638q.f41704e;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f41638q.c(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f41638q.d(obj);
    }

    public Collection d() {
        i0 i0Var = this.f41641t;
        if (i0Var != null) {
            return i0Var;
        }
        i0 i0Var2 = new i0(this.f41638q);
        this.f41641t = i0Var2;
        return i0Var2;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return a();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return n.c(this.f41638q, ((B) obj).f41638q);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f41638q.e(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f41638q.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f41638q.h();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return b();
    }

    @Override // java.util.Map
    public Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return c();
    }

    public String toString() {
        return this.f41638q.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return d();
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
