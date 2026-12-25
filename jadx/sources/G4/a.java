package G4;

import F4.C0801f;
import F4.InterfaceC0798c;
import F4.g;
import F4.o;
import F4.q;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class a implements I4.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f6335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f6336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f6337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f6338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0801f f6339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f6340f;

    a(b bVar) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f6335a = colorDrawable;
        if (p301v5.b.d()) {
            p301v5.b.a("GenericDraweeHierarchy()");
        }
        this.f6336b = bVar.o();
        this.f6337c = bVar.r();
        g gVar = new g(colorDrawable);
        this.f6340f = gVar;
        int i10 = 1;
        int size = bVar.i() != null ? bVar.i().size() : 1;
        int i11 = (size == 0 ? 1 : size) + (bVar.l() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i11 + 6];
        drawableArr[0] = h(bVar.e(), null);
        drawableArr[1] = h(bVar.j(), bVar.k());
        drawableArr[2] = g(gVar, bVar.d(), bVar.c(), bVar.b());
        drawableArr[3] = h(bVar.m(), bVar.n());
        drawableArr[4] = h(bVar.p(), bVar.q());
        drawableArr[5] = h(bVar.g(), bVar.h());
        if (i11 > 0) {
            if (bVar.i() != null) {
                Iterator it = bVar.i().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    drawableArr[i10 + 6] = h((Drawable) it.next(), null);
                    i10++;
                }
            }
            if (bVar.l() != null) {
                drawableArr[i10 + 6] = h(bVar.l(), null);
            }
        }
        C0801f c0801f = new C0801f(drawableArr, false, 2);
        this.f6339e = c0801f;
        c0801f.u(bVar.f());
        c cVar = new c(e.e(c0801f, this.f6337c));
        this.f6338d = cVar;
        cVar.mutate();
        s();
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }

    private Drawable g(Drawable drawable, q qVar, PointF pointF, ColorFilter colorFilter) {
        drawable.setColorFilter(colorFilter);
        return e.g(drawable, qVar, pointF);
    }

    private Drawable h(Drawable drawable, q qVar) {
        return e.f(e.d(drawable, this.f6337c, this.f6336b), qVar);
    }

    private void i(int i10) {
        if (i10 >= 0) {
            this.f6339e.l(i10);
        }
    }

    private void j() {
        k(1);
        k(2);
        k(3);
        k(4);
        k(5);
    }

    private void k(int i10) {
        if (i10 >= 0) {
            this.f6339e.m(i10);
        }
    }

    private InterfaceC0798c n(int i10) {
        InterfaceC0798c interfaceC0798cC = this.f6339e.c(i10);
        interfaceC0798cC.s();
        return interfaceC0798cC.s() instanceof o ? (o) interfaceC0798cC.s() : interfaceC0798cC;
    }

    private o p(int i10) {
        InterfaceC0798c interfaceC0798cN = n(i10);
        return interfaceC0798cN instanceof o ? (o) interfaceC0798cN : e.k(interfaceC0798cN, q.f5528a);
    }

    private boolean q(int i10) {
        return n(i10) instanceof o;
    }

    private void r() {
        this.f6340f.g(this.f6335a);
    }

    private void s() {
        C0801f c0801f = this.f6339e;
        if (c0801f != null) {
            c0801f.g();
            this.f6339e.k();
            j();
            i(1);
            this.f6339e.n();
            this.f6339e.j();
        }
    }

    private void u(int i10, Drawable drawable) {
        if (drawable == null) {
            this.f6339e.f(i10, null);
        } else {
            n(i10).g(e.d(drawable, this.f6337c, this.f6336b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x(float f10) {
        Drawable drawableB = this.f6339e.b(3);
        if (drawableB == 0) {
            return;
        }
        if (f10 >= 0.999f) {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).stop();
            }
            k(3);
        } else {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).start();
            }
            i(3);
        }
        drawableB.setLevel(Math.round(f10 * 10000.0f));
    }

    @Override // I4.c
    public void a(Throwable th) {
        this.f6339e.g();
        j();
        if (this.f6339e.b(4) != null) {
            i(4);
        } else {
            i(1);
        }
        this.f6339e.j();
    }

    @Override // I4.c
    public void b(Throwable th) {
        this.f6339e.g();
        j();
        if (this.f6339e.b(5) != null) {
            i(5);
        } else {
            i(1);
        }
        this.f6339e.j();
    }

    @Override // I4.c
    public void c(float f10, boolean z10) {
        if (this.f6339e.b(3) == null) {
            return;
        }
        this.f6339e.g();
        x(f10);
        if (z10) {
            this.f6339e.n();
        }
        this.f6339e.j();
    }

    @Override // I4.b
    public Drawable d() {
        return this.f6338d;
    }

    @Override // I4.c
    public void e(Drawable drawable, float f10, boolean z10) {
        Drawable drawableD = e.d(drawable, this.f6337c, this.f6336b);
        drawableD.mutate();
        this.f6340f.g(drawableD);
        this.f6339e.g();
        j();
        i(2);
        x(f10);
        if (z10) {
            this.f6339e.n();
        }
        this.f6339e.j();
    }

    @Override // I4.c
    public void f(Drawable drawable) {
        this.f6338d.x(drawable);
    }

    @Override // I4.b
    public Rect getBounds() {
        return this.f6338d.getBounds();
    }

    public PointF l() {
        if (q(2)) {
            return p(2).z();
        }
        return null;
    }

    public q m() {
        if (q(2)) {
            return p(2).A();
        }
        return null;
    }

    public d o() {
        return this.f6337c;
    }

    @Override // I4.c
    public void reset() {
        r();
        s();
    }

    public void t(q qVar) {
        k.g(qVar);
        p(2).C(qVar);
    }

    public void v(int i10) {
        this.f6339e.u(i10);
    }

    public void w(Drawable drawable, q qVar) {
        u(1, drawable);
        p(1).C(qVar);
    }

    public void y(Drawable drawable) {
        u(3, drawable);
    }

    public void z(d dVar) {
        this.f6337c = dVar;
        e.j(this.f6338d, dVar);
        for (int i10 = 0; i10 < this.f6339e.e(); i10++) {
            e.i(n(i10), this.f6337c, this.f6336b);
        }
    }
}
