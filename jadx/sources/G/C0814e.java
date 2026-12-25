package G;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;

/* JADX INFO: renamed from: G.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0814e implements InterfaceC0853r0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p012ab.a f5800q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Throwable f5802s;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f5801r = new Object();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final O.a f5803t = a.b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p225q.L f5804u = new p225q.L(0, 1, null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p225q.L f5805v = new p225q.L(0, 1, null);

    /* JADX INFO: renamed from: G.e$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Function1 f5807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC3153m f5808b;

        public b(Function1 function1, InterfaceC3153m interfaceC3153m) {
            this.f5807a = function1;
            this.f5808b = interfaceC3153m;
        }

        public final void a() {
            this.f5807a = null;
            this.f5808b = null;
        }

        public final void b(long j10) {
            InterfaceC3153m interfaceC3153m;
            Object objB;
            Function1 function1 = this.f5807a;
            if (function1 == null || (interfaceC3153m = this.f5808b) == null) {
                return;
            }
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                objB = Ma.q.b(function1.c(Long.valueOf(j10)));
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                objB = Ma.q.b(Ma.r.a(th));
            }
            interfaceC3153m.H(objB);
        }

        public final void c(Throwable th) {
            InterfaceC3153m interfaceC3153m = this.f5808b;
            if (interfaceC3153m != null) {
                Ma.q.a aVar = Ma.q.f10928r;
                interfaceC3153m.H(Ma.q.b(Ma.r.a(th)));
            }
        }
    }

    /* JADX INFO: renamed from: G.e$c */
    static final class c implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ b f5809q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ C0814e f5810r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p026bb.B f5811s;

        c(b bVar, C0814e c0814e, p026bb.B b10) {
            this.f5809q = bVar;
            this.f5810r = c0814e;
            this.f5811s = b10;
        }

        public final void a(Throwable th) {
            int i10;
            this.f5809q.a();
            O.a aVar = this.f5810r.f5803t;
            int i11 = this.f5811s.f27315q;
            do {
                i10 = aVar.get();
            } while (!aVar.compareAndSet(i10, ((i10 >>> 27) & 15) == i11 ? i10 - 1 : i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Throwable) obj);
            return Ma.D.f10906a;
        }
    }

    public C0814e(p012ab.a aVar) {
        this.f5800q = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(Throwable th) {
        int i10;
        synchronized (this.f5801r) {
            try {
                if (this.f5802s != null) {
                    return;
                }
                this.f5802s = th;
                p225q.L l10 = this.f5804u;
                Object[] objArr = l10.f41685a;
                int i11 = l10.f41686b;
                for (int i12 = 0; i12 < i11; i12++) {
                    ((b) objArr[i12]).c(th);
                }
                this.f5804u.n();
                O.a aVar = this.f5803t;
                do {
                    i10 = aVar.get();
                } while (!aVar.compareAndSet(i10, a.d(aVar, ((i10 >>> 27) & 15) + 1, 0)));
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return InterfaceC0853r0.a.a(this, obj, function2);
    }

    @Override // Qa.i
    public Qa.i R0(Qa.i iVar) {
        return InterfaceC0853r0.a.d(this, iVar);
    }

    public final boolean k() {
        return (this.f5803t.get() & 134217727) > 0;
    }

    public final void l(long j10) {
        int i10;
        int i11;
        synchronized (this.f5801r) {
            try {
                p225q.L l10 = this.f5804u;
                this.f5804u = this.f5805v;
                this.f5805v = l10;
                O.a aVar = this.f5803t;
                do {
                    i10 = aVar.get();
                } while (!aVar.compareAndSet(i10, a.d(aVar, ((i10 >>> 27) & 15) + 1, 0)));
                int iD = l10.d();
                for (i11 = 0; i11 < iD; i11++) {
                    ((b) l10.c(i11)).b(j10);
                }
                l10.n();
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Qa.i.b, Qa.i
    public Qa.i.b m(Qa.i.c cVar) {
        return InterfaceC0853r0.a.b(this, cVar);
    }

    @Override // Qa.i
    public Qa.i p0(Qa.i.c cVar) {
        return InterfaceC0853r0.a.c(this, cVar);
    }

    @Override // G.InterfaceC0853r0
    public Object z(Function1 function1, Qa.e eVar) {
        int i10;
        int i11;
        boolean z10 = true;
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        b bVar = new b(function1, c3157o);
        p026bb.B b10 = new p026bb.B();
        b10.f27315q = -1;
        synchronized (this.f5801r) {
            Throwable th = this.f5802s;
            if (th != null) {
                Ma.q.a aVar = Ma.q.f10928r;
                c3157o.H(Ma.q.b(Ma.r.a(th)));
            } else {
                O.a aVar2 = this.f5803t;
                do {
                    i10 = aVar2.get();
                    i11 = i10 + 1;
                } while (!aVar2.compareAndSet(i10, i11));
                if ((134217727 & i11) != 1) {
                    z10 = false;
                }
                b10.f27315q = (i11 >>> 27) & 15;
                this.f5804u.k(bVar);
                c3157o.L(new c(bVar, this, b10));
                if (z10 && this.f5800q != null) {
                    try {
                        this.f5800q.invoke();
                    } catch (Throwable th2) {
                        i(th2);
                    }
                }
            }
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }

    /* JADX INFO: renamed from: G.e$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0076a f5806a = new C0076a(null);

        /* JADX INFO: renamed from: G.e$a$a, reason: collision with other inner class name */
        public static final class C0076a {
            public /* synthetic */ C0076a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0076a() {
            }
        }

        public static O.a b() {
            return c(new O.a(0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int d(O.a aVar, int i10, int i11) {
            return ((i10 & 15) << 27) | (134217727 & i11);
        }

        private static O.a c(O.a aVar) {
            return aVar;
        }
    }
}
