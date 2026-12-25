package G3;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class i implements G3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f6303a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6304b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f6305c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f6306d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6308f;

    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f6309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class f6311c;

        a(b bVar) {
            this.f6309a = bVar;
        }

        @Override // G3.l
        public void a() {
            this.f6309a.c(this);
        }

        void b(int i10, Class cls) {
            this.f6310b = i10;
            this.f6311c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f6310b == aVar.f6310b && this.f6311c == aVar.f6311c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f6310b * 31;
            Class cls = this.f6311c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f6310b + "array=" + this.f6311c + '}';
        }
    }

    private static final class b extends c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // G3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i10, Class cls) {
            a aVar = (a) b();
            aVar.b(i10, cls);
            return aVar;
        }
    }

    public i(int i10) {
        this.f6307e = i10;
    }

    private void e(int i10, Class cls) {
        NavigableMap navigableMapL = l(cls);
        Integer num = (Integer) navigableMapL.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    private void f() {
        g(this.f6307e);
    }

    private void g(int i10) {
        while (this.f6308f > i10) {
            Object objF = this.f6303a.f();
            Z3.k.d(objF);
            G3.a aVarH = h(objF);
            this.f6308f -= aVarH.q(objF) * aVarH.p();
            e(aVarH.q(objF), objF.getClass());
            if (Log.isLoggable(aVarH.o(), 2)) {
                Log.v(aVarH.o(), "evicted: " + aVarH.q(objF));
            }
        }
    }

    private G3.a h(Object obj) {
        return i(obj.getClass());
    }

    private G3.a i(Class cls) {
        G3.a fVar;
        G3.a aVar = (G3.a) this.f6306d.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            fVar = new h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            fVar = new f();
        }
        this.f6306d.put(cls, fVar);
        return fVar;
    }

    private Object j(a aVar) {
        return this.f6303a.a(aVar);
    }

    private Object k(a aVar, Class cls) {
        G3.a aVarI = i(cls);
        Object objJ = j(aVar);
        if (objJ != null) {
            this.f6308f -= aVarI.q(objJ) * aVarI.p();
            e(aVarI.q(objJ), cls);
        }
        if (objJ != null) {
            return objJ;
        }
        if (Log.isLoggable(aVarI.o(), 2)) {
            Log.v(aVarI.o(), "Allocated " + aVar.f6310b + " bytes");
        }
        return aVarI.newArray(aVar.f6310b);
    }

    private NavigableMap l(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f6305c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f6305c.put(cls, treeMap);
        return treeMap;
    }

    private boolean m() {
        int i10 = this.f6308f;
        return i10 == 0 || this.f6307e / i10 >= 2;
    }

    private boolean n(int i10) {
        return i10 <= this.f6307e / 2;
    }

    private boolean o(int i10, Integer num) {
        if (num != null) {
            return m() || num.intValue() <= i10 * 8;
        }
        return false;
    }

    @Override // G3.b
    public synchronized void a(int i10) {
        try {
            if (i10 >= 40) {
                b();
            } else if (i10 >= 20 || i10 == 15) {
                g(this.f6307e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // G3.b
    public synchronized void b() {
        g(0);
    }

    @Override // G3.b
    public synchronized Object c(int i10, Class cls) {
        Integer num;
        try {
            num = (Integer) l(cls).ceilingKey(Integer.valueOf(i10));
        } catch (Throwable th) {
            throw th;
        }
        return k(o(i10, num) ? this.f6304b.e(num.intValue(), cls) : this.f6304b.e(i10, cls), cls);
    }

    @Override // G3.b
    public synchronized Object d(int i10, Class cls) {
        return k(this.f6304b.e(i10, cls), cls);
    }

    @Override // G3.b
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        G3.a aVarI = i(cls);
        int iQ = aVarI.q(obj);
        int iP = aVarI.p() * iQ;
        if (n(iP)) {
            a aVarE = this.f6304b.e(iQ, cls);
            this.f6303a.d(aVarE, obj);
            NavigableMap navigableMapL = l(cls);
            Integer num = (Integer) navigableMapL.get(Integer.valueOf(aVarE.f6310b));
            Integer numValueOf = Integer.valueOf(aVarE.f6310b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f6308f += iP;
            f();
        }
    }
}
