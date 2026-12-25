package p023b8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p009a8.l;

/* JADX INFO: renamed from: b8.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1939w extends AbstractC1935s implements Set {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private transient AbstractC1937u f27285r;

    /* JADX INFO: renamed from: b8.w$a */
    public static class a extends AbstractC1935s.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f27286d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27287e;

        public a() {
            super(4);
        }

        private void k(Object obj) {
            Objects.requireNonNull(this.f27286d);
            int length = this.f27286d.length - 1;
            int iHashCode = obj.hashCode();
            int iB = AbstractC1934q.b(iHashCode);
            while (true) {
                int i10 = iB & length;
                Object[] objArr = this.f27286d;
                Object obj2 = objArr[i10];
                if (obj2 == null) {
                    objArr[i10] = obj;
                    this.f27287e += iHashCode;
                    super.d(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iB = i10 + 1;
                }
            }
        }

        @Override // p023b8.AbstractC1935s.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            l.j(obj);
            if (this.f27286d != null && AbstractC1939w.s(this.f27264b) <= this.f27286d.length) {
                k(obj);
                return this;
            }
            this.f27286d = null;
            super.d(obj);
            return this;
        }

        public a i(Object... objArr) {
            if (this.f27286d == null) {
                super.e(objArr);
                return this;
            }
            for (Object obj : objArr) {
                a(obj);
            }
            return this;
        }

        public a j(Iterable iterable) {
            l.j(iterable);
            if (this.f27286d == null) {
                super.b(iterable);
                return this;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public AbstractC1939w l() {
            AbstractC1939w abstractC1939wX;
            int i10 = this.f27264b;
            if (i10 == 0) {
                return AbstractC1939w.E();
            }
            if (i10 == 1) {
                Object obj = this.f27263a[0];
                Objects.requireNonNull(obj);
                return AbstractC1939w.F(obj);
            }
            if (this.f27286d == null || AbstractC1939w.s(i10) != this.f27286d.length) {
                abstractC1939wX = AbstractC1939w.x(this.f27264b, this.f27263a);
                this.f27264b = abstractC1939wX.size();
            } else {
                Object[] objArrCopyOf = AbstractC1939w.L(this.f27264b, this.f27263a.length) ? Arrays.copyOf(this.f27263a, this.f27264b) : this.f27263a;
                int i11 = this.f27287e;
                Object[] objArr = this.f27286d;
                abstractC1939wX = new P(objArrCopyOf, i11, objArr, objArr.length - 1, this.f27264b);
            }
            this.f27265c = true;
            this.f27286d = null;
            return abstractC1939wX;
        }
    }

    AbstractC1939w() {
    }

    public static AbstractC1939w E() {
        return P.f27165y;
    }

    public static AbstractC1939w F(Object obj) {
        return new V(obj);
    }

    public static AbstractC1939w G(Object obj, Object obj2) {
        return x(2, obj, obj2);
    }

    public static AbstractC1939w H(Object obj, Object obj2, Object obj3) {
        return x(3, obj, obj2, obj3);
    }

    public static AbstractC1939w I(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return x(5, obj, obj2, obj3, obj4, obj5);
    }

    public static AbstractC1939w J(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        l.e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return x(length, objArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean L(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    static int s(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            l.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1939w x(int i10, Object... objArr) {
        if (i10 == 0) {
            return E();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return F(obj);
        }
        int iS = s(i10);
        Object[] objArr2 = new Object[iS];
        int i11 = iS - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objA = J.a(objArr[i14], i14);
            int iHashCode = objA.hashCode();
            int iB = AbstractC1934q.b(iHashCode);
            while (true) {
                int i15 = iB & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objA;
                    objArr2[i15] = objA;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new V(obj3);
        }
        if (s(i13) < iS / 2) {
            return x(i13, objArr);
        }
        if (L(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new P(objArr, i12, objArr2, i11, i13);
    }

    public static AbstractC1939w y(Collection collection) {
        if ((collection instanceof AbstractC1939w) && !(collection instanceof SortedSet)) {
            AbstractC1939w abstractC1939w = (AbstractC1939w) collection;
            if (!abstractC1939w.o()) {
                return abstractC1939w;
            }
        }
        Object[] array = collection.toArray();
        return x(array.length, array);
    }

    public static AbstractC1939w z(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? x(objArr.length, (Object[]) objArr.clone()) : F(objArr[0]);
        }
        return E();
    }

    AbstractC1937u B() {
        return AbstractC1937u.q(toArray());
    }

    boolean C() {
        return false;
    }

    @Override // p023b8.AbstractC1935s
    public AbstractC1937u a() {
        AbstractC1937u abstractC1937u = this.f27285r;
        if (abstractC1937u != null) {
            return abstractC1937u;
        }
        AbstractC1937u abstractC1937uB = B();
        this.f27285r = abstractC1937uB;
        return abstractC1937uB;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1939w) && C() && ((AbstractC1939w) obj).C() && hashCode() != obj.hashCode()) {
            return false;
        }
        return U.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return U.d(this);
    }

    @Override // p023b8.AbstractC1935s
    /* JADX INFO: renamed from: p */
    public abstract Y iterator();
}
