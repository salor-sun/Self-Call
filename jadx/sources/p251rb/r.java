package p251rb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends AbstractC2946u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x0 f42547a;

    public r(x0 x0Var) {
        n.g(x0Var, "delegate");
        this.f42547a = x0Var;
    }

    @Override // p251rb.AbstractC2946u
    public x0 b() {
        return this.f42547a;
    }

    @Override // p251rb.AbstractC2946u
    public String c() {
        return b().b();
    }

    @Override // p251rb.AbstractC2946u
    public AbstractC2946u f() {
        AbstractC2946u abstractC2946uJ = AbstractC2945t.j(b().d());
        n.f(abstractC2946uJ, "toDescriptorVisibility(...)");
        return abstractC2946uJ;
    }
}
