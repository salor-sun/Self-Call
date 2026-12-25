package I;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p026bb.AbstractC1949g;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c implements RandomAccess {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f7229t = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object[] f7230q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f7231r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f7232s;

    private static final class a implements List, p040cb.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f7233q;

        public a(c cVar) {
            this.f7233q = cVar;
        }

        public int a() {
            return this.f7233q.o();
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            return this.f7233q.b(obj);
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            return this.f7233q.f(i10, collection);
        }

        public Object b(int i10) {
            d.a(this, i10);
            return this.f7233q.t(i10);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.f7233q.l();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.f7233q.m(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            return this.f7233q.n(collection);
        }

        @Override // java.util.List
        public Object get(int i10) {
            d.a(this, i10);
            return this.f7233q.f7230q[i10];
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.f7233q.p(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f7233q.o() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0101c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.f7233q.q(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new C0101c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return b(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            return this.f7233q.s(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            return this.f7233q.x(collection);
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            d.a(this, i10);
            return this.f7233q.y(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return a();
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            d.b(this, i10, i11);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return AbstractC1949g.a(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.f7233q.a(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            return this.f7233q.j(collection);
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            return new C0101c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.f7233q.r(obj);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return AbstractC1949g.b(this, objArr);
        }
    }

    private static final class b implements List, p040cb.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f7234q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f7235r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f7236s;

        public b(List list, int i10, int i11) {
            this.f7234q = list;
            this.f7235r = i10;
            this.f7236s = i11;
        }

        public int a() {
            return this.f7236s - this.f7235r;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            List list = this.f7234q;
            int i10 = this.f7236s;
            this.f7236s = i10 + 1;
            list.add(i10, obj);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            this.f7234q.addAll(i10 + this.f7235r, collection);
            int size = collection.size();
            this.f7236s += size;
            return size > 0;
        }

        public Object b(int i10) {
            d.a(this, i10);
            Object objRemove = this.f7234q.remove(i10 + this.f7235r);
            this.f7236s--;
            return objRemove;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i10 = this.f7236s - 1;
            int i11 = this.f7235r;
            if (i11 <= i10) {
                while (true) {
                    this.f7234q.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f7236s = this.f7235r;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i10 = this.f7236s;
            for (int i11 = this.f7235r; i11 < i10; i11++) {
                if (n.c(this.f7234q.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public Object get(int i10) {
            d.a(this, i10);
            return this.f7234q.get(i10 + this.f7235r);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i10 = this.f7236s;
            for (int i11 = this.f7235r; i11 < i10; i11++) {
                if (n.c(this.f7234q.get(i11), obj)) {
                    return i11 - this.f7235r;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f7236s == this.f7235r;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0101c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i10 = this.f7236s - 1;
            int i11 = this.f7235r;
            if (i11 > i10) {
                return -1;
            }
            while (!n.c(this.f7234q.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f7235r;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new C0101c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return b(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            int i10 = this.f7236s;
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f7236s;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            int i10 = this.f7236s;
            int i11 = i10 - 1;
            int i12 = this.f7235r;
            if (i12 <= i11) {
                while (true) {
                    if (!collection.contains(this.f7234q.get(i11))) {
                        this.f7234q.remove(i11);
                        this.f7236s--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f7236s;
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            d.a(this, i10);
            return this.f7234q.set(i10 + this.f7235r, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return a();
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            d.b(this, i10, i11);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return AbstractC1949g.a(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.f7234q.add(i10 + this.f7235r, obj);
            this.f7236s++;
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            return new C0101c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i10 = this.f7236s;
            for (int i11 = this.f7235r; i11 < i10; i11++) {
                if (n.c(this.f7234q.get(i11), obj)) {
                    this.f7234q.remove(i11);
                    this.f7236s--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return AbstractC1949g.b(this, objArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            this.f7234q.addAll(this.f7236s, collection);
            int size = collection.size();
            this.f7236s += size;
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: I.c$c, reason: collision with other inner class name */
    private static final class C0101c implements ListIterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f7237q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f7238r;

        public C0101c(List list, int i10) {
            this.f7237q = list;
            this.f7238r = i10;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f7237q.add(this.f7238r, obj);
            this.f7238r++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f7238r < this.f7237q.size();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f7238r > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            List list = this.f7237q;
            int i10 = this.f7238r;
            this.f7238r = i10 + 1;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f7238r;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.f7238r - 1;
            this.f7238r = i10;
            return this.f7237q.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f7238r - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int i10 = this.f7238r - 1;
            this.f7238r = i10;
            this.f7237q.remove(i10);
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f7237q.set(this.f7238r, obj);
        }
    }

    public c(Object[] objArr, int i10) {
        this.f7230q = objArr;
        this.f7232s = i10;
    }

    public final void A(Comparator comparator) {
        AbstractC1193n.G(this.f7230q, comparator, 0, this.f7232s);
    }

    public final void a(int i10, Object obj) {
        int i11 = this.f7232s + 1;
        if (this.f7230q.length < i11) {
            v(i11);
        }
        Object[] objArr = this.f7230q;
        int i12 = this.f7232s;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i12 - i10);
        }
        objArr[i10] = obj;
        this.f7232s++;
    }

    public final boolean b(Object obj) {
        int i10 = this.f7232s + 1;
        if (this.f7230q.length < i10) {
            v(i10);
        }
        Object[] objArr = this.f7230q;
        int i11 = this.f7232s;
        objArr[i11] = obj;
        this.f7232s = i11 + 1;
        return true;
    }

    public final boolean e(int i10, c cVar) {
        int i11 = cVar.f7232s;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f7232s + i11;
        if (this.f7230q.length < i12) {
            v(i12);
        }
        Object[] objArr = this.f7230q;
        int i13 = this.f7232s;
        if (i10 != i13) {
            System.arraycopy(objArr, i10, objArr, i10 + i11, i13 - i10);
        }
        System.arraycopy(cVar.f7230q, 0, objArr, i10, i11);
        this.f7232s += i11;
        return true;
    }

    public final boolean f(int i10, Collection collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i12 = this.f7232s + size;
        if (this.f7230q.length < i12) {
            v(i12);
        }
        Object[] objArr = this.f7230q;
        int i13 = this.f7232s;
        if (i10 != i13) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i13 - i10);
        }
        for (Object obj : collection) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                AbstractC1199u.v();
            }
            objArr[i11 + i10] = obj;
            i11 = i14;
        }
        this.f7232s += size;
        return true;
    }

    public final boolean h(int i10, List list) {
        if (list.isEmpty()) {
            return false;
        }
        int size = list.size();
        int i11 = this.f7232s + size;
        if (this.f7230q.length < i11) {
            v(i11);
        }
        Object[] objArr = this.f7230q;
        int i12 = this.f7232s;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i12 - i10);
        }
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            objArr[i10 + i13] = list.get(i13);
        }
        this.f7232s += size;
        return true;
    }

    public final boolean j(Collection collection) {
        return f(this.f7232s, collection);
    }

    public final List k() {
        List list = this.f7231r;
        if (list != null) {
            return list;
        }
        a aVar = new a(this);
        this.f7231r = aVar;
        return aVar;
    }

    public final void l() {
        Object[] objArr = this.f7230q;
        int i10 = this.f7232s;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f7232s = 0;
    }

    public final boolean m(Object obj) {
        int iO = o() - 1;
        if (iO >= 0) {
            for (int i10 = 0; !n.c(this.f7230q[i10], obj); i10++) {
                if (i10 != iO) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean n(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!m(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int o() {
        return this.f7232s;
    }

    public final int p(Object obj) {
        Object[] objArr = this.f7230q;
        int i10 = this.f7232s;
        for (int i11 = 0; i11 < i10; i11++) {
            if (n.c(obj, objArr[i11])) {
                return i11;
            }
        }
        return -1;
    }

    public final int q(Object obj) {
        Object[] objArr = this.f7230q;
        for (int i10 = this.f7232s - 1; i10 >= 0; i10--) {
            if (n.c(obj, objArr[i10])) {
                return i10;
            }
        }
        return -1;
    }

    public final boolean r(Object obj) {
        int iP = p(obj);
        if (iP < 0) {
            return false;
        }
        t(iP);
        return true;
    }

    public final boolean s(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i10 = this.f7232s;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r(it.next());
        }
        return i10 != this.f7232s;
    }

    public final Object t(int i10) {
        Object[] objArr = this.f7230q;
        Object obj = objArr[i10];
        if (i10 != o() - 1) {
            int i11 = i10 + 1;
            System.arraycopy(objArr, i11, objArr, i10, this.f7232s - i11);
        }
        int i12 = this.f7232s - 1;
        this.f7232s = i12;
        objArr[i12] = null;
        return obj;
    }

    public final void u(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.f7232s;
            if (i11 < i12) {
                Object[] objArr = this.f7230q;
                System.arraycopy(objArr, i11, objArr, i10, i12 - i11);
            }
            int i13 = this.f7232s - (i11 - i10);
            int iO = o() - 1;
            if (i13 <= iO) {
                int i14 = i13;
                while (true) {
                    this.f7230q[i14] = null;
                    if (i14 == iO) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.f7232s = i13;
        }
    }

    public final void v(int i10) {
        Object[] objArr = this.f7230q;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i10, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f7230q = objArr2;
    }

    public final boolean x(Collection collection) {
        int i10 = this.f7232s;
        for (int iO = o() - 1; -1 < iO; iO--) {
            if (!collection.contains(this.f7230q[iO])) {
                t(iO);
            }
        }
        return i10 != this.f7232s;
    }

    public final Object y(int i10, Object obj) {
        Object[] objArr = this.f7230q;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final void z(int i10) {
        this.f7232s = i10;
    }
}
