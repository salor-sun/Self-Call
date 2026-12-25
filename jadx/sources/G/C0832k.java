package G;

/* JADX INFO: renamed from: G.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0832k extends IllegalStateException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f5920q;

    public C0832k(String str) {
        this.f5920q = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f5920q;
    }
}
