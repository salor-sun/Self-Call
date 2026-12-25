package F3;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class k implements m, H3.h.a, p.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f5276i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f5277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f5278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H3.h f5279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f5280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f5281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f5282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f5283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final F3.a f5284h;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.e f5285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p073f1.e f5286b = p005a4.a.d(150, new C0072a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5287c;

        /* JADX INFO: renamed from: F3.k$a$a, reason: collision with other inner class name */
        class C0072a implements a4.a.d {
            C0072a() {
            }

            @Override // a4.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h create() {
                a aVar = a.this;
                return new h(aVar.f5285a, aVar.f5286b);
            }
        }

        a(h.e eVar) {
            this.f5285a = eVar;
        }

        h a(com.bumptech.glide.e eVar, Object obj, n nVar, D3.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, j jVar, Map map, boolean z10, boolean z11, boolean z12, D3.h hVar2, h.b bVar) {
            h hVar3 = (h) Z3.k.d((h) this.f5286b.b());
            int i12 = this.f5287c;
            this.f5287c = i12 + 1;
            return hVar3.w(eVar, obj, nVar, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, z12, hVar2, bVar, i12);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final I3.a f5289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final I3.a f5290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final I3.a f5291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final I3.a f5292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final m f5293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final p.a f5294f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final p073f1.e f5295g = p005a4.a.d(150, new a());

        class a implements a4.a.d {
            a() {
            }

            @Override // a4.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l create() {
                b bVar = b.this;
                return new l(bVar.f5289a, bVar.f5290b, bVar.f5291c, bVar.f5292d, bVar.f5293e, bVar.f5294f, bVar.f5295g);
            }
        }

        b(I3.a aVar, I3.a aVar2, I3.a aVar3, I3.a aVar4, m mVar, p.a aVar5) {
            this.f5289a = aVar;
            this.f5290b = aVar2;
            this.f5291c = aVar3;
            this.f5292d = aVar4;
            this.f5293e = mVar;
            this.f5294f = aVar5;
        }

        l a(D3.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((l) Z3.k.d((l) this.f5295g.b())).l(fVar, z10, z11, z12, z13);
        }
    }

    private static class c implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H3.a.InterfaceC0086a f5297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile H3.a f5298b;

        c(H3.a.InterfaceC0086a interfaceC0086a) {
            this.f5297a = interfaceC0086a;
        }

        @Override // F3.h.e
        public H3.a a() {
            if (this.f5298b == null) {
                synchronized (this) {
                    try {
                        if (this.f5298b == null) {
                            this.f5298b = this.f5297a.build();
                        }
                        if (this.f5298b == null) {
                            this.f5298b = new H3.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f5298b;
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f5299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V3.g f5300b;

        d(V3.g gVar, l lVar) {
            this.f5300b = gVar;
            this.f5299a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.f5299a.r(this.f5300b);
            }
        }
    }

    public k(H3.h hVar, H3.a.InterfaceC0086a interfaceC0086a, I3.a aVar, I3.a aVar2, I3.a aVar3, I3.a aVar4, boolean z10) {
        this(hVar, interfaceC0086a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z10);
    }

    private p f(D3.f fVar) {
        v vVarE = this.f5279c.e(fVar);
        if (vVarE == null) {
            return null;
        }
        return vVarE instanceof p ? (p) vVarE : new p(vVarE, true, true, fVar, this);
    }

    private p h(D3.f fVar) {
        p pVarE = this.f5284h.e(fVar);
        if (pVarE != null) {
            pVarE.c();
        }
        return pVarE;
    }

    private p i(D3.f fVar) {
        p pVarF = f(fVar);
        if (pVarF != null) {
            pVarF.c();
            this.f5284h.a(fVar, pVarF);
        }
        return pVarF;
    }

    private p j(n nVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        p pVarH = h(nVar);
        if (pVarH != null) {
            if (f5276i) {
                k("Loaded resource from active resources", j10, nVar);
            }
            return pVarH;
        }
        p pVarI = i(nVar);
        if (pVarI == null) {
            return null;
        }
        if (f5276i) {
            k("Loaded resource from cache", j10, nVar);
        }
        return pVarI;
    }

    private static void k(String str, long j10, D3.f fVar) {
        Log.v("Engine", str + " in " + Z3.g.a(j10) + "ms, key: " + fVar);
    }

    private d m(com.bumptech.glide.e eVar, Object obj, D3.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, j jVar, Map map, boolean z10, boolean z11, D3.h hVar2, boolean z12, boolean z13, boolean z14, boolean z15, V3.g gVar, Executor executor, n nVar, long j10) {
        l lVarA = this.f5277a.a(nVar, z15);
        if (lVarA != null) {
            lVarA.d(gVar, executor);
            if (f5276i) {
                k("Added to existing load", j10, nVar);
            }
            return new d(gVar, lVarA);
        }
        l lVarA2 = this.f5280d.a(nVar, z12, z13, z14, z15);
        h hVarA = this.f5283g.a(eVar, obj, nVar, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, z15, hVar2, lVarA2);
        this.f5277a.c(nVar, lVarA2);
        lVarA2.d(gVar, executor);
        lVarA2.s(hVarA);
        if (f5276i) {
            k("Started new load", j10, nVar);
        }
        return new d(gVar, lVarA2);
    }

    @Override // F3.m
    public synchronized void a(l lVar, D3.f fVar) {
        this.f5277a.d(fVar, lVar);
    }

    @Override // H3.h.a
    public void b(v vVar) {
        this.f5281e.a(vVar, true);
    }

    @Override // F3.p.a
    public void c(D3.f fVar, p pVar) {
        this.f5284h.d(fVar);
        if (pVar.e()) {
            this.f5279c.d(fVar, pVar);
        } else {
            this.f5281e.a(pVar, false);
        }
    }

    @Override // F3.m
    public synchronized void d(l lVar, D3.f fVar, p pVar) {
        if (pVar != null) {
            try {
                if (pVar.e()) {
                    this.f5284h.a(fVar, pVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5277a.d(fVar, lVar);
    }

    public void e() {
        this.f5282f.a().clear();
    }

    public d g(com.bumptech.glide.e eVar, Object obj, D3.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, j jVar, Map map, boolean z10, boolean z11, D3.h hVar2, boolean z12, boolean z13, boolean z14, boolean z15, V3.g gVar, Executor executor) {
        long jB = f5276i ? Z3.g.b() : 0L;
        n nVarA = this.f5278b.a(obj, fVar, i10, i11, map, cls, cls2, hVar2);
        synchronized (this) {
            try {
                p pVarJ = j(nVarA, z12, jB);
                if (pVarJ == null) {
                    return m(eVar, obj, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, hVar2, z12, z13, z14, z15, gVar, executor, nVarA, jB);
                }
                gVar.a(pVarJ, D3.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(v vVar) {
        if (!(vVar instanceof p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((p) vVar).f();
    }

    k(H3.h hVar, H3.a.InterfaceC0086a interfaceC0086a, I3.a aVar, I3.a aVar2, I3.a aVar3, I3.a aVar4, s sVar, o oVar, F3.a aVar5, b bVar, a aVar6, y yVar, boolean z10) {
        this.f5279c = hVar;
        c cVar = new c(interfaceC0086a);
        this.f5282f = cVar;
        F3.a aVar7 = aVar5 == null ? new F3.a(z10) : aVar5;
        this.f5284h = aVar7;
        aVar7.f(this);
        this.f5278b = oVar == null ? new o() : oVar;
        this.f5277a = sVar == null ? new s() : sVar;
        this.f5280d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f5283g = aVar6 == null ? new a(cVar) : aVar6;
        this.f5281e = yVar == null ? new y() : yVar;
        hVar.c(this);
    }
}
