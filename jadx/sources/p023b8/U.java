package p023b8;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import p009a8.l;
import p009a8.m;
import p009a8.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class U {

    class a extends e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Set f27173q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Set f27174r;

        /* JADX INFO: renamed from: b8.U$a$a, reason: collision with other inner class name */
        class C0369a extends AbstractC1919b {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final Iterator f27175s;

            C0369a() {
                this.f27175s = a.this.f27173q.iterator();
            }

            @Override // p023b8.AbstractC1919b
            protected Object a() {
                while (this.f27175s.hasNext()) {
                    Object next = this.f27175s.next();
                    if (a.this.f27174r.contains(next)) {
                        return next;
                    }
                }
                return b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.f27173q = set;
            this.f27174r = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Y iterator() {
            return new C0369a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27173q.contains(obj) && this.f27174r.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return this.f27173q.containsAll(collection) && this.f27174r.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f27174r, this.f27173q);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f27173q.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f27174r.contains(it.next())) {
                    i10++;
                }
            }
            return i10;
        }
    }

    private static class b extends AbstractC1926i.a implements Set {
        b(Set set, m mVar) {
            super(set, mVar);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return U.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return U.d(this);
        }
    }

    private static class c extends b implements SortedSet {
        c(SortedSet sortedSet, m mVar) {
            super(sortedSet, mVar);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return ((SortedSet) this.f27231q).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return AbstractC1941y.h(this.f27231q.iterator(), this.f27232r);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return new c(((SortedSet) this.f27231q).headSet(obj), this.f27232r);
        }

        @Override // java.util.SortedSet
        public Object last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f27231q;
            while (true) {
                Object objLast = sortedSetHeadSet.last();
                if (this.f27232r.apply(objLast)) {
                    return objLast;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return new c(((SortedSet) this.f27231q).subSet(obj, obj2), this.f27232r);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return new c(((SortedSet) this.f27231q).tailSet(obj), this.f27232r);
        }
    }

    static abstract class d extends AbstractSet {
        d() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return U.i(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) l.j(collection));
        }
    }

    public static abstract class e extends AbstractSet {
        /* synthetic */ e(T t10) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        private e() {
        }
    }

    static boolean a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static Set b(Set set, m mVar) {
        if (set instanceof SortedSet) {
            return c((SortedSet) set, mVar);
        }
        if (!(set instanceof b)) {
            return new b((Set) l.j(set), (m) l.j(mVar));
        }
        b bVar = (b) set;
        return new b((Set) bVar.f27231q, n.b(bVar.f27232r, mVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SortedSet c(SortedSet sortedSet, m mVar) {
        if (!(sortedSet instanceof b)) {
            return new c((SortedSet) l.j(sortedSet), (m) l.j(mVar));
        }
        b bVar = (b) sortedSet;
        return new c((SortedSet) bVar.f27231q, n.b(bVar.f27232r, mVar));
    }

    static int d(Set set) {
        Iterator it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    public static e e(Set set, Set set2) {
        l.k(set, "set1");
        l.k(set2, "set2");
        return new a(set, set2);
    }

    public static HashSet f() {
        return new HashSet();
    }

    public static HashSet g(int i10) {
        return new HashSet(C.a(i10));
    }

    public static Set h() {
        return Collections.newSetFromMap(C.f());
    }

    static boolean i(Set set, Collection collection) {
        l.j(collection);
        if (collection instanceof G) {
            collection = ((G) collection).A();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? j(set, collection.iterator()) : AbstractC1941y.o(set.iterator(), collection);
    }

    static boolean j(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }
}
