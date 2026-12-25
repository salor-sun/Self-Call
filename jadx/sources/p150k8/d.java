package p150k8;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p178m8.g;
import p192n8.h;
import p192n8.i;
import p192n8.j;
import p192n8.k;
import p192n8.m;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final p150k8.c f38491A = p150k8.b.f38483q;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static final p f38492B = o.f38537q;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final p f38493C = o.f38538r;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final String f38494z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal f38495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f38496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p178m8.c f38497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p192n8.e f38498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List f38499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p178m8.d f38500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final p150k8.c f38501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map f38502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f38503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f38504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f38505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f38506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f38507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f38508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f38509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final boolean f38510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final String f38511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f38512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f38513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final m f38514t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final List f38515u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final List f38516v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final p f38517w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final p f38518x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final List f38519y;

    class a extends q {
        a() {
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(p262s8.a aVar) throws IOException {
            if (aVar.x0() != p262s8.b.NULL) {
                return Double.valueOf(aVar.U());
            }
            aVar.o0();
            return null;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p262s8.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.P();
                return;
            }
            double dDoubleValue = number.doubleValue();
            d.d(dDoubleValue);
            cVar.r0(dDoubleValue);
        }
    }

    class b extends q {
        b() {
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(p262s8.a aVar) throws IOException {
            if (aVar.x0() != p262s8.b.NULL) {
                return Float.valueOf((float) aVar.U());
            }
            aVar.o0();
            return null;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p262s8.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.P();
                return;
            }
            float fFloatValue = number.floatValue();
            d.d(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            cVar.B0(number);
        }
    }

    class c extends q {
        c() {
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p262s8.a aVar) throws IOException {
            if (aVar.x0() != p262s8.b.NULL) {
                return Long.valueOf(aVar.Y());
            }
            aVar.o0();
            return null;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p262s8.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.P();
            } else {
                cVar.G0(number.toString());
            }
        }
    }

    /* JADX INFO: renamed from: k8.d$d, reason: collision with other inner class name */
    class C0505d extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f38522a;

        C0505d(q qVar) {
            this.f38522a = qVar;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(p262s8.a aVar) {
            return new AtomicLong(((Number) this.f38522a.b(aVar)).longValue());
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p262s8.c cVar, AtomicLong atomicLong) {
            this.f38522a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    class e extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f38523a;

        e(q qVar) {
            this.f38523a = qVar;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(p262s8.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.J()) {
                arrayList.add(Long.valueOf(((Number) this.f38523a.b(aVar)).longValue()));
            }
            aVar.o();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
            }
            return atomicLongArray;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p262s8.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.e();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f38523a.d(cVar, Long.valueOf(atomicLongArray.get(i10)));
            }
            cVar.o();
        }
    }

    static class f extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q f38524a = null;

        f() {
        }

        private q f() {
            q qVar = this.f38524a;
            if (qVar != null) {
                return qVar;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // p150k8.q
        public Object b(p262s8.a aVar) {
            return f().b(aVar);
        }

        @Override // p150k8.q
        public void d(p262s8.c cVar, Object obj) {
            f().d(cVar, obj);
        }

        @Override // p192n8.k
        public q e() {
            return f();
        }

        public void g(q qVar) {
            if (this.f38524a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f38524a = qVar;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        p178m8.d dVar = p178m8.d.f39411w;
        p150k8.c cVar = f38491A;
        Map map = Collections.EMPTY_MAP;
        m mVar = m.f38529q;
        String str = f38494z;
        List list = Collections.EMPTY_LIST;
        this(dVar, cVar, map, false, false, false, true, false, false, false, true, mVar, str, 2, 2, list, list, list, f38492B, f38493C, list);
    }

    private static void a(Object obj, p262s8.a aVar) {
        if (obj != null) {
            try {
                if (aVar.x0() == p262s8.b.END_DOCUMENT) {
                } else {
                    throw new l("JSON document was not fully consumed.");
                }
            } catch (p262s8.d e10) {
                throw new l(e10);
            } catch (IOException e11) {
                throw new g(e11);
            }
        }
    }

    private static q b(q qVar) {
        return new C0505d(qVar).a();
    }

    private static q c(q qVar) {
        return new e(qVar).a();
    }

    static void d(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private q e(boolean z10) {
        return z10 ? m.f39825v : new a();
    }

    private q f(boolean z10) {
        return z10 ? m.f39824u : new b();
    }

    private static q o(m mVar) {
        return mVar == m.f38529q ? m.f39823t : new c();
    }

    public Object g(Reader reader, p248r8.a aVar) {
        p262s8.a aVarP = p(reader);
        Object objK = k(aVarP, aVar);
        a(objK, aVarP);
        return objK;
    }

    public Object h(String str, Class cls) {
        return p178m8.k.b(cls).cast(j(str, p248r8.a.a(cls)));
    }

    public Object i(String str, Type type) {
        return j(str, p248r8.a.b(type));
    }

    public Object j(String str, p248r8.a aVar) {
        if (str == null) {
            return null;
        }
        return g(new StringReader(str), aVar);
    }

    public Object k(p262s8.a aVar, p248r8.a aVar2) {
        boolean zM = aVar.M();
        boolean z10 = true;
        aVar.Q0(true);
        try {
            try {
                try {
                    aVar.x0();
                    z10 = false;
                    Object objB = m(aVar2).b(aVar);
                    aVar.Q0(zM);
                    return objB;
                } catch (AssertionError e10) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e10.getMessage(), e10);
                } catch (IllegalStateException e11) {
                    throw new l(e11);
                }
            } catch (EOFException e12) {
                if (!z10) {
                    throw new l(e12);
                }
                aVar.Q0(zM);
                return null;
            } catch (IOException e13) {
                throw new l(e13);
            }
        } catch (Throwable th) {
            aVar.Q0(zM);
            throw th;
        }
    }

    public q l(Class cls) {
        return m(p248r8.a.a(cls));
    }

    public q m(p248r8.a aVar) {
        boolean z10;
        Objects.requireNonNull(aVar, "type must not be null");
        q qVar = (q) this.f38496b.get(aVar);
        if (qVar != null) {
            return qVar;
        }
        Map map = (Map) this.f38495a.get();
        if (map == null) {
            map = new HashMap();
            this.f38495a.set(map);
            z10 = true;
        } else {
            q qVar2 = (q) map.get(aVar);
            if (qVar2 != null) {
                return qVar2;
            }
            z10 = false;
        }
        try {
            f fVar = new f();
            map.put(aVar, fVar);
            Iterator it = this.f38499e.iterator();
            q qVarC = null;
            while (it.hasNext()) {
                qVarC = ((r) it.next()).c(this, aVar);
                if (qVarC != null) {
                    fVar.g(qVarC);
                    map.put(aVar, qVarC);
                    break;
                }
            }
            if (z10) {
                this.f38495a.remove();
            }
            if (qVarC != null) {
                if (z10) {
                    this.f38496b.putAll(map);
                }
                return qVarC;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + aVar);
        } catch (Throwable th) {
            if (z10) {
                this.f38495a.remove();
            }
            throw th;
        }
    }

    public q n(r rVar, p248r8.a aVar) {
        if (!this.f38499e.contains(rVar)) {
            rVar = this.f38498d;
        }
        boolean z10 = false;
        for (r rVar2 : this.f38499e) {
            if (z10) {
                q qVarC = rVar2.c(this, aVar);
                if (qVarC != null) {
                    return qVarC;
                }
            } else if (rVar2 == rVar) {
                z10 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public p262s8.a p(Reader reader) {
        p262s8.a aVar = new p262s8.a(reader);
        aVar.Q0(this.f38508n);
        return aVar;
    }

    public p262s8.c q(Writer writer) throws IOException {
        if (this.f38505k) {
            writer.write(")]}'\n");
        }
        p262s8.c cVar = new p262s8.c(writer);
        if (this.f38507m) {
            cVar.a0("  ");
        }
        cVar.Y(this.f38506l);
        cVar.b0(this.f38508n);
        cVar.o0(this.f38503i);
        return cVar;
    }

    public String r(Object obj) {
        return obj == null ? t(h.f38526q) : s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        u(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String t(p150k8.f fVar) {
        StringWriter stringWriter = new StringWriter();
        w(fVar, stringWriter);
        return stringWriter.toString();
    }

    public String toString() {
        return "{serializeNulls:" + this.f38503i + ",factories:" + this.f38499e + ",instanceCreators:" + this.f38497c + "}";
    }

    public void u(Object obj, Type type, Appendable appendable) {
        try {
            v(obj, type, q(p178m8.m.b(appendable)));
        } catch (IOException e10) {
            throw new g(e10);
        }
    }

    public void v(Object obj, Type type, p262s8.c cVar) {
        q qVarM = m(p248r8.a.b(type));
        boolean zB = cVar.B();
        cVar.b0(true);
        boolean z10 = cVar.z();
        cVar.Y(this.f38506l);
        boolean zU = cVar.u();
        cVar.o0(this.f38503i);
        try {
            try {
                qVarM.d(cVar, obj);
                cVar.b0(zB);
                cVar.Y(z10);
                cVar.o0(zU);
            } catch (IOException e10) {
                throw new g(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } catch (Throwable th) {
            cVar.b0(zB);
            cVar.Y(z10);
            cVar.o0(zU);
            throw th;
        }
    }

    public void w(p150k8.f fVar, Appendable appendable) {
        try {
            x(fVar, q(p178m8.m.b(appendable)));
        } catch (IOException e10) {
            throw new g(e10);
        }
    }

    public void x(p150k8.f fVar, p262s8.c cVar) {
        boolean zB = cVar.B();
        cVar.b0(true);
        boolean z10 = cVar.z();
        cVar.Y(this.f38506l);
        boolean zU = cVar.u();
        cVar.o0(this.f38503i);
        try {
            try {
                p178m8.m.a(fVar, cVar);
                cVar.b0(zB);
                cVar.Y(z10);
                cVar.o0(zU);
            } catch (IOException e10) {
                throw new g(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } catch (Throwable th) {
            cVar.b0(zB);
            cVar.Y(z10);
            cVar.o0(zU);
            throw th;
        }
    }

    d(p178m8.d dVar, p150k8.c cVar, Map map, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, m mVar, String str, int i10, int i11, List list, List list2, List list3, p pVar, p pVar2, List list4) {
        this.f38495a = new ThreadLocal();
        this.f38496b = new ConcurrentHashMap();
        this.f38500f = dVar;
        this.f38501g = cVar;
        this.f38502h = map;
        p178m8.c cVar2 = new p178m8.c(map, z17, list4);
        this.f38497c = cVar2;
        this.f38503i = z10;
        this.f38504j = z11;
        this.f38505k = z12;
        this.f38506l = z13;
        this.f38507m = z14;
        this.f38508n = z15;
        this.f38509o = z16;
        this.f38510p = z17;
        this.f38514t = mVar;
        this.f38511q = str;
        this.f38512r = i10;
        this.f38513s = i11;
        this.f38515u = list;
        this.f38516v = list2;
        this.f38517w = pVar;
        this.f38518x = pVar2;
        this.f38519y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(m.f39802W);
        arrayList.add(i.e(pVar));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(m.f39782C);
        arrayList.add(m.f39816m);
        arrayList.add(m.f39810g);
        arrayList.add(m.f39812i);
        arrayList.add(m.f39814k);
        q qVarO = o(mVar);
        arrayList.add(m.a(Long.TYPE, Long.class, qVarO));
        arrayList.add(m.a(Double.TYPE, Double.class, e(z16)));
        arrayList.add(m.a(Float.TYPE, Float.class, f(z16)));
        arrayList.add(h.e(pVar2));
        arrayList.add(m.f39818o);
        arrayList.add(m.f39820q);
        arrayList.add(m.b(AtomicLong.class, b(qVarO)));
        arrayList.add(m.b(AtomicLongArray.class, c(qVarO)));
        arrayList.add(m.f39822s);
        arrayList.add(m.f39827x);
        arrayList.add(m.f39784E);
        arrayList.add(m.f39786G);
        arrayList.add(m.b(BigDecimal.class, m.f39829z));
        arrayList.add(m.b(BigInteger.class, m.f39780A));
        arrayList.add(m.b(g.class, m.f39781B));
        arrayList.add(m.f39788I);
        arrayList.add(m.f39790K);
        arrayList.add(m.f39794O);
        arrayList.add(m.f39796Q);
        arrayList.add(m.f39800U);
        arrayList.add(m.f39792M);
        arrayList.add(m.f39807d);
        arrayList.add(p192n8.c.f39727b);
        arrayList.add(m.f39798S);
        if (p234q8.d.f42036a) {
            arrayList.add(p234q8.d.f42040e);
            arrayList.add(p234q8.d.f42039d);
            arrayList.add(p234q8.d.f42041f);
        }
        arrayList.add(p192n8.a.f39721c);
        arrayList.add(m.f39805b);
        arrayList.add(new p192n8.b(cVar2));
        arrayList.add(new p192n8.g(cVar2, z11));
        p192n8.e eVar = new p192n8.e(cVar2);
        this.f38498d = eVar;
        arrayList.add(eVar);
        arrayList.add(m.f39803X);
        arrayList.add(new j(cVar2, cVar, dVar, eVar, list4));
        this.f38499e = Collections.unmodifiableList(arrayList);
    }
}
