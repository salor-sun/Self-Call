package Q;

import G.S0;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p026bb.AbstractC1949g;

/* JADX INFO: loaded from: classes.dex */
public final class Y implements List, p040cb.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final F f13186q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f13187r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13188s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f13189t;

    public static final class a implements ListIterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p026bb.B f13190q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Y f13191r;

        a(p026bb.B b10, Y y10) {
            this.f13190q = b10;
            this.f13191r = y10;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void add(Object obj) {
            G.j();
            throw new Ma.g();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            G.j();
            throw new Ma.g();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void set(Object obj) {
            G.j();
            throw new Ma.g();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f13190q.f27315q < this.f13191r.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f13190q.f27315q >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            int i10 = this.f13190q.f27315q + 1;
            G.m(i10, this.f13191r.size());
            this.f13190q.f27315q = i10;
            return this.f13191r.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f13190q.f27315q + 1;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.f13190q.f27315q;
            G.m(i10, this.f13191r.size());
            this.f13190q.f27315q = i10 - 1;
            return this.f13191r.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f13190q.f27315q;
        }
    }

    public Y(F f10, int i10, int i11) {
        this.f13186q = f10;
        this.f13187r = i10;
        this.f13188s = G.h(f10);
        this.f13189t = i11 - i10;
    }

    private final void n() {
        if (G.h(this.f13186q) != this.f13188s) {
            throw new ConcurrentModificationException();
        }
    }

    public int a() {
        return this.f13189t;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        n();
        this.f13186q.add(this.f13187r + size(), obj);
        this.f13189t = size() + 1;
        this.f13188s = G.h(this.f13186q);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        n();
        boolean zAddAll = this.f13186q.addAll(i10 + this.f13187r, collection);
        if (zAddAll) {
            this.f13189t = size() + collection.size();
            this.f13188s = G.h(this.f13186q);
        }
        return zAddAll;
    }

    public Object b(int i10) {
        n();
        Object objRemove = this.f13186q.remove(this.f13187r + i10);
        this.f13189t = size() - 1;
        this.f13188s = G.h(this.f13186q);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        if (size() > 0) {
            n();
            F f10 = this.f13186q;
            int i10 = this.f13187r;
            f10.P(i10, size() + i10);
            this.f13189t = 0;
            this.f13188s = G.h(this.f13186q);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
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

    @Override // java.util.List
    public Object get(int i10) {
        n();
        G.m(i10, size());
        return this.f13186q.get(this.f13187r + i10);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        n();
        int i10 = this.f13187r;
        Iterator it = p111hb.g.q(i10, size() + i10).iterator();
        while (it.hasNext()) {
            int iNextInt = ((Na.N) it).nextInt();
            if (p026bb.n.c(obj, this.f13186q.get(iNextInt))) {
                return iNextInt - this.f13187r;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        n();
        int size = this.f13187r + size();
        do {
            size--;
            if (size < this.f13187r) {
                return -1;
            }
        } while (!p026bb.n.c(obj, this.f13186q.get(size)));
        return size - this.f13187r;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i10) {
        return b(i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        n();
        F f10 = this.f13186q;
        int i10 = this.f13187r;
        int iR = f10.R(collection, i10, size() + i10);
        if (iR > 0) {
            this.f13188s = G.h(this.f13186q);
            this.f13189t = size() - iR;
        }
        return iR > 0;
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        G.m(i10, size());
        n();
        Object obj2 = this.f13186q.set(i10 + this.f13187r, obj);
        this.f13188s = G.h(this.f13186q);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            S0.a("fromIndex or toIndex are out of bounds");
        }
        n();
        F f10 = this.f13186q;
        int i12 = this.f13187r;
        return new Y(f10, i10 + i12, i11 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return AbstractC1949g.a(this);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        n();
        p026bb.B b10 = new p026bb.B();
        b10.f27315q = i10 - 1;
        return new a(b10, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return AbstractC1949g.b(this, objArr);
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        n();
        this.f13186q.add(this.f13187r + i10, obj);
        this.f13189t = size() + 1;
        this.f13188s = G.h(this.f13186q);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
