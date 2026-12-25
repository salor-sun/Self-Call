package p205o7;

/* JADX INFO: renamed from: o7.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class RunnableC2739w implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C2740x f40644q;

    RunnableC2739w(C2740x c2740x) {
        this.f40644q = c2740x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2741y c2741y = this.f40644q.f40645a;
        c2741y.f40647c.a(c2741y.f40647c.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
