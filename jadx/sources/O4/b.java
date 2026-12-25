package O4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f12260a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadFactory f12261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ExecutorService f12262c;

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: O4.a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return b.c(runnable);
            }
        };
        f12261b = threadFactory;
        f12262c = Executors.newCachedThreadPool(threadFactory);
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread c(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(1);
        return thread;
    }

    public final void b(Runnable runnable) {
        n.g(runnable, "task");
        f12262c.execute(runnable);
    }
}
