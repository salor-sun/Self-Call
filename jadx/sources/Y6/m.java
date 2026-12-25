package Y6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class m implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Executor f18966q;

    static class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Runnable f18967q;

        a(Runnable runnable) {
            this.f18967q = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f18967q.run();
            } catch (Exception e10) {
                p036c7.a.d("Executor", "Background execution failure.", e10);
            }
        }
    }

    m(Executor executor) {
        this.f18966q = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f18966q.execute(new a(runnable));
    }
}
