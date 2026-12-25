package Oa;

import Na.AbstractC1183d;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Map, Serializable, p040cb.e {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a f12375D = new a(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final d f12376E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private g f12377A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Oa.e f12378B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f12379C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f12380q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object[] f12381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f12382s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int[] f12383t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f12384u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12385v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12386w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f12387x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f12388y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Oa.f f12389z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i10) {
            return Integer.highestOneBit(p111hb.g.e(i10, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i10) {
            return Integer.numberOfLeadingZeros(i10) + 1;
        }

        public final d e() {
            return d.f12376E;
        }

        private a() {
        }
    }

    public static final class b extends C0174d implements Iterator, p040cb.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar) {
            super(dVar);
            n.g(dVar, "map");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public c next() {
            a();
            if (b() >= i().f12385v) {
                throw new NoSuchElementException();
            }
            int iB = b();
            n(iB + 1);
            o(iB);
            c cVar = new c(i(), d());
            m();
            return cVar;
        }

        public final void q(StringBuilder sb2) {
            n.g(sb2, "sb");
            if (b() >= i().f12385v) {
                throw new NoSuchElementException();
            }
            int iB = b();
            n(iB + 1);
            o(iB);
            Object obj = i().f12380q[d()];
            if (obj == i()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = i().f12381r;
            n.d(objArr);
            Object obj2 = objArr[d()];
            if (obj2 == i()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            m();
        }

        public final int r() {
            if (b() >= i().f12385v) {
                throw new NoSuchElementException();
            }
            int iB = b();
            n(iB + 1);
            o(iB);
            Object obj = i().f12380q[d()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = i().f12381r;
            n.d(objArr);
            Object obj2 = objArr[d()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            m();
            return iHashCode2;
        }
    }

    public static final class c implements Map.Entry, cb.e.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final d f12390q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f12391r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f12392s;

        public c(d dVar, int i10) {
            n.g(dVar, "map");
            this.f12390q = dVar;
            this.f12391r = i10;
            this.f12392s = dVar.f12387x;
        }

        private final void a() {
            if (this.f12390q.f12387x != this.f12392s) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return n.c(entry.getKey(), getKey()) && n.c(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            a();
            return this.f12390q.f12380q[this.f12391r];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            a();
            Object[] objArr = this.f12390q.f12381r;
            n.d(objArr);
            return objArr[this.f12391r];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            a();
            this.f12390q.r();
            Object[] objArrP = this.f12390q.p();
            int i10 = this.f12391r;
            Object obj2 = objArrP[i10];
            objArrP[i10] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Oa.d$d, reason: collision with other inner class name */
    public static class C0174d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final d f12393q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f12394r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f12395s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f12396t;

        public C0174d(d dVar) {
            n.g(dVar, "map");
            this.f12393q = dVar;
            this.f12395s = -1;
            this.f12396t = dVar.f12387x;
            m();
        }

        public final void a() {
            if (this.f12393q.f12387x != this.f12396t) {
                throw new ConcurrentModificationException();
            }
        }

        public final int b() {
            return this.f12394r;
        }

        public final int d() {
            return this.f12395s;
        }

        public final boolean hasNext() {
            return this.f12394r < this.f12393q.f12385v;
        }

        public final d i() {
            return this.f12393q;
        }

        public final void m() {
            while (this.f12394r < this.f12393q.f12385v) {
                int[] iArr = this.f12393q.f12382s;
                int i10 = this.f12394r;
                if (iArr[i10] >= 0) {
                    return;
                } else {
                    this.f12394r = i10 + 1;
                }
            }
        }

        public final void n(int i10) {
            this.f12394r = i10;
        }

        public final void o(int i10) {
            this.f12395s = i10;
        }

        public final void remove() {
            a();
            if (this.f12395s == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f12393q.r();
            this.f12393q.R(this.f12395s);
            this.f12395s = -1;
            this.f12396t = this.f12393q.f12387x;
        }
    }

    public static final class e extends C0174d implements Iterator, p040cb.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(dVar);
            n.g(dVar, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (b() >= i().f12385v) {
                throw new NoSuchElementException();
            }
            int iB = b();
            n(iB + 1);
            o(iB);
            Object obj = i().f12380q[d()];
            m();
            return obj;
        }
    }

    public static final class f extends C0174d implements Iterator, p040cb.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(d dVar) {
            super(dVar);
            n.g(dVar, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (b() >= i().f12385v) {
                throw new NoSuchElementException();
            }
            int iB = b();
            n(iB + 1);
            o(iB);
            Object[] objArr = i().f12381r;
            n.d(objArr);
            Object obj = objArr[d()];
            m();
            return obj;
        }
    }

    static {
        d dVar = new d(0);
        dVar.f12379C = true;
        f12376E = dVar;
    }

    private d(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f12380q = objArr;
        this.f12381r = objArr2;
        this.f12382s = iArr;
        this.f12383t = iArr2;
        this.f12384u = i10;
        this.f12385v = i11;
        this.f12386w = f12375D.d(F());
    }

    private final int A(Object obj) {
        int iJ = J(obj);
        int i10 = this.f12384u;
        while (true) {
            int i11 = this.f12383t[iJ];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (n.c(this.f12380q[i12], obj)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iJ = iJ == 0 ? F() - 1 : iJ - 1;
        }
    }

    private final int B(Object obj) {
        int i10 = this.f12385v;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f12382s[i10] >= 0) {
                Object[] objArr = this.f12381r;
                n.d(objArr);
                if (n.c(objArr[i10], obj)) {
                    return i10;
                }
            }
        }
    }

    private final int F() {
        return this.f12383t.length;
    }

    private final int J(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f12386w;
    }

    private final boolean L(Collection collection) {
        boolean z10 = false;
        if (collection.isEmpty()) {
            return false;
        }
        y(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (M((Map.Entry) it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    private final boolean M(Map.Entry entry) {
        int iO = o(entry.getKey());
        Object[] objArrP = p();
        if (iO >= 0) {
            objArrP[iO] = entry.getValue();
            return true;
        }
        int i10 = (-iO) - 1;
        if (n.c(entry.getValue(), objArrP[i10])) {
            return false;
        }
        objArrP[i10] = entry.getValue();
        return true;
    }

    private final boolean N(int i10) {
        int iJ = J(this.f12380q[i10]);
        int i11 = this.f12384u;
        while (true) {
            int[] iArr = this.f12383t;
            if (iArr[iJ] == 0) {
                iArr[iJ] = i10 + 1;
                this.f12382s[i10] = iJ;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            iJ = iJ == 0 ? F() - 1 : iJ - 1;
        }
    }

    private final void O() {
        this.f12387x++;
    }

    private final void P(int i10) {
        O();
        int i11 = 0;
        if (this.f12385v > size()) {
            s(false);
        }
        this.f12383t = new int[i10];
        this.f12386w = f12375D.d(i10);
        while (i11 < this.f12385v) {
            int i12 = i11 + 1;
            if (!N(i11)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(int i10) {
        Oa.c.f(this.f12380q, i10);
        Object[] objArr = this.f12381r;
        if (objArr != null) {
            Oa.c.f(objArr, i10);
        }
        S(this.f12382s[i10]);
        this.f12382s[i10] = -1;
        this.f12388y = size() - 1;
        O();
    }

    private final void S(int i10) {
        int i11 = p111hb.g.i(this.f12384u * 2, F() / 2);
        int i12 = 0;
        int i13 = i10;
        do {
            i10 = i10 == 0 ? F() - 1 : i10 - 1;
            i12++;
            if (i12 > this.f12384u) {
                this.f12383t[i13] = 0;
                return;
            }
            int[] iArr = this.f12383t;
            int i14 = iArr[i10];
            if (i14 == 0) {
                iArr[i13] = 0;
                return;
            }
            if (i14 < 0) {
                iArr[i13] = -1;
            } else {
                int i15 = i14 - 1;
                if (((J(this.f12380q[i15]) - i10) & (F() - 1)) >= i12) {
                    this.f12383t[i13] = i14;
                    this.f12382s[i15] = i13;
                }
                i11--;
            }
            i13 = i10;
            i12 = 0;
            i11--;
        } while (i11 >= 0);
        this.f12383t[i13] = -1;
    }

    private final boolean V(int i10) {
        int iC = C();
        int i11 = this.f12385v;
        int i12 = iC - i11;
        int size = i11 - size();
        return i12 < i10 && i12 + size >= i10 && size >= C() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] p() {
        Object[] objArr = this.f12381r;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrD = Oa.c.d(C());
        this.f12381r = objArrD;
        return objArrD;
    }

    private final void s(boolean z10) {
        int i10;
        Object[] objArr = this.f12381r;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f12385v;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f12382s;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                Object[] objArr2 = this.f12380q;
                objArr2[i12] = objArr2[i11];
                if (objArr != null) {
                    objArr[i12] = objArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f12383t[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        Oa.c.g(this.f12380q, i12, i10);
        if (objArr != null) {
            Oa.c.g(objArr, i12, this.f12385v);
        }
        this.f12385v = i12;
    }

    private final boolean w(Map map) {
        return size() == map.size() && t(map.entrySet());
    }

    private final void x(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        if (i10 > C()) {
            int iE = AbstractC1183d.f11663q.e(C(), i10);
            this.f12380q = Oa.c.e(this.f12380q, iE);
            Object[] objArr = this.f12381r;
            this.f12381r = objArr != null ? Oa.c.e(objArr, iE) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.f12382s, iE);
            n.f(iArrCopyOf, "copyOf(...)");
            this.f12382s = iArrCopyOf;
            int iC = f12375D.c(iE);
            if (iC > F()) {
                P(iC);
            }
        }
    }

    private final void y(int i10) {
        if (V(i10)) {
            s(true);
        } else {
            x(this.f12385v + i10);
        }
    }

    public final int C() {
        return this.f12380q.length;
    }

    public Set E() {
        Oa.e eVar = this.f12378B;
        if (eVar != null) {
            return eVar;
        }
        Oa.e eVar2 = new Oa.e(this);
        this.f12378B = eVar2;
        return eVar2;
    }

    public Set G() {
        Oa.f fVar = this.f12389z;
        if (fVar != null) {
            return fVar;
        }
        Oa.f fVar2 = new Oa.f(this);
        this.f12389z = fVar2;
        return fVar2;
    }

    public int H() {
        return this.f12388y;
    }

    public Collection I() {
        g gVar = this.f12377A;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f12377A = gVar2;
        return gVar2;
    }

    public final e K() {
        return new e(this);
    }

    public final boolean Q(Map.Entry entry) {
        n.g(entry, "entry");
        r();
        int iA = A(entry.getKey());
        if (iA < 0) {
            return false;
        }
        Object[] objArr = this.f12381r;
        n.d(objArr);
        if (!n.c(objArr[iA], entry.getValue())) {
            return false;
        }
        R(iA);
        return true;
    }

    public final boolean T(Object obj) {
        r();
        int iA = A(obj);
        if (iA < 0) {
            return false;
        }
        R(iA);
        return true;
    }

    public final boolean U(Object obj) {
        r();
        int iB = B(obj);
        if (iB < 0) {
            return false;
        }
        R(iB);
        return true;
    }

    public final f W() {
        return new f(this);
    }

    @Override // java.util.Map
    public void clear() {
        r();
        int i10 = this.f12385v - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f12382s;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f12383t[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        Oa.c.g(this.f12380q, 0, this.f12385v);
        Object[] objArr = this.f12381r;
        if (objArr != null) {
            Oa.c.g(objArr, 0, this.f12385v);
        }
        this.f12388y = 0;
        this.f12385v = 0;
        O();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return A(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return B(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return E();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && w((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iA = A(obj);
        if (iA < 0) {
            return null;
        }
        Object[] objArr = this.f12381r;
        n.d(objArr);
        return objArr[iA];
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarZ = z();
        int iR = 0;
        while (bVarZ.hasNext()) {
            iR += bVarZ.r();
        }
        return iR;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return G();
    }

    public final int o(Object obj) {
        r();
        while (true) {
            int iJ = J(obj);
            int i10 = p111hb.g.i(this.f12384u * 2, F() / 2);
            int i11 = 0;
            while (true) {
                int i12 = this.f12383t[iJ];
                if (i12 <= 0) {
                    if (this.f12385v >= C()) {
                        y(1);
                        break;
                    }
                    int i13 = this.f12385v;
                    int i14 = i13 + 1;
                    this.f12385v = i14;
                    this.f12380q[i13] = obj;
                    this.f12382s[i13] = iJ;
                    this.f12383t[iJ] = i14;
                    this.f12388y = size() + 1;
                    O();
                    if (i11 > this.f12384u) {
                        this.f12384u = i11;
                    }
                    return i13;
                }
                if (n.c(this.f12380q[i12 - 1], obj)) {
                    return -i12;
                }
                i11++;
                if (i11 > i10) {
                    P(F() * 2);
                    break;
                }
                iJ = iJ == 0 ? F() - 1 : iJ - 1;
            }
        }
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        r();
        int iO = o(obj);
        Object[] objArrP = p();
        if (iO >= 0) {
            objArrP[iO] = obj2;
            return null;
        }
        int i10 = (-iO) - 1;
        Object obj3 = objArrP[i10];
        objArrP[i10] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        n.g(map, "from");
        r();
        L(map.entrySet());
    }

    public final Map q() {
        r();
        this.f12379C = true;
        if (size() > 0) {
            return this;
        }
        d dVar = f12376E;
        n.e(dVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return dVar;
    }

    public final void r() {
        if (this.f12379C) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        r();
        int iA = A(obj);
        if (iA < 0) {
            return null;
        }
        Object[] objArr = this.f12381r;
        n.d(objArr);
        Object obj2 = objArr[iA];
        R(iA);
        return obj2;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return H();
    }

    public final boolean t(Collection collection) {
        n.g(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!v((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        b bVarZ = z();
        int i10 = 0;
        while (bVarZ.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            bVarZ.q(sb2);
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public final boolean v(Map.Entry entry) {
        n.g(entry, "entry");
        int iA = A(entry.getKey());
        if (iA < 0) {
            return false;
        }
        Object[] objArr = this.f12381r;
        n.d(objArr);
        return n.c(objArr[iA], entry.getValue());
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return I();
    }

    public final b z() {
        return new b(this);
    }

    public d() {
        this(8);
    }

    public d(int i10) {
        this(Oa.c.d(i10), null, new int[i10], new int[f12375D.c(i10)], 2, 0);
    }
}
