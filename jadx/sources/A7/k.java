package A7;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f190b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f191c;

    public k(Executor executor, b bVar) {
        this.f189a = executor;
        this.f191c = bVar;
    }

    @Override // A7.l
    public final void a(f fVar) {
        synchronized (this.f190b) {
            try {
                if (this.f191c == null) {
                    return;
                }
                this.f189a.execute(new j(this, fVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
