package Z1;

import G1.AbstractC0879a;
import M1.K1;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: Z1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1591a implements D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList f19264q = new ArrayList(1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final HashSet f19265r = new HashSet(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final L.a f19266s = new L.a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Q1.t.a f19267t = new Q1.t.a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Looper f19268u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private D1.V f19269v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private K1 f19270w;

    protected final K1 C() {
        return (K1) AbstractC0879a.i(this.f19270w);
    }

    protected final boolean D() {
        return !this.f19265r.isEmpty();
    }

    protected abstract void E(I1.B b10);

    protected final void F(D1.V v10) {
        this.f19269v = v10;
        Iterator it = this.f19264q.iterator();
        while (it.hasNext()) {
            ((D.c) it.next()).a(this, v10);
        }
    }

    protected abstract void G();

    @Override // Z1.D
    public final void d(D.c cVar) {
        boolean zIsEmpty = this.f19265r.isEmpty();
        this.f19265r.remove(cVar);
        if (zIsEmpty || !this.f19265r.isEmpty()) {
            return;
        }
        A();
    }

    @Override // Z1.D
    public final void e(D.c cVar) {
        this.f19264q.remove(cVar);
        if (!this.f19264q.isEmpty()) {
            d(cVar);
            return;
        }
        this.f19268u = null;
        this.f19269v = null;
        this.f19270w = null;
        this.f19265r.clear();
        G();
    }

    @Override // Z1.D
    public final void h(D.c cVar) {
        AbstractC0879a.e(this.f19268u);
        boolean zIsEmpty = this.f19265r.isEmpty();
        this.f19265r.add(cVar);
        if (zIsEmpty) {
            B();
        }
    }

    @Override // Z1.D
    public final void j(Handler handler, L l10) {
        AbstractC0879a.e(handler);
        AbstractC0879a.e(l10);
        this.f19266s.h(handler, l10);
    }

    @Override // Z1.D
    public final void l(Handler handler, Q1.t tVar) {
        AbstractC0879a.e(handler);
        AbstractC0879a.e(tVar);
        this.f19267t.g(handler, tVar);
    }

    @Override // Z1.D
    public final void q(Q1.t tVar) {
        this.f19267t.n(tVar);
    }

    @Override // Z1.D
    public final void r(D.c cVar, I1.B b10, K1 k10) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f19268u;
        AbstractC0879a.a(looper == null || looper == looperMyLooper);
        this.f19270w = k10;
        D1.V v10 = this.f19269v;
        this.f19264q.add(cVar);
        if (this.f19268u == null) {
            this.f19268u = looperMyLooper;
            this.f19265r.add(cVar);
            E(b10);
        } else if (v10 != null) {
            h(cVar);
            cVar.a(this, v10);
        }
    }

    @Override // Z1.D
    public final void s(L l10) {
        this.f19266s.x(l10);
    }

    protected final Q1.t.a v(int i10, D.b bVar) {
        return this.f19267t.o(i10, bVar);
    }

    protected final Q1.t.a x(D.b bVar) {
        return this.f19267t.o(0, bVar);
    }

    protected final L.a y(int i10, D.b bVar) {
        return this.f19266s.A(i10, bVar);
    }

    protected final L.a z(D.b bVar) {
        return this.f19266s.A(0, bVar);
    }

    protected void A() {
    }

    protected void B() {
    }
}
