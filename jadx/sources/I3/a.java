package I3;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f7530r = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile int f7531s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ExecutorService f7532q;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f7533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ThreadFactory f7536d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f7537e = e.f7551d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f7538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f7539g;

        b(boolean z10) {
            this.f7533a = z10;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f7538f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f7538f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f7534b, this.f7535c, this.f7539g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f7536d, this.f7538f, this.f7537e, this.f7533a));
            if (this.f7539g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public b b(String str) {
            this.f7538f = str;
            return this;
        }

        public b c(int i10) {
            this.f7534b = i10;
            this.f7535c = i10;
            return this;
        }
    }

    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: I3.a$c$a, reason: collision with other inner class name */
        class C0106a extends Thread {
            C0106a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0106a(runnable);
        }
    }

    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f7541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f7542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f7543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f7544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f7545e = new AtomicInteger();

        /* JADX INFO: renamed from: I3.a$d$a, reason: collision with other inner class name */
        class RunnableC0107a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Runnable f7546q;

            RunnableC0107a(Runnable runnable) {
                this.f7546q = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f7544d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f7546q.run();
                } catch (Throwable th) {
                    d.this.f7543c.a(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f7541a = threadFactory;
            this.f7542b = str;
            this.f7543c = eVar;
            this.f7544d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f7541a.newThread(new RunnableC0107a(runnable));
            threadNewThread.setName("glide-" + this.f7542b + "-thread-" + this.f7545e.getAndIncrement());
            return threadNewThread;
        }
    }

    a(ExecutorService executorService) {
        this.f7532q = executorService;
    }

    public static a B() {
        return z().a();
    }

    public static a E() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f7530r, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f7551d, false)));
    }

    static int b() {
        return e() >= 4 ? 2 : 1;
    }

    public static int e() {
        if (f7531s == 0) {
            f7531s = Math.min(4, I3.b.a());
        }
        return f7531s;
    }

    public static b j() {
        return new b(true).c(b()).b("animation");
    }

    public static a m() {
        return j().a();
    }

    public static b o() {
        return new b(true).c(1).b("disk-cache");
    }

    public static a u() {
        return o().a();
    }

    public static b z() {
        return new b(false).c(e()).b("source");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f7532q.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        p199o1.c.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f7532q.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f7532q.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f7532q.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f7532q.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f7532q.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f7532q.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f7532q.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f7532q.submit(runnable);
    }

    public String toString() {
        return this.f7532q.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j10, TimeUnit timeUnit) {
        return this.f7532q.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j10, TimeUnit timeUnit) {
        return this.f7532q.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f7532q.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f7532q.submit(callable);
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f7548a = new C0108a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f7549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f7550c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f7551d;

        class b implements e {
            b() {
            }

            @Override // I3.a.e
            public void a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        class c implements e {
            c() {
            }

            @Override // I3.a.e
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f7549b = bVar;
            f7550c = new c();
            f7551d = bVar;
        }

        void a(Throwable th);

        /* JADX INFO: renamed from: I3.a$e$a, reason: collision with other inner class name */
        class C0108a implements e {
            C0108a() {
            }

            @Override // I3.a.e
            public void a(Throwable th) {
            }
        }
    }
}
