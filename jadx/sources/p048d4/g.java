package p048d4;

/* JADX INFO: loaded from: classes.dex */
public class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static g f34257a;

    private g() {
    }

    public static synchronized g b() {
        try {
            if (f34257a == null) {
                f34257a = new g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34257a;
    }

    @Override // p048d4.a
    public void a(a.EnumC0449a enumC0449a, Class cls, String str, Throwable th) {
    }
}
