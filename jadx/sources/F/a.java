package F;

import G.InterfaceC0852q1;
import G.InterfaceC0877z0;
import G.W1;
import G.c2;
import Ma.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.E;
import p001a0.S;
import p001a0.Z;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public final class a extends l implements InterfaceC0852q1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p012ab.a f4840A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f4841r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f4842s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c2 f4843t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c2 f4844u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final i f4845v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final InterfaceC0877z0 f4846w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final InterfaceC0877z0 f4847x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f4848y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f4849z;

    /* JADX INFO: renamed from: F.a$a, reason: collision with other inner class name */
    static final class C0062a extends p026bb.p implements p012ab.a {
        C0062a() {
            super(0);
        }

        public final void a() {
            a aVar = a.this;
            aVar.o(!aVar.l());
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public /* synthetic */ a(boolean z10, float f10, c2 c2Var, c2 c2Var2, i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, c2Var, c2Var2, iVar);
    }

    private final void k() {
        this.f4845v.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l() {
        return ((Boolean) this.f4847x.getValue()).booleanValue();
    }

    private final k m() {
        return (k) this.f4846w.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(boolean z10) {
        this.f4847x.setValue(Boolean.valueOf(z10));
    }

    private final void p(k kVar) {
        this.f4846w.setValue(kVar);
    }

    @Override // p281u.n
    public void b(p029c0.c cVar) {
        p026bb.n.g(cVar, "<this>");
        this.f4848y = cVar.B();
        this.f4849z = Float.isNaN(this.f4842s) ? p055db.a.c(h.a(cVar, this.f4841r, cVar.B())) : cVar.i0(this.f4842s);
        long jU = ((Z) this.f4843t.getValue()).u();
        float fB = ((f) this.f4844u.getValue()).b();
        cVar.g1();
        f(cVar, this.f4842s, jU);
        S sF = cVar.T0().F();
        l();
        k kVarM = m();
        if (kVarM == null) {
            return;
        }
        kVarM.h(cVar.B(), this.f4849z, jU, fB);
        kVarM.draw(E.c(sF));
    }

    @Override // G.InterfaceC0852q1
    public void c() {
        k();
    }

    @Override // G.InterfaceC0852q1
    public void d() {
        k();
    }

    @Override // F.l
    public void e(p309w.n nVar, N n10) {
        p026bb.n.g(nVar, "interaction");
        p026bb.n.g(n10, "scope");
        k kVarB = this.f4845v.b(this);
        kVarB.d(nVar, this.f4841r, this.f4848y, this.f4849z, ((Z) this.f4843t.getValue()).u(), ((f) this.f4844u.getValue()).b(), this.f4840A);
        p(kVarB);
    }

    @Override // F.l
    public void g(p309w.n nVar) {
        p026bb.n.g(nVar, "interaction");
        k kVarM = m();
        if (kVarM == null) {
            return;
        }
        kVarM.g();
    }

    public final void n() {
        p(null);
    }

    private a(boolean z10, float f10, c2 c2Var, c2 c2Var2, i iVar) {
        super(z10, c2Var2);
        this.f4841r = z10;
        this.f4842s = f10;
        this.f4843t = c2Var;
        this.f4844u = c2Var2;
        this.f4845v = iVar;
        this.f4846w = W1.d(null, null, 2, null);
        this.f4847x = W1.d(Boolean.TRUE, null, 2, null);
        this.f4848y = Z.k.f19070b.b();
        this.f4849z = -1;
        this.f4840A = new C0062a();
    }

    @Override // G.InterfaceC0852q1
    public void a() {
    }
}
