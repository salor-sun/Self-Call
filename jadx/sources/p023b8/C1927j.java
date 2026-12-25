package p023b8;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import p009a8.i;
import p009a8.l;

/* JADX INFO: renamed from: b8.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1927j extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Object f27233z = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient Object f27234q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    transient int[] f27235r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    transient Object[] f27236s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    transient Object[] f27237t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient int f27238u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private transient int f27239v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private transient Set f27240w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private transient Set f27241x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private transient Collection f27242y;

    /* JADX INFO: renamed from: b8.j$a */
    class a extends e {
        a() {
            super(C1927j.this, null);
        }

        @Override // p023b8.C1927j.e
        Object b(int i10) {
            return C1927j.this.I(i10);
        }
    }

    /* JADX INFO: renamed from: b8.j$b */
    class b extends e {
        b() {
            super(C1927j.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p023b8.C1927j.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry b(int i10) {
            return C1927j.this.new g(i10);
        }
    }

    /* JADX INFO: renamed from: b8.j$c */
    class c extends e {
        c() {
            super(C1927j.this, null);
        }

        @Override // p023b8.C1927j.e
        Object b(int i10) {
            return C1927j.this.Y(i10);
        }
    }

    /* JADX INFO: renamed from: b8.j$d */
    class d extends AbstractSet {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1927j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map mapY = C1927j.this.y();
            if (mapY != null) {
                return mapY.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iF = C1927j.this.F(entry.getKey());
                if (iF != -1 && i.a(C1927j.this.Y(iF), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C1927j.this.A();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD;
            int iF;
            Map mapY = C1927j.this.y();
            if (mapY != null) {
                return mapY.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C1927j.this.L() || (iF = AbstractC1928k.f(entry.getKey(), entry.getValue(), (iD = C1927j.this.D()), C1927j.this.P(), C1927j.this.N(), C1927j.this.O(), C1927j.this.Q())) == -1) {
                return false;
            }
            C1927j.this.K(iF, iD);
            C1927j.e(C1927j.this);
            C1927j.this.E();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1927j.this.size();
        }
    }

    /* JADX INFO: renamed from: b8.j$f */
    class f extends AbstractSet {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1927j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C1927j.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C1927j.this.J();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapY = C1927j.this.y();
            if (mapY != null) {
                return mapY.keySet().remove(obj);
            }
            return C1927j.this.M(obj) != C1927j.f27233z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1927j.this.size();
        }
    }

    /* JADX INFO: renamed from: b8.j$g */
    final class g extends AbstractC1922e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f27252q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f27253r;

        g(int i10) {
            this.f27252q = C1927j.this.I(i10);
            this.f27253r = i10;
        }

        private void a() {
            int i10 = this.f27253r;
            if (i10 == -1 || i10 >= C1927j.this.size() || !i.a(this.f27252q, C1927j.this.I(this.f27253r))) {
                this.f27253r = C1927j.this.F(this.f27252q);
            }
        }

        @Override // p023b8.AbstractC1922e, java.util.Map.Entry
        public Object getKey() {
            return this.f27252q;
        }

        @Override // p023b8.AbstractC1922e, java.util.Map.Entry
        public Object getValue() {
            Map mapY = C1927j.this.y();
            if (mapY != null) {
                return I.a(mapY.get(this.f27252q));
            }
            a();
            int i10 = this.f27253r;
            return i10 == -1 ? I.b() : C1927j.this.Y(i10);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Map mapY = C1927j.this.y();
            if (mapY != null) {
                return I.a(mapY.put(this.f27252q, obj));
            }
            a();
            int i10 = this.f27253r;
            if (i10 == -1) {
                C1927j.this.put(this.f27252q, obj);
                return I.b();
            }
            Object objY = C1927j.this.Y(i10);
            C1927j.this.X(this.f27253r, obj);
            return objY;
        }
    }

    /* JADX INFO: renamed from: b8.j$h */
    class h extends AbstractCollection {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C1927j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C1927j.this.Z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C1927j.this.size();
        }
    }

    C1927j(int i10) {
        G(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int D() {
        return (1 << (this.f27238u & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F(Object obj) {
        if (L()) {
            return -1;
        }
        int iC = AbstractC1934q.c(obj);
        int iD = D();
        int iH = AbstractC1928k.h(P(), iC & iD);
        if (iH == 0) {
            return -1;
        }
        int iB = AbstractC1928k.b(iC, iD);
        do {
            int i10 = iH - 1;
            int iZ = z(i10);
            if (AbstractC1928k.b(iZ, iD) == iB && i.a(obj, I(i10))) {
                return i10;
            }
            iH = AbstractC1928k.c(iZ, iD);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object I(int i10) {
        return O()[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object M(Object obj) {
        if (L()) {
            return f27233z;
        }
        int iD = D();
        int iF = AbstractC1928k.f(obj, null, iD, P(), N(), O(), null);
        if (iF == -1) {
            return f27233z;
        }
        Object objY = Y(iF);
        K(iF, iD);
        this.f27239v--;
        E();
        return objY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] N() {
        int[] iArr = this.f27235r;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] O() {
        Object[] objArr = this.f27236s;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object P() {
        Object obj = this.f27234q;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] Q() {
        Object[] objArr = this.f27237t;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void S(int i10) {
        int iMin;
        int length = N().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        R(iMin);
    }

    private int T(int i10, int i11, int i12, int i13) {
        Object objA = AbstractC1928k.a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            AbstractC1928k.i(objA, i12 & i14, i13 + 1);
        }
        Object objP = P();
        int[] iArrN = N();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iH = AbstractC1928k.h(objP, i15);
            while (iH != 0) {
                int i16 = iH - 1;
                int i17 = iArrN[i16];
                int iB = AbstractC1928k.b(i17, i10) | i15;
                int i18 = iB & i14;
                int iH2 = AbstractC1928k.h(objA, i18);
                AbstractC1928k.i(objA, i18, iH);
                iArrN[i16] = AbstractC1928k.d(iB, iH2, i14);
                iH = AbstractC1928k.c(i17, i10);
            }
        }
        this.f27234q = objA;
        V(i14);
        return i14;
    }

    private void U(int i10, int i11) {
        N()[i10] = i11;
    }

    private void V(int i10) {
        this.f27238u = AbstractC1928k.d(this.f27238u, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    private void W(int i10, Object obj) {
        O()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(int i10, Object obj) {
        Q()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object Y(int i10) {
        return Q()[i10];
    }

    static /* synthetic */ int e(C1927j c1927j) {
        int i10 = c1927j.f27239v;
        c1927j.f27239v = i10 - 1;
        return i10;
    }

    public static C1927j x(int i10) {
        return new C1927j(i10);
    }

    private int z(int i10) {
        return N()[i10];
    }

    Iterator A() {
        Map mapY = y();
        return mapY != null ? mapY.entrySet().iterator() : new b();
    }

    int B() {
        return isEmpty() ? -1 : 0;
    }

    int C(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f27239v) {
            return i11;
        }
        return -1;
    }

    void E() {
        this.f27238u += 32;
    }

    void G(int i10) {
        l.e(i10 >= 0, "Expected size must be >= 0");
        this.f27238u = p066e8.f.g(i10, 1, 1073741823);
    }

    void H(int i10, Object obj, Object obj2, int i11, int i12) {
        U(i10, AbstractC1928k.d(i11, 0, i12));
        W(i10, obj);
        X(i10, obj2);
    }

    Iterator J() {
        Map mapY = y();
        return mapY != null ? mapY.keySet().iterator() : new a();
    }

    void K(int i10, int i11) {
        Object objP = P();
        int[] iArrN = N();
        Object[] objArrO = O();
        Object[] objArrQ = Q();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrO[i10] = null;
            objArrQ[i10] = null;
            iArrN[i10] = 0;
            return;
        }
        Object obj = objArrO[i12];
        objArrO[i10] = obj;
        objArrQ[i10] = objArrQ[i12];
        objArrO[i12] = null;
        objArrQ[i12] = null;
        iArrN[i10] = iArrN[i12];
        iArrN[i12] = 0;
        int iC = AbstractC1934q.c(obj) & i11;
        int iH = AbstractC1928k.h(objP, iC);
        if (iH == size) {
            AbstractC1928k.i(objP, iC, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iH - 1;
            int i14 = iArrN[i13];
            int iC2 = AbstractC1928k.c(i14, i11);
            if (iC2 == size) {
                iArrN[i13] = AbstractC1928k.d(i14, i10 + 1, i11);
                return;
            }
            iH = iC2;
        }
    }

    boolean L() {
        return this.f27234q == null;
    }

    void R(int i10) {
        this.f27235r = Arrays.copyOf(N(), i10);
        this.f27236s = Arrays.copyOf(O(), i10);
        this.f27237t = Arrays.copyOf(Q(), i10);
    }

    Iterator Z() {
        Map mapY = y();
        return mapY != null ? mapY.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (L()) {
            return;
        }
        E();
        Map mapY = y();
        if (mapY != null) {
            this.f27238u = p066e8.f.g(size(), 3, 1073741823);
            mapY.clear();
            this.f27234q = null;
            this.f27239v = 0;
            return;
        }
        Arrays.fill(O(), 0, this.f27239v, (Object) null);
        Arrays.fill(Q(), 0, this.f27239v, (Object) null);
        AbstractC1928k.g(P());
        Arrays.fill(N(), 0, this.f27239v, 0);
        this.f27239v = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map mapY = y();
        if (mapY != null) {
            return mapY.containsKey(obj);
        }
        return F(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map mapY = y();
        if (mapY != null) {
            return mapY.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f27239v; i10++) {
            if (i.a(obj, Y(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f27241x;
        if (set != null) {
            return set;
        }
        Set setT = t();
        this.f27241x = setT;
        return setT;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Map mapY = y();
        if (mapY != null) {
            return mapY.get(obj);
        }
        int iF = F(obj);
        if (iF == -1) {
            return null;
        }
        p(iF);
        return Y(iF);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f27240w;
        if (set != null) {
            return set;
        }
        Set setV = v();
        this.f27240w = setV;
        return setV;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (L()) {
            r();
        }
        Map mapY = y();
        if (mapY != null) {
            return mapY.put(obj, obj2);
        }
        int[] iArrN = N();
        Object[] objArrO = O();
        Object[] objArrQ = Q();
        int i10 = this.f27239v;
        int i11 = i10 + 1;
        int iC = AbstractC1934q.c(obj);
        int iD = D();
        int i12 = iC & iD;
        int iH = AbstractC1928k.h(P(), i12);
        if (iH != 0) {
            int iB = AbstractC1928k.b(iC, iD);
            int i13 = 0;
            while (true) {
                int i14 = iH - 1;
                int i15 = iArrN[i14];
                if (AbstractC1928k.b(i15, iD) == iB && i.a(obj, objArrO[i14])) {
                    Object obj3 = objArrQ[i14];
                    objArrQ[i14] = obj2;
                    p(i14);
                    return obj3;
                }
                int iC2 = AbstractC1928k.c(i15, iD);
                i13++;
                if (iC2 == 0) {
                    if (i13 < 9) {
                        if (i11 <= iD) {
                            iArrN[i14] = AbstractC1928k.d(i15, i11, iD);
                            break;
                        }
                        iD = T(iD, AbstractC1928k.e(iD), iC, i10);
                        break;
                    }
                    return s().put(obj, obj2);
                }
                obj = obj;
                obj2 = obj2;
                iH = iC2;
            }
        } else if (i11 > iD) {
            iD = T(iD, AbstractC1928k.e(iD), iC, i10);
        } else {
            AbstractC1928k.i(P(), i12, i11);
        }
        int i16 = iD;
        S(i11);
        H(i10, obj, obj2, iC, i16);
        this.f27239v = i11;
        E();
        return null;
    }

    int q(int i10, int i11) {
        return i10 - 1;
    }

    int r() {
        l.p(L(), "Arrays already allocated");
        int i10 = this.f27238u;
        int iJ = AbstractC1928k.j(i10);
        this.f27234q = AbstractC1928k.a(iJ);
        V(iJ - 1);
        this.f27235r = new int[i10];
        this.f27236s = new Object[i10];
        this.f27237t = new Object[i10];
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Map mapY = y();
        if (mapY != null) {
            return mapY.remove(obj);
        }
        Object objM = M(obj);
        if (objM == f27233z) {
            return null;
        }
        return objM;
    }

    Map s() {
        Map mapU = u(D() + 1);
        int iB = B();
        while (iB >= 0) {
            mapU.put(I(iB), Y(iB));
            iB = C(iB);
        }
        this.f27234q = mapU;
        this.f27235r = null;
        this.f27236s = null;
        this.f27237t = null;
        E();
        return mapU;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapY = y();
        return mapY != null ? mapY.size() : this.f27239v;
    }

    Set t() {
        return new d();
    }

    Map u(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    Set v() {
        return new f();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f27242y;
        if (collection != null) {
            return collection;
        }
        Collection collectionW = w();
        this.f27242y = collectionW;
        return collectionW;
    }

    Collection w() {
        return new h();
    }

    Map y() {
        Object obj = this.f27234q;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: b8.j$e */
    private abstract class e implements Iterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f27247q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f27248r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f27249s;

        private e() {
            this.f27247q = C1927j.this.f27238u;
            this.f27248r = C1927j.this.B();
            this.f27249s = -1;
        }

        private void a() {
            if (C1927j.this.f27238u != this.f27247q) {
                throw new ConcurrentModificationException();
            }
        }

        abstract Object b(int i10);

        void d() {
            this.f27247q += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27248r >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f27248r;
            this.f27249s = i10;
            Object objB = b(i10);
            this.f27248r = C1927j.this.C(this.f27248r);
            return objB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            AbstractC1925h.c(this.f27249s >= 0);
            d();
            C1927j c1927j = C1927j.this;
            c1927j.remove(c1927j.I(this.f27249s));
            this.f27248r = C1927j.this.q(this.f27248r, this.f27249s);
            this.f27249s = -1;
        }

        /* synthetic */ e(C1927j c1927j, a aVar) {
            this();
        }
    }

    void p(int i10) {
    }
}
