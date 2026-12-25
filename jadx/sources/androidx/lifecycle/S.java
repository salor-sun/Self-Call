package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1.d f24213a = new C1.d();

    public final void a(String str, AutoCloseable autoCloseable) {
        p026bb.n.g(str, "key");
        p026bb.n.g(autoCloseable, "closeable");
        C1.d dVar = this.f24213a;
        if (dVar != null) {
            dVar.d(str, autoCloseable);
        }
    }

    public final void b() {
        C1.d dVar = this.f24213a;
        if (dVar != null) {
            dVar.e();
        }
        d();
    }

    public final AutoCloseable c(String str) {
        p026bb.n.g(str, "key");
        C1.d dVar = this.f24213a;
        if (dVar != null) {
            return dVar.g(str);
        }
        return null;
    }

    protected void d() {
    }
}
