package p342y4;

import C4.a;
import F4.AbstractC0796a;
import F4.InterfaceC0798c;
import F4.o;
import F4.q;
import V4.g;
import V4.l;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p048d4.d;
import p105h5.x;
import p132j4.f;
import p132j4.i;
import p132j4.k;
import p132j4.n;
import p203o5.m;
import p231q5.c;
import p287u5.b;

/* JADX INFO: loaded from: classes.dex */
public class e extends a {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Class f45696M = e.class;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p189n5.a f45697A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final f f45698B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final x f45699C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private d f45700D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private n f45701E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f45702F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private f f45703G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p356z4.a f45704H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Set f45705I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private b f45706J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private b[] f45707K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private b f45708L;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Resources f45709z;

    public e(Resources resources, B4.a aVar, p189n5.a aVar2, p189n5.a aVar3, Executor executor, x xVar, f fVar) {
        super(aVar, executor, null, null);
        this.f45709z = resources;
        this.f45697A = new a(resources, aVar2, aVar3);
        this.f45698B = fVar;
        this.f45699C = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static o l0(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof o) {
            return (o) drawable;
        }
        if (drawable instanceof InterfaceC0798c) {
            return l0(((InterfaceC0798c) drawable).s());
        }
        if (drawable instanceof AbstractC0796a) {
            AbstractC0796a abstractC0796a = (AbstractC0796a) drawable;
            int iE = abstractC0796a.e();
            for (int i10 = 0; i10 < iE; i10++) {
                o oVarL0 = l0(abstractC0796a.b(i10));
                if (oVarL0 != null) {
                    return oVarL0;
                }
            }
        }
        return null;
    }

    private void r0(n nVar) {
        this.f45701E = nVar;
        v0(null);
    }

    private Drawable u0(f fVar, p203o5.e eVar) {
        Drawable drawableA;
        if (fVar == null) {
            return null;
        }
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            p189n5.a aVar = (p189n5.a) it.next();
            if (aVar.b(eVar) && (drawableA = aVar.a(eVar)) != null) {
                return drawableA;
            }
        }
        return null;
    }

    private void v0(p203o5.e eVar) {
        if (this.f45702F) {
            if (s() == null) {
                D4.a aVar = new D4.a();
                k(new E4.a(aVar));
                b0(aVar);
            }
            if (s() instanceof D4.a) {
                C0(eVar, (D4.a) s());
            }
        }
    }

    @Override // C4.a
    protected Uri A() {
        return l.a(this.f45706J, this.f45708L, this.f45707K, b.f43442A);
    }

    public void A0(f fVar) {
        this.f45703G = fVar;
    }

    public void B0(boolean z10) {
        this.f45702F = z10;
    }

    protected void C0(p203o5.e eVar, D4.a aVar) {
        o oVarL0;
        aVar.j(w());
        I4.b bVarF = f();
        q qVarA = null;
        if (bVarF != null && (oVarL0 = l0(bVarF.d())) != null) {
            qVarA = oVarL0.A();
        }
        aVar.m(qVarA);
        String strN0 = n0();
        if (strN0 != null) {
            aVar.b("cc", strN0);
        }
        if (eVar == null) {
            aVar.i();
        } else {
            aVar.k(eVar.getWidth(), eVar.getHeight());
            aVar.l(eVar.k());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C4.a
    protected void Q(Drawable drawable) {
        if (drawable instanceof p328x4.a) {
            ((p328x4.a) drawable).a();
        }
    }

    @Override // C4.a, I4.a
    public void c(I4.b bVar) {
        super.c(bVar);
        v0(null);
    }

    public synchronized void j0(p231q5.e eVar) {
        try {
            if (this.f45705I == null) {
                this.f45705I = new HashSet();
            }
            this.f45705I.add(eVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // C4.a
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public Drawable m(p188n4.a aVar) {
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("PipelineDraweeController#createDrawable");
            }
            k.i(p188n4.a.U(aVar));
            p203o5.e eVar = (p203o5.e) aVar.M();
            v0(eVar);
            Drawable drawableU0 = u0(this.f45703G, eVar);
            if (drawableU0 != null) {
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
                return drawableU0;
            }
            Drawable drawableU1 = u0(this.f45698B, eVar);
            if (drawableU1 != null) {
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
                return drawableU1;
            }
            Drawable drawableA = this.f45697A.a(eVar);
            if (drawableA != null) {
                if (p301v5.b.d()) {
                    p301v5.b.b();
                }
                return drawableA;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + eVar);
        } catch (Throwable th) {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // C4.a
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public p188n4.a o() {
        d dVar;
        if (p301v5.b.d()) {
            p301v5.b.a("PipelineDraweeController#getCachedImage");
        }
        try {
            x xVar = this.f45699C;
            if (xVar != null && (dVar = this.f45700D) != null) {
                p188n4.a aVar = xVar.get(dVar);
                if (aVar == null || ((p203o5.e) aVar.M()).D0().a()) {
                    return aVar;
                }
                aVar.close();
                return null;
            }
            return null;
        } finally {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        }
    }

    protected String n0() {
        Object objP = p();
        if (objP == null) {
            return null;
        }
        return objP.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // C4.a
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public int y(p188n4.a aVar) {
        if (aVar != null) {
            return aVar.S();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // C4.a
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public m z(p188n4.a aVar) {
        k.i(p188n4.a.U(aVar));
        return ((p203o5.e) aVar.M()).F0();
    }

    public synchronized p231q5.e q0() {
        Set set = this.f45705I;
        if (set == null) {
            return null;
        }
        return new c(set);
    }

    public void s0(n nVar, String str, d dVar, Object obj, f fVar) {
        if (p301v5.b.d()) {
            p301v5.b.a("PipelineDraweeController#initialize");
        }
        super.E(str, obj);
        r0(nVar);
        this.f45700D = dVar;
        A0(fVar);
        v0(null);
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }

    @Override // C4.a
    protected p272t4.c t() {
        if (p301v5.b.d()) {
            p301v5.b.a("PipelineDraweeController#getDataSource");
        }
        if (p146k4.a.w(2)) {
            p146k4.a.y(f45696M, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        p272t4.c cVar = (p272t4.c) this.f45701E.get();
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
        return cVar;
    }

    protected synchronized void t0(g gVar, C4.b bVar) {
        try {
            p356z4.a aVar = this.f45704H;
            if (aVar != null) {
                aVar.f();
            }
            if (gVar != null) {
                if (this.f45704H == null) {
                    this.f45704H = new p356z4.a(AwakeTimeSinceBootClock.get(), this);
                }
                this.f45704H.c(gVar);
                this.f45704H.g(true);
            }
            this.f45706J = (b) bVar.l();
            this.f45707K = (b[]) bVar.k();
            this.f45708L = (b) bVar.m();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // C4.a
    public String toString() {
        return i.b(this).b("super", super.toString()).b("dataSourceSupplier", this.f45701E).toString();
    }

    @Override // C4.a
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public Map L(m mVar) {
        if (mVar == null) {
            return null;
        }
        return mVar.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // C4.a
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public void N(String str, p188n4.a aVar) {
        super.N(str, aVar);
        synchronized (this) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // C4.a
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public void S(p188n4.a aVar) {
        p188n4.a.E(aVar);
    }

    public synchronized void z0(p231q5.e eVar) {
        Set set = this.f45705I;
        if (set == null) {
            return;
        }
        set.remove(eVar);
    }
}
