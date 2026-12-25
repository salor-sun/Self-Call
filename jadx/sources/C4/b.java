package C4;

import android.content.Context;
import android.graphics.drawable.Animatable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import p132j4.i;
import p132j4.k;
import p132j4.n;
import p272t4.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final d f2501q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final NullPointerException f2502r = new NullPointerException("No image request was specified!");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final AtomicLong f2503s = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f2505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f2506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f2507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f2508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f2509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object[] f2510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n f2512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f2513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2516m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2517n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f2518o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private I4.a f2519p;

    class a extends C4.c {
        a() {
        }

        @Override // C4.c, C4.d
        public void l(String str, Object obj, Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }
    }

    /* JADX INFO: renamed from: C4.b$b, reason: collision with other inner class name */
    class C0029b implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ I4.a f2520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f2522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f2523d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f2524e;

        C0029b(I4.a aVar, String str, Object obj, Object obj2, c cVar) {
            this.f2520a = aVar;
            this.f2521b = str;
            this.f2522c = obj;
            this.f2523d = obj2;
            this.f2524e = cVar;
        }

        @Override // p132j4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p272t4.c get() {
            return b.this.g(this.f2520a, this.f2521b, this.f2522c, this.f2523d, this.f2524e);
        }

        public String toString() {
            return i.b(this).b("request", this.f2522c.toString()).toString();
        }
    }

    public enum c {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    protected b(Context context, Set set, Set set2) {
        this.f2504a = context;
        this.f2505b = set;
        this.f2506c = set2;
        q();
    }

    protected static String c() {
        return String.valueOf(f2503s.getAndIncrement());
    }

    private void q() {
        this.f2507d = null;
        this.f2508e = null;
        this.f2509f = null;
        this.f2510g = null;
        this.f2511h = true;
        this.f2513j = null;
        this.f2514k = false;
        this.f2515l = false;
        this.f2517n = false;
        this.f2519p = null;
        this.f2518o = null;
    }

    public b A(d dVar) {
        this.f2513j = dVar;
        return p();
    }

    public b B(Object obj) {
        this.f2508e = obj;
        return p();
    }

    public b C(Object obj) {
        this.f2509f = obj;
        return p();
    }

    public b D(I4.a aVar) {
        this.f2519p = aVar;
        return p();
    }

    protected void E() {
        boolean z10 = true;
        k.j(this.f2510g == null || this.f2508e == null, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.f2512i != null && (this.f2510g != null || this.f2508e != null || this.f2509f != null)) {
            z10 = false;
        }
        k.j(z10, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    public C4.a a() {
        Object obj;
        E();
        if (this.f2508e == null && this.f2510g == null && (obj = this.f2509f) != null) {
            this.f2508e = obj;
            this.f2509f = null;
        }
        return b();
    }

    protected C4.a b() {
        if (p301v5.b.d()) {
            p301v5.b.a("AbstractDraweeControllerBuilder#buildController");
        }
        C4.a aVarV = v();
        aVarV.e0(r());
        aVarV.f0(o());
        aVarV.a0(e());
        f();
        aVarV.c0(null);
        u(aVarV);
        s(aVarV);
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
        return aVarV;
    }

    public Object d() {
        return this.f2507d;
    }

    public String e() {
        return this.f2518o;
    }

    public e f() {
        return null;
    }

    protected abstract p272t4.c g(I4.a aVar, String str, Object obj, Object obj2, c cVar);

    protected n h(I4.a aVar, String str, Object obj) {
        return i(aVar, str, obj, c.FULL_FETCH);
    }

    protected n i(I4.a aVar, String str, Object obj, c cVar) {
        return new C0029b(aVar, str, obj, d(), cVar);
    }

    protected n j(I4.a aVar, String str, Object[] objArr, boolean z10) {
        ArrayList arrayList = new ArrayList(objArr.length * 2);
        if (z10) {
            for (Object obj : objArr) {
                arrayList.add(i(aVar, str, obj, c.BITMAP_MEMORY_CACHE));
            }
        }
        for (Object obj2 : objArr) {
            arrayList.add(h(aVar, str, obj2));
        }
        return p272t4.f.b(arrayList);
    }

    public Object[] k() {
        return this.f2510g;
    }

    public Object l() {
        return this.f2508e;
    }

    public Object m() {
        return this.f2509f;
    }

    public I4.a n() {
        return this.f2519p;
    }

    public boolean o() {
        return this.f2516m;
    }

    public boolean r() {
        return this.f2517n;
    }

    protected void s(C4.a aVar) {
        Set set = this.f2505b;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                aVar.k((d) it.next());
            }
        }
        Set set2 = this.f2506c;
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                aVar.l((V4.b) it2.next());
            }
        }
        d dVar = this.f2513j;
        if (dVar != null) {
            aVar.k(dVar);
        }
        if (this.f2515l) {
            aVar.k(f2501q);
        }
    }

    protected void t(C4.a aVar) {
        if (aVar.v() == null) {
            aVar.d0(H4.a.c(this.f2504a));
        }
    }

    protected void u(C4.a aVar) {
        if (this.f2514k) {
            aVar.B().d(this.f2514k);
            t(aVar);
        }
    }

    protected abstract C4.a v();

    protected n w(I4.a aVar, String str) {
        n nVarJ;
        n nVar = this.f2512i;
        if (nVar != null) {
            return nVar;
        }
        Object obj = this.f2508e;
        if (obj != null) {
            nVarJ = h(aVar, str, obj);
        } else {
            Object[] objArr = this.f2510g;
            nVarJ = objArr != null ? j(aVar, str, objArr, this.f2511h) : null;
        }
        if (nVarJ != null && this.f2509f != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(nVarJ);
            arrayList.add(h(aVar, str, this.f2509f));
            nVarJ = h.c(arrayList, false);
        }
        return nVarJ == null ? p272t4.d.a(f2502r) : nVarJ;
    }

    public b x() {
        q();
        return p();
    }

    public b y(boolean z10) {
        this.f2515l = z10;
        return p();
    }

    public b z(Object obj) {
        this.f2507d = obj;
        return p();
    }

    protected final b p() {
        return this;
    }
}
