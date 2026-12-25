package F3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class l implements h.b, a4.a.f {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final c f5302P = new c();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final AtomicInteger f5303A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private D3.f f5304B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f5305C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f5306D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f5307E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f5308F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private v f5309G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    D3.a f5310H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f5311I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    q f5312J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f5313K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    p f5314L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private h f5315M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private volatile boolean f5316N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f5317O;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final e f5318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p005a4.c f5319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p.a f5320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p073f1.e f5321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c f5322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final m f5323v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final I3.a f5324w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final I3.a f5325x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final I3.a f5326y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final I3.a f5327z;

    private class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final V3.g f5328q;

        a(V3.g gVar) {
            this.f5328q = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f5328q.d()) {
                synchronized (l.this) {
                    try {
                        if (l.this.f5318q.b(this.f5328q)) {
                            l.this.e(this.f5328q);
                        }
                        l.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final V3.g f5330q;

        b(V3.g gVar) {
            this.f5330q = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f5330q.d()) {
                synchronized (l.this) {
                    try {
                        if (l.this.f5318q.b(this.f5330q)) {
                            l.this.f5314L.c();
                            l.this.g(this.f5330q);
                            l.this.r(this.f5330q);
                        }
                        l.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    static class c {
        c() {
        }

        public p a(v vVar, boolean z10, D3.f fVar, p.a aVar) {
            return new p(vVar, z10, true, fVar, aVar);
        }
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final V3.g f5332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f5333b;

        d(V3.g gVar, Executor executor) {
            this.f5332a = gVar;
            this.f5333b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f5332a.equals(((d) obj).f5332a);
            }
            return false;
        }

        public int hashCode() {
            return this.f5332a.hashCode();
        }
    }

    static final class e implements Iterable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f5334q;

        e() {
            this(new ArrayList(2));
        }

        private static d j(V3.g gVar) {
            return new d(gVar, Z3.e.a());
        }

        void a(V3.g gVar, Executor executor) {
            this.f5334q.add(new d(gVar, executor));
        }

        boolean b(V3.g gVar) {
            return this.f5334q.contains(j(gVar));
        }

        void clear() {
            this.f5334q.clear();
        }

        e f() {
            return new e(new ArrayList(this.f5334q));
        }

        boolean isEmpty() {
            return this.f5334q.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f5334q.iterator();
        }

        void n(V3.g gVar) {
            this.f5334q.remove(j(gVar));
        }

        int size() {
            return this.f5334q.size();
        }

        e(List list) {
            this.f5334q = list;
        }
    }

    l(I3.a aVar, I3.a aVar2, I3.a aVar3, I3.a aVar4, m mVar, p.a aVar5, p073f1.e eVar) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, eVar, f5302P);
    }

    private I3.a j() {
        if (this.f5306D) {
            return this.f5326y;
        }
        return this.f5307E ? this.f5327z : this.f5325x;
    }

    private boolean m() {
        return this.f5313K || this.f5311I || this.f5316N;
    }

    private synchronized void q() {
        if (this.f5304B == null) {
            throw new IllegalArgumentException();
        }
        this.f5318q.clear();
        this.f5304B = null;
        this.f5314L = null;
        this.f5309G = null;
        this.f5313K = false;
        this.f5316N = false;
        this.f5311I = false;
        this.f5317O = false;
        this.f5315M.F(false);
        this.f5315M = null;
        this.f5312J = null;
        this.f5310H = null;
        this.f5321t.a(this);
    }

    @Override // F3.h.b
    public void a(v vVar, D3.a aVar, boolean z10) {
        synchronized (this) {
            this.f5309G = vVar;
            this.f5310H = aVar;
            this.f5317O = z10;
        }
        o();
    }

    @Override // F3.h.b
    public void b(q qVar) {
        synchronized (this) {
            this.f5312J = qVar;
        }
        n();
    }

    @Override // F3.h.b
    public void c(h hVar) {
        j().execute(hVar);
    }

    synchronized void d(V3.g gVar, Executor executor) {
        try {
            this.f5319r.c();
            this.f5318q.a(gVar, executor);
            if (this.f5311I) {
                k(1);
                executor.execute(new b(gVar));
            } else if (this.f5313K) {
                k(1);
                executor.execute(new a(gVar));
            } else {
                Z3.k.a(!this.f5316N, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    void e(V3.g gVar) {
        try {
            gVar.b(this.f5312J);
        } catch (Throwable th) {
            throw new F3.b(th);
        }
    }

    @Override // a4.a.f
    public p005a4.c f() {
        return this.f5319r;
    }

    void g(V3.g gVar) {
        try {
            gVar.a(this.f5314L, this.f5310H, this.f5317O);
        } catch (Throwable th) {
            throw new F3.b(th);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.f5316N = true;
        this.f5315M.j();
        this.f5323v.a(this, this.f5304B);
    }

    void i() {
        p pVar;
        synchronized (this) {
            try {
                this.f5319r.c();
                Z3.k.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.f5303A.decrementAndGet();
                Z3.k.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    pVar = this.f5314L;
                    q();
                } else {
                    pVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pVar != null) {
            pVar.f();
        }
    }

    synchronized void k(int i10) {
        p pVar;
        Z3.k.a(m(), "Not yet complete!");
        if (this.f5303A.getAndAdd(i10) == 0 && (pVar = this.f5314L) != null) {
            pVar.c();
        }
    }

    synchronized l l(D3.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f5304B = fVar;
        this.f5305C = z10;
        this.f5306D = z11;
        this.f5307E = z12;
        this.f5308F = z13;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f5319r.c();
                if (this.f5316N) {
                    q();
                    return;
                }
                if (this.f5318q.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f5313K) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f5313K = true;
                D3.f fVar = this.f5304B;
                e<d> eVarF = this.f5318q.f();
                k(eVarF.size() + 1);
                this.f5323v.d(this, fVar, null);
                for (d dVar : eVarF) {
                    dVar.f5333b.execute(new a(dVar.f5332a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void o() {
        synchronized (this) {
            try {
                this.f5319r.c();
                if (this.f5316N) {
                    this.f5309G.recycle();
                    q();
                    return;
                }
                if (this.f5318q.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f5311I) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f5314L = this.f5322u.a(this.f5309G, this.f5305C, this.f5304B, this.f5320s);
                this.f5311I = true;
                e<d> eVarF = this.f5318q.f();
                k(eVarF.size() + 1);
                this.f5323v.d(this, this.f5304B, this.f5314L);
                for (d dVar : eVarF) {
                    dVar.f5333b.execute(new b(dVar.f5332a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        return this.f5308F;
    }

    synchronized void r(V3.g gVar) {
        try {
            this.f5319r.c();
            this.f5318q.n(gVar);
            if (this.f5318q.isEmpty()) {
                h();
                if (this.f5311I || this.f5313K) {
                    if (this.f5303A.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(h hVar) {
        try {
            this.f5315M = hVar;
            (hVar.M() ? this.f5324w : j()).execute(hVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    l(I3.a aVar, I3.a aVar2, I3.a aVar3, I3.a aVar4, m mVar, p.a aVar5, p073f1.e eVar, c cVar) {
        this.f5318q = new e();
        this.f5319r = p005a4.c.a();
        this.f5303A = new AtomicInteger();
        this.f5324w = aVar;
        this.f5325x = aVar2;
        this.f5326y = aVar3;
        this.f5327z = aVar4;
        this.f5323v = mVar;
        this.f5320s = aVar5;
        this.f5321t = eVar;
        this.f5322u = cVar;
    }
}
