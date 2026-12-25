package Q;

/* JADX INFO: loaded from: classes.dex */
public final class P extends X {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J.e f13172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13174e;

    public P(long j10, J.e eVar) {
        super(j10);
        this.f13172c = eVar;
    }

    @Override // Q.X
    public void c(X x10) {
        synchronized (G.f13129a) {
            p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f13172c = ((P) x10).f13172c;
            this.f13173d = ((P) x10).f13173d;
            this.f13174e = ((P) x10).f13174e;
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    @Override // Q.X
    public X d(long j10) {
        return new P(j10, this.f13172c);
    }

    public final J.e i() {
        return this.f13172c;
    }

    public final int j() {
        return this.f13173d;
    }

    public final int k() {
        return this.f13174e;
    }

    public final void l(J.e eVar) {
        this.f13172c = eVar;
    }

    public final void m(int i10) {
        this.f13173d = i10;
    }

    public final void n(int i10) {
        this.f13174e = i10;
    }
}
