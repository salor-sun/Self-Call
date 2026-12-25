package Oa;

import Na.AbstractC1183d;
import Na.AbstractC1187h;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC1187h implements List, RandomAccess, Serializable, p040cb.d {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final C0173b f12357t = new C0173b(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final b f12358u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f12359q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f12360r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f12361s;

    public static final class a extends AbstractC1187h implements List, RandomAccess, Serializable, p040cb.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Object[] f12362q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f12363r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f12364s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final a f12365t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final b f12366u;

        /* JADX INFO: renamed from: Oa.b$a$a, reason: collision with other inner class name */
        private static final class C0172a implements ListIterator, p040cb.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final a f12367q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f12368r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f12369s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private int f12370t;

            public C0172a(a aVar, int i10) {
                n.g(aVar, "list");
                this.f12367q = aVar;
                this.f12368r = i10;
                this.f12369s = -1;
                this.f12370t = ((AbstractList) aVar).modCount;
            }

            private final void a() {
                if (((AbstractList) this.f12367q.f12366u).modCount != this.f12370t) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                a();
                a aVar = this.f12367q;
                int i10 = this.f12368r;
                this.f12368r = i10 + 1;
                aVar.add(i10, obj);
                this.f12369s = -1;
                this.f12370t = ((AbstractList) this.f12367q).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f12368r < this.f12367q.f12364s;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f12368r > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                a();
                if (this.f12368r >= this.f12367q.f12364s) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f12368r;
                this.f12368r = i10 + 1;
                this.f12369s = i10;
                return this.f12367q.f12362q[this.f12367q.f12363r + this.f12369s];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f12368r;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                a();
                int i10 = this.f12368r;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f12368r = i11;
                this.f12369s = i11;
                return this.f12367q.f12362q[this.f12367q.f12363r + this.f12369s];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f12368r - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                a();
                int i10 = this.f12369s;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f12367q.b(i10);
                this.f12368r = this.f12369s;
                this.f12369s = -1;
                this.f12370t = ((AbstractList) this.f12367q).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                a();
                int i10 = this.f12369s;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f12367q.set(i10, obj);
            }
        }

        public a(Object[] objArr, int i10, int i11, a aVar, b bVar) {
            n.g(objArr, "backing");
            n.g(bVar, "root");
            this.f12362q = objArr;
            this.f12363r = i10;
            this.f12364s = i11;
            this.f12365t = aVar;
            this.f12366u = bVar;
            ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
        }

        private final boolean B(List list) {
            return Oa.c.h(this.f12362q, this.f12363r, this.f12364s, list);
        }

        private final boolean C() {
            return this.f12366u.f12361s;
        }

        private final void E() {
            ((AbstractList) this).modCount++;
        }

        private final Object F(int i10) {
            E();
            a aVar = this.f12365t;
            Object objF = aVar != null ? aVar.F(i10) : this.f12366u.M(i10);
            this.f12364s--;
            return objF;
        }

        private final void G(int i10, int i11) {
            if (i11 > 0) {
                E();
            }
            a aVar = this.f12365t;
            if (aVar != null) {
                aVar.G(i10, i11);
            } else {
                this.f12366u.N(i10, i11);
            }
            this.f12364s -= i11;
        }

        private final int H(int i10, int i11, Collection collection, boolean z10) {
            a aVar = this.f12365t;
            int iH = aVar != null ? aVar.H(i10, i11, collection, z10) : this.f12366u.O(i10, i11, collection, z10);
            if (iH > 0) {
                E();
            }
            this.f12364s -= iH;
            return iH;
        }

        private final void s(int i10, Collection collection, int i11) {
            E();
            a aVar = this.f12365t;
            if (aVar != null) {
                aVar.s(i10, collection, i11);
            } else {
                this.f12366u.B(i10, collection, i11);
            }
            this.f12362q = this.f12366u.f12359q;
            this.f12364s += i11;
        }

        private final void x(int i10, Object obj) {
            E();
            a aVar = this.f12365t;
            if (aVar != null) {
                aVar.x(i10, obj);
            } else {
                this.f12366u.C(i10, obj);
            }
            this.f12362q = this.f12366u.f12359q;
            this.f12364s++;
        }

        private final void y() {
            if (((AbstractList) this.f12366u).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void z() {
            if (C()) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // Na.AbstractC1187h
        public int a() {
            y();
            return this.f12364s;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            z();
            y();
            x(this.f12363r + this.f12364s, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection collection) {
            n.g(collection, "elements");
            z();
            y();
            int size = collection.size();
            s(this.f12363r + this.f12364s, collection, size);
            return size > 0;
        }

        @Override // Na.AbstractC1187h
        public Object b(int i10) {
            z();
            y();
            AbstractC1183d.f11663q.b(i10, this.f12364s);
            return F(this.f12363r + i10);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            z();
            y();
            G(this.f12363r, this.f12364s);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            y();
            if (obj != this) {
                return (obj instanceof List) && B((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            y();
            AbstractC1183d.f11663q.b(i10, this.f12364s);
            return this.f12362q[this.f12363r + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            y();
            return Oa.c.i(this.f12362q, this.f12363r, this.f12364s);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            y();
            for (int i10 = 0; i10 < this.f12364s; i10++) {
                if (n.c(this.f12362q[this.f12363r + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            y();
            return this.f12364s == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            y();
            for (int i10 = this.f12364s - 1; i10 >= 0; i10--) {
                if (n.c(this.f12362q[this.f12363r + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            z();
            y();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                b(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection collection) {
            n.g(collection, "elements");
            z();
            y();
            return H(this.f12363r, this.f12364s, collection, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection collection) {
            n.g(collection, "elements");
            z();
            y();
            return H(this.f12363r, this.f12364s, collection, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i10, Object obj) {
            z();
            y();
            AbstractC1183d.f11663q.b(i10, this.f12364s);
            Object[] objArr = this.f12362q;
            int i11 = this.f12363r;
            Object obj2 = objArr[i11 + i10];
            objArr[i11 + i10] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i10, int i11) {
            AbstractC1183d.f11663q.d(i10, i11, this.f12364s);
            return new a(this.f12362q, this.f12363r + i10, i11 - i10, this, this.f12366u);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] objArr) {
            n.g(objArr, "array");
            y();
            int length = objArr.length;
            int i10 = this.f12364s;
            if (length >= i10) {
                Object[] objArr2 = this.f12362q;
                int i11 = this.f12363r;
                AbstractC1193n.l(objArr2, objArr, 0, i11, i10 + i11);
                return AbstractC1199u.f(this.f12364s, objArr);
            }
            Object[] objArr3 = this.f12362q;
            int i12 = this.f12363r;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr3, i12, i10 + i12, objArr.getClass());
            n.f(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            y();
            return Oa.c.j(this.f12362q, this.f12363r, this.f12364s, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i10) {
            y();
            AbstractC1183d.f11663q.c(i10, this.f12364s);
            return new C0172a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, Object obj) {
            z();
            y();
            AbstractC1183d.f11663q.c(i10, this.f12364s);
            x(this.f12363r + i10, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, Collection collection) {
            n.g(collection, "elements");
            z();
            y();
            AbstractC1183d.f11663q.c(i10, this.f12364s);
            int size = collection.size();
            s(this.f12363r + i10, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            y();
            Object[] objArr = this.f12362q;
            int i10 = this.f12363r;
            return AbstractC1193n.s(objArr, i10, this.f12364s + i10);
        }
    }

    /* JADX INFO: renamed from: Oa.b$b, reason: collision with other inner class name */
    private static final class C0173b {
        public /* synthetic */ C0173b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0173b() {
        }
    }

    private static final class c implements ListIterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final b f12371q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f12372r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f12373s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f12374t;

        public c(b bVar, int i10) {
            n.g(bVar, "list");
            this.f12371q = bVar;
            this.f12372r = i10;
            this.f12373s = -1;
            this.f12374t = ((AbstractList) bVar).modCount;
        }

        private final void a() {
            if (((AbstractList) this.f12371q).modCount != this.f12374t) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            a();
            b bVar = this.f12371q;
            int i10 = this.f12372r;
            this.f12372r = i10 + 1;
            bVar.add(i10, obj);
            this.f12373s = -1;
            this.f12374t = ((AbstractList) this.f12371q).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f12372r < this.f12371q.f12360r;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f12372r > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            a();
            if (this.f12372r >= this.f12371q.f12360r) {
                throw new NoSuchElementException();
            }
            int i10 = this.f12372r;
            this.f12372r = i10 + 1;
            this.f12373s = i10;
            return this.f12371q.f12359q[this.f12373s];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f12372r;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            a();
            int i10 = this.f12372r;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f12372r = i11;
            this.f12373s = i11;
            return this.f12371q.f12359q[this.f12373s];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f12372r - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            int i10 = this.f12373s;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f12371q.b(i10);
            this.f12372r = this.f12373s;
            this.f12373s = -1;
            this.f12374t = ((AbstractList) this.f12371q).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            a();
            int i10 = this.f12373s;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f12371q.set(i10, obj);
        }
    }

    static {
        b bVar = new b(0);
        bVar.f12361s = true;
        f12358u = bVar;
    }

    public b(int i10) {
        this.f12359q = Oa.c.d(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(int i10, Collection collection, int i11) {
        L();
        J(i10, i11);
        Iterator it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f12359q[i10 + i12] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i10, Object obj) {
        L();
        J(i10, 1);
        this.f12359q[i10] = obj;
    }

    private final void F() {
        if (this.f12361s) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean G(List list) {
        return Oa.c.h(this.f12359q, 0, this.f12360r, list);
    }

    private final void H(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f12359q;
        if (i10 > objArr.length) {
            this.f12359q = Oa.c.e(this.f12359q, AbstractC1183d.f11663q.e(objArr.length, i10));
        }
    }

    private final void I(int i10) {
        H(this.f12360r + i10);
    }

    private final void J(int i10, int i11) {
        I(i11);
        Object[] objArr = this.f12359q;
        AbstractC1193n.l(objArr, objArr, i10 + i11, i10, this.f12360r);
        this.f12360r += i11;
    }

    private final void L() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object M(int i10) {
        L();
        Object[] objArr = this.f12359q;
        Object obj = objArr[i10];
        AbstractC1193n.l(objArr, objArr, i10, i10 + 1, this.f12360r);
        Oa.c.f(this.f12359q, this.f12360r - 1);
        this.f12360r--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(int i10, int i11) {
        if (i11 > 0) {
            L();
        }
        Object[] objArr = this.f12359q;
        AbstractC1193n.l(objArr, objArr, i10, i10 + i11, this.f12360r);
        Object[] objArr2 = this.f12359q;
        int i12 = this.f12360r;
        Oa.c.g(objArr2, i12 - i11, i12);
        this.f12360r -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int i10, int i11, Collection collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f12359q[i14]) == z10) {
                Object[] objArr = this.f12359q;
                i12++;
                objArr[i13 + i10] = objArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        Object[] objArr2 = this.f12359q;
        AbstractC1193n.l(objArr2, objArr2, i10 + i13, i11 + i10, this.f12360r);
        Object[] objArr3 = this.f12359q;
        int i16 = this.f12360r;
        Oa.c.g(objArr3, i16 - i15, i16);
        if (i15 > 0) {
            L();
        }
        this.f12360r -= i15;
        return i15;
    }

    public final List E() {
        F();
        this.f12361s = true;
        return this.f12360r > 0 ? this : f12358u;
    }

    @Override // Na.AbstractC1187h
    public int a() {
        return this.f12360r;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        F();
        C(this.f12360r, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        n.g(collection, "elements");
        F();
        int size = collection.size();
        B(this.f12360r, collection, size);
        return size > 0;
    }

    @Override // Na.AbstractC1187h
    public Object b(int i10) {
        F();
        AbstractC1183d.f11663q.b(i10, this.f12360r);
        return M(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        F();
        N(0, this.f12360r);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && G((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        AbstractC1183d.f11663q.b(i10, this.f12360r);
        return this.f12359q[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return Oa.c.i(this.f12359q, 0, this.f12360r);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f12360r; i10++) {
            if (n.c(this.f12359q[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f12360r == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.f12360r - 1; i10 >= 0; i10--) {
            if (n.c(this.f12359q[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        F();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        n.g(collection, "elements");
        F();
        return O(0, this.f12360r, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        n.g(collection, "elements");
        F();
        return O(0, this.f12360r, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        F();
        AbstractC1183d.f11663q.b(i10, this.f12360r);
        Object[] objArr = this.f12359q;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i10, int i11) {
        AbstractC1183d.f11663q.d(i10, i11, this.f12360r);
        return new a(this.f12359q, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        n.g(objArr, "array");
        int length = objArr.length;
        int i10 = this.f12360r;
        if (length >= i10) {
            AbstractC1193n.l(this.f12359q, objArr, 0, 0, i10);
            return AbstractC1199u.f(this.f12360r, objArr);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f12359q, 0, i10, objArr.getClass());
        n.f(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return Oa.c.j(this.f12359q, 0, this.f12360r, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        AbstractC1183d.f11663q.c(i10, this.f12360r);
        return new c(this, i10);
    }

    public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        F();
        AbstractC1183d.f11663q.c(i10, this.f12360r);
        C(i10, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        n.g(collection, "elements");
        F();
        AbstractC1183d.f11663q.c(i10, this.f12360r);
        int size = collection.size();
        B(i10, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return AbstractC1193n.s(this.f12359q, 0, this.f12360r);
    }
}
