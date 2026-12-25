package p305v9;

/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f44626a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44627b = "ExpoImage";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44628c = "load new image";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f44629d;

    private B() {
    }

    public final String a() {
        return f44628c;
    }

    public final int b() {
        int i10;
        synchronized (this) {
            i10 = f44629d;
            f44629d = i10 + 1;
        }
        return i10;
    }

    public final String c() {
        return f44627b;
    }
}
