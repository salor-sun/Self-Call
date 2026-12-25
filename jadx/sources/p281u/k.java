package p281u;

import Ma.D;
import Ma.r;
import Sa.m;
import Y.n;
import androidx.compose.ui.focus.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1954l;
import p170m0.i;
import p170m0.w;
import p170m0.x;
import p198o0.AbstractC2700i;
import p198o0.AbstractC2701i0;
import p198o0.AbstractC2705m;
import p198o0.F0;
import p198o0.G0;
import p198o0.InterfaceC2698h;
import p198o0.InterfaceC2699h0;
import p198o0.InterfaceC2713v;
import p198o0.x0;
import p198o0.y0;
import p296v0.A;
import p296v0.C;
import p309w.h;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3136d0;
import p336xc.InterfaceC3173w0;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AbstractC2705m implements x0, InterfaceC2713v, InterfaceC2698h, InterfaceC2699h0, F0 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final a f43322M = new a(null);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final int f43323N = 8;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p309w.k f43324G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Function1 f43325H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f43326I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private p309w.d f43327J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private i f43328K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final androidx.compose.ui.focus.i f43329L;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements p012ab.a {
        b(Object obj) {
            super(0, obj, k.class, "requestFocus", "requestFocus()Z", 0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((k) this.f27342r).c2());
        }
    }

    static final class c extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43330u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.k f43331v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ h f43332w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ InterfaceC3136d0 f43333x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p309w.k kVar, h hVar, InterfaceC3136d0 interfaceC3136d0, Qa.e eVar) {
            super(2, eVar);
            this.f43331v = kVar;
            this.f43332w = hVar;
            this.f43333x = interfaceC3136d0;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new c(this.f43331v, this.f43332w, this.f43333x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f43330u;
            if (i10 == 0) {
                r.b(obj);
                p309w.k kVar = this.f43331v;
                h hVar = this.f43332w;
                this.f43330u = 1;
                if (kVar.a(hVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            InterfaceC3136d0 interfaceC3136d0 = this.f43333x;
            if (interfaceC3136d0 != null) {
                interfaceC3136d0.a();
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* synthetic */ class d extends AbstractC1954l implements Function2 {
        d(Object obj) {
            super(2, obj, k.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
        }

        public final void J(n nVar, n nVar2) {
            ((k) this.f27342r).b2(nVar, nVar2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            J((n) obj, (n) obj2);
            return D.f10906a;
        }
    }

    static final class e extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43334u;

        e(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return k.this.new e(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f43334u;
            if (i10 == 0) {
                r.b(obj);
                k kVar = k.this;
                this.f43334u = 1;
                if (p254s0.b.b(kVar, null, this, 1, null) == objE) {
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
            return ((e) m(n10, eVar)).t(D.f10906a);
        }
    }

    public /* synthetic */ k(p309w.k kVar, int i10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, i10, function1);
    }

    private final void V1() {
        p309w.d dVar;
        p309w.k kVar = this.f43324G;
        if (kVar != null && (dVar = this.f43327J) != null) {
            kVar.c(new p309w.e(dVar));
        }
        this.f43327J = null;
    }

    private final void W1(boolean z10) {
        p309w.k kVar = this.f43324G;
        if (kVar != null) {
            if (!z10) {
                p309w.d dVar = this.f43327J;
                if (dVar != null) {
                    X1(kVar, new p309w.e(dVar));
                    this.f43327J = null;
                    return;
                }
                return;
            }
            p309w.d dVar2 = this.f43327J;
            if (dVar2 != null) {
                X1(kVar, new p309w.e(dVar2));
                this.f43327J = null;
            }
            p309w.d dVar3 = new p309w.d();
            X1(kVar, dVar3);
            this.f43327J = dVar3;
        }
    }

    private final void X1(final p309w.k kVar, final h hVar) {
        if (!t1()) {
            kVar.c(hVar);
        } else {
            InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) m1().getCoroutineContext().m(InterfaceC3173w0.f45394o);
            AbstractC3149k.d(m1(), null, null, new c(kVar, hVar, interfaceC3173w0 != null ? interfaceC3173w0.S(new Function1() { // from class: u.i
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return k.Y1(kVar, hVar, (Throwable) obj);
                }
            }) : null, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D Y1(p309w.k kVar, h hVar, Throwable th) {
        kVar.c(hVar);
        return D.f10906a;
    }

    private final l Z1() {
        if (t1()) {
            G0.a(this, l.f43336E);
        }
        return null;
    }

    private final void a2() {
        i iVar = this.f43328K;
        if (iVar != null) {
            p026bb.n.d(iVar);
            if (iVar.a()) {
                Z1();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b2(n nVar, n nVar2) {
        boolean zA;
        if (t1() && (zA = nVar2.a()) != nVar.a()) {
            Function1 function1 = this.f43325H;
            if (function1 != null) {
                function1.c(Boolean.valueOf(zA));
            }
            if (zA) {
                AbstractC3149k.d(m1(), null, null, new e(null), 3, null);
                d2();
                a2();
            } else {
                Z1();
            }
            y0.b(this);
            W1(zA);
        }
    }

    private final w d2() {
        final p026bb.D d10 = new p026bb.D();
        AbstractC2701i0.a(this, new p012ab.a() { // from class: u.j
            @Override // p012ab.a
            public final Object invoke() {
                return k.e2(d10, this);
            }
        });
        android.support.v4.media.session.b.a(d10.f27317q);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D e2(p026bb.D d10, k kVar) {
        d10.f27317q = AbstractC2700i.a(kVar, x.a());
        return D.f10906a;
    }

    @Override // p198o0.F0
    public Object I() {
        return f43322M;
    }

    @Override // p198o0.InterfaceC2713v
    public void K(i iVar) {
        this.f43328K = iVar;
        if (this.f43329L.N().a()) {
            if (iVar.a()) {
                a2();
            } else {
                Z1();
            }
        }
    }

    @Override // p198o0.x0
    public void P(C c10) {
        A.n(c10, this.f43329L.N().a());
        A.l(c10, null, new b(this), 1, null);
    }

    public final boolean c2() {
        return androidx.compose.ui.focus.i.b0(this.f43329L, 0, 1, null);
    }

    public final void f2(p309w.k kVar) {
        if (p026bb.n.c(this.f43324G, kVar)) {
            return;
        }
        V1();
        this.f43324G = kVar;
    }

    @Override // p198o0.InterfaceC2699h0
    public void g0() {
        d2();
        this.f43329L.N().a();
    }

    @Override // androidx.compose.ui.e.c
    public boolean r1() {
        return this.f43326I;
    }

    private k(p309w.k kVar, int i10, Function1 function1) {
        this.f43324G = kVar;
        this.f43325H = function1;
        this.f43329L = (androidx.compose.ui.focus.i) M1(j.a(i10, new d(this)));
    }

    @Override // androidx.compose.ui.e.c
    public void y1() {
    }
}
