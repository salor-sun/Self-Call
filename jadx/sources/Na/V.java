package Na;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
final class V extends AbstractC1187h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f11654q;

    public static final class a implements ListIterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ListIterator f11655q;

        a(int i10) {
            this.f11655q = V.this.f11654q.listIterator(C.V(V.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f11655q.add(obj);
            this.f11655q.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f11655q.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f11655q.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f11655q.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return C.U(V.this, this.f11655q.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f11655q.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return C.U(V.this, this.f11655q.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f11655q.remove();
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f11655q.set(obj);
        }
    }

    public V(List list) {
        p026bb.n.g(list, "delegate");
        this.f11654q = list;
    }

    @Override // Na.AbstractC1187h
    public int a() {
        return this.f11654q.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        this.f11654q.add(C.V(this, i10), obj);
    }

    @Override // Na.AbstractC1187h
    public Object b(int i10) {
        return this.f11654q.remove(C.T(this, i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f11654q.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        return this.f11654q.get(C.T(this, i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        return this.f11654q.set(C.T(this, i10), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }
}
