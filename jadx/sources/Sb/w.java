package Sb;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public class w extends AbstractList implements RandomAccess, n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f16369q;

    class a implements ListIterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        ListIterator f16370q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f16371r;

        a(int i10) {
            this.f16371r = i10;
            this.f16370q = w.this.f16369q.listIterator(i10);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f16370q.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return (String) this.f16370q.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f16370q.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f16370q.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f16370q.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f16370q.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Iterator f16373q;

        b() {
            this.f16373q = w.this.f16369q.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f16373q.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16373q.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public w(n nVar) {
        this.f16369q = nVar;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        return (String) this.f16369q.get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }

    @Override // Sb.n
    public List m() {
        return this.f16369q.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f16369q.size();
    }

    @Override // Sb.n
    public void t(d dVar) {
        throw new UnsupportedOperationException();
    }

    @Override // Sb.n
    public d v(int i10) {
        return this.f16369q.v(i10);
    }

    @Override // Sb.n
    public n K() {
        return this;
    }
}
