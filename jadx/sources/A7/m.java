package A7;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f192a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f194c;

    m() {
    }

    public final void a(l lVar) {
        synchronized (this.f192a) {
            try {
                if (this.f193b == null) {
                    this.f193b = new ArrayDeque();
                }
                this.f193b.add(lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(f fVar) {
        l lVar;
        synchronized (this.f192a) {
            if (this.f193b != null && !this.f194c) {
                this.f194c = true;
                while (true) {
                    synchronized (this.f192a) {
                        try {
                            lVar = (l) this.f193b.poll();
                            if (lVar == null) {
                                this.f194c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    lVar.a(fVar);
                }
            }
        }
    }
}
