package A7;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class o implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f195q = new p331x7.a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f195q.post(runnable);
    }
}
