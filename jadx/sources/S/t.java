package S;

/* JADX INFO: loaded from: classes.dex */
final class t extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f15636q;

    public t(String str) {
        super(str);
        this.f15636q = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f15636q;
    }
}
