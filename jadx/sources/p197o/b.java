package p197o;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    c f39921q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c f39922r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final WeakHashMap f39923s = new WeakHashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f39924t = 0;

    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // o.b.e
        c b(c cVar) {
            return cVar.f39928t;
        }

        @Override // o.b.e
        c d(c cVar) {
            return cVar.f39927s;
        }
    }

    /* JADX INFO: renamed from: o.b$b, reason: collision with other inner class name */
    private static class C0534b extends e {
        C0534b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // o.b.e
        c b(c cVar) {
            return cVar.f39927s;
        }

        @Override // o.b.e
        c d(c cVar) {
            return cVar.f39928t;
        }
    }

    static class c implements Map.Entry {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Object f39925q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final Object f39926r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        c f39927s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        c f39928t;

        c(Object obj, Object obj2) {
            this.f39925q = obj;
            this.f39926r = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f39925q.equals(cVar.f39925q) && this.f39926r.equals(cVar.f39926r);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f39925q;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f39926r;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f39925q.hashCode() ^ this.f39926r.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f39925q + "=" + this.f39926r;
        }
    }

    public class d extends f implements Iterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private c f39929q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f39930r = true;

        d() {
        }

        @Override // o.b.f
        void a(c cVar) {
            c cVar2 = this.f39929q;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f39928t;
                this.f39929q = cVar3;
                this.f39930r = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f39930r) {
                this.f39930r = false;
                this.f39929q = b.this.f39921q;
            } else {
                c cVar = this.f39929q;
                this.f39929q = cVar != null ? cVar.f39927s : null;
            }
            return this.f39929q;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f39930r) {
                return b.this.f39921q != null;
            }
            c cVar = this.f39929q;
            return (cVar == null || cVar.f39927s == null) ? false : true;
        }
    }

    private static abstract class e extends f implements Iterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        c f39932q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        c f39933r;

        e(c cVar, c cVar2) {
            this.f39932q = cVar2;
            this.f39933r = cVar;
        }

        private c f() {
            c cVar = this.f39933r;
            c cVar2 = this.f39932q;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return d(cVar);
        }

        @Override // o.b.f
        public void a(c cVar) {
            if (this.f39932q == cVar && cVar == this.f39933r) {
                this.f39933r = null;
                this.f39932q = null;
            }
            c cVar2 = this.f39932q;
            if (cVar2 == cVar) {
                this.f39932q = b(cVar2);
            }
            if (this.f39933r == cVar) {
                this.f39933r = f();
            }
        }

        abstract c b(c cVar);

        abstract c d(c cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f39933r;
            this.f39933r = f();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f39933r != null;
        }
    }

    public static abstract class f {
        abstract void a(c cVar);
    }

    public Map.Entry a() {
        return this.f39921q;
    }

    protected c b(Object obj) {
        c cVar = this.f39921q;
        while (cVar != null && !cVar.f39925q.equals(obj)) {
            cVar = cVar.f39927s;
        }
        return cVar;
    }

    public Iterator descendingIterator() {
        C0534b c0534b = new C0534b(this.f39922r, this.f39921q);
        this.f39923s.put(c0534b, Boolean.FALSE);
        return c0534b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public d f() {
        d dVar = new d();
        this.f39923s.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f39921q, this.f39922r);
        this.f39923s.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public Map.Entry j() {
        return this.f39922r;
    }

    c n(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f39924t++;
        c cVar2 = this.f39922r;
        if (cVar2 == null) {
            this.f39921q = cVar;
            this.f39922r = cVar;
            return cVar;
        }
        cVar2.f39927s = cVar;
        cVar.f39928t = cVar2;
        this.f39922r = cVar;
        return cVar;
    }

    public Object o(Object obj, Object obj2) {
        c cVarB = b(obj);
        if (cVarB != null) {
            return cVarB.f39926r;
        }
        n(obj, obj2);
        return null;
    }

    public Object p(Object obj) {
        c cVarB = b(obj);
        if (cVarB == null) {
            return null;
        }
        this.f39924t--;
        if (!this.f39923s.isEmpty()) {
            Iterator it = this.f39923s.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(cVarB);
            }
        }
        c cVar = cVarB.f39928t;
        if (cVar != null) {
            cVar.f39927s = cVarB.f39927s;
        } else {
            this.f39921q = cVarB.f39927s;
        }
        c cVar2 = cVarB.f39927s;
        if (cVar2 != null) {
            cVar2.f39928t = cVar;
        } else {
            this.f39922r = cVar;
        }
        cVarB.f39927s = null;
        cVarB.f39928t = null;
        return cVarB.f39926r;
    }

    public int size() {
        return this.f39924t;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb2.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
