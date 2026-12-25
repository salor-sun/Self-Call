package p104h4;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p199o1.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends AbstractExecutorService implements AutoCloseable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Class f37087x = b.class;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f37088q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f37089r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile int f37090s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final BlockingQueue f37091t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f37092u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AtomicInteger f37093v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicInteger f37094w;

    private class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                Runnable runnable = (Runnable) b.this.f37091t.poll();
                if (runnable != null) {
                    runnable.run();
                } else {
                    p146k4.a.y(b.f37087x, "%s: Worker has nothing to run", b.this.f37088q);
                }
            } finally {
                int iDecrementAndGet = b.this.f37093v.decrementAndGet();
                if (b.this.f37091t.isEmpty()) {
                    p146k4.a.z(b.f37087x, "%s: worker finished; %d workers left", b.this.f37088q, Integer.valueOf(iDecrementAndGet));
                } else {
                    b.this.u();
                }
            }
        }

        private a() {
        }
    }

    public b(String str, int i10, Executor executor, BlockingQueue blockingQueue) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("max concurrency must be > 0");
        }
        this.f37088q = str;
        this.f37089r = executor;
        this.f37090s = i10;
        this.f37091t = blockingQueue;
        this.f37092u = new a();
        this.f37093v = new AtomicInteger(0);
        this.f37094w = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        int i10 = this.f37093v.get();
        while (i10 < this.f37090s) {
            int i11 = i10 + 1;
            if (this.f37093v.compareAndSet(i10, i11)) {
                p146k4.a.A(f37087x, "%s: starting worker %d of %d", this.f37088q, Integer.valueOf(i11), Integer.valueOf(this.f37090s));
                this.f37089r.execute(this.f37092u);
                return;
            } else {
                p146k4.a.y(f37087x, "%s: race in startWorkerIfNeeded; retrying", this.f37088q);
                i10 = this.f37093v.get();
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        c.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable parameter is null");
        }
        if (!this.f37091t.offer(runnable)) {
            throw new RejectedExecutionException(this.f37088q + " queue is full, size=" + this.f37091t.size());
        }
        int size = this.f37091t.size();
        int i10 = this.f37094w.get();
        if (size > i10 && this.f37094w.compareAndSet(i10, size)) {
            p146k4.a.z(f37087x, "%s: max pending work in queue = %d", this.f37088q, Integer.valueOf(size));
        }
        u();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException();
    }
}
