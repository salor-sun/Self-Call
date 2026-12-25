package Na;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Na.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1192m extends AbstractC1187h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f11675t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Object[] f11676u = new Object[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object[] f11678r = f11676u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11679s;

    /* JADX INFO: renamed from: Na.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void B() {
        ((AbstractList) this).modCount++;
    }

    private final void E(int i10, int i11) {
        int iZ = z(this.f11677q + (i10 - 1));
        int iZ2 = z(this.f11677q + (i11 - 1));
        while (i10 > 0) {
            int i12 = iZ + 1;
            int iMin = Math.min(i10, Math.min(i12, iZ2 + 1));
            Object[] objArr = this.f11678r;
            int i13 = iZ2 - iMin;
            int i14 = iZ - iMin;
            AbstractC1196q.l(objArr, objArr, i13 + 1, i14 + 1, i12);
            iZ = x(i14);
            iZ2 = x(i13);
            i10 -= iMin;
        }
    }

    private final void F(int i10, int i11) {
        int iZ = z(this.f11677q + i11);
        int iZ2 = z(this.f11677q + i10);
        int size = size();
        while (true) {
            size -= i11;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f11678r;
            i11 = Math.min(size, Math.min(objArr.length - iZ, objArr.length - iZ2));
            Object[] objArr2 = this.f11678r;
            int i12 = iZ + i11;
            AbstractC1196q.l(objArr2, objArr2, iZ2, iZ, i12);
            iZ = z(i12);
            iZ2 = z(iZ2 + i11);
        }
    }

    private final void n(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f11678r.length;
        while (i10 < length && it.hasNext()) {
            this.f11678r[i10] = it.next();
            i10++;
        }
        int i11 = this.f11677q;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f11678r[i12] = it.next();
        }
        this.f11679s = size() + collection.size();
    }

    private final void o(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f11678r;
        AbstractC1196q.l(objArr2, objArr, 0, this.f11677q, objArr2.length);
        Object[] objArr3 = this.f11678r;
        int length = objArr3.length;
        int i11 = this.f11677q;
        AbstractC1196q.l(objArr3, objArr, length - i11, 0, i11);
        this.f11677q = 0;
        this.f11678r = objArr;
    }

    private final int p(int i10) {
        return i10 == 0 ? AbstractC1197s.X(this.f11678r) : i10 - 1;
    }

    private final void q(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f11678r;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f11676u) {
            this.f11678r = new Object[p111hb.g.e(i10, 10)];
        } else {
            o(AbstractC1183d.f11663q.e(objArr.length, i10));
        }
    }

    private final int r(int i10) {
        if (i10 == AbstractC1197s.X(this.f11678r)) {
            return 0;
        }
        return i10 + 1;
    }

    private final int x(int i10) {
        return i10 < 0 ? i10 + this.f11678r.length : i10;
    }

    private final void y(int i10, int i11) {
        if (i10 < i11) {
            AbstractC1196q.v(this.f11678r, null, i10, i11);
            return;
        }
        Object[] objArr = this.f11678r;
        AbstractC1196q.v(objArr, null, i10, objArr.length);
        AbstractC1196q.v(this.f11678r, null, 0, i11);
    }

    private final int z(int i10) {
        Object[] objArr = this.f11678r;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    public final Object C() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // Na.AbstractC1187h
    public int a() {
        return this.f11679s;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        p026bb.n.g(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        B();
        q(size() + collection.size());
        n(z(this.f11677q + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        B();
        q(size() + 1);
        int iP = p(this.f11677q);
        this.f11677q = iP;
        this.f11678r[iP] = obj;
        this.f11679s = size() + 1;
    }

    public final void addLast(Object obj) {
        B();
        q(size() + 1);
        this.f11678r[z(this.f11677q + size())] = obj;
        this.f11679s = size() + 1;
    }

    @Override // Na.AbstractC1187h
    public Object b(int i10) {
        AbstractC1183d.f11663q.b(i10, size());
        if (i10 == AbstractC1201w.n(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        B();
        int iZ = z(this.f11677q + i10);
        Object obj = this.f11678r[iZ];
        if (i10 < (size() >> 1)) {
            int i11 = this.f11677q;
            if (iZ >= i11) {
                Object[] objArr = this.f11678r;
                AbstractC1196q.l(objArr, objArr, i11 + 1, i11, iZ);
            } else {
                Object[] objArr2 = this.f11678r;
                AbstractC1196q.l(objArr2, objArr2, 1, 0, iZ);
                Object[] objArr3 = this.f11678r;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f11677q;
                AbstractC1196q.l(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f11678r;
            int i13 = this.f11677q;
            objArr4[i13] = null;
            this.f11677q = r(i13);
        } else {
            int iZ2 = z(this.f11677q + AbstractC1201w.n(this));
            if (iZ <= iZ2) {
                Object[] objArr5 = this.f11678r;
                AbstractC1196q.l(objArr5, objArr5, iZ, iZ + 1, iZ2 + 1);
            } else {
                Object[] objArr6 = this.f11678r;
                AbstractC1196q.l(objArr6, objArr6, iZ, iZ + 1, objArr6.length);
                Object[] objArr7 = this.f11678r;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC1196q.l(objArr7, objArr7, 0, 1, iZ2 + 1);
            }
            this.f11678r[iZ2] = null;
        }
        this.f11679s = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            B();
            y(this.f11677q, z(this.f11677q + size()));
        }
        this.f11677q = 0;
        this.f11679s = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        AbstractC1183d.f11663q.b(i10, size());
        return this.f11678r[z(this.f11677q + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i10;
        int iZ = z(this.f11677q + size());
        int length = this.f11677q;
        if (length < iZ) {
            while (length < iZ) {
                if (p026bb.n.c(obj, this.f11678r[length])) {
                    i10 = this.f11677q;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iZ) {
            return -1;
        }
        int length2 = this.f11678r.length;
        while (length < length2) {
            if (p026bb.n.c(obj, this.f11678r[length])) {
                i10 = this.f11677q;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iZ; i11++) {
            if (p026bb.n.c(obj, this.f11678r[i11])) {
                length = i11 + this.f11678r.length;
                i10 = this.f11677q;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f11678r[z(this.f11677q + AbstractC1201w.n(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iX;
        int i10;
        int iZ = z(this.f11677q + size());
        int i11 = this.f11677q;
        if (i11 < iZ) {
            iX = iZ - 1;
            if (i11 <= iX) {
                while (!p026bb.n.c(obj, this.f11678r[iX])) {
                    if (iX != i11) {
                        iX--;
                    }
                }
                i10 = this.f11677q;
                return iX - i10;
            }
            return -1;
        }
        if (i11 > iZ) {
            for (int i12 = iZ - 1; -1 < i12; i12--) {
                if (p026bb.n.c(obj, this.f11678r[i12])) {
                    iX = i12 + this.f11678r.length;
                    i10 = this.f11677q;
                    return iX - i10;
                }
            }
            iX = AbstractC1197s.X(this.f11678r);
            int i13 = this.f11677q;
            if (i13 <= iX) {
                while (!p026bb.n.c(obj, this.f11678r[iX])) {
                    if (iX != i13) {
                        iX--;
                    }
                }
                i10 = this.f11677q;
                return iX - i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iZ;
        p026bb.n.g(collection, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f11678r.length != 0) {
            int iZ2 = z(this.f11677q + size());
            int i10 = this.f11677q;
            if (i10 < iZ2) {
                iZ = i10;
                while (i10 < iZ2) {
                    Object obj = this.f11678r[i10];
                    if (collection.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f11678r[iZ] = obj;
                        iZ++;
                    }
                    i10++;
                }
                AbstractC1196q.v(this.f11678r, null, iZ, iZ2);
            } else {
                int length = this.f11678r.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f11678r;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (collection.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f11678r[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iZ = z(i11);
                for (int i12 = 0; i12 < iZ2; i12++) {
                    Object[] objArr2 = this.f11678r;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (collection.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f11678r[iZ] = obj3;
                        iZ = r(iZ);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                B();
                this.f11679s = x(iZ - this.f11677q);
            }
        }
        return z10;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        B();
        Object[] objArr = this.f11678r;
        int i10 = this.f11677q;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f11677q = r(i10);
        this.f11679s = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        B();
        int iZ = z(this.f11677q + AbstractC1201w.n(this));
        Object[] objArr = this.f11678r;
        Object obj = objArr[iZ];
        objArr[iZ] = null;
        this.f11679s = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        AbstractC1183d.f11663q.d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
            return;
        }
        if (i12 == 1) {
            b(i10);
            return;
        }
        B();
        if (i10 < size() - i11) {
            E(i10, i11);
            int iZ = z(this.f11677q + i12);
            y(this.f11677q, iZ);
            this.f11677q = iZ;
        } else {
            F(i10, i11);
            int iZ2 = z(this.f11677q + size());
            y(x(iZ2 - i12), iZ2);
        }
        this.f11679s = size() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iZ;
        p026bb.n.g(collection, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f11678r.length != 0) {
            int iZ2 = z(this.f11677q + size());
            int i10 = this.f11677q;
            if (i10 < iZ2) {
                iZ = i10;
                while (i10 < iZ2) {
                    Object obj = this.f11678r[i10];
                    if (collection.contains(obj)) {
                        this.f11678r[iZ] = obj;
                        iZ++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                AbstractC1196q.v(this.f11678r, null, iZ, iZ2);
            } else {
                int length = this.f11678r.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f11678r;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (collection.contains(obj2)) {
                        this.f11678r[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iZ = z(i11);
                for (int i12 = 0; i12 < iZ2; i12++) {
                    Object[] objArr2 = this.f11678r;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (collection.contains(obj3)) {
                        this.f11678r[iZ] = obj3;
                        iZ = r(iZ);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                B();
                this.f11679s = x(iZ - this.f11677q);
            }
        }
        return z10;
    }

    public final Object s() {
        if (isEmpty()) {
            return null;
        }
        return this.f11678r[z(this.f11677q + AbstractC1201w.n(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        AbstractC1183d.f11663q.b(i10, size());
        int iZ = z(this.f11677q + i10);
        Object[] objArr = this.f11678r;
        Object obj2 = objArr[iZ];
        objArr[iZ] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        p026bb.n.g(objArr, "array");
        if (objArr.length < size()) {
            objArr = AbstractC1194o.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int iZ = z(this.f11677q + size());
        int i10 = this.f11677q;
        if (i10 < iZ) {
            AbstractC1196q.q(this.f11678r, objArr2, 0, i10, iZ, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.f11678r;
            AbstractC1196q.l(objArr3, objArr2, 0, this.f11677q, objArr3.length);
            Object[] objArr4 = this.f11678r;
            AbstractC1196q.l(objArr4, objArr2, objArr4.length - this.f11677q, 0, iZ);
        }
        return AbstractC1200v.f(size(), objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        AbstractC1183d.f11663q.c(i10, size());
        if (i10 == size()) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        B();
        q(size() + 1);
        int iZ = z(this.f11677q + i10);
        if (i10 < ((size() + 1) >> 1)) {
            int iP = p(iZ);
            int iP2 = p(this.f11677q);
            int i11 = this.f11677q;
            if (iP >= i11) {
                Object[] objArr = this.f11678r;
                objArr[iP2] = objArr[i11];
                AbstractC1196q.l(objArr, objArr, i11, i11 + 1, iP + 1);
            } else {
                Object[] objArr2 = this.f11678r;
                AbstractC1196q.l(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                Object[] objArr3 = this.f11678r;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC1196q.l(objArr3, objArr3, 0, 1, iP + 1);
            }
            this.f11678r[iP] = obj;
            this.f11677q = iP2;
        } else {
            int iZ2 = z(this.f11677q + size());
            if (iZ < iZ2) {
                Object[] objArr4 = this.f11678r;
                AbstractC1196q.l(objArr4, objArr4, iZ + 1, iZ, iZ2);
            } else {
                Object[] objArr5 = this.f11678r;
                AbstractC1196q.l(objArr5, objArr5, 1, 0, iZ2);
                Object[] objArr6 = this.f11678r;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC1196q.l(objArr6, objArr6, iZ + 1, iZ, objArr6.length - 1);
            }
            this.f11678r[iZ] = obj;
        }
        this.f11679s = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        p026bb.n.g(collection, "elements");
        AbstractC1183d.f11663q.c(i10, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(collection);
        }
        B();
        q(size() + collection.size());
        int iZ = z(this.f11677q + size());
        int iZ2 = z(this.f11677q + i10);
        int size = collection.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f11677q;
            int length = i11 - size;
            if (iZ2 < i11) {
                Object[] objArr = this.f11678r;
                AbstractC1196q.l(objArr, objArr, length, i11, objArr.length);
                if (size >= iZ2) {
                    Object[] objArr2 = this.f11678r;
                    AbstractC1196q.l(objArr2, objArr2, objArr2.length - size, 0, iZ2);
                } else {
                    Object[] objArr3 = this.f11678r;
                    AbstractC1196q.l(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f11678r;
                    AbstractC1196q.l(objArr4, objArr4, 0, size, iZ2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f11678r;
                AbstractC1196q.l(objArr5, objArr5, length, i11, iZ2);
            } else {
                Object[] objArr6 = this.f11678r;
                length += objArr6.length;
                int i12 = iZ2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    AbstractC1196q.l(objArr6, objArr6, length, i11, iZ2);
                } else {
                    AbstractC1196q.l(objArr6, objArr6, length, i11, i11 + length2);
                    Object[] objArr7 = this.f11678r;
                    AbstractC1196q.l(objArr7, objArr7, 0, this.f11677q + length2, iZ2);
                }
            }
            this.f11677q = length;
            n(x(iZ2 - size), collection);
        } else {
            int i13 = iZ2 + size;
            if (iZ2 < iZ) {
                int i14 = size + iZ;
                Object[] objArr8 = this.f11678r;
                if (i14 <= objArr8.length) {
                    AbstractC1196q.l(objArr8, objArr8, i13, iZ2, iZ);
                } else if (i13 >= objArr8.length) {
                    AbstractC1196q.l(objArr8, objArr8, i13 - objArr8.length, iZ2, iZ);
                } else {
                    int length3 = iZ - (i14 - objArr8.length);
                    AbstractC1196q.l(objArr8, objArr8, 0, length3, iZ);
                    Object[] objArr9 = this.f11678r;
                    AbstractC1196q.l(objArr9, objArr9, i13, iZ2, length3);
                }
            } else {
                Object[] objArr10 = this.f11678r;
                AbstractC1196q.l(objArr10, objArr10, size, 0, iZ);
                Object[] objArr11 = this.f11678r;
                if (i13 >= objArr11.length) {
                    AbstractC1196q.l(objArr11, objArr11, i13 - objArr11.length, iZ2, objArr11.length);
                } else {
                    AbstractC1196q.l(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f11678r;
                    AbstractC1196q.l(objArr12, objArr12, i13, iZ2, objArr12.length - size);
                }
            }
            n(iZ2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
