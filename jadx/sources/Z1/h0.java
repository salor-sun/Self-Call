package Z1;

import D1.C0739v;
import G1.AbstractC0879a;
import android.net.Uri;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends AbstractC1591a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final long f19398A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p046d2.k f19399B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final boolean f19400C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final D1.V f19401D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final D1.A f19402E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final p009a8.q f19403F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private I1.B f19404G;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final I1.n f19405x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final I1.f.a f19406y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final C0739v f19407z;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final I1.f.a f19408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p046d2.k f19409b = new p046d2.j();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19410c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f19411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f19412e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p009a8.q f19413f;

        public b(I1.f.a aVar) {
            this.f19408a = (I1.f.a) AbstractC0879a.e(aVar);
        }

        public h0 a(D1.A.k kVar, long j10) {
            return new h0(this.f19412e, kVar, this.f19408a, j10, this.f19409b, this.f19410c, this.f19411d, this.f19413f);
        }

        public b b(p046d2.k kVar) {
            if (kVar == null) {
                kVar = new p046d2.j();
            }
            this.f19409b = kVar;
            return this;
        }
    }

    @Override // Z1.AbstractC1591a
    protected void E(I1.B b10) {
        this.f19404G = b10;
        F(this.f19401D);
    }

    @Override // Z1.D
    public D1.A f() {
        return this.f19402E;
    }

    @Override // Z1.D
    public void g(C c10) {
        ((g0) c10).s();
    }

    @Override // Z1.D
    public C u(D.b bVar, p046d2.b bVar2, long j10) {
        I1.n nVar = this.f19405x;
        I1.f.a aVar = this.f19406y;
        I1.B b10 = this.f19404G;
        C0739v c0739v = this.f19407z;
        long j11 = this.f19398A;
        p046d2.k kVar = this.f19399B;
        L.a aVarZ = z(bVar);
        boolean z10 = this.f19400C;
        p009a8.q qVar = this.f19403F;
        return new g0(nVar, aVar, b10, c0739v, j11, kVar, aVarZ, z10, qVar != null ? (p060e2.a) qVar.get() : null);
    }

    private h0(String str, D1.A.k kVar, I1.f.a aVar, long j10, p046d2.k kVar2, boolean z10, Object obj, p009a8.q qVar) {
        this.f19406y = aVar;
        this.f19398A = j10;
        this.f19399B = kVar2;
        this.f19400C = z10;
        D1.A a10 = new D1.A.c().h(Uri.EMPTY).c(kVar.f2797a.toString()).f(AbstractC1937u.G(kVar)).g(obj).a();
        this.f19402E = a10;
        C0739v.b bVarL0 = new C0739v.b().y0((String) p009a8.g.a(kVar.f2798b, "text/x-unknown")).n0(kVar.f2799c).A0(kVar.f2800d).w0(kVar.f2801e).l0(kVar.f2802f);
        String str2 = kVar.f2803g;
        this.f19407z = bVarL0.j0(str2 != null ? str2 : str).P();
        this.f19405x = new I1.n.b().i(kVar.f2797a).b(1).a();
        this.f19401D = new f0(j10, true, false, false, null, a10);
        this.f19403F = qVar;
    }

    @Override // Z1.AbstractC1591a
    protected void G() {
    }

    @Override // Z1.D
    public void k() {
    }
}
