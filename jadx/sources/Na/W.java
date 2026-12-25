package Na;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
class W extends AbstractC1183d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f11657r;

    public static final class a implements ListIterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ListIterator f11658q;

        a(int i10) {
            this.f11658q = W.this.f11657r.listIterator(C.V(W.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f11658q.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f11658q.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f11658q.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return C.U(W.this, this.f11658q.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f11658q.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return C.U(W.this, this.f11658q.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public W(List list) {
        p026bb.n.g(list, "delegate");
        this.f11657r = list;
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f11657r.size();
    }

    @Override // Na.AbstractC1183d, java.util.List
    public Object get(int i10) {
        return this.f11657r.get(C.T(this, i10));
    }

    @Override // Na.AbstractC1183d, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // Na.AbstractC1183d, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // Na.AbstractC1183d, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }
}
