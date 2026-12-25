package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f28771b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28774e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f28772c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f28773d = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p203o5.k f28775f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f28776g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    f f28777h = f.IDLE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f28778i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f28779j = 0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            G.this.d();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            G.this.j();
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28782a;

        static {
            int[] iArr = new int[f.values().length];
            f28782a = iArr;
            try {
                iArr[f.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28782a[f.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28782a[f.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28782a[f.RUNNING_AND_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface d {
        void a(p203o5.k kVar, int i10);
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static ScheduledExecutorService f28783a;

        static ScheduledExecutorService a() {
            if (f28783a == null) {
                f28783a = Executors.newSingleThreadScheduledExecutor();
            }
            return f28783a;
        }
    }

    enum f {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    public G(Executor executor, d dVar, int i10) {
        this.f28770a = executor;
        this.f28771b = dVar;
        this.f28774e = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        p203o5.k kVar;
        int i10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            kVar = this.f28775f;
            i10 = this.f28776g;
            this.f28775f = null;
            this.f28776g = 0;
            this.f28777h = f.RUNNING;
            this.f28779j = jUptimeMillis;
        }
        try {
            if (i(kVar, i10)) {
                this.f28771b.a(kVar, i10);
            }
        } finally {
            p203o5.k.e(kVar);
            g();
        }
    }

    private void e(long j10) {
        Runnable runnableA = p217p5.a.a(this.f28773d, "JobScheduler_enqueueJob");
        if (j10 > 0) {
            e.a().schedule(runnableA, j10, TimeUnit.MILLISECONDS);
        } else {
            runnableA.run();
        }
    }

    private void g() {
        long jMax;
        boolean z10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (this.f28777h == f.RUNNING_AND_PENDING) {
                    jMax = Math.max(this.f28779j + ((long) this.f28774e), jUptimeMillis);
                    this.f28778i = jUptimeMillis;
                    this.f28777h = f.QUEUED;
                    z10 = true;
                } else {
                    this.f28777h = f.IDLE;
                    jMax = 0;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            e(jMax - jUptimeMillis);
        }
    }

    private static boolean i(p203o5.k kVar, int i10) {
        return AbstractC2018c.e(i10) || AbstractC2018c.n(i10, 4) || p203o5.k.a0(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f28770a.execute(p217p5.a.a(this.f28772c, "JobScheduler_submitJob"));
    }

    public void c() {
        p203o5.k kVar;
        synchronized (this) {
            kVar = this.f28775f;
            this.f28775f = null;
            this.f28776g = 0;
        }
        p203o5.k.e(kVar);
    }

    public synchronized long f() {
        return this.f28779j - this.f28778i;
    }

    public boolean h() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                boolean z10 = false;
                if (!i(this.f28775f, this.f28776g)) {
                    return false;
                }
                int i10 = c.f28782a[this.f28777h.ordinal()];
                if (i10 != 1) {
                    if (i10 == 3) {
                        this.f28777h = f.RUNNING_AND_PENDING;
                    }
                    jMax = 0;
                } else {
                    jMax = Math.max(this.f28779j + ((long) this.f28774e), jUptimeMillis);
                    this.f28778i = jUptimeMillis;
                    this.f28777h = f.QUEUED;
                    z10 = true;
                }
                if (z10) {
                    e(jMax - jUptimeMillis);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean k(p203o5.k kVar, int i10) {
        p203o5.k kVar2;
        if (!i(kVar, i10)) {
            return false;
        }
        synchronized (this) {
            kVar2 = this.f28775f;
            this.f28775f = p203o5.k.b(kVar);
            this.f28776g = i10;
        }
        p203o5.k.e(kVar2);
        return true;
    }
}
