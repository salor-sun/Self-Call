package Sb;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
abstract class u extends AbstractMap {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f16353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f16354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map f16355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f16356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile e f16357u;

    static class a extends u {
        a(int i10) {
            super(i10, null);
        }

        @Override // Sb.u
        public void o() {
            if (!n()) {
                for (int i10 = 0; i10 < k(); i10++) {
                    Map.Entry entryI = i(i10);
                    if (((h.b) entryI.getKey()).i()) {
                        entryI.setValue(Collections.unmodifiableList((List) entryI.getValue()));
                    }
                }
                for (Map.Entry entry : l()) {
                    if (((h.b) entry.getKey()).i()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.o();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.q((h.b) obj, obj2);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator f16358a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable f16359b = new C0238b();

        static class a implements Iterator {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: Sb.u$b$b, reason: collision with other inner class name */
        static class C0238b implements Iterable {
            C0238b() {
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return b.f16358a;
            }
        }

        static Iterable b() {
            return f16359b;
        }
    }

    private class c implements Comparable, Map.Entry {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Comparable f16360q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Object f16361r;

        c(u uVar, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean f(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return f(this.f16360q, entry.getKey()) && f(this.f16361r, entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f16360q;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f16361r;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f16360q;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f16361r;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            u.this.g();
            Object obj2 = this.f16361r;
            this.f16361r = obj;
            return obj2;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f16360q);
            String strValueOf2 = String.valueOf(this.f16361r);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("=");
            sb2.append(strValueOf2);
            return sb2.toString();
        }

        c(Comparable comparable, Object obj) {
            this.f16360q = comparable;
            this.f16361r = obj;
        }
    }

    private class e extends AbstractSet {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            u.this.q((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = u.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new d(u.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            u.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return u.this.size();
        }

        /* synthetic */ e(u uVar, a aVar) {
            this();
        }
    }

    /* synthetic */ u(int i10, a aVar) {
        this(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int e(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f16354r.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((c) this.f16354r.get(i12)).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((c) this.f16354r.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((c) this.f16354r.get(i12)).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f16356t) {
            throw new UnsupportedOperationException();
        }
    }

    private void h() {
        g();
        if (!this.f16354r.isEmpty() || (this.f16354r instanceof ArrayList)) {
            return;
        }
        this.f16354r = new ArrayList(this.f16353q);
    }

    private SortedMap m() {
        g();
        if (this.f16355s.isEmpty() && !(this.f16355s instanceof TreeMap)) {
            this.f16355s = new TreeMap();
        }
        return (SortedMap) this.f16355s;
    }

    static u p(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object r(int i10) {
        g();
        Object value = ((c) this.f16354r.remove(i10)).getValue();
        if (!this.f16355s.isEmpty()) {
            Iterator it = m().entrySet().iterator();
            this.f16354r.add(new c(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f16354r.isEmpty()) {
            this.f16354r.clear();
        }
        if (this.f16355s.isEmpty()) {
            return;
        }
        this.f16355s.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f16355s.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f16357u == null) {
            this.f16357u = new e(this, null);
        }
        return this.f16357u;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? ((c) this.f16354r.get(iE)).getValue() : this.f16355s.get(comparable);
    }

    public Map.Entry i(int i10) {
        return (Map.Entry) this.f16354r.get(i10);
    }

    public int k() {
        return this.f16354r.size();
    }

    public Iterable l() {
        return this.f16355s.isEmpty() ? b.b() : this.f16355s.entrySet();
    }

    public boolean n() {
        return this.f16356t;
    }

    public void o() {
        if (this.f16356t) {
            return;
        }
        this.f16355s = this.f16355s.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f16355s);
        this.f16356t = true;
    }

    public Object q(Comparable comparable, Object obj) {
        g();
        int iE = e(comparable);
        if (iE >= 0) {
            return ((c) this.f16354r.get(iE)).setValue(obj);
        }
        h();
        int i10 = -(iE + 1);
        if (i10 >= this.f16353q) {
            return m().put(comparable, obj);
        }
        int size = this.f16354r.size();
        int i11 = this.f16353q;
        if (size == i11) {
            c cVar = (c) this.f16354r.remove(i11 - 1);
            m().put(cVar.getKey(), cVar.getValue());
        }
        this.f16354r.add(i10, new c(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return r(iE);
        }
        if (this.f16355s.isEmpty()) {
            return null;
        }
        return this.f16355s.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f16354r.size() + this.f16355s.size();
    }

    private class d implements Iterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f16363q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f16364r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Iterator f16365s;

        private d() {
            this.f16363q = -1;
        }

        private Iterator a() {
            if (this.f16365s == null) {
                this.f16365s = u.this.f16355s.entrySet().iterator();
            }
            return this.f16365s;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f16364r = true;
            int i10 = this.f16363q + 1;
            this.f16363q = i10;
            return i10 < u.this.f16354r.size() ? (Map.Entry) u.this.f16354r.get(this.f16363q) : (Map.Entry) a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16363q + 1 < u.this.f16354r.size() || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f16364r) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f16364r = false;
            u.this.g();
            if (this.f16363q >= u.this.f16354r.size()) {
                a().remove();
                return;
            }
            u uVar = u.this;
            int i10 = this.f16363q;
            this.f16363q = i10 - 1;
            uVar.r(i10);
        }

        /* synthetic */ d(u uVar, a aVar) {
            this();
        }
    }

    private u(int i10) {
        this.f16353q = i10;
        this.f16354r = Collections.EMPTY_LIST;
        this.f16355s = Collections.EMPTY_MAP;
    }
}
