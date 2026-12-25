package Sa;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Qa.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f16254q = new c();

    private c() {
    }

    @Override // Qa.e
    public void H(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // Qa.e
    public Qa.i a() {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
