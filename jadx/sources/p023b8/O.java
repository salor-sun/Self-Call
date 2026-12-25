package p023b8;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
final class O extends AbstractC1938v {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final AbstractC1938v f27150x = new O(null, new Object[0], 0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final transient Object f27151u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object[] f27152v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f27153w;

    static class a extends AbstractC1939w {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final transient AbstractC1938v f27154s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final transient Object[] f27155t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final transient int f27156u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final transient int f27157v;

        /* JADX INFO: renamed from: b8.O$a$a, reason: collision with other inner class name */
        class C0368a extends AbstractC1937u {
            C0368a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i10) {
                l.h(i10, a.this.f27157v);
                int i11 = i10 * 2;
                Object obj = a.this.f27155t[a.this.f27156u + i11];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f27155t[i11 + (a.this.f27156u ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // p023b8.AbstractC1935s
            public boolean o() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f27157v;
            }
        }

        a(AbstractC1938v abstractC1938v, Object[] objArr, int i10, int i11) {
            this.f27154s = abstractC1938v;
            this.f27155t = objArr;
            this.f27156u = i10;
            this.f27157v = i11;
        }

        @Override // p023b8.AbstractC1939w
        AbstractC1937u B() {
            return new C0368a();
        }

        @Override // p023b8.AbstractC1935s
        int b(Object[] objArr, int i10) {
            return a().b(objArr, i10);
        }

        @Override // p023b8.AbstractC1935s, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f27154s.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // p023b8.AbstractC1935s
        boolean o() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: p */
        public Y iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f27157v;
        }
    }

    static final class b extends AbstractC1939w {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final transient AbstractC1938v f27159s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final transient AbstractC1937u f27160t;

        b(AbstractC1938v abstractC1938v, AbstractC1937u abstractC1937u) {
            this.f27159s = abstractC1938v;
            this.f27160t = abstractC1937u;
        }

        @Override // p023b8.AbstractC1939w, p023b8.AbstractC1935s
        public AbstractC1937u a() {
            return this.f27160t;
        }

        @Override // p023b8.AbstractC1935s
        int b(Object[] objArr, int i10) {
            return a().b(objArr, i10);
        }

        @Override // p023b8.AbstractC1935s, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27159s.get(obj) != null;
        }

        @Override // p023b8.AbstractC1935s
        boolean o() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: p */
        public Y iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f27159s.size();
        }
    }

    static final class c extends AbstractC1937u {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final transient Object[] f27161s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final transient int f27162t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final transient int f27163u;

        c(Object[] objArr, int i10, int i11) {
            this.f27161s = objArr;
            this.f27162t = i10;
            this.f27163u = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            l.h(i10, this.f27163u);
            Object obj = this.f27161s[(i10 * 2) + this.f27162t];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // p023b8.AbstractC1935s
        boolean o() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f27163u;
        }
    }

    private O(Object obj, Object[] objArr, int i10) {
        this.f27151u = obj;
        this.f27152v = objArr;
        this.f27153w = i10;
    }

    static O n(int i10, Object[] objArr, AbstractC1938v.a aVar) {
        if (i10 == 0) {
            return (O) f27150x;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            AbstractC1925h.a(obj, obj2);
            return new O(null, objArr, 1);
        }
        l.l(i10, objArr.length >> 1);
        Object objO = o(objArr, i10, AbstractC1939w.s(i10), 0);
        if (objO instanceof Object[]) {
            Object[] objArr2 = (Object[]) objO;
            AbstractC1938v.a.C0371a c0371a = (AbstractC1938v.a.C0371a) objArr2[2];
            if (aVar == null) {
                throw c0371a.a();
            }
            aVar.f27281e = c0371a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objO = obj3;
            i10 = iIntValue;
        }
        return new O(objO, objArr, i10);
    }

    private static Object o(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        AbstractC1938v.a.C0371a c0371a = null;
        int i14 = 1;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            AbstractC1925h.a(obj, obj2);
            return null;
        }
        int i15 = i11 - 1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = (i17 * 2) + i12;
                int i19 = (i16 * 2) + i12;
                Object obj3 = objArr[i18];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj4);
                AbstractC1925h.a(obj3, obj4);
                int iB = AbstractC1934q.b(obj3.hashCode());
                while (true) {
                    int i20 = iB & i15;
                    int i21 = bArr[i20] & 255;
                    if (i21 == 255) {
                        bArr[i20] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj5 = objArr[i22];
                        Objects.requireNonNull(obj5);
                        c0371a = new AbstractC1938v.a.C0371a(obj3, obj4, obj5);
                        objArr[i22] = obj4;
                        break;
                    }
                    iB = i20 + 1;
                }
            }
            return i16 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i16), c0371a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i23 = 0;
            for (int i24 = 0; i24 < i10; i24++) {
                int i25 = (i24 * 2) + i12;
                int i26 = (i23 * 2) + i12;
                Object obj6 = objArr[i25];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i25 ^ 1];
                Objects.requireNonNull(obj7);
                AbstractC1925h.a(obj6, obj7);
                int iB2 = AbstractC1934q.b(obj6.hashCode());
                while (true) {
                    int i27 = iB2 & i15;
                    int i28 = sArr[i27] & 65535;
                    if (i28 == 65535) {
                        sArr[i27] = (short) i26;
                        if (i23 < i24) {
                            objArr[i26] = obj6;
                            objArr[i26 ^ 1] = obj7;
                        }
                        i23++;
                        break;
                    }
                    if (obj6.equals(objArr[i28])) {
                        int i29 = i28 ^ 1;
                        Object obj8 = objArr[i29];
                        Objects.requireNonNull(obj8);
                        c0371a = new AbstractC1938v.a.C0371a(obj6, obj7, obj8);
                        objArr[i29] = obj7;
                        break;
                    }
                    iB2 = i27 + 1;
                }
            }
            return i23 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i23), c0371a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i30 = 0;
        int i31 = 0;
        while (i30 < i10) {
            int i32 = (i30 * 2) + i12;
            int i33 = (i31 * 2) + i12;
            Object obj9 = objArr[i32];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i32 ^ i14];
            Objects.requireNonNull(obj10);
            AbstractC1925h.a(obj9, obj10);
            int iB3 = AbstractC1934q.b(obj9.hashCode());
            while (true) {
                int i34 = iB3 & i15;
                int i35 = iArr[i34];
                if (i35 == -1) {
                    iArr[i34] = i33;
                    if (i31 < i30) {
                        objArr[i33] = obj9;
                        objArr[i33 ^ 1] = obj10;
                    }
                    i31++;
                    i13 = i14;
                    break;
                }
                i13 = i14;
                if (obj9.equals(objArr[i35])) {
                    int i36 = i35 ^ 1;
                    Object obj11 = objArr[i36];
                    Objects.requireNonNull(obj11);
                    c0371a = new AbstractC1938v.a.C0371a(obj9, obj10, obj11);
                    objArr[i36] = obj10;
                    break;
                }
                iB3 = i34 + 1;
                i14 = i13;
            }
            i30++;
            i14 = i13;
        }
        int i37 = i14;
        if (i31 == i10) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i37] = Integer.valueOf(i31);
        objArr2[2] = c0371a;
        return objArr2;
    }

    static Object p(Object[] objArr, int i10, int i11, int i12) {
        Object objO = o(objArr, i10, i11, i12);
        if (objO instanceof Object[]) {
            throw ((AbstractC1938v.a.C0371a) ((Object[]) objO)[2]).a();
        }
        return objO;
    }

    static Object q(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iB = AbstractC1934q.b(obj2.hashCode());
            while (true) {
                int i12 = iB & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iB = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iB2 = AbstractC1934q.b(obj2.hashCode());
            while (true) {
                int i14 = iB2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iB2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iB3 = AbstractC1934q.b(obj2.hashCode());
            while (true) {
                int i16 = iB3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iB3 = i16 + 1;
            }
        }
    }

    @Override // p023b8.AbstractC1938v
    AbstractC1939w d() {
        return new a(this, this.f27152v, 0, this.f27153w);
    }

    @Override // p023b8.AbstractC1938v
    AbstractC1939w e() {
        return new b(this, new c(this.f27152v, 0, this.f27153w));
    }

    @Override // p023b8.AbstractC1938v
    AbstractC1935s g() {
        return new c(this.f27152v, 1, this.f27153w);
    }

    @Override // p023b8.AbstractC1938v, java.util.Map
    public Object get(Object obj) {
        Object objQ = q(this.f27151u, this.f27152v, this.f27153w, 0, obj);
        if (objQ == null) {
            return null;
        }
        return objQ;
    }

    @Override // p023b8.AbstractC1938v
    boolean i() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f27153w;
    }
}
