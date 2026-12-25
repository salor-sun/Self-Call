package Lc;

import Ma.D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f9244h = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f9245i = new e(new c(Ic.e.N(Ic.e.f7749i + " TaskRunner", true)));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f9246j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f9250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f9251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f9252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f9253g;

    public interface a {
        long a();

        void b(e eVar, long j10);

        void c(e eVar);

        void execute(Runnable runnable);
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Logger a() {
            return e.f9246j;
        }

        private b() {
        }
    }

    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f9254a;

        public c(ThreadFactory threadFactory) {
            n.g(threadFactory, "threadFactory");
            this.f9254a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // Lc.e.a
        public long a() {
            return System.nanoTime();
        }

        @Override // Lc.e.a
        public void b(e eVar, long j10) throws InterruptedException {
            n.g(eVar, "taskRunner");
            long j11 = j10 / 1000000;
            long j12 = j10 - (1000000 * j11);
            if (j11 > 0 || j10 > 0) {
                eVar.wait(j11, (int) j12);
            }
        }

        @Override // Lc.e.a
        public void c(e eVar) {
            n.g(eVar, "taskRunner");
            eVar.notify();
        }

        @Override // Lc.e.a
        public void execute(Runnable runnable) {
            n.g(runnable, "runnable");
            this.f9254a.execute(runnable);
        }
    }

    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Lc.a aVarD;
            long jA;
            while (true) {
                e eVar = e.this;
                synchronized (eVar) {
                    aVarD = eVar.d();
                }
                if (aVarD == null) {
                    return;
                }
                Lc.d dVarD = aVarD.d();
                n.d(dVarD);
                e eVar2 = e.this;
                boolean zIsLoggable = e.f9244h.a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jA = dVarD.h().g().a();
                    Lc.b.c(aVarD, dVarD, "starting");
                } else {
                    jA = -1;
                }
                try {
                    eVar2.j(aVarD);
                    try {
                        D d10 = D.f10906a;
                        if (zIsLoggable) {
                            Lc.b.c(aVarD, dVarD, "finished run in " + Lc.b.b(dVarD.h().g().a() - jA));
                        }
                    } catch (Throwable th) {
                        if (zIsLoggable) {
                            Lc.b.c(aVarD, dVarD, "failed a run in " + Lc.b.b(dVarD.h().g().a() - jA));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    eVar2.g().execute(this);
                    throw th2;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        n.f(logger, "getLogger(TaskRunner::class.java.name)");
        f9246j = logger;
    }

    public e(a aVar) {
        n.g(aVar, "backend");
        this.f9247a = aVar;
        this.f9248b = 10000;
        this.f9251e = new ArrayList();
        this.f9252f = new ArrayList();
        this.f9253g = new d();
    }

    private final void c(Lc.a aVar, long j10) {
        if (Ic.e.f7748h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        Lc.d dVarD = aVar.d();
        n.d(dVarD);
        if (dVarD.c() != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zD = dVarD.d();
        dVarD.m(false);
        dVarD.l(null);
        this.f9251e.remove(dVarD);
        if (j10 != -1 && !zD && !dVarD.g()) {
            dVarD.k(aVar, j10, true);
        }
        if (dVarD.e().isEmpty()) {
            return;
        }
        this.f9252f.add(dVarD);
    }

    private final void e(Lc.a aVar) {
        if (Ic.e.f7748h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        aVar.g(-1L);
        Lc.d dVarD = aVar.d();
        n.d(dVarD);
        dVarD.e().remove(aVar);
        this.f9252f.remove(dVarD);
        dVarD.l(aVar);
        this.f9251e.add(dVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(Lc.a aVar) {
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.b());
        try {
            long jF = aVar.f();
            synchronized (this) {
                c(aVar, jF);
                D d10 = D.f10906a;
            }
        } finally {
            synchronized (this) {
                c(aVar, -1L);
                D d11 = D.f10906a;
                threadCurrentThread.setName(name);
            }
        }
    }

    public final Lc.a d() {
        boolean z10;
        if (Ic.e.f7748h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.f9252f.isEmpty()) {
            long jA = this.f9247a.a();
            Iterator it = this.f9252f.iterator();
            long jMin = Long.MAX_VALUE;
            Lc.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                Lc.a aVar2 = (Lc.a) ((Lc.d) it.next()).e().get(0);
                long jMax = Math.max(0L, aVar2.c() - jA);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z10 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                e(aVar);
                if (z10 || (!this.f9249c && !this.f9252f.isEmpty())) {
                    this.f9247a.execute(this.f9253g);
                }
                return aVar;
            }
            if (this.f9249c) {
                if (jMin < this.f9250d - jA) {
                    this.f9247a.c(this);
                }
                return null;
            }
            this.f9249c = true;
            this.f9250d = jA + jMin;
            try {
                try {
                    this.f9247a.b(this, jMin);
                } catch (InterruptedException unused) {
                    f();
                }
                this.f9249c = false;
            } catch (Throwable th) {
                this.f9249c = false;
                throw th;
            }
        }
        return null;
    }

    public final void f() {
        int size = this.f9251e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((Lc.d) this.f9251e.get(size)).b();
            }
        }
        for (int size2 = this.f9252f.size() - 1; -1 < size2; size2--) {
            Lc.d dVar = (Lc.d) this.f9252f.get(size2);
            dVar.b();
            if (dVar.e().isEmpty()) {
                this.f9252f.remove(size2);
            }
        }
    }

    public final a g() {
        return this.f9247a;
    }

    public final void h(Lc.d dVar) {
        n.g(dVar, "taskQueue");
        if (Ic.e.f7748h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (dVar.c() == null) {
            if (dVar.e().isEmpty()) {
                this.f9252f.remove(dVar);
            } else {
                Ic.e.c(this.f9252f, dVar);
            }
        }
        if (this.f9249c) {
            this.f9247a.c(this);
        } else {
            this.f9247a.execute(this.f9253g);
        }
    }

    public final Lc.d i() {
        int i10;
        synchronized (this) {
            i10 = this.f9248b;
            this.f9248b = i10 + 1;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('Q');
        sb2.append(i10);
        return new Lc.d(this, sb2.toString());
    }
}
