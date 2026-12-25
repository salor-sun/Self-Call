package p047d3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ExecutorService f34206i = p047d3.b.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f34207j = p047d3.b.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Executor f34208k = p047d3.a.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static f f34209l = new f((Object) null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static f f34210m = new f(Boolean.TRUE);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static f f34211n = new f(Boolean.FALSE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static f f34212o = new f(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f34216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f34217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f34219g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f34213a = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f34220h = new ArrayList();

    class a implements p047d3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f34221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p047d3.d f34222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f34223c;

        a(g gVar, p047d3.d dVar, Executor executor, p047d3.c cVar) {
            this.f34221a = gVar;
            this.f34222b = dVar;
            this.f34223c = executor;
        }

        @Override // p047d3.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(f fVar) {
            f.d(this.f34221a, this.f34222b, fVar, this.f34223c, null);
            return null;
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g f34225q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p047d3.d f34226r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ f f34227s;

        b(p047d3.c cVar, g gVar, p047d3.d dVar, f fVar) {
            this.f34225q = gVar;
            this.f34226r = dVar;
            this.f34227s = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f34225q.d(this.f34226r.a(this.f34227s));
            } catch (CancellationException unused) {
                this.f34225q.b();
            } catch (Exception e10) {
                this.f34225q.c(e10);
            }
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g f34228q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Callable f34229r;

        c(p047d3.c cVar, g gVar, Callable callable) {
            this.f34228q = gVar;
            this.f34229r = callable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f34228q.d(this.f34229r.call());
            } catch (CancellationException unused) {
                this.f34228q.b();
            } catch (Exception e10) {
                this.f34228q.c(e10);
            }
        }
    }

    public interface d {
    }

    f() {
    }

    public static f b(Callable callable, Executor executor) {
        return c(callable, executor, null);
    }

    public static f c(Callable callable, Executor executor, p047d3.c cVar) {
        g gVar = new g();
        try {
            executor.execute(new c(cVar, gVar, callable));
        } catch (Exception e10) {
            gVar.c(new e(e10));
        }
        return gVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(g gVar, p047d3.d dVar, f fVar, Executor executor, p047d3.c cVar) {
        try {
            executor.execute(new b(cVar, gVar, dVar, fVar));
        } catch (Exception e10) {
            gVar.c(new e(e10));
        }
    }

    public static f g(Exception exc) {
        g gVar = new g();
        gVar.c(exc);
        return gVar.a();
    }

    public static f h(Object obj) {
        if (obj == null) {
            return f34209l;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? f34210m : f34211n;
        }
        g gVar = new g();
        gVar.d(obj);
        return gVar.a();
    }

    public static d k() {
        return null;
    }

    private void o() {
        synchronized (this.f34213a) {
            Iterator it = this.f34220h.iterator();
            while (it.hasNext()) {
                try {
                    ((p047d3.d) it.next()).a(this);
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f34220h = null;
        }
    }

    public f e(p047d3.d dVar) {
        return f(dVar, f34207j, null);
    }

    public f f(p047d3.d dVar, Executor executor, p047d3.c cVar) throws Throwable {
        p047d3.d dVar2;
        Executor executor2;
        p047d3.c cVar2;
        g gVar = new g();
        synchronized (this.f34213a) {
            try {
                try {
                    boolean zM = m();
                    if (zM) {
                        dVar2 = dVar;
                        executor2 = executor;
                        cVar2 = cVar;
                    } else {
                        dVar2 = dVar;
                        executor2 = executor;
                        cVar2 = cVar;
                        this.f34220h.add(new a(gVar, dVar2, executor2, cVar2));
                    }
                    if (zM) {
                        d(gVar, dVar2, this, executor2, cVar2);
                    }
                    return gVar.a();
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public Exception i() {
        Exception exc;
        synchronized (this.f34213a) {
            try {
                if (this.f34217e != null) {
                    this.f34218f = true;
                }
                exc = this.f34217e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public Object j() {
        Object obj;
        synchronized (this.f34213a) {
            obj = this.f34216d;
        }
        return obj;
    }

    public boolean l() {
        boolean z10;
        synchronized (this.f34213a) {
            z10 = this.f34215c;
        }
        return z10;
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f34213a) {
            z10 = this.f34214b;
        }
        return z10;
    }

    public boolean n() {
        boolean z10;
        synchronized (this.f34213a) {
            z10 = i() != null;
        }
        return z10;
    }

    boolean p() {
        synchronized (this.f34213a) {
            try {
                if (this.f34214b) {
                    return false;
                }
                this.f34214b = true;
                this.f34215c = true;
                this.f34213a.notifyAll();
                o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean q(Exception exc) {
        synchronized (this.f34213a) {
            try {
                if (this.f34214b) {
                    return false;
                }
                this.f34214b = true;
                this.f34217e = exc;
                this.f34218f = false;
                this.f34213a.notifyAll();
                o();
                if (!this.f34218f) {
                    k();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean r(Object obj) {
        synchronized (this.f34213a) {
            try {
                if (this.f34214b) {
                    return false;
                }
                this.f34214b = true;
                this.f34216d = obj;
                this.f34213a.notifyAll();
                o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private f(Object obj) {
        r(obj);
    }

    private f(boolean z10) {
        if (z10) {
            p();
        } else {
            r(null);
        }
    }
}
