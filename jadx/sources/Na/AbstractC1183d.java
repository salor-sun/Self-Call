package Na;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Na.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1183d extends AbstractC1181b implements List, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f11663q = new a(null);

    /* JADX INFO: renamed from: Na.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                throw new IndexOutOfBoundsException("startIndex: " + i10 + ", endIndex: " + i11 + ", size: " + i12);
            }
            if (i10 <= i11) {
                return;
            }
            throw new IllegalArgumentException("startIndex: " + i10 + " > endIndex: " + i11);
        }

        public final void b(int i10, int i11) {
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException("index: " + i10 + ", size: " + i11);
            }
        }

        public final void c(int i10, int i11) {
            if (i10 < 0 || i10 > i11) {
                throw new IndexOutOfBoundsException("index: " + i10 + ", size: " + i11);
            }
        }

        public final void d(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                throw new IndexOutOfBoundsException("fromIndex: " + i10 + ", toIndex: " + i11 + ", size: " + i12);
            }
            if (i10 <= i11) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i10 + " > toIndex: " + i11);
        }

        public final int e(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - 2147483639 > 0) {
                return i11 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            return i12;
        }

        public final boolean f(Collection collection, Collection collection2) {
            p026bb.n.g(collection, "c");
            p026bb.n.g(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator it = collection2.iterator();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!p026bb.n.c(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int g(Collection collection) {
            p026bb.n.g(collection, "c");
            Iterator it = collection.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            }
            return iHashCode;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Na.d$b */
    private class b implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f11664q;

        public b() {
        }

        protected final int a() {
            return this.f11664q;
        }

        protected final void b(int i10) {
            this.f11664q = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11664q < AbstractC1183d.this.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            AbstractC1183d abstractC1183d = AbstractC1183d.this;
            int i10 = this.f11664q;
            this.f11664q = i10 + 1;
            return abstractC1183d.get(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: Na.d$c */
    private class c extends b implements ListIterator, p040cb.a {
        public c(int i10) {
            super();
            AbstractC1183d.f11663q.c(i10, AbstractC1183d.this.size());
            b(i10);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            AbstractC1183d abstractC1183d = AbstractC1183d.this;
            b(a() - 1);
            return abstractC1183d.get(a());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: Na.d$d, reason: collision with other inner class name */
    private static final class C0168d extends AbstractC1183d implements RandomAccess {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final AbstractC1183d f11667r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f11668s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f11669t;

        public C0168d(AbstractC1183d abstractC1183d, int i10, int i11) {
            p026bb.n.g(abstractC1183d, "list");
            this.f11667r = abstractC1183d;
            this.f11668s = i10;
            AbstractC1183d.f11663q.d(i10, i11, abstractC1183d.size());
            this.f11669t = i11 - i10;
        }

        @Override // Na.AbstractC1181b
        public int b() {
            return this.f11669t;
        }

        @Override // Na.AbstractC1183d, java.util.List
        public Object get(int i10) {
            AbstractC1183d.f11663q.b(i10, this.f11669t);
            return this.f11667r.get(this.f11668s + i10);
        }

        @Override // Na.AbstractC1183d, java.util.List, J.c
        public List subList(int i10, int i11) {
            AbstractC1183d.f11663q.d(i10, i11, this.f11669t);
            AbstractC1183d abstractC1183d = this.f11667r;
            int i12 = this.f11668s;
            return new C0168d(abstractC1183d, i10 + i12, i12 + i11);
        }
    }

    protected AbstractC1183d() {
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return f11663q.f(this, (Collection) obj);
        }
        return false;
    }

    public abstract Object get(int i10);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f11663q.g(this);
    }

    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (p026bb.n.c(it.next(), obj)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (p026bb.n.c(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public Object remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public List subList(int i10, int i11) {
        return new C0168d(this, i10, i11);
    }

    public ListIterator listIterator(int i10) {
        return new c(i10);
    }
}
