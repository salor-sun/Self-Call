package F3;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f5169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f5170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue f5171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p.a f5172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f5173f;

    /* JADX INFO: renamed from: F3.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0069a implements ThreadFactory {

        /* JADX INFO: renamed from: F3.a$a$a, reason: collision with other inner class name */
        class RunnableC0070a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Runnable f5174q;

            RunnableC0070a(Runnable runnable) {
                this.f5174q = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f5174q.run();
            }
        }

        ThreadFactoryC0069a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0070a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    static final class c extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final D3.f f5177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f5178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v f5179c;

        c(D3.f fVar, p pVar, ReferenceQueue referenceQueue, boolean z10) {
            super(pVar, referenceQueue);
            this.f5177a = (D3.f) Z3.k.d(fVar);
            this.f5179c = (pVar.e() && z10) ? (v) Z3.k.d(pVar.d()) : null;
            this.f5178b = pVar.e();
        }

        void a() {
            this.f5179c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0069a()));
    }

    synchronized void a(D3.f fVar, p pVar) {
        c cVar = (c) this.f5170c.put(fVar, new c(fVar, pVar, this.f5171d, this.f5168a));
        if (cVar != null) {
            cVar.a();
        }
    }

    void b() {
        while (!this.f5173f) {
            try {
                c((c) this.f5171d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        v vVar;
        synchronized (this) {
            this.f5170c.remove(cVar.f5177a);
            if (cVar.f5178b && (vVar = cVar.f5179c) != null) {
                this.f5172e.c(cVar.f5177a, new p(vVar, true, false, cVar.f5177a, this.f5172e));
            }
        }
    }

    synchronized void d(D3.f fVar) {
        c cVar = (c) this.f5170c.remove(fVar);
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    synchronized p e(D3.f fVar) {
        c cVar = (c) this.f5170c.get(fVar);
        if (cVar == null) {
            return null;
        }
        p pVar = (p) cVar.get();
        if (pVar == null) {
            c(cVar);
        }
        return pVar;
    }

    void f(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f5172e = aVar;
            }
        }
    }

    a(boolean z10, Executor executor) {
        this.f5170c = new HashMap();
        this.f5171d = new ReferenceQueue();
        this.f5168a = z10;
        this.f5169b = executor;
        executor.execute(new b());
    }
}
