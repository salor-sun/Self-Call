package R2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class D extends com.google.common.util.concurrent.a implements A.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Handler f14137x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private A f14138y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14139z;

    public D(Looper looper) {
        this.f14137x = new Handler(looper);
    }

    public static /* synthetic */ void J(D d10, A a10) {
        if (d10.isCancelled()) {
            a10.a();
        }
    }

    private void K() {
        F(new SecurityException("Session rejected the connection request."));
    }

    private void L() {
        A a10 = this.f14138y;
        if (a10 == null || !this.f14139z) {
            return;
        }
        E(a10);
    }

    public void M(final A a10) {
        this.f14138y = a10;
        L();
        l(new Runnable() { // from class: R2.B
            @Override // java.lang.Runnable
            public final void run() {
                D.J(this.f14108q, a10);
            }
        }, new Executor() { // from class: R2.C
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                G1.Y.f1(this.f14119q.f14137x, runnable);
            }
        });
    }

    @Override // R2.A.b
    public void a() {
        K();
    }

    @Override // R2.A.b
    public void b() {
        this.f14139z = true;
        L();
    }
}
