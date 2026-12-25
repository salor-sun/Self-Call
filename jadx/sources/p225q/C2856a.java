package p225q;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p239r.a;

/* JADX INFO: renamed from: q.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2856a extends f0 implements Map {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    C0554a f41705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c f41706u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    e f41707v;

    /* JADX INFO: renamed from: q.a$a, reason: collision with other inner class name */
    final class C0554a extends AbstractSet {
        C0554a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C2856a.this.new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2856a.this.size();
        }
    }

    /* JADX INFO: renamed from: q.a$b */
    final class b extends AbstractC2864i {
        b() {
            super(C2856a.this.size());
        }

        @Override // p225q.AbstractC2864i
        protected Object a(int i10) {
            return C2856a.this.g(i10);
        }

        @Override // p225q.AbstractC2864i
        protected void b(int i10) {
            C2856a.this.i(i10);
        }
    }

    /* JADX INFO: renamed from: q.a$d */
    final class d implements Iterator, Map.Entry {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f41711q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f41712r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f41713s;

        d() {
            this.f41711q = C2856a.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f41712r++;
            this.f41713s = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f41713s) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a.c(entry.getKey(), C2856a.this.g(this.f41712r)) && a.c(entry.getValue(), C2856a.this.l(this.f41712r));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.f41713s) {
                return C2856a.this.g(this.f41712r);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.f41713s) {
                return C2856a.this.l(this.f41712r);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f41712r < this.f41711q;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f41713s) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objG = C2856a.this.g(this.f41712r);
            Object objL = C2856a.this.l(this.f41712r);
            return (objG == null ? 0 : objG.hashCode()) ^ (objL != null ? objL.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f41713s) {
                throw new IllegalStateException();
            }
            C2856a.this.i(this.f41712r);
            this.f41712r--;
            this.f41711q--;
            this.f41713s = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.f41713s) {
                return C2856a.this.k(this.f41712r, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: q.a$f */
    final class f extends AbstractC2864i {
        f() {
            super(C2856a.this.size());
        }

        @Override // p225q.AbstractC2864i
        protected Object a(int i10) {
            return C2856a.this.l(i10);
        }

        @Override // p225q.AbstractC2864i
        protected void b(int i10) {
            C2856a.this.i(i10);
        }
    }

    public C2856a() {
    }

    static boolean n(Set set, Object obj) {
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

    @Override // p225q.f0, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // p225q.f0, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        C0554a c0554a = this.f41705t;
        if (c0554a != null) {
            return c0554a;
        }
        C0554a c0554a2 = new C0554a();
        this.f41705t = c0554a2;
        return c0554a2;
    }

    @Override // p225q.f0, java.util.Map
    public Object get(Object obj) {
        return super.get(obj);
    }

    @Override // java.util.Map
    public Set keySet() {
        c cVar = this.f41706u;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f41706u = cVar2;
        return cVar2;
    }

    public boolean m(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean o(Collection collection) {
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    public boolean p(Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(g(size2))) {
                i(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        b(size() + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // p225q.f0, java.util.Map
    public Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Map
    public Collection values() {
        e eVar = this.f41707v;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f41707v = eVar2;
        return eVar2;
    }

    public C2856a(int i10) {
        super(i10);
    }

    /* JADX INFO: renamed from: q.a$c */
    final class c implements Set {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C2856a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C2856a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return C2856a.this.m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C2856a.n(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C2856a.this.size() - 1; size >= 0; size--) {
                Object objG = C2856a.this.g(size);
                iHashCode += objG == null ? 0 : objG.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C2856a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C2856a.this.new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iD = C2856a.this.d(obj);
            if (iD < 0) {
                return false;
            }
            C2856a.this.i(iD);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return C2856a.this.o(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return C2856a.this.p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C2856a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = C2856a.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C2856a.this.g(i10);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C2856a.this.g(i10);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* JADX INFO: renamed from: q.a$e */
    final class e implements Collection {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C2856a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C2856a.this.a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C2856a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C2856a.this.new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iA = C2856a.this.a(obj);
            if (iA < 0) {
                return false;
            }
            C2856a.this.i(iA);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = C2856a.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (collection.contains(C2856a.this.l(i10))) {
                    C2856a.this.i(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = C2856a.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (!collection.contains(C2856a.this.l(i10))) {
                    C2856a.this.i(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public int size() {
            return C2856a.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = C2856a.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C2856a.this.l(i10);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C2856a.this.l(i10);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    public C2856a(f0 f0Var) {
        super(f0Var);
    }
}
