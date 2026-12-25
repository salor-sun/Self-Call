package F;

import G.c2;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements p281u.n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p f4921q;

    public l(boolean z10, c2 c2Var) {
        p026bb.n.g(c2Var, "rippleAlpha");
        this.f4921q = new p(z10, c2Var);
    }

    public abstract void e(p309w.n nVar, N n10);

    public final void f(p029c0.f fVar, float f10, long j10) {
        p026bb.n.g(fVar, "$receiver");
        this.f4921q.b(fVar, f10, j10);
    }

    public abstract void g(p309w.n nVar);

    public final void h(p309w.h hVar, N n10) {
        p026bb.n.g(hVar, "interaction");
        p026bb.n.g(n10, "scope");
        this.f4921q.c(hVar, n10);
    }
}
