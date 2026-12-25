package p133j5;

import android.net.Uri;
import android.os.StrictMode;
import com.facebook.imagepipeline.producers.F;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.l0;
import com.facebook.imagepipeline.producers.p0;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p105h5.j;
import p105h5.k;
import p105h5.x;
import p132j4.l;
import p132j4.n;
import p231q5.c;
import p231q5.d;
import p231q5.e;
import p244r4.f;

/* JADX INFO: renamed from: j5.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2581t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f38164n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final CancellationException f38165o = new CancellationException("Prefetching is not enabled");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final CancellationException f38166p = new CancellationException("ImageRequest is null");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final CancellationException f38167q = new CancellationException("Modified URL is null");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W f38168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f38169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f38170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f38171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f38172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f38173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f38174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k f38175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p0 f38176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n f38177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicLong f38178k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n f38179l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC2583v f38180m;

    /* JADX INFO: renamed from: j5.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: j5.t$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38181a;

        static {
            int[] iArr = new int[p287u5.b.EnumC0588b.values().length];
            try {
                iArr[p287u5.b.EnumC0588b.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p287u5.b.EnumC0588b.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p287u5.b.EnumC0588b.DYNAMIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38181a = iArr;
        }
    }

    public C2581t(W w10, Set set, Set set2, n nVar, x xVar, x xVar2, n nVar2, k kVar, p0 p0Var, n nVar3, n nVar4, p076f4.a aVar, InterfaceC2583v interfaceC2583v) {
        p026bb.n.g(w10, "producerSequenceFactory");
        p026bb.n.g(set, "requestListeners");
        p026bb.n.g(set2, "requestListener2s");
        p026bb.n.g(nVar, "isPrefetchEnabledSupplier");
        p026bb.n.g(xVar, "bitmapMemoryCache");
        p026bb.n.g(xVar2, "encodedMemoryCache");
        p026bb.n.g(nVar2, "diskCachesStoreSupplier");
        p026bb.n.g(kVar, "cacheKeyFactory");
        p026bb.n.g(p0Var, "threadHandoffProducerQueue");
        p026bb.n.g(nVar3, "suppressBitmapPrefetchingSupplier");
        p026bb.n.g(nVar4, "lazyDataSource");
        p026bb.n.g(interfaceC2583v, "config");
        this.f38168a = w10;
        this.f38169b = nVar;
        this.f38170c = nVar2;
        this.f38171d = new c(set);
        this.f38172e = new p231q5.b(set2);
        this.f38178k = new AtomicLong();
        this.f38173f = xVar;
        this.f38174g = xVar2;
        this.f38175h = kVar;
        this.f38176i = p0Var;
        this.f38177j = nVar3;
        this.f38179l = nVar4;
        this.f38180m = interfaceC2583v;
    }

    private final p272t4.c A(d0 d0Var, p287u5.b bVar, u5.b.c cVar, Object obj, e eVar, String str) {
        return B(d0Var, bVar, cVar, obj, eVar, str, null);
    }

    private final p272t4.c B(d0 d0Var, p287u5.b bVar, u5.b.c cVar, Object obj, e eVar, String str, Map map) {
        p272t4.c cVarB;
        if (!p301v5.b.d()) {
            F f10 = new F(q(bVar, eVar), this.f38172e);
            try {
                u5.b.c cVarA = u5.b.c.a(bVar.k(), cVar);
                p026bb.n.f(cVarA, "getMax(...)");
                l0 l0Var = new l0(bVar, n(), str, f10, obj, cVarA, false, bVar.p() || !f.n(bVar.v()), bVar.o(), this.f38180m);
                l0Var.J(map);
                return p147k5.b.H(d0Var, l0Var, f10);
            } catch (Exception e10) {
                return p272t4.d.b(e10);
            }
        }
        p301v5.b.a("ImagePipeline#submitFetchRequest");
        try {
            F f11 = new F(q(bVar, eVar), this.f38172e);
            try {
                u5.b.c cVarA2 = u5.b.c.a(bVar.k(), cVar);
                p026bb.n.f(cVarA2, "getMax(...)");
                l0 l0Var2 = new l0(bVar, n(), str, f11, obj, cVarA2, false, bVar.p() || !f.n(bVar.v()), bVar.o(), this.f38180m);
                l0Var2.J(map);
                cVarB = p147k5.b.H(d0Var, l0Var2, f11);
            } catch (Exception e11) {
                cVarB = p272t4.d.b(e11);
            }
            p301v5.b.b();
            return cVarB;
        } catch (Throwable th) {
            p301v5.b.b();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    private final p272t4.c C(d0 d0Var, p287u5.b bVar, u5.b.c cVar, Object obj, p119i5.f fVar, e eVar) {
        boolean z10;
        F f10 = new F(q(bVar, eVar), this.f38172e);
        Uri uriV = bVar.v();
        p026bb.n.f(uriV, "getSourceUri(...)");
        Uri uriA = W4.b.f18211b.a(uriV, obj);
        if (uriA == null) {
            p272t4.c cVarB = p272t4.d.b(f38167q);
            p026bb.n.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        if (!p026bb.n.c(uriV, uriA)) {
            bVar = p287u5.c.b(bVar).R(uriA).a();
        }
        p287u5.b bVar2 = bVar;
        try {
            u5.b.c cVarA = u5.b.c.a(bVar2.k(), cVar);
            p026bb.n.f(cVarA, "getMax(...)");
            String strN = n();
            x xVarH = this.f38180m.H();
            if (xVarH != null) {
                z10 = xVarH.b() && bVar2.p();
            }
            return p147k5.c.f38474j.a(d0Var, new l0(bVar2, strN, f10, obj, cVarA, true, z10, fVar, this.f38180m), f10);
        } catch (Exception e10) {
            return p272t4.d.b(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(p048d4.d dVar) {
        p026bb.n.g(dVar, "it");
        return true;
    }

    public static /* synthetic */ p272t4.c m(C2581t c2581t, p287u5.b bVar, Object obj, u5.b.c cVar, e eVar, String str, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            cVar = null;
        }
        if ((i10 & 8) != 0) {
            eVar = null;
        }
        if ((i10 & 16) != 0) {
            str = null;
        }
        return c2581t.l(bVar, obj, cVar, eVar, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean v(p287u5.b bVar) {
        Object obj = this.f38170c.get();
        p026bb.n.f(obj, "get(...)");
        InterfaceC2565c interfaceC2565c = (InterfaceC2565c) obj;
        p048d4.d dVarD = this.f38175h.d(bVar, null);
        String strF = bVar.f();
        if (strF != null) {
            j jVar = (j) interfaceC2565c.c().get(strF);
            if (jVar == null) {
                return false;
            }
            p026bb.n.d(dVarD);
            return jVar.k(dVarD);
        }
        Iterator it = interfaceC2565c.c().entrySet().iterator();
        while (it.hasNext()) {
            j jVar2 = (j) ((Map.Entry) it.next()).getValue();
            p026bb.n.d(dVarD);
            if (jVar2.k(dVarD)) {
                return true;
            }
        }
        return false;
    }

    private final l w(final Uri uri) {
        return new l() { // from class: j5.r
            @Override // p132j4.l
            public final boolean apply(Object obj) {
                return C2581t.x(uri, (p048d4.d) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(Uri uri, p048d4.d dVar) {
        p026bb.n.g(uri, "$uri");
        p026bb.n.g(dVar, "key");
        return dVar.b(uri);
    }

    public final void c() {
        e();
        d();
    }

    public final void d() {
        Object obj = this.f38170c.get();
        p026bb.n.f(obj, "get(...)");
        InterfaceC2565c interfaceC2565c = (InterfaceC2565c) obj;
        interfaceC2565c.b().h();
        interfaceC2565c.a().h();
        Iterator it = interfaceC2565c.c().entrySet().iterator();
        while (it.hasNext()) {
            ((j) ((Map.Entry) it.next()).getValue()).h();
        }
    }

    public final void e() {
        l lVar = new l() { // from class: j5.s
            @Override // p132j4.l
            public final boolean apply(Object obj) {
                return C2581t.f((p048d4.d) obj);
            }
        };
        this.f38173f.c(lVar);
        this.f38174g.c(lVar);
    }

    public final void g(Uri uri) {
        p026bb.n.g(uri, "uri");
        j(uri);
        h(uri);
    }

    public final void h(Uri uri) {
        p287u5.b bVarA = p287u5.b.a(uri);
        if (bVarA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        i(bVarA);
    }

    public final void i(p287u5.b bVar) {
        if (bVar == null) {
            return;
        }
        p048d4.d dVarD = this.f38175h.d(bVar, null);
        Object obj = this.f38170c.get();
        p026bb.n.f(obj, "get(...)");
        InterfaceC2565c interfaceC2565c = (InterfaceC2565c) obj;
        j jVarB = interfaceC2565c.b();
        p026bb.n.d(dVarD);
        jVarB.s(dVarD);
        interfaceC2565c.a().s(dVarD);
        Iterator it = interfaceC2565c.c().entrySet().iterator();
        while (it.hasNext()) {
            ((j) ((Map.Entry) it.next()).getValue()).s(dVarD);
        }
    }

    public final void j(Uri uri) {
        p026bb.n.g(uri, "uri");
        l lVarW = w(uri);
        this.f38173f.c(lVarW);
        this.f38174g.c(lVarW);
    }

    public final p272t4.c k(p287u5.b bVar, Object obj) {
        return m(this, bVar, obj, null, null, null, 24, null);
    }

    public final p272t4.c l(p287u5.b bVar, Object obj, u5.b.c cVar, e eVar, String str) {
        if (bVar == null) {
            p272t4.c cVarB = p272t4.d.b(new NullPointerException());
            p026bb.n.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        try {
            d0 d0VarE = this.f38168a.E(bVar);
            if (cVar == null) {
                cVar = u5.b.c.FULL_FETCH;
            }
            return A(d0VarE, bVar, cVar, obj, eVar, str);
        } catch (Exception e10) {
            return p272t4.d.b(e10);
        }
    }

    public final String n() {
        return String.valueOf(this.f38178k.getAndIncrement());
    }

    public final x o() {
        return this.f38173f;
    }

    public final k p() {
        return this.f38175h;
    }

    public final e q(p287u5.b bVar, e eVar) {
        if (bVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (eVar == null) {
            return bVar.q() == null ? this.f38171d : new c(this.f38171d, bVar.q());
        }
        return bVar.q() == null ? new c(this.f38171d, eVar) : new c(this.f38171d, eVar, bVar.q());
    }

    public final boolean r(Uri uri) {
        if (uri == null) {
            return false;
        }
        return this.f38173f.g(w(uri));
    }

    public final boolean s(Uri uri) {
        return t(uri, p287u5.b.EnumC0588b.SMALL) || t(uri, p287u5.b.EnumC0588b.DEFAULT) || t(uri, p287u5.b.EnumC0588b.DYNAMIC);
    }

    public final boolean t(Uri uri, p287u5.b.EnumC0588b enumC0588b) {
        p287u5.b bVarA = p287u5.c.x(uri).A(enumC0588b).a();
        p026bb.n.d(bVarA);
        return u(bVarA);
    }

    public final boolean u(p287u5.b bVar) {
        boolean zK;
        p026bb.n.g(bVar, "imageRequest");
        Object obj = this.f38170c.get();
        p026bb.n.f(obj, "get(...)");
        InterfaceC2565c interfaceC2565c = (InterfaceC2565c) obj;
        p048d4.d dVarD = this.f38175h.d(bVar, null);
        p287u5.b.EnumC0588b enumC0588bC = bVar.c();
        p026bb.n.f(enumC0588bC, "getCacheChoice(...)");
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int i10 = b.f38181a[enumC0588bC.ordinal()];
            if (i10 == 1) {
                j jVarB = interfaceC2565c.b();
                p026bb.n.d(dVarD);
                zK = jVarB.k(dVarD);
            } else if (i10 == 2) {
                j jVarA = interfaceC2565c.a();
                p026bb.n.d(dVarD);
                zK = jVarA.k(dVarD);
            } else {
                if (i10 != 3) {
                    throw new Ma.n();
                }
                zK = v(bVar);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zK;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public final p272t4.c y(p287u5.b bVar, Object obj) {
        return z(bVar, obj, p119i5.f.MEDIUM, null);
    }

    public final p272t4.c z(p287u5.b bVar, Object obj, p119i5.f fVar, e eVar) {
        p026bb.n.g(fVar, "priority");
        if (!((Boolean) this.f38169b.get()).booleanValue()) {
            p272t4.c cVarB = p272t4.d.b(f38165o);
            p026bb.n.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        if (bVar == null) {
            p272t4.c cVarB2 = p272t4.d.b(new NullPointerException("imageRequest is null"));
            p026bb.n.d(cVarB2);
            return cVarB2;
        }
        try {
            return C(this.f38168a.G(bVar), bVar, u5.b.c.FULL_FETCH, obj, fVar, eVar);
        } catch (Exception e10) {
            return p272t4.d.b(e10);
        }
    }
}
