package com.google.common.util.concurrent;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    private static class a extends com.google.common.util.concurrent.b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ExecutorService f33190q;

        a(ExecutorService executorService) {
            this.f33190q = (ExecutorService) p009a8.l.j(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f33190q.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f33190q.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f33190q.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f33190q.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f33190q.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            return this.f33190q.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f33190q + "]";
        }
    }

    private static final class b extends a implements ScheduledExecutorService, q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final ScheduledExecutorService f33191r;

        private static final class a extends g.a implements p {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private final ScheduledFuture f33192r;

            public a(o oVar, ScheduledFuture scheduledFuture) {
                super(oVar);
                this.f33192r = scheduledFuture;
            }

            @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                boolean zCancel = super.cancel(z10);
                if (zCancel) {
                    this.f33192r.cancel(z10);
                }
                return zCancel;
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f33192r.getDelay(timeUnit);
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f33192r.compareTo(delayed);
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.r$b$b, reason: collision with other inner class name */
        private static final class RunnableC0433b extends com.google.common.util.concurrent.a.j implements Runnable {

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private final Runnable f33193x;

            public RunnableC0433b(Runnable runnable) {
                this.f33193x = (Runnable) p009a8.l.j(runnable);
            }

            @Override // com.google.common.util.concurrent.a
            protected String B() {
                return "task=[" + this.f33193x + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f33193x.run();
                } catch (Throwable th) {
                    F(th);
                    throw th;
                }
            }
        }

        b(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f33191r = (ScheduledExecutorService) p009a8.l.j(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public p schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            w wVarI = w.I(runnable, null);
            return new a(wVarI, this.f33191r.schedule(wVarI, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public p schedule(Callable callable, long j10, TimeUnit timeUnit) {
            w wVarJ = w.J(callable);
            return new a(wVarJ, this.f33191r.schedule(wVarJ, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public p scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            RunnableC0433b runnableC0433b = new RunnableC0433b(runnable);
            return new a(runnableC0433b, this.f33191r.scheduleAtFixedRate(runnableC0433b, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public p scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            RunnableC0433b runnableC0433b = new RunnableC0433b(runnable);
            return new a(runnableC0433b, this.f33191r.scheduleWithFixedDelay(runnableC0433b, j10, j11, timeUnit));
        }
    }

    public static Executor a() {
        return d.INSTANCE;
    }

    public static q b(ExecutorService executorService) {
        if (executorService instanceof q) {
            return (q) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new b((ScheduledExecutorService) executorService) : new a(executorService);
    }
}
