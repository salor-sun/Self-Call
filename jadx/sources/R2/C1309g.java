package R2;

import G1.AbstractC0879a;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicBoolean;
import p023b8.AbstractC1937u;
import p225q.C2856a;

/* JADX INFO: renamed from: R2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1309g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference f15031d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2856a f15029b = new C2856a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2856a f15030c = new C2856a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15028a = new Object();

    /* JADX INFO: renamed from: R2.g$a */
    public interface a {
        com.google.common.util.concurrent.o run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R2.g$b */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f15032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final N6 f15033b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public P6 f15035d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public D1.N.b f15036e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public D1.N.b f15037f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f15038g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public D1.L f15040i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public H6 f15041j;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Deque f15034c = new ArrayDeque();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public D1.N.b f15039h = D1.N.b.f2945b;

        public b(Object obj, N6 n10, P6 p10, D1.N.b bVar) {
            this.f15032a = obj;
            this.f15033b = n10;
            this.f15035d = p10;
            this.f15036e = bVar;
        }
    }

    public C1309g(D3 d10) {
        this.f15031d = new WeakReference(d10);
    }

    public static /* synthetic */ void a(C1309g c1309g, AtomicBoolean atomicBoolean, b bVar, AtomicBoolean atomicBoolean2) {
        synchronized (c1309g.f15028a) {
            try {
                if (atomicBoolean.get()) {
                    atomicBoolean2.set(true);
                } else {
                    c1309g.g(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void b(final C1309g c1309g, a aVar, final AtomicBoolean atomicBoolean, final b bVar, final AtomicBoolean atomicBoolean2) {
        c1309g.getClass();
        aVar.run().l(new Runnable() { // from class: R2.f
            @Override // java.lang.Runnable
            public final void run() {
                C1309g.a(this.f15014q, atomicBoolean, bVar, atomicBoolean2);
            }
        }, com.google.common.util.concurrent.r.a());
    }

    public static /* synthetic */ com.google.common.util.concurrent.o c(C1309g c1309g, C1281c3.g gVar, D1.N.b bVar) {
        D3 d10 = (D3) c1309g.f15031d.get();
        if (d10 != null) {
            d10.F0(gVar, bVar);
        }
        return com.google.common.util.concurrent.i.e();
    }

    public static /* synthetic */ void d(D3 d10, C1281c3.g gVar) {
        if (d10.t0()) {
            return;
        }
        d10.A0(gVar);
    }

    private void g(b bVar) {
        D3 d10 = (D3) this.f15031d.get();
        if (d10 == null) {
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            final a aVar = (a) bVar.f15034c.poll();
            if (aVar == null) {
                bVar.f15038g = false;
                return;
            }
            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            final b bVar2 = bVar;
            G1.Y.f1(d10.X(), d10.L(k(bVar.f15032a), new Runnable() { // from class: R2.e
                @Override // java.lang.Runnable
                public final void run() {
                    C1309g.b(this.f14997q, aVar, atomicBoolean2, bVar2, atomicBoolean);
                }
            }));
            atomicBoolean2.set(false);
            bVar = bVar2;
        }
    }

    public void e(Object obj, C1281c3.g gVar, P6 p10, D1.N.b bVar) {
        synchronized (this.f15028a) {
            try {
                C1281c3.g gVarK = k(obj);
                if (gVarK == null) {
                    this.f15029b.put(obj, gVar);
                    this.f15030c.put(gVar, new b(obj, new N6(), p10, bVar));
                } else {
                    b bVar2 = (b) AbstractC0879a.i((b) this.f15030c.get(gVarK));
                    bVar2.f15035d = p10;
                    bVar2.f15036e = bVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(C1281c3.g gVar, int i10, a aVar) {
        synchronized (this.f15028a) {
            try {
                b bVar = (b) this.f15030c.get(gVar);
                if (bVar != null) {
                    bVar.f15039h = bVar.f15039h.b().a(i10).f();
                    bVar.f15034c.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(final C1281c3.g gVar) {
        synchronized (this.f15028a) {
            try {
                b bVar = (b) this.f15030c.get(gVar);
                if (bVar == null) {
                    return;
                }
                final D1.N.b bVar2 = bVar.f15039h;
                bVar.f15039h = D1.N.b.f2945b;
                bVar.f15034c.add(new a() { // from class: R2.d
                    @Override // R2.C1309g.a
                    public final com.google.common.util.concurrent.o run() {
                        return C1309g.c(this.f14984a, gVar, bVar2);
                    }
                });
                if (bVar.f15038g) {
                    return;
                }
                bVar.f15038g = true;
                g(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public D1.N.b i(C1281c3.g gVar) {
        synchronized (this.f15028a) {
            try {
                b bVar = (b) this.f15030c.get(gVar);
                if (bVar == null) {
                    return null;
                }
                return bVar.f15036e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AbstractC1937u j() {
        AbstractC1937u abstractC1937uZ;
        synchronized (this.f15028a) {
            abstractC1937uZ = AbstractC1937u.z(this.f15029b.values());
        }
        return abstractC1937uZ;
    }

    public C1281c3.g k(Object obj) {
        C1281c3.g gVar;
        synchronized (this.f15028a) {
            gVar = (C1281c3.g) this.f15029b.get(obj);
        }
        return gVar;
    }

    public D1.L l(C1281c3.g gVar) {
        synchronized (this.f15028a) {
            try {
                b bVar = (b) this.f15030c.get(gVar);
                if (bVar == null) {
                    return null;
                }
                return bVar.f15040i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public H6 m(C1281c3.g gVar) {
        synchronized (this.f15028a) {
            try {
                b bVar = (b) this.f15030c.get(gVar);
                if (bVar == null) {
                    return null;
                }
                return bVar.f15041j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public N6 n(C1281c3.g gVar) {
        b bVar;
        synchronized (this.f15028a) {
            bVar = (b) this.f15030c.get(gVar);
        }
        if (bVar != null) {
            return bVar.f15033b;
        }
        return null;
    }

    public N6 o(Object obj) {
        b bVar;
        synchronized (this.f15028a) {
            try {
                C1281c3.g gVarK = k(obj);
                bVar = gVarK != null ? (b) this.f15030c.get(gVarK) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bVar != null) {
            return bVar.f15033b;
        }
        return null;
    }

    public boolean p(C1281c3.g gVar) {
        boolean z10;
        synchronized (this.f15028a) {
            z10 = this.f15030c.get(gVar) != null;
        }
        return z10;
    }

    public boolean q(C1281c3.g gVar, int i10) {
        b bVar;
        synchronized (this.f15028a) {
            bVar = (b) this.f15030c.get(gVar);
        }
        D3 d10 = (D3) this.f15031d.get();
        return bVar != null && bVar.f15036e.c(i10) && d10 != null && d10.j0().Z().c(i10);
    }

    public boolean r(C1281c3.g gVar, int i10) {
        b bVar;
        synchronized (this.f15028a) {
            bVar = (b) this.f15030c.get(gVar);
        }
        return bVar != null && bVar.f15035d.b(i10);
    }

    public boolean s(C1281c3.g gVar, O6 o10) {
        b bVar;
        synchronized (this.f15028a) {
            bVar = (b) this.f15030c.get(gVar);
        }
        return bVar != null && bVar.f15035d.c(o10);
    }

    public void t(final C1281c3.g gVar) {
        synchronized (this.f15028a) {
            try {
                b bVar = (b) this.f15030c.remove(gVar);
                if (bVar == null) {
                    return;
                }
                this.f15029b.remove(bVar.f15032a);
                bVar.f15033b.d();
                final D3 d10 = (D3) this.f15031d.get();
                if (d10 == null || d10.t0()) {
                    return;
                }
                G1.Y.f1(d10.X(), new Runnable() { // from class: R2.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1309g.d(d10, gVar);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u(Object obj) {
        C1281c3.g gVarK = k(obj);
        if (gVarK != null) {
            t(gVarK);
        }
    }

    public void v(C1281c3.g gVar, D1.L l10, D1.N.b bVar) {
        synchronized (this.f15028a) {
            try {
                b bVar2 = (b) this.f15030c.get(gVar);
                if (bVar2 != null) {
                    bVar2.f15040i = l10;
                    bVar2.f15037f = bVar;
                    bVar2.f15041j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w(C1281c3.g gVar, H6 h10) {
        synchronized (this.f15028a) {
            try {
                b bVar = (b) this.f15030c.get(gVar);
                if (bVar != null) {
                    AbstractC0879a.i(bVar.f15040i);
                    bVar.f15041j = h10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
