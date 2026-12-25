package Q;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends C1223d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C1223d f13192s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f13193t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f13194u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Function1 f13195v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Function1 f13196w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f13197x;

    public Z(C1223d c1223d, Function1 function1, Function1 function2, boolean z10, boolean z11) {
        Function1 function1K;
        Function1 function1G;
        super(AbstractC1241w.f13262b, C1236q.f13244u.a(), AbstractC1241w.P(function1, (c1223d == null || (function1G = c1223d.g()) == null) ? AbstractC1241w.f13271k.g() : function1G, z10), AbstractC1241w.S(function2, (c1223d == null || (function1K = c1223d.k()) == null) ? AbstractC1241w.f13271k.k() : function1K));
        this.f13192s = c1223d;
        this.f13193t = z10;
        this.f13194u = z11;
        this.f13195v = super.g();
        this.f13196w = super.k();
        this.f13197x = O.u.a();
    }

    private final C1223d U() {
        C1223d c1223d = this.f13192s;
        return c1223d == null ? AbstractC1241w.f13271k : c1223d;
    }

    @Override // Q.C1223d
    public AbstractC1233n C() {
        return U().C();
    }

    @Override // Q.C1223d
    public p225q.P E() {
        return U().E();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public Function1 g() {
        return this.f13195v;
    }

    @Override // Q.C1223d
    public void Q(p225q.P p10) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.C1223d
    public C1223d R(Function1 function1, Function1 function2) {
        Function1 function1Q = AbstractC1241w.Q(function1, g(), false, 4, null);
        Function1 function1S = AbstractC1241w.S(function2, k());
        return !this.f13193t ? new Z(U().R(null, function1S), function1Q, function1S, false, true) : U().R(function1Q, function1S);
    }

    public final long V() {
        return this.f13197x;
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void m(AbstractC1231l abstractC1231l) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void n(AbstractC1231l abstractC1231l) {
        I.b();
        throw new Ma.g();
    }

    public void Y(Function1 function1) {
        this.f13195v = function1;
    }

    public void Z(Function1 function1) {
        this.f13196w = function1;
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public void d() {
        C1223d c1223d;
        t(true);
        if (!this.f13194u || (c1223d = this.f13192s) == null) {
            return;
        }
        c1223d.d();
    }

    @Override // Q.AbstractC1231l
    public C1236q f() {
        return U().f();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public boolean h() {
        return U().h();
    }

    @Override // Q.AbstractC1231l
    public long i() {
        return U().i();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public int j() {
        return U().j();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public Function1 k() {
        return this.f13196w;
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public void o() {
        U().o();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public void p(V v10) {
        U().p(v10);
    }

    @Override // Q.AbstractC1231l
    public void u(C1236q c1236q) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.AbstractC1231l
    public void v(long j10) {
        I.b();
        throw new Ma.g();
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public void w(int i10) {
        U().w(i10);
    }

    @Override // Q.C1223d, Q.AbstractC1231l
    public AbstractC1231l x(Function1 function1) {
        Function1 function1Q = AbstractC1241w.Q(function1, g(), false, 4, null);
        return !this.f13193t ? AbstractC1241w.I(U().x(null), function1Q, true) : U().x(function1Q);
    }
}
