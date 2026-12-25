package p023b8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p009a8.l;

/* JADX INFO: renamed from: b8.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1937u extends AbstractC1935s implements List, RandomAccess {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Z f27268r = new b(N.f27147u, 0);

    /* JADX INFO: renamed from: b8.u$a */
    public static final class a extends AbstractC1935s.a {
        public a() {
            this(4);
        }

        @Override // p023b8.AbstractC1935s.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            super.d(obj);
            return this;
        }

        public a i(Object... objArr) {
            super.e(objArr);
            return this;
        }

        public a j(Iterable iterable) {
            super.b(iterable);
            return this;
        }

        public AbstractC1937u k() {
            this.f27265c = true;
            return AbstractC1937u.r(this.f27263a, this.f27264b);
        }

        a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: b8.u$b */
    static class b extends AbstractC1918a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final AbstractC1937u f27269s;

        b(AbstractC1937u abstractC1937u, int i10) {
            super(abstractC1937u.size(), i10);
            this.f27269s = abstractC1937u;
        }

        @Override // p023b8.AbstractC1918a
        protected Object a(int i10) {
            return this.f27269s.get(i10);
        }
    }

    /* JADX INFO: renamed from: b8.u$c */
    class c extends AbstractC1937u {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final transient int f27270s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final transient int f27271t;

        c(int i10, int i11) {
            this.f27270s = i10;
            this.f27271t = i11;
        }

        @Override // p023b8.AbstractC1937u, java.util.List
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public AbstractC1937u subList(int i10, int i11) {
            l.n(i10, i11, this.f27271t);
            AbstractC1937u abstractC1937u = AbstractC1937u.this;
            int i12 = this.f27270s;
            return abstractC1937u.subList(i10 + i12, i11 + i12);
        }

        @Override // p023b8.AbstractC1935s
        Object[] f() {
            return AbstractC1937u.this.f();
        }

        @Override // java.util.List
        public Object get(int i10) {
            l.h(i10, this.f27271t);
            return AbstractC1937u.this.get(i10 + this.f27270s);
        }

        @Override // p023b8.AbstractC1937u, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // p023b8.AbstractC1935s
        int j() {
            return AbstractC1937u.this.n() + this.f27270s + this.f27271t;
        }

        @Override // p023b8.AbstractC1937u, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // p023b8.AbstractC1935s
        int n() {
            return AbstractC1937u.this.n() + this.f27270s;
        }

        @Override // p023b8.AbstractC1935s
        boolean o() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f27271t;
        }

        @Override // p023b8.AbstractC1937u, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    AbstractC1937u() {
    }

    public static AbstractC1937u B(Object[] objArr) {
        return objArr.length == 0 ? F() : y((Object[]) objArr.clone());
    }

    public static AbstractC1937u F() {
        return N.f27147u;
    }

    public static AbstractC1937u G(Object obj) {
        return y(obj);
    }

    public static AbstractC1937u H(Object obj, Object obj2) {
        return y(obj, obj2);
    }

    public static AbstractC1937u I(Object obj, Object obj2, Object obj3) {
        return y(obj, obj2, obj3);
    }

    public static AbstractC1937u J(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return y(obj, obj2, obj3, obj4, obj5);
    }

    public static AbstractC1937u L(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return y(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    public static AbstractC1937u M(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        l.e(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return y(objArr2);
    }

    public static AbstractC1937u N(Comparator comparator, Iterable iterable) {
        l.j(comparator);
        Object[] objArrK = AbstractC1940x.k(iterable);
        J.b(objArrK);
        Arrays.sort(objArrK, comparator);
        return q(objArrK);
    }

    static AbstractC1937u q(Object[] objArr) {
        return r(objArr, objArr.length);
    }

    static AbstractC1937u r(Object[] objArr, int i10) {
        return i10 == 0 ? F() : new N(objArr, i10);
    }

    public static a s() {
        return new a();
    }

    public static a x(int i10) {
        AbstractC1925h.b(i10, "expectedSize");
        return new a(i10);
    }

    private static AbstractC1937u y(Object... objArr) {
        return q(J.b(objArr));
    }

    public static AbstractC1937u z(Collection collection) {
        if (!(collection instanceof AbstractC1935s)) {
            return y(collection.toArray());
        }
        AbstractC1937u abstractC1937uA = ((AbstractC1935s) collection).a();
        return abstractC1937uA.o() ? q(abstractC1937uA.toArray()) : abstractC1937uA;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Z listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Z listIterator(int i10) {
        l.l(i10, size());
        return isEmpty() ? f27268r : new b(this, i10);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: O */
    public AbstractC1937u subList(int i10, int i11) {
        l.n(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? F() : P(i10, i11);
    }

    AbstractC1937u P(int i10, int i11) {
        return new c(i10, i11 - i10);
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p023b8.AbstractC1935s
    int b(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // p023b8.AbstractC1935s, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return A.c(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return A.d(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return A.f(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Y iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // p023b8.AbstractC1935s
    public final AbstractC1937u a() {
        return this;
    }
}
