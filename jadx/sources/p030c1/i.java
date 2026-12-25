package p030c1;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p073f1.g;

/* JADX INFO: loaded from: classes.dex */
abstract class i {

    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27611b;

        /* JADX INFO: renamed from: c1.i$a$a, reason: collision with other inner class name */
        private static class C0377a extends Thread {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f27612q;

            C0377a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f27612q = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f27612q);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f27610a = str;
            this.f27611b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0377a(runnable, this.f27610a, this.f27611b);
        }
    }

    private static class b implements Executor {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Handler f27613q;

        b(Handler handler) {
            this.f27613q = (Handler) g.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f27613q.post((Runnable) g.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f27613q + " is shutting down");
        }
    }

    private static class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Callable f27614q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private p073f1.a f27615r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Handler f27616s;

        class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ p073f1.a f27617q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Object f27618r;

            a(p073f1.a aVar, Object obj) {
                this.f27617q = aVar;
                this.f27618r = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f27617q.accept(this.f27618r);
            }
        }

        c(Handler handler, Callable callable, p073f1.a aVar) {
            this.f27614q = callable;
            this.f27615r = aVar;
            this.f27616s = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f27614q.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f27616s.post(new a(this.f27615r, objCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static void c(Executor executor, Callable callable, p073f1.a aVar) {
        executor.execute(new c(p030c1.b.a(), callable, aVar));
    }

    static Object d(ExecutorService executorService, Callable callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
