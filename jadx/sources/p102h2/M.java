package p102h2;

/* JADX INFO: loaded from: classes.dex */
public final class M implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f36879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36880b;

    public M(long j10) {
        this(j10, 0L);
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        return new J.a(new K(j10, this.f36880b));
    }

    @Override // p102h2.J
    public boolean j() {
        return true;
    }

    @Override // p102h2.J
    public long m() {
        return this.f36879a;
    }

    public M(long j10, long j11) {
        this.f36879a = j10;
        this.f36880b = j11;
    }
}
