package p281u;

import Gc.g;
import Ma.D;
import Ma.r;
import Qa.e;
import Qa.i;
import Sa.m;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p253s.G;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f43343a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Gc.a f43344b = g.b(false, 1, null);

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f43345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC3173w0 f43346b;

        public a(q qVar, InterfaceC3173w0 interfaceC3173w0) {
            this.f43345a = qVar;
            this.f43346b = interfaceC3173w0;
        }

        public final boolean a(a aVar) {
            return this.f43345a.compareTo(aVar.f43345a) >= 0;
        }

        public final void b() {
            this.f43346b.j(new r());
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ q f43347A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ s f43348B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        final /* synthetic */ Function2 f43349C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        final /* synthetic */ Object f43350D;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f43351u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f43352v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f43353w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f43354x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f43355y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private /* synthetic */ Object f43356z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q qVar, s sVar, Function2 function2, Object obj, e eVar) {
            super(2, eVar);
            this.f43347A = qVar;
            this.f43348B = sVar;
            this.f43349C = function2;
            this.f43350D = obj;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            b bVar = new b(this.f43347A, this.f43348B, this.f43349C, this.f43350D, eVar);
            bVar.f43356z = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [Gc.a, int] */
        @Override // Sa.a
        public final Object t(Object obj) {
            Gc.a aVar;
            Function2 function2;
            a aVar2;
            s sVar;
            Object obj2;
            Throwable th;
            s sVar2;
            a aVar3;
            Gc.a aVar4;
            Object objE = Ra.b.e();
            ?? r10 = this.f43355y;
            try {
                try {
                    if (r10 == 0) {
                        r.b(obj);
                        N n10 = (N) this.f43356z;
                        q qVar = this.f43347A;
                        i.b bVarM = n10.getCoroutineContext().m(InterfaceC3173w0.f45394o);
                        n.d(bVarM);
                        a aVar5 = new a(qVar, (InterfaceC3173w0) bVarM);
                        this.f43348B.e(aVar5);
                        aVar = this.f43348B.f43344b;
                        function2 = this.f43349C;
                        Object obj3 = this.f43350D;
                        s sVar3 = this.f43348B;
                        this.f43356z = aVar5;
                        this.f43351u = aVar;
                        this.f43352v = function2;
                        this.f43353w = obj3;
                        this.f43354x = sVar3;
                        this.f43355y = 1;
                        if (aVar.c(null, this) != objE) {
                            aVar2 = aVar5;
                            sVar = sVar3;
                            obj2 = obj3;
                        }
                        return objE;
                    }
                    if (r10 != 1) {
                        if (r10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        sVar2 = (s) this.f43352v;
                        aVar4 = (Gc.a) this.f43351u;
                        aVar3 = (a) this.f43356z;
                        try {
                            r.b(obj);
                            G.a(sVar2.f43343a, aVar3, null);
                            aVar4.e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            G.a(sVar2.f43343a, aVar3, null);
                            throw th;
                        }
                    }
                    sVar = (s) this.f43354x;
                    obj2 = this.f43353w;
                    function2 = (Function2) this.f43352v;
                    Gc.a aVar6 = (Gc.a) this.f43351u;
                    aVar2 = (a) this.f43356z;
                    r.b(obj);
                    aVar = aVar6;
                    this.f43356z = aVar2;
                    this.f43351u = aVar;
                    this.f43352v = sVar;
                    this.f43353w = null;
                    this.f43354x = null;
                    this.f43355y = 2;
                    Object objW = function2.w(obj2, this);
                    if (objW != objE) {
                        sVar2 = sVar;
                        aVar4 = aVar;
                        obj = objW;
                        aVar3 = aVar2;
                        G.a(sVar2.f43343a, aVar3, null);
                        aVar4.e(null);
                        return obj;
                    }
                    return objE;
                } catch (Throwable th3) {
                    th = th3;
                    sVar2 = sVar;
                    aVar3 = aVar2;
                    G.a(sVar2.f43343a, aVar3, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r10.e(null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(a aVar) {
        a aVar2;
        do {
            aVar2 = (a) this.f43343a.get();
            if (aVar2 != null && !aVar.a(aVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!G.a(this.f43343a, aVar2, aVar));
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    public final Object d(Object obj, q qVar, Function2 function2, e eVar) {
        return O.e(new b(qVar, this, function2, obj, null), eVar);
    }
}
