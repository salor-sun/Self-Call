package p133j5;

import Ma.j;
import Ma.m;
import Na.O;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import p062e4.d;
import p062e4.k;
import p105h5.t;
import p132j4.g;
import p132j4.n;
import p174m4.i;
import p174m4.l;
import p245r5.D;

/* JADX INFO: renamed from: j5.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2573k implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2579q f38142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D f38143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2578p f38144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f38145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f38146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f38147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f38148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f38149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Lazy f38150i;

    /* JADX INFO: renamed from: j5.k$a */
    public static final class a implements InterfaceC2565c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lazy f38151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lazy f38152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Lazy f38153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Lazy f38154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Lazy f38155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Lazy f38156f;

        a(final C2573k c2573k) {
            m mVar = m.SYNCHRONIZED;
            this.f38151a = j.a(mVar, new p012ab.a() { // from class: j5.e
                @Override // p012ab.a
                public final Object invoke() {
                    return C2573k.a.p(c2573k);
                }
            });
            this.f38152b = j.a(mVar, new p012ab.a() { // from class: j5.f
                @Override // p012ab.a
                public final Object invoke() {
                    return C2573k.a.o(this.f38133q, c2573k);
                }
            });
            this.f38153c = j.a(mVar, new p012ab.a() { // from class: j5.g
                @Override // p012ab.a
                public final Object invoke() {
                    return C2573k.a.r(c2573k);
                }
            });
            this.f38154d = j.a(mVar, new p012ab.a() { // from class: j5.h
                @Override // p012ab.a
                public final Object invoke() {
                    return C2573k.a.q(this.f38136q, c2573k);
                }
            });
            this.f38155e = j.a(mVar, new p012ab.a() { // from class: j5.i
                @Override // p012ab.a
                public final Object invoke() {
                    return C2573k.a.k(c2573k, this);
                }
            });
            this.f38156f = j.a(mVar, new p012ab.a() { // from class: j5.j
                @Override // p012ab.a
                public final Object invoke() {
                    return C2573k.a.j(this.f38140q, c2573k);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final g j(a aVar, C2573k c2573k) {
            p026bb.n.g(aVar, "this$0");
            p026bb.n.g(c2573k, "this$1");
            Map mapL = aVar.l();
            LinkedHashMap linkedHashMap = new LinkedHashMap(O.e(mapL.size()));
            for (Map.Entry entry : mapL.entrySet()) {
                Object key = entry.getKey();
                k kVar = (k) entry.getValue();
                i iVarI = c2573k.f38143b.i(c2573k.f38146e);
                p026bb.n.f(iVarI, "getPooledByteBufferFactory(...)");
                l lVarJ = c2573k.f38143b.j();
                p026bb.n.f(lVarJ, "getPooledByteStreams(...)");
                Executor executorF = c2573k.f38144c.f();
                p026bb.n.f(executorF, "forLocalStorageRead(...)");
                Executor executorB = c2573k.f38144c.b();
                p026bb.n.f(executorB, "forLocalStorageWrite(...)");
                linkedHashMap.put(key, new p105h5.j(kVar, iVarI, lVarJ, executorF, executorB, c2573k.f38145d));
            }
            return g.c(linkedHashMap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map k(C2573k c2573k, a aVar) {
            p026bb.n.g(c2573k, "this$0");
            p026bb.n.g(aVar, "this$1");
            Map map = c2573k.f38149h;
            if (map == null) {
                return O.i();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(O.e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), c2573k.f38142a.a((d) entry.getValue()));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p105h5.j o(a aVar, C2573k c2573k) {
            p026bb.n.g(aVar, "this$0");
            p026bb.n.g(c2573k, "this$1");
            k kVarM = aVar.m();
            i iVarI = c2573k.f38143b.i(c2573k.f38146e);
            p026bb.n.f(iVarI, "getPooledByteBufferFactory(...)");
            l lVarJ = c2573k.f38143b.j();
            p026bb.n.f(lVarJ, "getPooledByteStreams(...)");
            Executor executorF = c2573k.f38144c.f();
            p026bb.n.f(executorF, "forLocalStorageRead(...)");
            Executor executorB = c2573k.f38144c.b();
            p026bb.n.f(executorB, "forLocalStorageWrite(...)");
            return new p105h5.j(kVarM, iVarI, lVarJ, executorF, executorB, c2573k.f38145d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k p(C2573k c2573k) {
            p026bb.n.g(c2573k, "this$0");
            return c2573k.f38142a.a(c2573k.f38147f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p105h5.j q(a aVar, C2573k c2573k) {
            p026bb.n.g(aVar, "this$0");
            p026bb.n.g(c2573k, "this$1");
            k kVarN = aVar.n();
            i iVarI = c2573k.f38143b.i(c2573k.f38146e);
            p026bb.n.f(iVarI, "getPooledByteBufferFactory(...)");
            l lVarJ = c2573k.f38143b.j();
            p026bb.n.f(lVarJ, "getPooledByteStreams(...)");
            Executor executorF = c2573k.f38144c.f();
            p026bb.n.f(executorF, "forLocalStorageRead(...)");
            Executor executorB = c2573k.f38144c.b();
            p026bb.n.f(executorB, "forLocalStorageWrite(...)");
            return new p105h5.j(kVarN, iVarI, lVarJ, executorF, executorB, c2573k.f38145d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k r(C2573k c2573k) {
            p026bb.n.g(c2573k, "this$0");
            return c2573k.f38142a.a(c2573k.f38148g);
        }

        @Override // p133j5.InterfaceC2565c
        public p105h5.j a() {
            return (p105h5.j) this.f38154d.getValue();
        }

        @Override // p133j5.InterfaceC2565c
        public p105h5.j b() {
            return (p105h5.j) this.f38152b.getValue();
        }

        @Override // p133j5.InterfaceC2565c
        public g c() {
            Object value = this.f38156f.getValue();
            p026bb.n.f(value, "getValue(...)");
            return (g) value;
        }

        public Map l() {
            return (Map) this.f38155e.getValue();
        }

        public k m() {
            return (k) this.f38151a.getValue();
        }

        public k n() {
            return (k) this.f38153c.getValue();
        }
    }

    public C2573k(InterfaceC2579q interfaceC2579q, D d10, InterfaceC2578p interfaceC2578p, t tVar, int i10, d dVar, d dVar2, Map map) {
        p026bb.n.g(interfaceC2579q, "fileCacheFactory");
        p026bb.n.g(d10, "poolFactory");
        p026bb.n.g(interfaceC2578p, "executorSupplier");
        p026bb.n.g(tVar, "imageCacheStatsTracker");
        p026bb.n.g(dVar, "mainDiskCacheConfig");
        p026bb.n.g(dVar2, "smallImageDiskCacheConfig");
        this.f38142a = interfaceC2579q;
        this.f38143b = d10;
        this.f38144c = interfaceC2578p;
        this.f38145d = tVar;
        this.f38146e = i10;
        this.f38147f = dVar;
        this.f38148g = dVar2;
        this.f38149h = map;
        this.f38150i = j.a(m.SYNCHRONIZED, new p012ab.a() { // from class: j5.d
            @Override // p012ab.a
            public final Object invoke() {
                return C2573k.j(this.f38131q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a j(C2573k c2573k) {
        p026bb.n.g(c2573k, "this$0");
        return new a(c2573k);
    }

    private final InterfaceC2565c l() {
        return (InterfaceC2565c) this.f38150i.getValue();
    }

    @Override // p132j4.n
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public InterfaceC2565c get() {
        return l();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2573k(InterfaceC2579q interfaceC2579q, InterfaceC2583v interfaceC2583v) {
        this(interfaceC2579q, interfaceC2583v.u(), interfaceC2583v.I(), interfaceC2583v.C(), interfaceC2583v.v(), interfaceC2583v.e(), interfaceC2583v.k(), interfaceC2583v.j());
        p026bb.n.g(interfaceC2579q, "fileCacheFactory");
        p026bb.n.g(interfaceC2583v, "config");
    }
}
