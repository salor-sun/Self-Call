package p047d3;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f34201d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f34202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f34203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f34204c;

    /* JADX INFO: renamed from: d3.b$b, reason: collision with other inner class name */
    private static class ExecutorC0448b implements Executor {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ThreadLocal f34205q;

        private ExecutorC0448b() {
            this.f34205q = new ThreadLocal();
        }

        private int b() {
            Integer num = (Integer) this.f34205q.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                this.f34205q.remove();
                return iIntValue;
            }
            this.f34205q.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        private int c() {
            Integer num = (Integer) this.f34205q.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            this.f34205q.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (c() <= 15) {
                    runnable.run();
                } else {
                    b.a().execute(runnable);
                }
                b();
            } catch (Throwable th) {
                b();
                throw th;
            }
        }
    }

    private b() {
        this.f34202a = !c() ? Executors.newCachedThreadPool() : p047d3.a.b();
        this.f34203b = Executors.newSingleThreadScheduledExecutor();
        this.f34204c = new ExecutorC0448b();
    }

    public static ExecutorService a() {
        return f34201d.f34202a;
    }

    static Executor b() {
        return f34201d.f34204c;
    }

    private static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains("android");
    }
}
