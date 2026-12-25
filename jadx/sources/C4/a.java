package C4;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import com.swmansion.reanimated.BuildConfig;
import java.util.Map;
import java.util.concurrent.Executor;
import p132j4.g;
import p132j4.i;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements I4.a, B4.a.InterfaceC0019a, H4.a.InterfaceC0087a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Map f2473w = g.of("component_tag", "drawee");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map f2474x = g.of("origin", "memory_bitmap", "origin_sub", "shortcut");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Class f2475y = a.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B4.a f2477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private B4.d f2479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private H4.a f2480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected d f2481f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private I4.c f2483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f2484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f2485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Object f2486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2488m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2489n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2490o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2491p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f2492q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p272t4.c f2493r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f2494s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Drawable f2497v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B4.c f2476a = B4.c.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected V4.d f2482g = new V4.d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2495t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2496u = false;

    /* JADX INFO: renamed from: C4.a$a, reason: collision with other inner class name */
    class C0028a extends p272t4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f2499b;

        C0028a(String str, boolean z10) {
            this.f2498a = str;
            this.f2499b = z10;
        }

        @Override // p272t4.b, p272t4.e
        public void c(p272t4.c cVar) {
            boolean zC = cVar.c();
            a.this.P(this.f2498a, cVar, cVar.e(), zC);
        }

        @Override // p272t4.b
        public void e(p272t4.c cVar) {
            a.this.M(this.f2498a, cVar, cVar.d(), true);
        }

        @Override // p272t4.b
        public void f(p272t4.c cVar) {
            boolean zC = cVar.c();
            boolean zF = cVar.f();
            float fE = cVar.e();
            Object objA = cVar.a();
            if (objA != null) {
                a.this.O(this.f2498a, cVar, objA, fE, zC, this.f2499b, zF);
            } else if (zC) {
                a.this.M(this.f2498a, cVar, new NullPointerException(), true);
            }
        }
    }

    private static class b extends f {
        private b() {
        }

        public static b g(d dVar, d dVar2) {
            if (p301v5.b.d()) {
                p301v5.b.a("AbstractDraweeController#createInternal");
            }
            b bVar = new b();
            bVar.b(dVar);
            bVar.b(dVar2);
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
            return bVar;
        }
    }

    public a(B4.a aVar, Executor executor, String str, Object obj) {
        this.f2477b = aVar;
        this.f2478c = executor;
        D(str, obj);
    }

    private I4.c C() {
        I4.c cVar = this.f2483h;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("mSettableDraweeHierarchy is null; Caller context: " + this.f2486k);
    }

    private synchronized void D(String str, Object obj) {
        B4.a aVar;
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("AbstractDraweeController#init");
            }
            this.f2476a.b(B4.c.a.ON_INIT_CONTROLLER);
            if (!this.f2495t && (aVar = this.f2477b) != null) {
                aVar.a(this);
            }
            this.f2487l = false;
            this.f2489n = false;
            R();
            this.f2491p = false;
            B4.d dVar = this.f2479d;
            if (dVar != null) {
                dVar.a();
            }
            H4.a aVar2 = this.f2480e;
            if (aVar2 != null) {
                aVar2.a();
                this.f2480e.f(this);
            }
            d dVar2 = this.f2481f;
            if (dVar2 instanceof b) {
                ((b) dVar2).c();
            } else {
                this.f2481f = null;
            }
            I4.c cVar = this.f2483h;
            if (cVar != null) {
                cVar.reset();
                this.f2483h.f(null);
                this.f2483h = null;
            }
            this.f2484i = null;
            if (p146k4.a.w(2)) {
                p146k4.a.A(f2475y, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.f2485j, str);
            }
            this.f2485j = str;
            this.f2486k = obj;
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean F(String str, p272t4.c cVar) {
        if (cVar == null && this.f2493r == null) {
            return true;
        }
        return str.equals(this.f2485j) && cVar == this.f2493r && this.f2488m;
    }

    private void H(String str, Throwable th) {
        if (p146k4.a.w(2)) {
            p146k4.a.B(f2475y, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.f2485j, str, th);
        }
    }

    private void I(String str, Object obj) {
        if (p146k4.a.w(2)) {
            p146k4.a.C(f2475y, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.f2485j, str, x(obj), Integer.valueOf(y(obj)));
        }
    }

    private V4.b.a J(Map map, Map map2, Uri uri) {
        String str;
        PointF pointFL;
        I4.c cVar = this.f2483h;
        if (cVar instanceof G4.a) {
            G4.a aVar = (G4.a) cVar;
            String strValueOf = String.valueOf(aVar.m());
            pointFL = aVar.l();
            str = strValueOf;
        } else {
            str = null;
            pointFL = null;
        }
        return U4.b.a(f2473w, f2474x, map, null, u(), str, pointFL, map2, p(), G(), uri);
    }

    private V4.b.a K(p272t4.c cVar, Object obj, Uri uri) {
        return J(cVar == null ? null : cVar.getExtras(), L(obj), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(String str, p272t4.c cVar, Throwable th, boolean z10) {
        Drawable drawable;
        if (p301v5.b.d()) {
            p301v5.b.a("AbstractDraweeController#onFailureInternal");
        }
        if (!F(str, cVar)) {
            H("ignore_old_datasource @ onFailure", th);
            cVar.close();
            if (p301v5.b.d()) {
                p301v5.b.b();
                return;
            }
            return;
        }
        this.f2476a.b(z10 ? B4.c.a.ON_DATASOURCE_FAILURE : B4.c.a.ON_DATASOURCE_FAILURE_INT);
        if (z10) {
            H("final_failed @ onFailure", th);
            this.f2493r = null;
            this.f2490o = true;
            I4.c cVar2 = this.f2483h;
            if (cVar2 != null) {
                if (this.f2491p && (drawable = this.f2497v) != null) {
                    cVar2.e(drawable, 1.0f, true);
                } else if (h0()) {
                    cVar2.a(th);
                } else {
                    cVar2.b(th);
                }
            }
            U(th, cVar);
        } else {
            H("intermediate_failed @ onFailure", th);
            V(th);
        }
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(String str, p272t4.c cVar, Object obj, float f10, boolean z10, boolean z11, boolean z12) {
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("AbstractDraweeController#onNewResultInternal");
            }
            if (!F(str, cVar)) {
                I("ignore_old_datasource @ onNewResult", obj);
                S(obj);
                cVar.close();
                if (p301v5.b.d()) {
                    p301v5.b.b();
                    return;
                }
                return;
            }
            this.f2476a.b(z10 ? B4.c.a.ON_DATASOURCE_RESULT : B4.c.a.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableM = m(obj);
                Object obj2 = this.f2494s;
                Drawable drawable = this.f2497v;
                this.f2494s = obj;
                this.f2497v = drawableM;
                try {
                    if (z10) {
                        I("set_final_result @ onNewResult", obj);
                        this.f2493r = null;
                        C().e(drawableM, 1.0f, z11);
                        Z(str, obj, cVar);
                    } else if (z12) {
                        I("set_temporary_result @ onNewResult", obj);
                        C().e(drawableM, 1.0f, z11);
                        Z(str, obj, cVar);
                    } else {
                        I("set_intermediate_result @ onNewResult", obj);
                        C().e(drawableM, f10, z11);
                        W(str, obj);
                    }
                    if (drawable != null && drawable != drawableM) {
                        Q(drawable);
                    }
                    if (obj2 != null && obj2 != obj) {
                        I("release_previous_result @ onNewResult", obj2);
                        S(obj2);
                    }
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                    }
                } catch (Throwable th) {
                    if (drawable != null && drawable != drawableM) {
                        Q(drawable);
                    }
                    if (obj2 != null && obj2 != obj) {
                        I("release_previous_result @ onNewResult", obj2);
                        S(obj2);
                    }
                    throw th;
                }
            } catch (Exception e10) {
                I("drawable_failed @ onNewResult", obj);
                S(obj);
                M(str, cVar, e10, z10);
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
            }
        } catch (Throwable th2) {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(String str, p272t4.c cVar, float f10, boolean z10) {
        if (!F(str, cVar)) {
            H("ignore_old_datasource @ onProgress", null);
            cVar.close();
        } else {
            if (z10) {
                return;
            }
            this.f2483h.c(f10, false);
        }
    }

    private void R() {
        Map extras;
        boolean z10 = this.f2488m;
        this.f2488m = false;
        this.f2490o = false;
        p272t4.c cVar = this.f2493r;
        Map map = null;
        if (cVar != null) {
            extras = cVar.getExtras();
            this.f2493r.close();
            this.f2493r = null;
        } else {
            extras = null;
        }
        Drawable drawable = this.f2497v;
        if (drawable != null) {
            Q(drawable);
        }
        if (this.f2492q != null) {
            this.f2492q = null;
        }
        this.f2497v = null;
        Object obj = this.f2494s;
        if (obj != null) {
            Map mapL = L(z(obj));
            I(BuildConfig.BUILD_TYPE, this.f2494s);
            S(this.f2494s);
            this.f2494s = null;
            map = mapL;
        }
        if (z10) {
            X(extras, map);
        }
    }

    private void U(Throwable th, p272t4.c cVar) {
        V4.b.a aVarK = K(cVar, null, null);
        q().e(this.f2485j, th);
        r().e(this.f2485j, th, aVarK);
    }

    private void V(Throwable th) {
        q().r(this.f2485j, th);
        r().m(this.f2485j);
    }

    private void W(String str, Object obj) {
        Object objZ = z(obj);
        q().a(str, objZ);
        r().a(str, objZ);
    }

    private void X(Map map, Map map2) {
        q().f(this.f2485j);
        r().j(this.f2485j, J(map, map2, null));
    }

    private void Z(String str, Object obj, p272t4.c cVar) {
        Object objZ = z(obj);
        q().l(str, objZ, n());
        r().b(str, objZ, K(cVar, objZ, null));
    }

    private boolean h0() {
        B4.d dVar;
        return this.f2490o && (dVar = this.f2479d) != null && dVar.e();
    }

    private Rect u() {
        I4.c cVar = this.f2483h;
        if (cVar == null) {
            return null;
        }
        return cVar.getBounds();
    }

    protected abstract Uri A();

    protected B4.d B() {
        if (this.f2479d == null) {
            this.f2479d = new B4.d();
        }
        return this.f2479d;
    }

    protected void E(String str, Object obj) {
        D(str, obj);
        this.f2495t = false;
        this.f2496u = false;
    }

    protected boolean G() {
        return this.f2496u;
    }

    public abstract Map L(Object obj);

    protected abstract void Q(Drawable drawable);

    protected abstract void S(Object obj);

    public void T(V4.b bVar) {
        this.f2482g.z(bVar);
    }

    protected void Y(p272t4.c cVar, Object obj) {
        q().q(this.f2485j, this.f2486k);
        r().s(this.f2485j, this.f2486k, K(cVar, obj, A()));
    }

    @Override // B4.a.InterfaceC0019a
    public void a() {
        this.f2476a.b(B4.c.a.ON_RELEASE_CONTROLLER);
        B4.d dVar = this.f2479d;
        if (dVar != null) {
            dVar.c();
        }
        H4.a aVar = this.f2480e;
        if (aVar != null) {
            aVar.e();
        }
        I4.c cVar = this.f2483h;
        if (cVar != null) {
            cVar.reset();
        }
        R();
    }

    public void a0(String str) {
        this.f2492q = str;
    }

    @Override // H4.a.InterfaceC0087a
    public boolean b() {
        if (p146k4.a.w(2)) {
            p146k4.a.z(f2475y, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.f2485j);
        }
        if (!h0()) {
            return false;
        }
        this.f2479d.b();
        this.f2483h.reset();
        i0();
        return true;
    }

    protected void b0(Drawable drawable) {
        this.f2484i = drawable;
        I4.c cVar = this.f2483h;
        if (cVar != null) {
            cVar.f(drawable);
        }
    }

    @Override // I4.a
    public void c(I4.b bVar) {
        if (p146k4.a.w(2)) {
            p146k4.a.A(f2475y, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.f2485j, bVar);
        }
        this.f2476a.b(bVar != null ? B4.c.a.ON_SET_HIERARCHY : B4.c.a.ON_CLEAR_HIERARCHY);
        if (this.f2488m) {
            this.f2477b.a(this);
            a();
        }
        I4.c cVar = this.f2483h;
        if (cVar != null) {
            cVar.f(null);
            this.f2483h = null;
        }
        if (bVar != null) {
            k.b(Boolean.valueOf(bVar instanceof I4.c));
            I4.c cVar2 = (I4.c) bVar;
            this.f2483h = cVar2;
            cVar2.f(this.f2484i);
        }
    }

    @Override // I4.a
    public void d() {
        if (p301v5.b.d()) {
            p301v5.b.a("AbstractDraweeController#onAttach");
        }
        if (p146k4.a.w(2)) {
            p146k4.a.A(f2475y, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(this)), this.f2485j, this.f2488m ? "request already submitted" : "request needs submit");
        }
        this.f2476a.b(B4.c.a.ON_ATTACH_CONTROLLER);
        k.g(this.f2483h);
        this.f2477b.a(this);
        this.f2487l = true;
        if (!this.f2488m) {
            i0();
        }
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }

    protected void d0(H4.a aVar) {
        this.f2480e = aVar;
        if (aVar != null) {
            aVar.f(this);
        }
    }

    @Override // I4.a
    public void e() {
        if (p301v5.b.d()) {
            p301v5.b.a("AbstractDraweeController#onDetach");
        }
        if (p146k4.a.w(2)) {
            p146k4.a.z(f2475y, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.f2485j);
        }
        this.f2476a.b(B4.c.a.ON_DETACH_CONTROLLER);
        this.f2487l = false;
        this.f2477b.d(this);
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }

    protected void e0(boolean z10) {
        this.f2496u = z10;
    }

    @Override // I4.a
    public I4.b f() {
        return this.f2483h;
    }

    protected void f0(boolean z10) {
        this.f2491p = z10;
    }

    @Override // I4.a
    public boolean g(MotionEvent motionEvent) {
        if (p146k4.a.w(2)) {
            p146k4.a.A(f2475y, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.f2485j, motionEvent);
        }
        H4.a aVar = this.f2480e;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b() && !g0()) {
            return false;
        }
        this.f2480e.d(motionEvent);
        return true;
    }

    protected boolean g0() {
        return h0();
    }

    protected void i0() {
        if (p301v5.b.d()) {
            p301v5.b.a("AbstractDraweeController#submitRequest");
        }
        Object objO = o();
        if (objO != null) {
            if (p301v5.b.d()) {
                p301v5.b.a("AbstractDraweeController#submitRequest->cache");
            }
            this.f2493r = null;
            this.f2488m = true;
            this.f2490o = false;
            this.f2476a.b(B4.c.a.ON_SUBMIT_CACHE_HIT);
            Y(this.f2493r, z(objO));
            N(this.f2485j, objO);
            O(this.f2485j, this.f2493r, objO, 1.0f, true, true, true);
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
            if (p301v5.b.d()) {
                p301v5.b.b();
                return;
            }
            return;
        }
        this.f2476a.b(B4.c.a.ON_DATASOURCE_SUBMIT);
        this.f2483h.c(0.0f, true);
        this.f2488m = true;
        this.f2490o = false;
        p272t4.c cVarT = t();
        this.f2493r = cVarT;
        Y(cVarT, null);
        if (p146k4.a.w(2)) {
            p146k4.a.A(f2475y, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.f2485j, Integer.valueOf(System.identityHashCode(this.f2493r)));
        }
        this.f2493r.g(new C0028a(this.f2485j, this.f2493r.b()), this.f2478c);
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }

    public void k(d dVar) {
        k.g(dVar);
        d dVar2 = this.f2481f;
        if (dVar2 instanceof b) {
            ((b) dVar2).b(dVar);
        } else if (dVar2 != null) {
            this.f2481f = b.g(dVar2, dVar);
        } else {
            this.f2481f = dVar;
        }
    }

    public void l(V4.b bVar) {
        this.f2482g.u(bVar);
    }

    protected abstract Drawable m(Object obj);

    public Animatable n() {
        Object obj = this.f2497v;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    protected abstract Object o();

    public Object p() {
        return this.f2486k;
    }

    protected d q() {
        d dVar = this.f2481f;
        return dVar == null ? c.b() : dVar;
    }

    protected V4.b r() {
        return this.f2482g;
    }

    protected Drawable s() {
        return this.f2484i;
    }

    protected abstract p272t4.c t();

    public String toString() {
        return i.b(this).c("isAttached", this.f2487l).c("isRequestSubmitted", this.f2488m).c("hasFetchFailed", this.f2490o).a("fetchedImage", y(this.f2494s)).b("events", this.f2476a.toString()).toString();
    }

    protected H4.a v() {
        return this.f2480e;
    }

    public String w() {
        return this.f2485j;
    }

    protected String x(Object obj) {
        return obj != null ? obj.getClass().getSimpleName() : "<null>";
    }

    protected abstract int y(Object obj);

    protected abstract Object z(Object obj);

    public void c0(e eVar) {
    }

    protected void N(String str, Object obj) {
    }
}
