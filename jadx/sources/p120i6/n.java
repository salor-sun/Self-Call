package p120i6;

import Ma.D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements N5.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f37698g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Executor f37699h = c.f37679c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Executor f37700i = c.f37678b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final n f37701j = new n((Object) null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final n f37702k = new n(Boolean.TRUE);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final n f37703l = new n(Boolean.FALSE);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final n f37704m = new n(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f37708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f37709e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f37705a = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f37710f = new ArrayList();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(Callable callable, final o oVar) {
            p120i6.a aVar = new p120i6.a() { // from class: i6.j
                @Override // p120i6.a
                public final Object a(n nVar) {
                    return n.a.j(oVar, nVar);
                }
            };
            try {
                n nVar = (n) callable.call();
                synchronized (nVar.f37705a) {
                    try {
                        if (nVar.u()) {
                            p026bb.n.d(nVar);
                            aVar.a(nVar);
                        } else {
                            nVar.f37710f.add(aVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (CancellationException unused) {
                oVar.b();
            } catch (Exception e10) {
                oVar.c(e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D j(o oVar, n nVar) {
            p026bb.n.g(nVar, "task");
            if (nVar.t()) {
                oVar.b();
            } else if (nVar.v()) {
                oVar.c(nVar.r());
            } else {
                oVar.d(nVar.s());
            }
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void l(final o oVar, final p120i6.a aVar, final n nVar, Executor executor) {
            try {
                executor.execute(new Runnable() { // from class: i6.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        n.a.m(aVar, nVar, oVar);
                    }
                });
            } catch (Exception e10) {
                oVar.c(new b(e10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(p120i6.a aVar, n nVar, final o oVar) {
            try {
                n nVar2 = (n) aVar.a(nVar);
                if (nVar2 == null) {
                    oVar.d(null);
                } else {
                    n.m(nVar2, new p120i6.a() { // from class: i6.m
                        @Override // p120i6.a
                        public final Object a(n nVar3) {
                            return n.a.n(oVar, nVar3);
                        }
                    }, null, 2, null);
                }
            } catch (CancellationException unused) {
                oVar.b();
            } catch (Exception e10) {
                oVar.c(e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D n(o oVar, n nVar) {
            p026bb.n.g(nVar, "task");
            if (nVar.t()) {
                oVar.b();
            } else if (nVar.v()) {
                oVar.c(nVar.r());
            } else {
                oVar.d(nVar.s());
            }
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void o(final o oVar, final p120i6.a aVar, final n nVar, Executor executor) {
            try {
                executor.execute(new Runnable() { // from class: i6.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        n.a.p(aVar, nVar, oVar);
                    }
                });
            } catch (Exception e10) {
                oVar.c(new b(e10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(p120i6.a aVar, n nVar, o oVar) {
            try {
                oVar.d(aVar.a(nVar));
            } catch (CancellationException unused) {
                oVar.b();
            } catch (Exception e10) {
                oVar.c(e10);
            }
        }

        public final n h(final Callable callable, Executor executor) {
            p026bb.n.g(callable, "callable");
            p026bb.n.g(executor, "executor");
            final o oVar = new o();
            try {
                executor.execute(new Runnable() { // from class: i6.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        n.a.i(callable, oVar);
                    }
                });
            } catch (Exception e10) {
                oVar.c(new b(e10));
            }
            return oVar.a();
        }

        public final n k() {
            n nVar = n.f37704m;
            p026bb.n.e(nVar, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.cancelled>");
            return nVar;
        }

        public final n q(Exception exc) {
            o oVar = new o();
            oVar.c(exc);
            return oVar.a();
        }

        public final n r(Object obj) {
            if (obj == null) {
                n nVar = n.f37701j;
                p026bb.n.e(nVar, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.forResult>");
                return nVar;
            }
            if (obj instanceof Boolean) {
                n nVar2 = ((Boolean) obj).booleanValue() ? n.f37702k : n.f37703l;
                p026bb.n.e(nVar2, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.forResult>");
                return nVar2;
            }
            o oVar = new o();
            oVar.d(obj);
            return oVar.a();
        }

        private a() {
        }
    }

    public n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n A(p120i6.a aVar, n nVar) {
        p026bb.n.g(nVar, "task");
        if (nVar.t()) {
            return f37698g.k();
        }
        return nVar.v() ? f37698g.q(nVar.r()) : m(nVar, aVar, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n C(p120i6.a aVar, n nVar) {
        p026bb.n.g(nVar, "task");
        if (nVar.t()) {
            return f37698g.k();
        }
        return nVar.v() ? f37698g.q(nVar.r()) : p(nVar, aVar, null, 2, null);
    }

    private final void D() {
        synchronized (this.f37705a) {
            Iterator it = this.f37710f.iterator();
            while (it.hasNext()) {
                try {
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f37710f.clear();
            D d10 = D.f10906a;
        }
    }

    public static /* synthetic */ n m(n nVar, p120i6.a aVar, Executor executor, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            executor = f37699h;
        }
        return nVar.l(aVar, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D n(o oVar, p120i6.a aVar, Executor executor, n nVar) {
        p026bb.n.g(nVar, "task");
        f37698g.o(oVar, aVar, nVar, executor);
        return D.f10906a;
    }

    public static /* synthetic */ n p(n nVar, p120i6.a aVar, Executor executor, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            executor = f37699h;
        }
        return nVar.o(aVar, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D q(o oVar, p120i6.a aVar, Executor executor, n nVar) {
        p026bb.n.g(nVar, "task");
        f37698g.l(oVar, aVar, nVar, executor);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n x(n nVar) {
        p026bb.n.g(nVar, "task");
        if (nVar.t()) {
            return f37698g.k();
        }
        return nVar.v() ? f37698g.q(nVar.r()) : f37701j;
    }

    public static /* synthetic */ n z(n nVar, p120i6.a aVar, Executor executor, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            executor = f37699h;
        }
        return nVar.y(aVar, executor);
    }

    public final n B(final p120i6.a aVar, Executor executor) {
        p026bb.n.g(aVar, "continuation");
        p026bb.n.g(executor, "executor");
        return o(new p120i6.a() { // from class: i6.h
            @Override // p120i6.a
            public final Object a(n nVar) {
                return n.C(aVar, nVar);
            }
        }, executor);
    }

    public final boolean E() {
        synchronized (this.f37705a) {
            if (this.f37706b) {
                return false;
            }
            this.f37706b = true;
            this.f37707c = true;
            this.f37705a.notifyAll();
            D();
            return true;
        }
    }

    public final boolean F(Exception exc) {
        synchronized (this.f37705a) {
            if (this.f37706b) {
                return false;
            }
            this.f37706b = true;
            this.f37709e = exc;
            this.f37705a.notifyAll();
            D();
            return true;
        }
    }

    public final boolean G(Object obj) {
        synchronized (this.f37705a) {
            if (this.f37706b) {
                return false;
            }
            this.f37706b = true;
            this.f37708d = obj;
            this.f37705a.notifyAll();
            D();
            return true;
        }
    }

    public final n l(final p120i6.a aVar, final Executor executor) {
        boolean zU;
        p026bb.n.g(aVar, "continuation");
        p026bb.n.g(executor, "executor");
        final o oVar = new o();
        synchronized (this.f37705a) {
            try {
                zU = u();
                if (!zU) {
                    this.f37710f.add(new p120i6.a() { // from class: i6.g
                        @Override // p120i6.a
                        public final Object a(n nVar) {
                            return n.n(oVar, aVar, executor, nVar);
                        }
                    });
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            f37698g.o(oVar, aVar, this, executor);
        }
        return oVar.a();
    }

    public final n o(final p120i6.a aVar, final Executor executor) {
        boolean zU;
        p026bb.n.g(aVar, "continuation");
        p026bb.n.g(executor, "executor");
        final o oVar = new o();
        synchronized (this.f37705a) {
            try {
                zU = u();
                if (!zU) {
                    this.f37710f.add(new p120i6.a() { // from class: i6.e
                        @Override // p120i6.a
                        public final Object a(n nVar) {
                            return n.q(oVar, aVar, executor, nVar);
                        }
                    });
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            f37698g.l(oVar, aVar, this, executor);
        }
        return oVar.a();
    }

    public Exception r() {
        Exception exc;
        synchronized (this.f37705a) {
            exc = this.f37709e;
        }
        return exc;
    }

    public Object s() {
        Object obj;
        synchronized (this.f37705a) {
            obj = this.f37708d;
        }
        return obj;
    }

    public boolean t() {
        boolean z10;
        synchronized (this.f37705a) {
            z10 = this.f37707c;
        }
        return z10;
    }

    public boolean u() {
        boolean z10;
        synchronized (this.f37705a) {
            z10 = this.f37706b;
        }
        return z10;
    }

    public boolean v() {
        boolean z10;
        synchronized (this.f37705a) {
            z10 = r() != null;
        }
        return z10;
    }

    public final n w() {
        return p(this, new p120i6.a() { // from class: i6.d
            @Override // p120i6.a
            public final Object a(n nVar) {
                return n.x(nVar);
            }
        }, null, 2, null);
    }

    public final n y(final p120i6.a aVar, Executor executor) {
        p026bb.n.g(aVar, "continuation");
        p026bb.n.g(executor, "executor");
        return o(new p120i6.a() { // from class: i6.f
            @Override // p120i6.a
            public final Object a(n nVar) {
                return n.A(aVar, nVar);
            }
        }, executor);
    }

    private n(Object obj) {
        G(obj);
    }

    private n(boolean z10) {
        if (z10) {
            E();
        } else {
            G(null);
        }
    }
}
