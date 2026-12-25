package p253s;

import Gc.g;
import Ma.D;
import Ma.r;
import Qa.e;
import Qa.i;
import Sa.m;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f42596a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Gc.a f42597b = g.b(false, 1, null);

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final E f42598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC3173w0 f42599b;

        public a(E e10, InterfaceC3173w0 interfaceC3173w0) {
            this.f42598a = e10;
            this.f42599b = interfaceC3173w0;
        }

        public final boolean a(a aVar) {
            return this.f42598a.compareTo(aVar.f42598a) >= 0;
        }

        public final void b() {
            this.f42599b.j(new F());
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ H f42600A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ Function1 f42601B;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f42602u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f42603v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f42604w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f42605x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private /* synthetic */ Object f42606y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ E f42607z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(E e10, H h10, Function1 function1, e eVar) {
            super(2, eVar);
            this.f42607z = e10;
            this.f42600A = h10;
            this.f42601B = function1;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            b bVar = new b(this.f42607z, this.f42600A, this.f42601B, eVar);
            bVar.f42606y = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [Gc.a, int] */
        @Override // Sa.a
        public final Object t(Object obj) {
            Gc.a aVar;
            a aVar2;
            H h10;
            Function1 function1;
            Throwable th;
            H h11;
            a aVar3;
            Gc.a aVar4;
            Object objE = Ra.b.e();
            ?? r10 = this.f42605x;
            try {
                try {
                    if (r10 == 0) {
                        r.b(obj);
                        N n10 = (N) this.f42606y;
                        E e10 = this.f42607z;
                        i.b bVarM = n10.getCoroutineContext().m(InterfaceC3173w0.f45394o);
                        n.d(bVarM);
                        a aVar5 = new a(e10, (InterfaceC3173w0) bVarM);
                        this.f42600A.f(aVar5);
                        aVar = this.f42600A.f42597b;
                        Function1 function2 = this.f42601B;
                        H h12 = this.f42600A;
                        this.f42606y = aVar5;
                        this.f42602u = aVar;
                        this.f42603v = function2;
                        this.f42604w = h12;
                        this.f42605x = 1;
                        if (aVar.c(null, this) != objE) {
                            aVar2 = aVar5;
                            h10 = h12;
                            function1 = function2;
                        }
                        return objE;
                    }
                    if (r10 != 1) {
                        if (r10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        h11 = (H) this.f42603v;
                        aVar4 = (Gc.a) this.f42602u;
                        aVar3 = (a) this.f42606y;
                        try {
                            r.b(obj);
                            G.a(h11.f42596a, aVar3, null);
                            aVar4.e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            G.a(h11.f42596a, aVar3, null);
                            throw th;
                        }
                    }
                    h10 = (H) this.f42604w;
                    function1 = (Function1) this.f42603v;
                    Gc.a aVar6 = (Gc.a) this.f42602u;
                    aVar2 = (a) this.f42606y;
                    r.b(obj);
                    aVar = aVar6;
                    this.f42606y = aVar2;
                    this.f42602u = aVar;
                    this.f42603v = h10;
                    this.f42604w = null;
                    this.f42605x = 2;
                    Object objC = function1.c(this);
                    if (objC != objE) {
                        h11 = h10;
                        aVar4 = aVar;
                        obj = objC;
                        aVar3 = aVar2;
                        G.a(h11.f42596a, aVar3, null);
                        aVar4.e(null);
                        return obj;
                    }
                    return objE;
                } catch (Throwable th3) {
                    th = th3;
                    h11 = h10;
                    aVar3 = aVar2;
                    G.a(h11.f42596a, aVar3, null);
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

    public static /* synthetic */ Object e(H h10, E e10, Function1 function1, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            e10 = E.Default;
        }
        return h10.d(e10, function1, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(a aVar) {
        a aVar2;
        do {
            aVar2 = (a) this.f42596a.get();
            if (aVar2 != null && !aVar.a(aVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!G.a(this.f42596a, aVar2, aVar));
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    public final Object d(E e10, Function1 function1, e eVar) {
        return O.e(new b(e10, this, function1, null), eVar);
    }
}
