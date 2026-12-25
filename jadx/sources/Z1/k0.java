package Z1;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends AbstractC1612w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final D1.A f19426f;

    public k0(D1.V v10, D1.A a10) {
        super(v10);
        this.f19426f = a10;
    }

    @Override // Z1.AbstractC1612w, D1.V
    public D1.V.d s(int i10, D1.V.d dVar, long j10) {
        super.s(i10, dVar, j10);
        D1.A a10 = this.f19426f;
        dVar.f3021c = a10;
        D1.A.h hVar = a10.f2669b;
        dVar.f3020b = hVar != null ? hVar.f2778i : null;
        return dVar;
    }
}
