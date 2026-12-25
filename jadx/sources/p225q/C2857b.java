package p225q;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p040cb.b;
import p040cb.f;

/* JADX INFO: renamed from: q.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2857b implements Collection, Set, b, f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f41719q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object[] f41720r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f41721s;

    /* JADX INFO: renamed from: q.b$a */
    private final class a extends AbstractC2864i {
        public a() {
            super(C2857b.this.p());
        }

        @Override // p225q.AbstractC2864i
        protected Object a(int i10) {
            return C2857b.this.y(i10);
        }

        @Override // p225q.AbstractC2864i
        protected void b(int i10) {
            C2857b.this.q(i10);
        }
    }

    public C2857b() {
        this(0, 1, null);
    }

    public final void a(int i10) {
        int iP = p();
        if (n().length < i10) {
            int[] iArrN = n();
            Object[] objArrB = b();
            AbstractC2859d.a(this, i10);
            if (p() > 0) {
                AbstractC1193n.o(iArrN, n(), 0, 0, p(), 6, null);
                AbstractC1193n.q(objArrB, b(), 0, 0, p(), 6, null);
            }
        }
        if (p() != iP) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i10;
        int iC;
        int iP = p();
        if (obj == null) {
            iC = AbstractC2859d.d(this);
            i10 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i10 = iHashCode;
            iC = AbstractC2859d.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i11 = ~iC;
        if (iP >= n().length) {
            int i12 = 8;
            if (iP >= 8) {
                i12 = (iP >> 1) + iP;
            } else if (iP < 4) {
                i12 = 4;
            }
            int[] iArrN = n();
            Object[] objArrB = b();
            AbstractC2859d.a(this, i12);
            if (iP != p()) {
                throw new ConcurrentModificationException();
            }
            if (!(n().length == 0)) {
                AbstractC1193n.o(iArrN, n(), 0, 0, iArrN.length, 6, null);
                AbstractC1193n.q(objArrB, b(), 0, 0, objArrB.length, 6, null);
            }
        }
        if (i11 < iP) {
            int i13 = i11 + 1;
            AbstractC1193n.j(n(), n(), i13, i11, iP);
            AbstractC1193n.l(b(), b(), i13, i11, iP);
        }
        if (iP != p() || i11 >= n().length) {
            throw new ConcurrentModificationException();
        }
        n()[i11] = i10;
        b()[i11] = obj;
        x(p() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        n.g(collection, "elements");
        a(p() + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final Object[] b() {
        return this.f41720r;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (p() != 0) {
            s(p239r.a.f42286a);
            r(p239r.a.f42288c);
            x(0);
        }
        if (p() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        n.g(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iP = p();
            for (int i10 = 0; i10 < iP; i10++) {
                if (!((Set) obj).contains(y(i10))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrN = n();
        int iP = p();
        int i10 = 0;
        for (int i11 = 0; i11 < iP; i11++) {
            i10 += iArrN[i11];
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        return obj == null ? AbstractC2859d.d(this) : AbstractC2859d.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return p() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final int[] n() {
        return this.f41719q;
    }

    public int o() {
        return this.f41721s;
    }

    public final int p() {
        return this.f41721s;
    }

    public final Object q(int i10) {
        int i11;
        Object[] objArr;
        int iP = p();
        Object obj = b()[i10];
        if (iP <= 1) {
            clear();
            return obj;
        }
        int i12 = iP - 1;
        if (n().length <= 8 || p() >= n().length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                AbstractC1193n.j(n(), n(), i10, i13, iP);
                AbstractC1193n.l(b(), b(), i10, i13, iP);
            }
            b()[i12] = null;
        } else {
            int iP2 = p() > 8 ? p() + (p() >> 1) : 8;
            int[] iArrN = n();
            Object[] objArrB = b();
            AbstractC2859d.a(this, iP2);
            if (i10 > 0) {
                AbstractC1193n.o(iArrN, n(), 0, 0, i10, 6, null);
                objArr = objArrB;
                AbstractC1193n.q(objArr, b(), 0, 0, i10, 6, null);
                i11 = i10;
            } else {
                i11 = i10;
                objArr = objArrB;
            }
            if (i11 < i12) {
                int i14 = i11 + 1;
                AbstractC1193n.j(iArrN, n(), i11, i14, iP);
                AbstractC1193n.l(objArr, b(), i11, i14, iP);
            }
        }
        if (iP != p()) {
            throw new ConcurrentModificationException();
        }
        x(i12);
        return obj;
    }

    public final void r(Object[] objArr) {
        n.g(objArr, "<set-?>");
        this.f41720r = objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        q(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        n.g(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        n.g(collection, "elements");
        boolean z10 = false;
        for (int iP = p() - 1; -1 < iP; iP--) {
            if (!AbstractC1199u.b0(collection, b()[iP])) {
                q(iP);
                z10 = true;
            }
        }
        return z10;
    }

    public final void s(int[] iArr) {
        n.g(iArr, "<set-?>");
        this.f41719q = iArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return o();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC1193n.s(this.f41720r, 0, this.f41721s);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(p() * 14);
        sb2.append('{');
        int iP = p();
        for (int i10 = 0; i10 < iP; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object objY = y(i10);
            if (objY != this) {
                sb2.append(objY);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public final void x(int i10) {
        this.f41721s = i10;
    }

    public final Object y(int i10) {
        return b()[i10];
    }

    public C2857b(int i10) {
        this.f41719q = p239r.a.f42286a;
        this.f41720r = p239r.a.f42288c;
        if (i10 > 0) {
            AbstractC2859d.a(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        n.g(objArr, "array");
        Object[] objArrA = AbstractC2858c.a(objArr, this.f41721s);
        AbstractC1193n.l(this.f41720r, objArrA, 0, 0, this.f41721s);
        n.d(objArrA);
        return objArrA;
    }

    public /* synthetic */ C2857b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
