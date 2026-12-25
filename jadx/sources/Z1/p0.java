package Z1;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 extends AbstractC1598h {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final Void f19443B = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected final D f19444A;

    protected p0(D d10) {
        this.f19444A = d10;
    }

    @Override // Z1.AbstractC1598h, Z1.AbstractC1591a
    protected final void E(I1.B b10) {
        super.E(b10);
        W();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Z1.AbstractC1598h
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final D.b I(Void r10, D.b bVar) {
        return N(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Z1.AbstractC1598h
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final long J(Void r10, long j10, D.b bVar) {
        return P(j10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Z1.AbstractC1598h
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final int K(Void r10, int i10) {
        return R(i10);
    }

    protected abstract void T(D1.V v10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Z1.AbstractC1598h
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void L(Void r10, D d10, D1.V v10) {
        T(v10);
    }

    protected final void V() {
        M(f19443B, this.f19444A);
    }

    protected void W() {
        V();
    }

    @Override // Z1.D
    public void b(D1.A a10) {
        this.f19444A.b(a10);
    }

    @Override // Z1.D
    public D1.A f() {
        return this.f19444A.f();
    }

    @Override // Z1.D
    public boolean m() {
        return this.f19444A.m();
    }

    @Override // Z1.D
    public D1.V o() {
        return this.f19444A.o();
    }

    protected D.b N(D.b bVar) {
        return bVar;
    }

    protected int R(int i10) {
        return i10;
    }

    protected long P(long j10, D.b bVar) {
        return j10;
    }
}
