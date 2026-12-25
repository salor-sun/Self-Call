package V4;

import Na.AbstractC1199u;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f17785A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f17786B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f17787C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f17788D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f17789E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f17790F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Throwable f17791G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private e f17792H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private n f17793I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f17794J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f17795K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private b.a f17796L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f17797s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f17798t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Object f17799u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f17800v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f17801w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f17802x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f17803y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f17804z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(kVar);
        p026bb.n.g(kVar, "infra");
        this.f17802x = -1L;
        this.f17803y = -1L;
        this.f17804z = -1L;
        this.f17785A = -1L;
        this.f17786B = -1L;
        this.f17787C = -1L;
        this.f17789E = -1;
        this.f17790F = -1;
        this.f17792H = e.UNKNOWN;
        this.f17793I = n.UNKNOWN;
        this.f17794J = -1L;
        this.f17795K = -1L;
    }

    public final void A(long j10) {
        this.f17804z = j10;
    }

    public final void B(String str) {
        this.f17797s = str;
    }

    public final void C(long j10) {
        this.f17803y = j10;
    }

    public final void D(long j10) {
        this.f17802x = j10;
    }

    public final void E(Throwable th) {
        this.f17791G = th;
    }

    public final void F(b.a aVar) {
        this.f17796L = aVar;
    }

    public final void G(Object obj) {
        this.f17801w = obj;
    }

    public final void H(e eVar) {
        p026bb.n.g(eVar, "<set-?>");
        this.f17792H = eVar;
    }

    public final void I(Object obj) {
        this.f17799u = obj;
    }

    public final void J(long j10) {
        this.f17787C = j10;
    }

    public final void K(long j10) {
        this.f17786B = j10;
    }

    public final void L(long j10) {
        this.f17795K = j10;
    }

    public final void M(int i10) {
        this.f17790F = i10;
    }

    public final void N(int i10) {
        this.f17789E = i10;
    }

    public final void O(boolean z10) {
        this.f17788D = z10;
    }

    public final void P(String str) {
        this.f17798t = str;
    }

    public final void Q(long j10) {
        this.f17794J = j10;
    }

    public final void R(boolean z10) {
        this.f17793I = z10 ? n.VISIBLE : n.INVISIBLE;
    }

    public final f S() {
        return new f(j(), this.f17797s, this.f17798t, this.f17799u, this.f17800v, this.f17801w, this.f17802x, this.f17803y, this.f17804z, this.f17785A, this.f17786B, this.f17787C, f(), n(), this.f17788D, this.f17789E, this.f17790F, this.f17791G, this.f17793I, this.f17794J, this.f17795K, null, this.f17796L, a(), o(), c(), d(), b(), r(), q(), l(), p(), AbstractC1199u.U0(k()), m(), h(), i(), g(), e());
    }

    public final void w() {
        this.f17798t = null;
        this.f17799u = null;
        this.f17800v = null;
        this.f17801w = null;
        this.f17788D = false;
        this.f17789E = -1;
        this.f17790F = -1;
        this.f17791G = null;
        this.f17792H = e.UNKNOWN;
        this.f17793I = n.UNKNOWN;
        this.f17796L = null;
        x();
        s();
    }

    public final void x() {
        this.f17786B = -1L;
        this.f17787C = -1L;
        this.f17802x = -1L;
        this.f17804z = -1L;
        this.f17785A = -1L;
        this.f17794J = -1L;
        this.f17795K = -1L;
        k().clear();
        u(false);
        t(null);
        v(null);
    }

    public final void y(Object obj) {
        this.f17800v = obj;
    }

    public final void z(long j10) {
        this.f17785A = j10;
    }
}
