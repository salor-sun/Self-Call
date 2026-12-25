package V3;

import F3.j;
import F3.k;
import F3.q;
import F3.v;
import O3.i;
import Z3.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c, W3.c, g {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final boolean f17659E = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f17660A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f17661B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f17662C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private RuntimeException f17663D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p005a4.c f17666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f17667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f17668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.request.b f17669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f17670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.e f17671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f17672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f17673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final V3.a f17674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f17675l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f17676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.bumptech.glide.h f17677n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final W3.d f17678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f17679p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final X3.c f17680q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f17681r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private v f17682s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private k.d f17683t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f17684u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile k f17685v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f17686w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f17687x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f17688y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f17689z;

    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private h(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class cls, V3.a aVar, int i10, int i11, com.bumptech.glide.h hVar, W3.d dVar, e eVar2, List list, com.bumptech.glide.request.b bVar, k kVar, X3.c cVar, Executor executor) {
        this.f17665b = f17659E ? String.valueOf(super.hashCode()) : null;
        this.f17666c = p005a4.c.a();
        this.f17667d = obj;
        this.f17670g = context;
        this.f17671h = eVar;
        this.f17672i = obj2;
        this.f17673j = cls;
        this.f17674k = aVar;
        this.f17675l = i10;
        this.f17676m = i11;
        this.f17677n = hVar;
        this.f17678o = dVar;
        this.f17668e = eVar2;
        this.f17679p = list;
        this.f17669f = bVar;
        this.f17685v = kVar;
        this.f17680q = cVar;
        this.f17681r = executor;
        this.f17686w = a.PENDING;
        if (this.f17663D == null && eVar.f().a(com.bumptech.glide.d.c.class)) {
            this.f17663D = new RuntimeException("Glide request origin trace");
        }
    }

    private void e() {
        if (this.f17662C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean f() {
        com.bumptech.glide.request.b bVar = this.f17669f;
        return bVar == null || bVar.canNotifyCleared(this);
    }

    private boolean g() {
        com.bumptech.glide.request.b bVar = this.f17669f;
        return bVar == null || bVar.canNotifyStatusChanged(this);
    }

    private boolean h() {
        com.bumptech.glide.request.b bVar = this.f17669f;
        return bVar == null || bVar.canSetImage(this);
    }

    private void i() {
        e();
        this.f17666c.c();
        this.f17678o.h(this);
        k.d dVar = this.f17683t;
        if (dVar != null) {
            dVar.a();
            this.f17683t = null;
        }
    }

    private void j(Object obj) {
        List<e> list = this.f17679p;
        if (list == null) {
            return;
        }
        for (e eVar : list) {
        }
    }

    private Drawable k() {
        if (this.f17687x == null) {
            Drawable drawableN = this.f17674k.n();
            this.f17687x = drawableN;
            if (drawableN == null && this.f17674k.m() > 0) {
                this.f17687x = o(this.f17674k.m());
            }
        }
        return this.f17687x;
    }

    private Drawable l() {
        if (this.f17689z == null) {
            Drawable drawableO = this.f17674k.o();
            this.f17689z = drawableO;
            if (drawableO == null && this.f17674k.p() > 0) {
                this.f17689z = o(this.f17674k.p());
            }
        }
        return this.f17689z;
    }

    private Drawable m() {
        if (this.f17688y == null) {
            Drawable drawableV = this.f17674k.v();
            this.f17688y = drawableV;
            if (drawableV == null && this.f17674k.w() > 0) {
                this.f17688y = o(this.f17674k.w());
            }
        }
        return this.f17688y;
    }

    private boolean n() {
        com.bumptech.glide.request.b bVar = this.f17669f;
        return bVar == null || !bVar.getRoot().isAnyResourceSet();
    }

    private Drawable o(int i10) {
        return i.a(this.f17670g, i10, this.f17674k.C() != null ? this.f17674k.C() : this.f17670g.getTheme());
    }

    private void p(String str) {
        Log.v("GlideRequest", str + " this: " + this.f17665b);
    }

    private static int q(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    private void r() {
        com.bumptech.glide.request.b bVar = this.f17669f;
        if (bVar != null) {
            bVar.onRequestFailed(this);
        }
    }

    private void s() {
        com.bumptech.glide.request.b bVar = this.f17669f;
        if (bVar != null) {
            bVar.onRequestSuccess(this);
        }
    }

    public static h t(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class cls, V3.a aVar, int i10, int i11, com.bumptech.glide.h hVar, W3.d dVar, e eVar2, List list, com.bumptech.glide.request.b bVar, k kVar, X3.c cVar, Executor executor) {
        return new h(context, eVar, obj, obj2, cls, aVar, i10, i11, hVar, dVar, eVar2, list, bVar, kVar, cVar, executor);
    }

    private void u(q qVar, int i10) {
        boolean zI;
        this.f17666c.c();
        synchronized (this.f17667d) {
            try {
                qVar.k(this.f17663D);
                int iG = this.f17671h.g();
                if (iG <= i10) {
                    Log.w("Glide", "Load failed for [" + this.f17672i + "] with dimensions [" + this.f17660A + "x" + this.f17661B + "]", qVar);
                    if (iG <= 4) {
                        qVar.g("Glide");
                    }
                }
                this.f17683t = null;
                this.f17686w = a.FAILED;
                r();
                boolean z10 = true;
                this.f17662C = true;
                try {
                    List list = this.f17679p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zI = false;
                        while (it.hasNext()) {
                            zI |= ((e) it.next()).i(qVar, this.f17672i, this.f17678o, n());
                        }
                    } else {
                        zI = false;
                    }
                    e eVar = this.f17668e;
                    if (eVar == null || !eVar.i(qVar, this.f17672i, this.f17678o, n())) {
                        z10 = false;
                    }
                    if (!(zI | z10)) {
                        w();
                    }
                    this.f17662C = false;
                    p005a4.b.f("GlideRequest", this.f17664a);
                } catch (Throwable th) {
                    this.f17662C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void v(v vVar, Object obj, D3.a aVar, boolean z10) {
        boolean zN;
        boolean zN2 = n();
        this.f17686w = a.COMPLETE;
        this.f17682s = vVar;
        if (this.f17671h.g() <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + aVar + " for " + this.f17672i + " with size [" + this.f17660A + "x" + this.f17661B + "] in " + Z3.g.a(this.f17684u) + " ms");
        }
        s();
        boolean z11 = true;
        this.f17662C = true;
        try {
            List list = this.f17679p;
            if (list != null) {
                Iterator it = list.iterator();
                zN = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    D3.a aVar2 = aVar;
                    zN |= ((e) it.next()).n(obj2, this.f17672i, this.f17678o, aVar2, zN2);
                    obj = obj2;
                    aVar = aVar2;
                }
            } else {
                zN = false;
            }
            Object obj3 = obj;
            D3.a aVar3 = aVar;
            e eVar = this.f17668e;
            if (eVar == null || !eVar.n(obj3, this.f17672i, this.f17678o, aVar3, zN2)) {
                z11 = false;
            }
            if (!(z11 | zN)) {
                this.f17678o.k(obj3, this.f17680q.a(aVar3, zN2));
            }
            this.f17662C = false;
            p005a4.b.f("GlideRequest", this.f17664a);
        } catch (Throwable th) {
            this.f17662C = false;
            throw th;
        }
    }

    private void w() {
        if (g()) {
            Drawable drawableL = this.f17672i == null ? l() : null;
            if (drawableL == null) {
                drawableL = k();
            }
            if (drawableL == null) {
                drawableL = m();
            }
            this.f17678o.j(drawableL);
        }
    }

    @Override // V3.g
    public void a(v vVar, D3.a aVar, boolean z10) {
        this.f17666c.c();
        v vVar2 = null;
        try {
            synchronized (this.f17667d) {
                try {
                    this.f17683t = null;
                    if (vVar == null) {
                        b(new q("Expected to receive a Resource<R> with an object of " + this.f17673j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = vVar.get();
                    try {
                        if (obj == null || !this.f17673j.isAssignableFrom(obj.getClass())) {
                            this.f17682s = null;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Expected to receive an object of ");
                            sb2.append(this.f17673j);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(vVar);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            b(new q(sb2.toString()));
                        } else if (h()) {
                            v(vVar, obj, aVar, z10);
                            return;
                        } else {
                            this.f17682s = null;
                            this.f17686w = a.COMPLETE;
                            p005a4.b.f("GlideRequest", this.f17664a);
                        }
                        this.f17685v.l(vVar);
                    } catch (Throwable th) {
                        vVar2 = vVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (vVar2 != null) {
                this.f17685v.l(vVar2);
            }
            throw th3;
        }
    }

    @Override // V3.g
    public void b(q qVar) {
        u(qVar, 5);
    }

    @Override // V3.c
    public void begin() {
        synchronized (this.f17667d) {
            try {
                e();
                this.f17666c.c();
                this.f17684u = Z3.g.b();
                Object obj = this.f17672i;
                if (obj == null) {
                    if (l.u(this.f17675l, this.f17676m)) {
                        this.f17660A = this.f17675l;
                        this.f17661B = this.f17676m;
                    }
                    u(new q("Received null model"), l() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f17686w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    a(this.f17682s, D3.a.MEMORY_CACHE, false);
                    return;
                }
                j(obj);
                this.f17664a = p005a4.b.b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f17686w = aVar3;
                if (l.u(this.f17675l, this.f17676m)) {
                    c(this.f17675l, this.f17676m);
                } else {
                    this.f17678o.e(this);
                }
                a aVar4 = this.f17686w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && g()) {
                    this.f17678o.f(m());
                }
                if (f17659E) {
                    p("finished run method in " + Z3.g.a(this.f17684u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // W3.c
    public void c(int i10, int i11) throws Throwable {
        Object obj;
        h hVar = this;
        hVar.f17666c.c();
        Object obj2 = hVar.f17667d;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = f17659E;
                    if (z10) {
                        hVar.p("Got onSizeReady in " + Z3.g.a(hVar.f17684u));
                    }
                    if (hVar.f17686w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        hVar.f17686w = aVar;
                        float fB = hVar.f17674k.B();
                        hVar.f17660A = q(i10, fB);
                        hVar.f17661B = q(i11, fB);
                        if (z10) {
                            hVar.p("finished setup for calling load in " + Z3.g.a(hVar.f17684u));
                        }
                        try {
                            k kVar = hVar.f17685v;
                            com.bumptech.glide.e eVar = hVar.f17671h;
                            try {
                                Object obj3 = hVar.f17672i;
                                D3.f fVarA = hVar.f17674k.A();
                                try {
                                    int i12 = hVar.f17660A;
                                    int i13 = hVar.f17661B;
                                    Class clsY = hVar.f17674k.y();
                                    Class cls = hVar.f17673j;
                                    try {
                                        com.bumptech.glide.h hVar2 = hVar.f17677n;
                                        j jVarL = hVar.f17674k.l();
                                        Map mapD = hVar.f17674k.D();
                                        boolean zO = hVar.f17674k.O();
                                        boolean zL = hVar.f17674k.L();
                                        D3.h hVarR = hVar.f17674k.r();
                                        boolean zI = hVar.f17674k.I();
                                        boolean zF = hVar.f17674k.F();
                                        boolean zE = hVar.f17674k.E();
                                        boolean zQ = hVar.f17674k.q();
                                        Executor executor = hVar.f17681r;
                                        Object obj4 = obj2;
                                        try {
                                            hVar.f17683t = kVar.g(eVar, obj3, fVarA, i12, i13, clsY, cls, hVar2, jVarL, mapD, zO, zL, hVarR, zI, zF, zE, zQ, hVar, executor);
                                            if (hVar.f17686w != aVar) {
                                                hVar.f17683t = null;
                                            }
                                            if (z10) {
                                                hVar.p("finished onSizeReady in " + Z3.g.a(hVar.f17684u));
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = obj2;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = hVar;
            }
        }
    }

    @Override // V3.c
    public void clear() {
        synchronized (this.f17667d) {
            try {
                e();
                this.f17666c.c();
                a aVar = this.f17686w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                i();
                v vVar = this.f17682s;
                if (vVar != null) {
                    this.f17682s = null;
                } else {
                    vVar = null;
                }
                if (f()) {
                    this.f17678o.g(m());
                }
                p005a4.b.f("GlideRequest", this.f17664a);
                this.f17686w = aVar2;
                if (vVar != null) {
                    this.f17685v.l(vVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // V3.g
    public Object d() {
        this.f17666c.c();
        return this.f17667d;
    }

    @Override // V3.c
    public boolean isAnyResourceSet() {
        boolean z10;
        synchronized (this.f17667d) {
            z10 = this.f17686w == a.COMPLETE;
        }
        return z10;
    }

    @Override // V3.c
    public boolean isCleared() {
        boolean z10;
        synchronized (this.f17667d) {
            z10 = this.f17686w == a.CLEARED;
        }
        return z10;
    }

    @Override // V3.c
    public boolean isComplete() {
        boolean z10;
        synchronized (this.f17667d) {
            z10 = this.f17686w == a.COMPLETE;
        }
        return z10;
    }

    @Override // V3.c
    public boolean isEquivalentTo(c cVar) {
        int i10;
        int i11;
        Object obj;
        Class cls;
        V3.a aVar;
        com.bumptech.glide.h hVar;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class cls2;
        V3.a aVar2;
        com.bumptech.glide.h hVar2;
        int size2;
        if (!(cVar instanceof h)) {
            return false;
        }
        synchronized (this.f17667d) {
            try {
                i10 = this.f17675l;
                i11 = this.f17676m;
                obj = this.f17672i;
                cls = this.f17673j;
                aVar = this.f17674k;
                hVar = this.f17677n;
                List list = this.f17679p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        h hVar3 = (h) cVar;
        synchronized (hVar3.f17667d) {
            try {
                i12 = hVar3.f17675l;
                i13 = hVar3.f17676m;
                obj2 = hVar3.f17672i;
                cls2 = hVar3.f17673j;
                aVar2 = hVar3.f17674k;
                hVar2 = hVar3.f17677n;
                List list2 = hVar3.f17679p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10 == i12 && i11 == i13 && l.d(obj, obj2) && cls.equals(cls2) && l.c(aVar, aVar2) && hVar == hVar2 && size == size2;
    }

    @Override // V3.c
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f17667d) {
            try {
                a aVar = this.f17686w;
                z10 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // V3.c
    public void pause() {
        synchronized (this.f17667d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.f17667d) {
            obj = this.f17672i;
            cls = this.f17673j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
