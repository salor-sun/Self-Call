package Q;

/* JADX INFO: loaded from: classes.dex */
public abstract class W implements V {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final O.a f13183q = new O.a(0);

    public final boolean m(int i10) {
        return (i10 & AbstractC1227h.a(this.f13183q.get())) != 0;
    }

    public final void t(int i10) {
        int iA;
        do {
            iA = AbstractC1227h.a(this.f13183q.get());
            if ((iA & i10) != 0) {
                return;
            }
        } while (!this.f13183q.compareAndSet(iA, AbstractC1227h.a(iA | i10)));
    }
}
