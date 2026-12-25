package p174m4;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f39311a;

    public static synchronized e b() {
        try {
            if (f39311a == null) {
                f39311a = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f39311a;
    }

    @Override // p174m4.d
    public void a(c cVar) {
    }
}
