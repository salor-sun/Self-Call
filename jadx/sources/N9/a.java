package N9;

import Ma.D;
import Ma.q;
import Ma.r;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3149k;
import p336xc.C3157o;
import p336xc.C3160p0;
import p336xc.InterfaceC3153m;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements N9.c, M9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f11593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f11594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M9.d f11595c;

    /* JADX INFO: renamed from: N9.a$a, reason: collision with other inner class name */
    static final class C0166a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f11596u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f11597v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f11598w;

        /* JADX INFO: renamed from: N9.a$a$a, reason: collision with other inner class name */
        public static final class C0167a implements M9.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3153m f11600a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ M9.a f11601b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f11602c;

            public C0167a(InterfaceC3153m interfaceC3153m, M9.a aVar, a aVar2) {
                this.f11600a = interfaceC3153m;
                this.f11601b = aVar;
                this.f11602c = aVar2;
            }

            @Override // M9.e
            public void a(androidx.appcompat.app.c cVar) {
                Object objB;
                p026bb.n.g(cVar, "activity");
                if (this.f11600a.b()) {
                    this.f11601b.b(this);
                    InterfaceC3153m interfaceC3153m = this.f11600a;
                    try {
                        q.a aVar = q.f10928r;
                        this.f11602c.f11593a.p(cVar);
                        objB = q.b(D.f10906a);
                    } catch (Throwable th) {
                        q.a aVar2 = q.f10928r;
                        objB = q.b(r.a(th));
                    }
                    interfaceC3153m.H(objB);
                }
            }
        }

        /* JADX INFO: renamed from: N9.a$a$b */
        public static final class b implements Function1 {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ M9.a f11603q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ C0167a f11604r;

            public b(M9.a aVar, C0167a c0167a) {
                this.f11603q = aVar;
                this.f11604r = c0167a;
            }

            public final void a(Throwable th) {
                this.f11603q.b(this.f11604r);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((Throwable) obj);
                return D.f10906a;
            }
        }

        C0166a(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new C0166a(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f11598w;
            if (i10 == 0) {
                r.b(obj);
                a aVar = a.this;
                this.f11596u = aVar;
                this.f11597v = aVar;
                this.f11598w = 1;
                C3157o c3157o = new C3157o(Ra.b.c(this), 1);
                c3157o.D();
                C0167a c0167a = new C0167a(c3157o, aVar, aVar);
                aVar.a(c0167a);
                c3157o.L(new b(aVar, c0167a));
                Object objW = c3157o.w();
                if (objW == Ra.b.e()) {
                    Sa.h.c(this);
                }
                if (objW == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((C0166a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final class b implements M9.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3153m f11605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ M9.a f11606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f11607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f11608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f11609e;

        public b(InterfaceC3153m interfaceC3153m, M9.a aVar, a aVar2, d dVar, e eVar) {
            this.f11605a = interfaceC3153m;
            this.f11606b = aVar;
            this.f11607c = aVar2;
            this.f11608d = dVar;
            this.f11609e = eVar;
        }

        @Override // M9.e
        public void a(androidx.appcompat.app.c cVar) {
            Object objB;
            p026bb.n.g(cVar, "activity");
            if (this.f11605a.b()) {
                this.f11606b.b(this);
                InterfaceC3153m interfaceC3153m = this.f11605a;
                try {
                    q.a aVar = q.f10928r;
                    objB = q.b(this.f11607c.f11593a.n("AppContext_rq#" + this.f11607c.f11594b.getAndIncrement(), cVar, this.f11608d, this.f11609e));
                } catch (Throwable th) {
                    q.a aVar2 = q.f10928r;
                    objB = q.b(r.a(th));
                }
                interfaceC3153m.H(objB);
            }
        }
    }

    public static final class c implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ M9.a f11610q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b f11611r;

        public c(M9.a aVar, b bVar) {
            this.f11610q = aVar;
            this.f11611r = bVar;
        }

        public final void a(Throwable th) {
            this.f11610q.b(this.f11611r);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Throwable) obj);
            return D.f10906a;
        }
    }

    public a(Y9.b bVar) {
        p026bb.n.g(bVar, "currentActivityProvider");
        this.f11593a = new k(bVar);
        this.f11594b = new AtomicInteger();
        this.f11595c = new M9.d();
        AbstractC3149k.d(C3160p0.f45382q, null, null, new C0166a(null), 3, null);
    }

    @Override // M9.a
    public void a(M9.e eVar) {
        p026bb.n.g(eVar, "listener");
        this.f11595c.a(eVar);
    }

    @Override // M9.a
    public void b(M9.e eVar) {
        p026bb.n.g(eVar, "listener");
        this.f11595c.b(eVar);
    }

    @Override // N9.c
    public Object c(d dVar, e eVar, Qa.e eVar2) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar2), 1);
        c3157o.D();
        b bVar = new b(c3157o, this, this, dVar, eVar);
        a(bVar);
        c3157o.L(new c(this, bVar));
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar2);
        }
        return objW;
    }

    public final void f(int i10, int i11, Intent intent) {
        this.f11593a.g(i10, i11, intent);
    }

    public final void g(androidx.appcompat.app.c cVar) {
        p026bb.n.g(cVar, "activity");
        this.f11593a.m(cVar);
    }

    public final void h(androidx.appcompat.app.c cVar) {
        p026bb.n.g(cVar, "activity");
        this.f11595c.f(cVar);
    }
}
