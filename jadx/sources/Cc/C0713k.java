package Cc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p336xc.InterfaceC3136d0;
import p336xc.InterfaceC3153m;
import p336xc.U;
import p336xc.X;

/* JADX INFO: renamed from: Cc.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0713k extends p336xc.J implements X {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f2630y = AtomicIntegerFieldUpdater.newUpdater(C0713k.class, "runningWorkers$volatile");
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final /* synthetic */ X f2631s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p336xc.J f2632t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f2633u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f2634v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final C0718p f2635w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Object f2636x;

    /* JADX INFO: renamed from: Cc.k$a */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Runnable f2637q;

        public a(Runnable runnable) {
            this.f2637q = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f2637q.run();
                } catch (Throwable th) {
                    p336xc.L.a(Qa.j.f13810q, th);
                }
                Runnable runnableC1 = C0713k.this.c1();
                if (runnableC1 == null) {
                    return;
                }
                this.f2637q = runnableC1;
                i10++;
                if (i10 >= 16 && C0713k.this.f2632t.W0(C0713k.this)) {
                    C0713k.this.f2632t.V0(C0713k.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0713k(p336xc.J j10, int i10, String str) {
        X x10 = j10 instanceof X ? (X) j10 : null;
        this.f2631s = x10 == null ? U.a() : x10;
        this.f2632t = j10;
        this.f2633u = i10;
        this.f2634v = str;
        this.f2635w = new C0718p(false);
        this.f2636x = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable c1() {
        while (true) {
            Runnable runnable = (Runnable) this.f2635w.e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f2636x) {
                f2630y.decrementAndGet(this);
                if (this.f2635w.c() == 0) {
                    return null;
                }
                f2630y.incrementAndGet(this);
            }
        }
    }

    private final boolean d1() {
        synchronized (this.f2636x) {
            if (f2630y.get(this) >= this.f2633u) {
                return false;
            }
            f2630y.incrementAndGet(this);
            return true;
        }
    }

    @Override // p336xc.X
    public InterfaceC3136d0 B0(long j10, Runnable runnable, Qa.i iVar) {
        return this.f2631s.B0(j10, runnable, iVar);
    }

    @Override // p336xc.J
    public void V0(Qa.i iVar, Runnable runnable) {
        Runnable runnableC1;
        this.f2635w.a(runnable);
        if (f2630y.get(this) >= this.f2633u || !d1() || (runnableC1 = c1()) == null) {
            return;
        }
        this.f2632t.V0(this, new a(runnableC1));
    }

    @Override // p336xc.J
    public p336xc.J X0(int i10, String str) {
        AbstractC0714l.a(i10);
        return i10 >= this.f2633u ? AbstractC0714l.b(this, str) : super.X0(i10, str);
    }

    @Override // p336xc.X
    public void r0(long j10, InterfaceC3153m interfaceC3153m) {
        this.f2631s.r0(j10, interfaceC3153m);
    }

    @Override // p336xc.J
    public String toString() {
        String str = this.f2634v;
        if (str != null) {
            return str;
        }
        return this.f2632t + ".limitedParallelism(" + this.f2633u + ')';
    }
}
