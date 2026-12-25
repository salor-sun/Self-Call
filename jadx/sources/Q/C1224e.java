package Q;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Q.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1224e extends C1223d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C1223d f13220s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f13221t;

    public C1224e(long j10, C1236q c1236q, Function1 function1, Function1 function2, C1223d c1223d) {
        super(j10, c1236q, function1, function2);
        this.f13220s = c1223d;
        c1223d.m(this);
    }

    private final void U() {
        if (this.f13221t) {
            return;
        }
        this.f13221t = true;
        this.f13220s.n(this);
    }

    @Override // Q.C1223d
    public AbstractC1233n C() throws Throwable {
        C1224e c1224e;
        if (this.f13220s.D() || this.f13220s.e()) {
            return new AbstractC1233n.a(this);
        }
        p225q.P pE = E();
        long jI = i();
        Map mapY = pE != null ? AbstractC1241w.Y(this.f13220s.i(), this, this.f13220s.f()) : null;
        synchronized (AbstractC1241w.O()) {
            try {
                AbstractC1241w.o0(this);
                try {
                    if (pE == null || pE.c() == 0) {
                        c1224e = this;
                        b();
                        Ma.D d10 = Ma.D.f10906a;
                    } else {
                        c1224e = this;
                        AbstractC1233n abstractC1233nJ = c1224e.J(this.f13220s.i(), pE, mapY, this.f13220s.f());
                        if (!p026bb.n.c(abstractC1233nJ, AbstractC1233n.b.f13237a)) {
                            return abstractC1233nJ;
                        }
                        p225q.P pE2 = c1224e.f13220s.E();
                        if (pE2 != null) {
                            pE2.j(pE);
                        } else {
                            c1224e.f13220s.Q(pE);
                            Q(null);
                        }
                    }
                    if (p026bb.n.i(c1224e.f13220s.i(), jI) < 0) {
                        c1224e.f13220s.B();
                    }
                    C1223d c1223d = c1224e.f13220s;
                    c1223d.u(c1223d.f().r(jI).q(F()));
                    c1224e.f13220s.K(jI);
                    c1224e.f13220s.M(y());
                    c1224e.f13220s.L(F());
                    c1224e.f13220s.N(G());
                    Ma.D d11 = Ma.D.f10906a;
                    P(true);
                    U();
                    R.b.c(this, pE);
                    return AbstractC1233n.b.f13237a;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public void d() {
        if (e()) {
            return;
        }
        super.d();
        U();
    }
}
