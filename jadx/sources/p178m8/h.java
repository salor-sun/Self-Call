package p178m8;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Comparator f39427y = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Comparator f39428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f39429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    e f39430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f39431t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f39432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final e f39433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b f39434w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f39435x;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    class b extends AbstractSet {

        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e eVarC;
            if (!(obj instanceof Map.Entry) || (eVarC = h.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            h.this.g(eVarC, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f39431t;
        }
    }

    final class c extends AbstractSet {

        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return a().f39449v;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.h(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f39431t;
        }
    }

    private abstract class d implements Iterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        e f39440q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        e f39441r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f39442s;

        d() {
            this.f39440q = h.this.f39433v.f39447t;
            this.f39442s = h.this.f39432u;
        }

        final e a() {
            e eVar = this.f39440q;
            h hVar = h.this;
            if (eVar == hVar.f39433v) {
                throw new NoSuchElementException();
            }
            if (hVar.f39432u != this.f39442s) {
                throw new ConcurrentModificationException();
            }
            this.f39440q = eVar.f39447t;
            this.f39441r = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f39440q != h.this.f39433v;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f39441r;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            h.this.g(eVar, true);
            this.f39441r = null;
            this.f39442s = h.this.f39432u;
        }
    }

    public h() {
        this(f39427y, true);
    }

    private boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void e(e eVar, boolean z10) {
        while (eVar != null) {
            e eVar2 = eVar.f39445r;
            e eVar3 = eVar.f39446s;
            int i10 = eVar2 != null ? eVar2.f39452y : 0;
            int i11 = eVar3 != null ? eVar3.f39452y : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                e eVar4 = eVar3.f39445r;
                e eVar5 = eVar3.f39446s;
                int i13 = (eVar4 != null ? eVar4.f39452y : 0) - (eVar5 != null ? eVar5.f39452y : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    k(eVar);
                } else {
                    l(eVar3);
                    k(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                e eVar6 = eVar2.f39445r;
                e eVar7 = eVar2.f39446s;
                int i14 = (eVar6 != null ? eVar6.f39452y : 0) - (eVar7 != null ? eVar7.f39452y : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    l(eVar);
                } else {
                    k(eVar2);
                    l(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                eVar.f39452y = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f39452y = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f39444q;
        }
    }

    private void i(e eVar, e eVar2) {
        e eVar3 = eVar.f39444q;
        eVar.f39444q = null;
        if (eVar2 != null) {
            eVar2.f39444q = eVar3;
        }
        if (eVar3 == null) {
            this.f39430s = eVar2;
        } else if (eVar3.f39445r == eVar) {
            eVar3.f39445r = eVar2;
        } else {
            eVar3.f39446s = eVar2;
        }
    }

    private void k(e eVar) {
        e eVar2 = eVar.f39445r;
        e eVar3 = eVar.f39446s;
        e eVar4 = eVar3.f39445r;
        e eVar5 = eVar3.f39446s;
        eVar.f39446s = eVar4;
        if (eVar4 != null) {
            eVar4.f39444q = eVar;
        }
        i(eVar, eVar3);
        eVar3.f39445r = eVar;
        eVar.f39444q = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f39452y : 0, eVar4 != null ? eVar4.f39452y : 0) + 1;
        eVar.f39452y = iMax;
        eVar3.f39452y = Math.max(iMax, eVar5 != null ? eVar5.f39452y : 0) + 1;
    }

    private void l(e eVar) {
        e eVar2 = eVar.f39445r;
        e eVar3 = eVar.f39446s;
        e eVar4 = eVar2.f39445r;
        e eVar5 = eVar2.f39446s;
        eVar.f39445r = eVar5;
        if (eVar5 != null) {
            eVar5.f39444q = eVar;
        }
        i(eVar, eVar2);
        eVar2.f39446s = eVar;
        eVar.f39444q = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f39452y : 0, eVar5 != null ? eVar5.f39452y : 0) + 1;
        eVar.f39452y = iMax;
        eVar2.f39452y = Math.max(iMax, eVar4 != null ? eVar4.f39452y : 0) + 1;
    }

    e b(Object obj, boolean z10) {
        int iCompareTo;
        e eVar;
        Comparator comparator = this.f39428q;
        e eVar2 = this.f39430s;
        if (eVar2 != null) {
            Comparable comparable = comparator == f39427y ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f39449v) : comparator.compare(obj, eVar2.f39449v);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e eVar3 = iCompareTo < 0 ? eVar2.f39445r : eVar2.f39446s;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        e eVar4 = eVar2;
        if (!z10) {
            return null;
        }
        e eVar5 = this.f39433v;
        if (eVar4 != null) {
            eVar = new e(this.f39429r, eVar4, obj, eVar5, eVar5.f39448u);
            if (iCompareTo < 0) {
                eVar4.f39445r = eVar;
            } else {
                eVar4.f39446s = eVar;
            }
            e(eVar4, true);
        } else {
            if (comparator == f39427y && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(this.f39429r, eVar4, obj, eVar5, eVar5.f39448u);
            this.f39430s = eVar;
        }
        this.f39431t++;
        this.f39432u++;
        return eVar;
    }

    e c(Map.Entry entry) {
        e eVarD = d(entry.getKey());
        if (eVarD == null || !a(eVarD.f39451x, entry.getValue())) {
            return null;
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f39430s = null;
        this.f39431t = 0;
        this.f39432u++;
        e eVar = this.f39433v;
        eVar.f39448u = eVar;
        eVar.f39447t = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    e d(Object obj) {
        if (obj != null) {
            try {
                return b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        b bVar = this.f39434w;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f39434w = bVar2;
        return bVar2;
    }

    void g(e eVar, boolean z10) {
        int i10;
        if (z10) {
            e eVar2 = eVar.f39448u;
            eVar2.f39447t = eVar.f39447t;
            eVar.f39447t.f39448u = eVar2;
        }
        e eVar3 = eVar.f39445r;
        e eVar4 = eVar.f39446s;
        e eVar5 = eVar.f39444q;
        int i11 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                i(eVar, eVar3);
                eVar.f39445r = null;
            } else if (eVar4 != null) {
                i(eVar, eVar4);
                eVar.f39446s = null;
            } else {
                i(eVar, null);
            }
            e(eVar5, false);
            this.f39431t--;
            this.f39432u++;
            return;
        }
        e eVarB = eVar3.f39452y > eVar4.f39452y ? eVar3.b() : eVar4.a();
        g(eVarB, false);
        e eVar6 = eVar.f39445r;
        if (eVar6 != null) {
            i10 = eVar6.f39452y;
            eVarB.f39445r = eVar6;
            eVar6.f39444q = eVarB;
            eVar.f39445r = null;
        } else {
            i10 = 0;
        }
        e eVar7 = eVar.f39446s;
        if (eVar7 != null) {
            i11 = eVar7.f39452y;
            eVarB.f39446s = eVar7;
            eVar7.f39444q = eVarB;
            eVar.f39446s = null;
        }
        eVarB.f39452y = Math.max(i10, i11) + 1;
        i(eVar, eVarB);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e eVarD = d(obj);
        if (eVarD != null) {
            return eVarD.f39451x;
        }
        return null;
    }

    e h(Object obj) {
        e eVarD = d(obj);
        if (eVarD != null) {
            g(eVarD, true);
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        c cVar = this.f39435x;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f39435x = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f39429r) {
            throw new NullPointerException("value == null");
        }
        e eVarB = b(obj, true);
        Object obj3 = eVarB.f39451x;
        eVarB.f39451x = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e eVarH = h(obj);
        if (eVarH != null) {
            return eVarH.f39451x;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f39431t;
    }

    public h(boolean z10) {
        this(f39427y, z10);
    }

    public h(Comparator comparator, boolean z10) {
        this.f39431t = 0;
        this.f39432u = 0;
        this.f39428q = comparator == null ? f39427y : comparator;
        this.f39429r = z10;
        this.f39433v = new e(z10);
    }

    static final class e implements Map.Entry {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        e f39444q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        e f39445r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        e f39446s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        e f39447t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        e f39448u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final Object f39449v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final boolean f39450w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f39451x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f39452y;

        e(boolean z10) {
            this.f39449v = null;
            this.f39450w = z10;
            this.f39448u = this;
            this.f39447t = this;
        }

        public e a() {
            e eVar = this;
            for (e eVar2 = this.f39445r; eVar2 != null; eVar2 = eVar2.f39445r) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e b() {
            e eVar = this;
            for (e eVar2 = this.f39446s; eVar2 != null; eVar2 = eVar2.f39446s) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f39449v;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f39451x;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f39449v;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f39451x;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f39449v;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f39451x;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f39450w) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f39451x;
            this.f39451x = obj;
            return obj2;
        }

        public String toString() {
            return this.f39449v + "=" + this.f39451x;
        }

        e(boolean z10, e eVar, Object obj, e eVar2, e eVar3) {
            this.f39444q = eVar;
            this.f39449v = obj;
            this.f39450w = z10;
            this.f39452y = 1;
            this.f39447t = eVar2;
            this.f39448u = eVar3;
            eVar3.f39447t = this;
            eVar2.f39448u = this;
        }
    }
}
