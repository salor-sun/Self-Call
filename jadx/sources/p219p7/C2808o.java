package p219p7;

/* JADX INFO: renamed from: p7.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2808o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C2808o f41337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2809p f41338c = new C2809p(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2809p f41339a;

    private C2808o() {
    }

    public static synchronized C2808o b() {
        try {
            if (f41337b == null) {
                f41337b = new C2808o();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f41337b;
    }

    public C2809p a() {
        return this.f41339a;
    }

    public final synchronized void c(C2809p c2809p) {
        try {
            if (c2809p == null) {
                this.f41339a = f41338c;
                return;
            }
            C2809p c2809p2 = this.f41339a;
            if (c2809p2 == null || c2809p2.e() < c2809p.e()) {
                this.f41339a = c2809p;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
