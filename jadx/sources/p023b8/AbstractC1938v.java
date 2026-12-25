package p023b8;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

/* JADX INFO: renamed from: b8.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1938v implements Map, Serializable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final Map.Entry[] f27273t = new Map.Entry[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient AbstractC1939w f27274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private transient AbstractC1939w f27275r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private transient AbstractC1935s f27276s;

    /* JADX INFO: renamed from: b8.v$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator f27277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f27278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f27279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f27280d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        C0371a f27281e;

        /* JADX INFO: renamed from: b8.v$a$a, reason: collision with other inner class name */
        static final class C0371a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f27282a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f27283b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f27284c;

            C0371a(Object obj, Object obj2, Object obj3) {
                this.f27282a = obj;
                this.f27283b = obj2;
                this.f27284c = obj3;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f27282a + "=" + this.f27283b + " and " + this.f27282a + "=" + this.f27284c);
            }
        }

        public a() {
            this(4);
        }

        private AbstractC1938v b(boolean z10) {
            Object[] objArrE;
            C0371a c0371a;
            C0371a c0371a2;
            if (z10 && (c0371a2 = this.f27281e) != null) {
                throw c0371a2.a();
            }
            int length = this.f27279c;
            if (this.f27277a == null) {
                objArrE = this.f27278b;
            } else {
                if (this.f27280d) {
                    this.f27278b = Arrays.copyOf(this.f27278b, length * 2);
                }
                objArrE = this.f27278b;
                if (!z10) {
                    objArrE = e(objArrE, this.f27279c);
                    if (objArrE.length < this.f27278b.length) {
                        length = objArrE.length >>> 1;
                    }
                }
                i(objArrE, length, this.f27277a);
            }
            this.f27280d = true;
            O oN = O.n(length, objArrE, this);
            if (!z10 || (c0371a = this.f27281e) == null) {
                return oN;
            }
            throw c0371a.a();
        }

        private void d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f27278b;
            if (i11 > objArr.length) {
                this.f27278b = Arrays.copyOf(objArr, AbstractC1935s.b.c(objArr.length, i11));
                this.f27280d = false;
            }
        }

        private Object[] e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        static void i(Object[] objArr, int i10, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, K.b(comparator).d(C.k()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        public AbstractC1938v a() {
            return c();
        }

        public AbstractC1938v c() {
            return b(true);
        }

        public a f(Object obj, Object obj2) {
            d(this.f27279c + 1);
            AbstractC1925h.a(obj, obj2);
            Object[] objArr = this.f27278b;
            int i10 = this.f27279c;
            objArr[i10 * 2] = obj;
            objArr[(i10 * 2) + 1] = obj2;
            this.f27279c = i10 + 1;
            return this;
        }

        public a g(Map.Entry entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a h(Iterable iterable) {
            if (iterable instanceof Collection) {
                d(this.f27279c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                g((Map.Entry) it.next());
            }
            return this;
        }

        a(int i10) {
            this.f27278b = new Object[i10 * 2];
            this.f27279c = 0;
            this.f27280d = false;
        }
    }

    AbstractC1938v() {
    }

    public static a a() {
        return new a();
    }

    public static AbstractC1938v b(Iterable iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.h(iterable);
        return aVar.a();
    }

    public static AbstractC1938v c(Map map) {
        if ((map instanceof AbstractC1938v) && !(map instanceof SortedMap)) {
            AbstractC1938v abstractC1938v = (AbstractC1938v) map;
            if (!abstractC1938v.i()) {
                return abstractC1938v;
            }
        }
        return b(map.entrySet());
    }

    public static AbstractC1938v l() {
        return O.f27150x;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract AbstractC1939w d();

    abstract AbstractC1939w e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return C.c(this, obj);
    }

    abstract AbstractC1935s g();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC1939w entrySet() {
        AbstractC1939w abstractC1939w = this.f27274q;
        if (abstractC1939w != null) {
            return abstractC1939w;
        }
        AbstractC1939w abstractC1939wD = d();
        this.f27274q = abstractC1939wD;
        return abstractC1939wD;
    }

    @Override // java.util.Map
    public int hashCode() {
        return U.d(entrySet());
    }

    abstract boolean i();

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC1939w keySet() {
        AbstractC1939w abstractC1939w = this.f27275r;
        if (abstractC1939w != null) {
            return abstractC1939w;
        }
        AbstractC1939w abstractC1939wE = e();
        this.f27275r = abstractC1939wE;
        return abstractC1939wE;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC1935s values() {
        AbstractC1935s abstractC1935s = this.f27276s;
        if (abstractC1935s != null) {
            return abstractC1935s;
        }
        AbstractC1935s abstractC1935sG = g();
        this.f27276s = abstractC1935sG;
        return abstractC1935sG;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return C.j(this);
    }
}
