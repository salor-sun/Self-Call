package Hc;

import Na.AbstractC1199u;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f7095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f7096d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7093a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7094b = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque f7097e = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f7098f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f7099g = new ArrayDeque();

    private final Mc.e.a e(String str) {
        for (Mc.e.a aVar : this.f7098f) {
            if (p026bb.n.c(aVar.d(), str)) {
                return aVar;
            }
        }
        for (Mc.e.a aVar2 : this.f7097e) {
            if (p026bb.n.c(aVar2.d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    private final void f(Deque deque, Object obj) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f7095c;
            Ma.D d10 = Ma.D.f10906a;
        }
        if (i() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private final boolean i() {
        int i10;
        boolean z10;
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f7097e.iterator();
                p026bb.n.f(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    Mc.e.a aVar = (Mc.e.a) it.next();
                    if (this.f7098f.size() >= this.f7093a) {
                        break;
                    }
                    if (aVar.c().get() < this.f7094b) {
                        it.remove();
                        aVar.c().incrementAndGet();
                        p026bb.n.f(aVar, "asyncCall");
                        arrayList.add(aVar);
                        this.f7098f.add(aVar);
                    }
                }
                z10 = l() > 0;
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((Mc.e.a) arrayList.get(i10)).a(d());
        }
        return z10;
    }

    public final ExecutorService a() {
        return d();
    }

    public final void b(Mc.e.a aVar) {
        Mc.e.a aVarE;
        p026bb.n.g(aVar, "call");
        synchronized (this) {
            try {
                this.f7097e.add(aVar);
                if (!aVar.b().o() && (aVarE = e(aVar.d())) != null) {
                    aVar.e(aVarE);
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        i();
    }

    public final synchronized void c(Mc.e eVar) {
        p026bb.n.g(eVar, "call");
        this.f7099g.add(eVar);
    }

    public final synchronized ExecutorService d() {
        ExecutorService executorService;
        try {
            if (this.f7096d == null) {
                this.f7096d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Ic.e.N(Ic.e.f7749i + " Dispatcher", false));
            }
            executorService = this.f7096d;
            p026bb.n.d(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final void g(Mc.e.a aVar) {
        p026bb.n.g(aVar, "call");
        aVar.c().decrementAndGet();
        f(this.f7098f, aVar);
    }

    public final void h(Mc.e eVar) {
        p026bb.n.g(eVar, "call");
        f(this.f7099g, eVar);
    }

    public final synchronized List j() {
        List listUnmodifiableList;
        try {
            ArrayDeque arrayDeque = this.f7097e;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(arrayDeque, 10));
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                arrayList.add(((Mc.e.a) it.next()).b());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            p026bb.n.f(listUnmodifiableList, "unmodifiableList(readyAsyncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized List k() {
        List listUnmodifiableList;
        try {
            ArrayDeque arrayDeque = this.f7099g;
            ArrayDeque arrayDeque2 = this.f7098f;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(arrayDeque2, 10));
            Iterator it = arrayDeque2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Mc.e.a) it.next()).b());
            }
            listUnmodifiableList = Collections.unmodifiableList(AbstractC1199u.F0(arrayDeque, arrayList));
            p026bb.n.f(listUnmodifiableList, "unmodifiableList(running…yncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized int l() {
        return this.f7098f.size() + this.f7099g.size();
    }
}
