package p023b8;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import p009a8.l;

/* JADX INFO: renamed from: b8.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1935s extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object[] f27262q = new Object[0];

    /* JADX INFO: renamed from: b8.s$a */
    static abstract class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f27263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f27265c;

        a(int i10) {
            AbstractC1925h.b(i10, "initialCapacity");
            this.f27263a = new Object[i10];
            this.f27264b = 0;
        }

        private void g(int i10) {
            Object[] objArr = this.f27263a;
            int iC = b.c(objArr.length, this.f27264b + i10);
            if (iC > objArr.length || this.f27265c) {
                this.f27263a = Arrays.copyOf(this.f27263a, iC);
                this.f27265c = false;
            }
        }

        @Override // p023b8.AbstractC1935s.b
        public b b(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                g(collection.size());
                if (collection instanceof AbstractC1935s) {
                    this.f27264b = ((AbstractC1935s) collection).b(this.f27263a, this.f27264b);
                    return this;
                }
            }
            super.b(iterable);
            return this;
        }

        public a d(Object obj) {
            l.j(obj);
            g(1);
            Object[] objArr = this.f27263a;
            int i10 = this.f27264b;
            this.f27264b = i10 + 1;
            objArr[i10] = obj;
            return this;
        }

        public b e(Object... objArr) {
            f(objArr, objArr.length);
            return this;
        }

        final void f(Object[] objArr, int i10) {
            J.c(objArr, i10);
            g(i10);
            System.arraycopy(objArr, 0, this.f27263a, this.f27264b, i10);
            this.f27264b += i10;
        }
    }

    /* JADX INFO: renamed from: b8.s$b */
    public static abstract class b {
        b() {
        }

        static int c(int i10, int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
            }
            if (i11 <= i10) {
                return i10;
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public abstract b a(Object obj);

        public b b(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }
    }

    AbstractC1935s() {
    }

    public abstract AbstractC1937u a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    abstract int b(Object[] objArr, int i10);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    Object[] f() {
        return null;
    }

    int j() {
        throw new UnsupportedOperationException();
    }

    int n() {
        throw new UnsupportedOperationException();
    }

    abstract boolean o();

    /* JADX INFO: renamed from: p */
    public abstract Y iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f27262q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        l.j(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrF = f();
            if (objArrF != null) {
                return L.a(objArrF, n(), j(), objArr);
            }
            objArr = J.d(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        b(objArr, 0);
        return objArr;
    }
}
