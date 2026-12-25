package p090g4;

/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f35809a;

    private c() {
    }

    public static synchronized c b() {
        try {
            if (f35809a == null) {
                f35809a = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35809a;
    }

    @Override // p090g4.b
    public void a(a aVar) {
    }
}
