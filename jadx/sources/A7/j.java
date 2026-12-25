package A7;

/* JADX INFO: loaded from: classes2.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ f f187q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ k f188r;

    j(k kVar, f fVar) {
        this.f188r = kVar;
        this.f187q = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f188r.f190b) {
            try {
                k kVar = this.f188r;
                if (kVar.f191c != null) {
                    kVar.f191c.a(this.f187q);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
