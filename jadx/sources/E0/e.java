package E0;

import Na.AbstractC1199u;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1949g;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Collection, p040cb.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f4426s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final e f4427t = new e(AbstractC1199u.l());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f4428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f4429r;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a() {
            return g.a().a();
        }

        public final e b() {
            return e.f4427t;
        }

        private a() {
        }
    }

    public e(List list) {
        this.f4428q = list;
        this.f4429r = list.size();
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean b(d dVar) {
        return this.f4428q.contains(dVar);
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof d) {
            return b((d) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f4428q.containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && n.c(this.f4428q, ((e) obj).f4428q);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f4428q.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f4428q.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f4428q.iterator();
    }

    public final d n(int i10) {
        return (d) this.f4428q.get(i10);
    }

    public final List o() {
        return this.f4428q;
    }

    public int p() {
        return this.f4429r;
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
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return p();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return AbstractC1949g.a(this);
    }

    public String toString() {
        return "LocaleList(localeList=" + this.f4428q + ')';
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return AbstractC1949g.b(this, objArr);
    }
}
