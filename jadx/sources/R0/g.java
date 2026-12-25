package R0;

/* JADX INFO: loaded from: classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14013m;

    public g(m mVar) {
        super(mVar);
        if (mVar instanceof j) {
            this.f13996e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f13996e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // R0.f
    public void d(int i10) {
        if (this.f14001j) {
            return;
        }
        this.f14001j = true;
        this.f13998g = i10;
        for (d dVar : this.f14002k) {
            dVar.a(dVar);
        }
    }
}
