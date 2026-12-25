package A7;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class n implements Executor {
    n() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
