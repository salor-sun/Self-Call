package J4;

import F4.E;
import F4.F;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import p132j4.i;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class b implements F {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private I4.b f7895t;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7892q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7893r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f7894s = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private I4.a f7896u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final B4.c f7897v = B4.c.a();

    public b(I4.b bVar) {
        if (bVar != null) {
            p(bVar);
        }
    }

    private void a() {
        if (this.f7892q) {
            return;
        }
        this.f7897v.b(B4.c.a.ON_ATTACH_CONTROLLER);
        this.f7892q = true;
        I4.a aVar = this.f7896u;
        if (aVar == null || aVar.f() == null) {
            return;
        }
        this.f7896u.d();
    }

    private void b() {
        if (this.f7893r && this.f7894s) {
            a();
        } else {
            d();
        }
    }

    public static b c(I4.b bVar, Context context) {
        b bVar2 = new b(bVar);
        bVar2.l(context);
        return bVar2;
    }

    private void d() {
        if (this.f7892q) {
            this.f7897v.b(B4.c.a.ON_DETACH_CONTROLLER);
            this.f7892q = false;
            if (h()) {
                this.f7896u.e();
            }
        }
    }

    private void q(F f10) {
        Object objG = g();
        if (objG instanceof E) {
            ((E) objG).p(f10);
        }
    }

    public I4.a e() {
        return this.f7896u;
    }

    public I4.b f() {
        return (I4.b) k.g(this.f7895t);
    }

    public Drawable g() {
        I4.b bVar = this.f7895t;
        if (bVar == null) {
            return null;
        }
        return bVar.d();
    }

    public boolean h() {
        I4.a aVar = this.f7896u;
        return aVar != null && aVar.f() == this.f7895t;
    }

    public void i() {
        this.f7897v.b(B4.c.a.ON_HOLDER_ATTACH);
        this.f7893r = true;
        b();
    }

    public void j() {
        this.f7897v.b(B4.c.a.ON_HOLDER_DETACH);
        this.f7893r = false;
        b();
    }

    public boolean k(MotionEvent motionEvent) {
        if (h()) {
            return this.f7896u.g(motionEvent);
        }
        return false;
    }

    public void m() {
        n(null);
    }

    public void n(I4.a aVar) {
        boolean z10 = this.f7892q;
        if (z10) {
            d();
        }
        if (h()) {
            this.f7897v.b(B4.c.a.ON_CLEAR_OLD_CONTROLLER);
            this.f7896u.c(null);
        }
        this.f7896u = aVar;
        if (aVar != null) {
            this.f7897v.b(B4.c.a.ON_SET_CONTROLLER);
            this.f7896u.c(this.f7895t);
        } else {
            this.f7897v.b(B4.c.a.ON_CLEAR_CONTROLLER);
        }
        if (z10) {
            a();
        }
    }

    @Override // F4.F
    public void o(boolean z10) {
        if (this.f7894s == z10) {
            return;
        }
        this.f7897v.b(z10 ? B4.c.a.ON_DRAWABLE_SHOW : B4.c.a.ON_DRAWABLE_HIDE);
        this.f7894s = z10;
        b();
    }

    @Override // F4.F
    public void onDraw() {
        if (this.f7892q) {
            return;
        }
        p146k4.a.G(B4.c.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f7896u)), toString());
        this.f7893r = true;
        this.f7894s = true;
        b();
    }

    public void p(I4.b bVar) {
        this.f7897v.b(B4.c.a.ON_SET_HIERARCHY);
        boolean zH = h();
        q(null);
        I4.b bVar2 = (I4.b) k.g(bVar);
        this.f7895t = bVar2;
        Drawable drawableD = bVar2.d();
        o(drawableD == null || drawableD.isVisible());
        q(this);
        if (zH) {
            this.f7896u.c(bVar);
        }
    }

    public String toString() {
        return i.b(this).c("controllerAttached", this.f7892q).c("holderAttached", this.f7893r).c("drawableVisible", this.f7894s).b("events", this.f7897v.toString()).toString();
    }

    public void l(Context context) {
    }
}
