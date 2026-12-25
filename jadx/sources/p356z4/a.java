package p356z4;

import V4.g;
import V4.i;
import V4.j;
import V4.k;
import V4.n;
import android.graphics.Rect;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p230q4.b;
import p231q5.c;
import p342y4.e;

/* JADX INFO: loaded from: classes.dex */
public class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f46042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f46043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f46044c = new j(k.DRAWEE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private A4.a f46045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A4.b f46046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f46047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f46048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f46049h;

    public a(b bVar, e eVar) {
        this.f46043b = bVar;
        this.f46042a = eVar;
    }

    private void h() {
        if (this.f46046e == null) {
            this.f46046e = new A4.b(this.f46043b, this.f46044c, this);
        }
        if (this.f46045d == null) {
            this.f46045d = new A4.a(this.f46043b, this.f46044c);
        }
        if (this.f46047f == null) {
            this.f46047f = new c(this.f46045d);
        }
    }

    @Override // V4.i
    public void a(j jVar, n nVar) {
        List list;
        if (!this.f46049h || (list = this.f46048g) == null || list.isEmpty()) {
            return;
        }
        jVar.S();
        Iterator it = this.f46048g.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    @Override // V4.i
    public void b(j jVar, V4.e eVar) {
        List list;
        jVar.H(eVar);
        if (!this.f46049h || (list = this.f46048g) == null || list.isEmpty()) {
            return;
        }
        if (eVar == V4.e.SUCCESS) {
            d();
        }
        jVar.S();
        Iterator it = this.f46048g.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public void c(g gVar) {
        if (gVar == null) {
            return;
        }
        if (this.f46048g == null) {
            this.f46048g = new CopyOnWriteArrayList();
        }
        this.f46048g.add(gVar);
    }

    public void d() {
        I4.b bVarF = this.f46042a.f();
        if (bVarF == null || bVarF.d() == null) {
            return;
        }
        Rect bounds = bVarF.d().getBounds();
        this.f46044c.N(bounds.width());
        this.f46044c.M(bounds.height());
    }

    public void e() {
        List list = this.f46048g;
        if (list != null) {
            list.clear();
        }
    }

    public void f() {
        e();
        g(false);
        this.f46044c.w();
    }

    public void g(boolean z10) {
        this.f46049h = z10;
        if (!z10) {
            A4.b bVar = this.f46046e;
            if (bVar != null) {
                this.f46042a.T(bVar);
            }
            c cVar = this.f46047f;
            if (cVar != null) {
                this.f46042a.z0(cVar);
                return;
            }
            return;
        }
        h();
        A4.b bVar2 = this.f46046e;
        if (bVar2 != null) {
            this.f46042a.l(bVar2);
        }
        c cVar2 = this.f46047f;
        if (cVar2 != null) {
            this.f46042a.j0(cVar2);
        }
    }
}
