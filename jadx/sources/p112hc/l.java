package p112hc;

/* JADX INFO: loaded from: classes2.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f37360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f37361b = Thread.currentThread();

    l(Object obj) {
        this.f37360a = obj;
    }

    public Object a() {
        if (b()) {
            return this.f37360a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean b() {
        return this.f37361b == Thread.currentThread();
    }
}
