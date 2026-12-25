package p272t4;

import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements p272t4.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f43206a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f43209d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Throwable f43210e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f43211f = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f43208c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f43207b = d.IN_PROGRESS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConcurrentLinkedQueue f43212g = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: t4.a$a, reason: collision with other inner class name */
    class RunnableC0581a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f43213q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ e f43214r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f43215s;

        RunnableC0581a(boolean z10, e eVar, boolean z11) {
            this.f43213q = z10;
            this.f43214r = eVar;
            this.f43215s = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f43213q) {
                this.f43214r.a(a.this);
            } else if (this.f43215s) {
                this.f43214r.d(a.this);
            } else {
                this.f43214r.b(a.this);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f43217q;

        b(e eVar) {
            this.f43217q = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43217q.c(a.this);
        }
    }

    public interface c {
    }

    private enum d {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    protected a() {
    }

    public static c i() {
        return null;
    }

    private void m() {
        boolean zJ = j();
        boolean zW = w();
        for (Pair pair : this.f43212g) {
            l((e) pair.first, (Executor) pair.second, zJ, zW);
        }
    }

    private synchronized boolean r(Throwable th, Map map) {
        if (!this.f43208c && this.f43207b == d.IN_PROGRESS) {
            this.f43207b = d.FAILURE;
            this.f43210e = th;
            this.f43206a = map;
            return true;
        }
        return false;
    }

    private synchronized boolean t(float f10) {
        if (!this.f43208c && this.f43207b == d.IN_PROGRESS) {
            if (f10 < this.f43211f) {
                return false;
            }
            this.f43211f = f10;
            return true;
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0019 -> B:32:0x003a). Please report as a decompilation issue!!! */
    private boolean v(Object obj, boolean z10) {
        Object obj2;
        Object obj3 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (!this.f43208c && this.f43207b == d.IN_PROGRESS) {
                            if (z10) {
                                this.f43207b = d.SUCCESS;
                                this.f43211f = 1.0f;
                            }
                            Object obj4 = this.f43209d;
                            if (obj4 != obj) {
                                try {
                                    this.f43209d = obj;
                                    obj2 = obj4;
                                } catch (Throwable th) {
                                    th = th;
                                    obj3 = obj4;
                                    throw th;
                                }
                            } else {
                                obj2 = null;
                            }
                            if (obj2 != null) {
                                h(obj2);
                            }
                            return true;
                        }
                        if (obj != null) {
                            h(obj);
                        }
                        return false;
                    } catch (Throwable th2) {
                        obj3 = obj;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (obj3 != null) {
                h(obj3);
            }
            throw th4;
        }
    }

    private synchronized boolean w() {
        return k() && !c();
    }

    @Override // p272t4.c
    public synchronized Object a() {
        return this.f43209d;
    }

    @Override // p272t4.c
    public synchronized boolean b() {
        return this.f43209d != null;
    }

    @Override // p272t4.c
    public synchronized boolean c() {
        return this.f43207b != d.IN_PROGRESS;
    }

    @Override // p272t4.c
    public boolean close() {
        synchronized (this) {
            try {
                if (this.f43208c) {
                    return false;
                }
                this.f43208c = true;
                Object obj = this.f43209d;
                this.f43209d = null;
                if (obj != null) {
                    h(obj);
                }
                if (!c()) {
                    m();
                }
                synchronized (this) {
                    this.f43212g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p272t4.c
    public synchronized Throwable d() {
        return this.f43210e;
    }

    @Override // p272t4.c
    public synchronized float e() {
        return this.f43211f;
    }

    @Override // p272t4.c
    public boolean f() {
        return false;
    }

    @Override // p272t4.c
    public void g(e eVar, Executor executor) {
        k.g(eVar);
        k.g(executor);
        synchronized (this) {
            try {
                if (this.f43208c) {
                    return;
                }
                if (this.f43207b == d.IN_PROGRESS) {
                    this.f43212g.add(Pair.create(eVar, executor));
                }
                boolean z10 = b() || c() || w();
                if (z10) {
                    l(eVar, executor, j(), w());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p272t4.c
    public Map getExtras() {
        return this.f43206a;
    }

    public synchronized boolean j() {
        return this.f43207b == d.FAILURE;
    }

    public synchronized boolean k() {
        return this.f43208c;
    }

    protected void l(e eVar, Executor executor, boolean z10, boolean z11) {
        RunnableC0581a runnableC0581a = new RunnableC0581a(z10, eVar, z11);
        i();
        executor.execute(runnableC0581a);
    }

    protected void n() {
        for (Pair pair : this.f43212g) {
            ((Executor) pair.second).execute(new b((e) pair.first));
        }
    }

    protected void o(Map map) {
        this.f43206a = map;
    }

    protected boolean p(Throwable th) {
        return q(th, null);
    }

    protected boolean q(Throwable th, Map map) {
        boolean zR = r(th, map);
        if (zR) {
            m();
        }
        return zR;
    }

    protected boolean s(float f10) {
        boolean zT = t(f10);
        if (zT) {
            n();
        }
        return zT;
    }

    protected boolean u(Object obj, boolean z10, Map map) {
        o(map);
        boolean zV = v(obj, z10);
        if (zV) {
            m();
        }
        return zV;
    }

    protected void h(Object obj) {
    }
}
