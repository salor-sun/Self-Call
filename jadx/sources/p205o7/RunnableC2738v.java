package p205o7;

/* JADX INFO: renamed from: o7.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class RunnableC2738v implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ int f40642q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ C2741y f40643r;

    RunnableC2738v(C2741y c2741y, int i10) {
        this.f40643r = c2741y;
        this.f40642q = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f40643r.i(this.f40642q);
    }
}
