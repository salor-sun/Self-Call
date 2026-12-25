package p198o0;

import Na.AbstractC1199u;
import androidx.compose.ui.e;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1949g;
import p026bb.n;
import p225q.H;
import p225q.L;

/* JADX INFO: renamed from: o0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2714w implements List, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private L f40343q = new L(16);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private H f40344r = new H(16);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40345s = -1;

    /* JADX INFO: renamed from: o0.w$b */
    private final class b implements List, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f40350q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f40351r;

        public b(int i10, int i11) {
            this.f40350q = i10;
            this.f40351r = i11;
        }

        public boolean a(e.c cVar) {
            return indexOf(cVar) != -1;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i10, Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addFirst(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addLast(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e.c get(int i10) {
            Object objC = C2714w.this.f40343q.c(i10 + this.f40350q);
            n.e(objC, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (e.c) objC;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof e.c) {
                return a((e.c) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains((e.c) it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof e.c) {
                return o((e.c) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            C2714w c2714w = C2714w.this;
            int i10 = this.f40350q;
            return c2714w.new a(i10, i10, this.f40351r);
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof e.c) {
                return p((e.c) obj);
            }
            return -1;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            C2714w c2714w = C2714w.this;
            int i10 = this.f40350q;
            return c2714w.new a(i10, i10, this.f40351r);
        }

        public int n() {
            return this.f40351r - this.f40350q;
        }

        public int o(e.c cVar) {
            int i10 = this.f40350q;
            int i11 = this.f40351r;
            if (i10 > i11) {
                return -1;
            }
            while (!n.c(C2714w.this.f40343q.c(i10), cVar)) {
                if (i10 == i11) {
                    return -1;
                }
                i10++;
            }
            return i10 - this.f40350q;
        }

        public int p(e.c cVar) {
            int i10 = this.f40351r;
            int i11 = this.f40350q;
            if (i11 > i10) {
                return -1;
            }
            while (!n.c(C2714w.this.f40343q.c(i10), cVar)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f40350q;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object remove(int i10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ Object removeFirst() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ Object removeLast() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return n();
        }

        @Override // java.util.List
        public void sort(Comparator comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            C2714w c2714w = C2714w.this;
            int i12 = this.f40350q;
            return c2714w.new b(i10 + i12, i12 + i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return AbstractC1949g.a(this);
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            C2714w c2714w = C2714w.this;
            int i11 = this.f40350q;
            return c2714w.new a(i10 + i11, i11, this.f40351r);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return AbstractC1949g.b(this, objArr);
        }
    }

    private final void G(int i10) {
        this.f40343q.r(i10);
        this.f40344r.h(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(int i10, int i11) {
        if (i10 >= i11) {
            return;
        }
        this.f40343q.s(i10, i11);
        this.f40344r.i(i10, i11);
    }

    private final long s() {
        long jB = AbstractC2715x.b(Float.POSITIVE_INFINITY, false, false, 4, null);
        int i10 = this.f40345s + 1;
        int iN = AbstractC1199u.n(this);
        if (i10 <= iN) {
            while (true) {
                long jB2 = r.b(this.f40344r.a(i10));
                if (r.a(jB2, jB) < 0) {
                    jB = jB2;
                }
                if ((r.c(jB) < 0.0f && r.e(jB)) || i10 == iN) {
                    break;
                }
                i10++;
            }
        }
        return jB;
    }

    public final void B(e.c cVar, boolean z10, p012ab.a aVar) {
        if (this.f40345s == AbstractC1199u.n(this)) {
            int i10 = this.f40345s;
            H(this.f40345s + 1, size());
            this.f40345s++;
            this.f40343q.k(cVar);
            this.f40344r.d(AbstractC2715x.a(0.0f, z10, true));
            aVar.invoke();
            this.f40345s = i10;
            return;
        }
        long jS = s();
        int i11 = this.f40345s;
        if (!r.d(jS)) {
            if (r.c(jS) > 0.0f) {
                int i12 = this.f40345s;
                H(this.f40345s + 1, size());
                this.f40345s++;
                this.f40343q.k(cVar);
                this.f40344r.d(AbstractC2715x.a(0.0f, z10, true));
                aVar.invoke();
                this.f40345s = i12;
                return;
            }
            return;
        }
        this.f40345s = AbstractC1199u.n(this);
        int i13 = this.f40345s;
        H(this.f40345s + 1, size());
        this.f40345s++;
        this.f40343q.k(cVar);
        this.f40344r.d(AbstractC2715x.a(0.0f, z10, true));
        aVar.invoke();
        this.f40345s = i13;
        if (r.c(s()) < 0.0f) {
            H(i11 + 1, this.f40345s + 1);
        }
        this.f40345s = i11;
    }

    public int C(e.c cVar) {
        int iN = AbstractC1199u.n(this);
        if (iN < 0) {
            return -1;
        }
        int i10 = 0;
        while (!n.c(this.f40343q.c(i10), cVar)) {
            if (i10 == iN) {
                return -1;
            }
            i10++;
        }
        return i10;
    }

    public final boolean E(float f10, boolean z10) {
        if (this.f40345s == AbstractC1199u.n(this)) {
            return true;
        }
        return r.a(s(), AbstractC2715x.b(f10, z10, false, 4, null)) > 0;
    }

    public int F(e.c cVar) {
        for (int iN = AbstractC1199u.n(this); -1 < iN; iN--) {
            if (n.c(this.f40343q.c(iN), cVar)) {
                return iN;
            }
        }
        return -1;
    }

    public final void I(e.c cVar, float f10, boolean z10, p012ab.a aVar) {
        if (this.f40345s == AbstractC1199u.n(this)) {
            int i10 = this.f40345s;
            H(this.f40345s + 1, size());
            this.f40345s++;
            this.f40343q.k(cVar);
            this.f40344r.d(AbstractC2715x.a(f10, z10, false));
            aVar.invoke();
            this.f40345s = i10;
            if (this.f40345s + 1 == AbstractC1199u.n(this) || r.d(s())) {
                G(this.f40345s + 1);
                return;
            }
            return;
        }
        long jS = s();
        int i11 = this.f40345s;
        this.f40345s = AbstractC1199u.n(this);
        int i12 = this.f40345s;
        H(this.f40345s + 1, size());
        this.f40345s++;
        this.f40343q.k(cVar);
        this.f40344r.d(AbstractC2715x.a(f10, z10, false));
        aVar.invoke();
        this.f40345s = i12;
        long jS2 = s();
        if (this.f40345s + 1 >= AbstractC1199u.n(this) || r.a(jS, jS2) <= 0) {
            H(this.f40345s + 1, size());
        } else {
            H(i11 + 1, r.d(jS2) ? this.f40345s + 2 : this.f40345s + 1);
        }
        this.f40345s = i11;
    }

    public final void a() {
        this.f40345s = size() - 1;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f40345s = -1;
        this.f40343q.n();
        this.f40344r.f();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof e.c) {
            return r((e.c) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((e.c) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof e.c) {
            return C((e.c) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f40343q.f();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof e.c) {
            return F((e.c) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    public boolean r(e.c cVar) {
        return indexOf(cVar) != -1;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return y();
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        return new b(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return AbstractC1949g.a(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public e.c get(int i10) {
        Object objC = this.f40343q.c(i10);
        n.e(objC, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (e.c) objC;
    }

    public int y() {
        return this.f40343q.d();
    }

    public final boolean z() {
        long jS = s();
        return r.c(jS) < 0.0f && r.e(jS) && !r.d(jS);
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        return new a(this, i10, 0, 0, 6, null);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return AbstractC1949g.b(this, objArr);
    }

    /* JADX INFO: renamed from: o0.w$a */
    private final class a implements ListIterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f40346q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f40347r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f40348s;

        public a(int i10, int i11, int i12) {
            this.f40346q = i10;
            this.f40347r = i11;
            this.f40348s = i12;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e.c next() {
            L l10 = C2714w.this.f40343q;
            int i10 = this.f40346q;
            this.f40346q = i10 + 1;
            Object objC = l10.c(i10);
            n.e(objC, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (e.c) objC;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e.c previous() {
            L l10 = C2714w.this.f40343q;
            int i10 = this.f40346q - 1;
            this.f40346q = i10;
            Object objC = l10.c(i10);
            n.e(objC, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (e.c) objC;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f40346q < this.f40348s;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f40346q > this.f40347r;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f40346q - this.f40347r;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.f40346q - this.f40347r) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* synthetic */ a(C2714w c2714w, int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? c2714w.size() : i12);
        }
    }
}
