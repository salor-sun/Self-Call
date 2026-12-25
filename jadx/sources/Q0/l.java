package Q0;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends j {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f13486y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f13487z0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f13475A0 = 0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f13476B0 = 0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f13477C0 = 0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private int f13478D0 = 0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f13479E0 = 0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f13480F0 = 0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f13481G0 = false;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private int f13482H0 = 0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f13483I0 = 0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    protected R0.b.a f13484J0 = new R0.b.a();

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    R0.b.InterfaceC0204b f13485K0 = null;

    public void K0(boolean z10) {
        int i10 = this.f13477C0;
        if (i10 > 0 || this.f13478D0 > 0) {
            if (z10) {
                this.f13479E0 = this.f13478D0;
                this.f13480F0 = i10;
            } else {
                this.f13479E0 = i10;
                this.f13480F0 = this.f13478D0;
            }
        }
    }

    public void L0() {
        for (int i10 = 0; i10 < this.f13473x0; i10++) {
            e eVar = this.f13472w0[i10];
            if (eVar != null) {
                eVar.q0(true);
            }
        }
    }

    public int M0() {
        return this.f13483I0;
    }

    public int N0() {
        return this.f13482H0;
    }

    public int O0() {
        return this.f13487z0;
    }

    public int P0() {
        return this.f13479E0;
    }

    public int Q0() {
        return this.f13480F0;
    }

    public int R0() {
        return this.f13486y0;
    }

    public abstract void S0(int i10, int i11, int i12, int i13);

    protected void T0(e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        while (this.f13485K0 == null && G() != null) {
            this.f13485K0 = ((f) G()).U0();
        }
        R0.b.a aVar = this.f13484J0;
        aVar.f13971a = bVar;
        aVar.f13972b = bVar2;
        aVar.f13973c = i10;
        aVar.f13974d = i11;
        this.f13485K0.b(eVar, aVar);
        eVar.E0(this.f13484J0.f13975e);
        eVar.h0(this.f13484J0.f13976f);
        eVar.g0(this.f13484J0.f13978h);
        eVar.b0(this.f13484J0.f13977g);
    }

    protected boolean U0() {
        e eVar = this.f13332N;
        R0.b.InterfaceC0204b interfaceC0204bU0 = eVar != null ? ((f) eVar).U0() : null;
        if (interfaceC0204bU0 == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.f13473x0; i10++) {
            e eVar2 = this.f13472w0[i10];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b bVarS = eVar2.s(0);
                e.b bVarS2 = eVar2.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar || eVar2.f13367l == 1 || bVarS2 != bVar || eVar2.f13369m == 1) {
                    if (bVarS == bVar) {
                        bVarS = e.b.WRAP_CONTENT;
                    }
                    if (bVarS2 == bVar) {
                        bVarS2 = e.b.WRAP_CONTENT;
                    }
                    R0.b.a aVar = this.f13484J0;
                    aVar.f13971a = bVarS;
                    aVar.f13972b = bVarS2;
                    aVar.f13973c = eVar2.P();
                    this.f13484J0.f13974d = eVar2.v();
                    interfaceC0204bU0.b(eVar2, this.f13484J0);
                    eVar2.E0(this.f13484J0.f13975e);
                    eVar2.h0(this.f13484J0.f13976f);
                    eVar2.b0(this.f13484J0.f13977g);
                }
            }
        }
        return true;
    }

    public boolean V0() {
        return this.f13481G0;
    }

    protected void W0(boolean z10) {
        this.f13481G0 = z10;
    }

    public void X0(int i10, int i11) {
        this.f13482H0 = i10;
        this.f13483I0 = i11;
    }

    public void Y0(int i10) {
        this.f13475A0 = i10;
        this.f13486y0 = i10;
        this.f13476B0 = i10;
        this.f13487z0 = i10;
        this.f13477C0 = i10;
        this.f13478D0 = i10;
    }

    public void Z0(int i10) {
        this.f13487z0 = i10;
    }

    @Override // Q0.j, Q0.i
    public void a(f fVar) {
        L0();
    }

    public void a1(int i10) {
        this.f13478D0 = i10;
    }

    public void b1(int i10) {
        this.f13475A0 = i10;
        this.f13479E0 = i10;
    }

    public void c1(int i10) {
        this.f13476B0 = i10;
        this.f13480F0 = i10;
    }

    public void d1(int i10) {
        this.f13477C0 = i10;
        this.f13479E0 = i10;
        this.f13480F0 = i10;
    }

    public void e1(int i10) {
        this.f13486y0 = i10;
    }
}
