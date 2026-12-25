package Q;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends AbstractC1231l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC1231l f13198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f13199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f13200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Function1 f13201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Function1 f13202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f13203l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AbstractC1231l f13204m;

    public a0(AbstractC1231l abstractC1231l, Function1 function1, boolean z10, boolean z11) {
        Function1 function1G;
        super(AbstractC1241w.f13262b, C1236q.f13244u.a(), null);
        this.f13198g = abstractC1231l;
        this.f13199h = z10;
        this.f13200i = z11;
        this.f13201j = AbstractC1241w.P(function1, (abstractC1231l == null || (function1G = abstractC1231l.g()) == null) ? AbstractC1241w.f13271k.g() : function1G, z10);
        this.f13203l = O.u.a();
        this.f13204m = this;
    }

    private final AbstractC1231l A() {
        AbstractC1231l abstractC1231l = this.f13198g;
        return abstractC1231l == null ? AbstractC1241w.f13271k : abstractC1231l;
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Function1 g() {
        return this.f13201j;
    }

    public final long C() {
        return this.f13203l;
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void m(AbstractC1231l abstractC1231l) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void n(AbstractC1231l abstractC1231l) {
        I.b();
        throw new Ma.g();
    }

    public void F(Function1 function1) {
        this.f13201j = function1;
    }

    @Override // Q.AbstractC1231l
    public void d() {
        AbstractC1231l abstractC1231l;
        t(true);
        if (!this.f13200i || (abstractC1231l = this.f13198g) == null) {
            return;
        }
        abstractC1231l.d();
    }

    @Override // Q.AbstractC1231l
    public C1236q f() {
        return A().f();
    }

    @Override // Q.AbstractC1231l
    public boolean h() {
        return A().h();
    }

    @Override // Q.AbstractC1231l
    public long i() {
        return A().i();
    }

    @Override // Q.AbstractC1231l
    public Function1 k() {
        return this.f13202k;
    }

    @Override // Q.AbstractC1231l
    public void o() {
        A().o();
    }

    @Override // Q.AbstractC1231l
    public void p(V v10) {
        A().p(v10);
    }

    @Override // Q.AbstractC1231l
    public AbstractC1231l x(Function1 function1) {
        Function1 function1Q = AbstractC1241w.Q(function1, g(), false, 4, null);
        return !this.f13199h ? AbstractC1241w.I(A().x(null), function1Q, true) : A().x(function1Q);
    }
}
