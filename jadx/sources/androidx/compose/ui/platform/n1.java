package androidx.compose.ui.platform;

import G.AbstractC0806b0;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.InterfaceC0870x;
import android.view.View;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1807o;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
final class n1 implements InterfaceC0870x, InterfaceC1807o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AndroidComposeView f22473q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC0870x f22474r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22475s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AbstractC1803k f22476t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Function2 f22477u = C1712o0.f22489a.a();

    static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2 f22479s;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.n1$a$a, reason: collision with other inner class name */
        static final class C0312a extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ n1 f22480r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Function2 f22481s;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.n1$a$a$a, reason: collision with other inner class name */
            static final class C0313a extends Sa.m implements Function2 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f22482u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ n1 f22483v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0313a(n1 n1Var, Qa.e eVar) {
                    super(2, eVar);
                    this.f22483v = n1Var;
                }

                @Override // Sa.a
                public final Qa.e m(Object obj, Qa.e eVar) {
                    return new C0313a(this.f22483v, eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    Object objE = Ra.b.e();
                    int i10 = this.f22482u;
                    if (i10 == 0) {
                        Ma.r.b(obj);
                        AndroidComposeView androidComposeViewH = this.f22483v.H();
                        this.f22482u = 1;
                        if (androidComposeViewH.g0(this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ma.r.b(obj);
                    }
                    return Ma.D.f10906a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
                public final Object w(p336xc.N n10, Qa.e eVar) {
                    return ((C0313a) m(n10, eVar)).t(Ma.D.f10906a);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.n1$a$a$b */
            static final class b extends Sa.m implements Function2 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f22484u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ n1 f22485v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(n1 n1Var, Qa.e eVar) {
                    super(2, eVar);
                    this.f22485v = n1Var;
                }

                @Override // Sa.a
                public final Qa.e m(Object obj, Qa.e eVar) {
                    return new b(this.f22485v, eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    Object objE = Ra.b.e();
                    int i10 = this.f22484u;
                    if (i10 == 0) {
                        Ma.r.b(obj);
                        AndroidComposeView androidComposeViewH = this.f22485v.H();
                        this.f22484u = 1;
                        if (androidComposeViewH.h0(this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ma.r.b(obj);
                    }
                    return Ma.D.f10906a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
                public final Object w(p336xc.N n10, Qa.e eVar) {
                    return ((b) m(n10, eVar)).t(Ma.D.f10906a);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.n1$a$a$c */
            static final class c extends p026bb.p implements Function2 {

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ n1 f22486r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ Function2 f22487s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(n1 n1Var, Function2 function2) {
                    super(2);
                    this.f22486r = n1Var;
                    this.f22487s = function2;
                }

                public final void a(InterfaceC0838m interfaceC0838m, int i10) {
                    if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                        interfaceC0838m.M();
                        return;
                    }
                    if (AbstractC0867w.L()) {
                        AbstractC0867w.U(-280240369, i10, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:139)");
                    }
                    N.a(this.f22486r.H(), this.f22487s, interfaceC0838m, 0);
                    if (AbstractC0867w.L()) {
                        AbstractC0867w.T();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                    a((InterfaceC0838m) obj, ((Number) obj2).intValue());
                    return Ma.D.f10906a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0312a(n1 n1Var, Function2 function2) {
                super(2);
                this.f22480r = n1Var;
                this.f22481s = function2;
            }

            public final void a(InterfaceC0838m interfaceC0838m, int i10) {
                if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                    interfaceC0838m.M();
                    return;
                }
                if (AbstractC0867w.L()) {
                    AbstractC0867w.U(1330788943, i10, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:123)");
                }
                Object tag = this.f22480r.H().getTag(T.j.f16492J);
                Set set = p026bb.J.o(tag) ? (Set) tag : null;
                if (set == null) {
                    Object parent = this.f22480r.H().getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(T.j.f16492J) : null;
                    set = p026bb.J.o(tag2) ? (Set) tag2 : null;
                }
                if (set != null) {
                    set.add(interfaceC0838m.D());
                    interfaceC0838m.y();
                }
                AndroidComposeView androidComposeViewH = this.f22480r.H();
                boolean zE = interfaceC0838m.E(this.f22480r);
                n1 n1Var = this.f22480r;
                Object objC = interfaceC0838m.C();
                if (zE || objC == InterfaceC0838m.f5942a.a()) {
                    objC = new C0313a(n1Var, null);
                    interfaceC0838m.u(objC);
                }
                AbstractC0806b0.d(androidComposeViewH, (Function2) objC, interfaceC0838m, 0);
                AndroidComposeView androidComposeViewH2 = this.f22480r.H();
                boolean zE2 = interfaceC0838m.E(this.f22480r);
                n1 n1Var2 = this.f22480r;
                Object objC2 = interfaceC0838m.C();
                if (zE2 || objC2 == InterfaceC0838m.f5942a.a()) {
                    objC2 = new b(n1Var2, null);
                    interfaceC0838m.u(objC2);
                }
                AbstractC0806b0.d(androidComposeViewH2, (Function2) objC2, interfaceC0838m, 0);
                G.H.c(S.o.c().d(set), O.g.e(-280240369, true, new c(this.f22480r, this.f22481s), interfaceC0838m, 54), interfaceC0838m, G.X0.f5756i | 48);
                if (AbstractC0867w.L()) {
                    AbstractC0867w.T();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                a((InterfaceC0838m) obj, ((Number) obj2).intValue());
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2) {
            super(1);
            this.f22479s = function2;
        }

        public final void a(AndroidComposeView.b bVar) {
            if (n1.this.f22475s) {
                return;
            }
            AbstractC1803k abstractC1803kY = bVar.a().y();
            n1.this.f22477u = this.f22479s;
            if (n1.this.f22476t == null) {
                n1.this.f22476t = abstractC1803kY;
                abstractC1803kY.a(n1.this);
            } else if (abstractC1803kY.b().f(AbstractC1803k.b.CREATED)) {
                n1.this.G().k(O.g.c(1330788943, true, new C0312a(n1.this, this.f22479s)));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((AndroidComposeView.b) obj);
            return Ma.D.f10906a;
        }
    }

    public n1(AndroidComposeView androidComposeView, InterfaceC0870x interfaceC0870x) {
        this.f22473q = androidComposeView;
        this.f22474r = interfaceC0870x;
    }

    public final InterfaceC0870x G() {
        return this.f22474r;
    }

    public final AndroidComposeView H() {
        return this.f22473q;
    }

    @Override // G.InterfaceC0870x
    public void a() {
        if (!this.f22475s) {
            this.f22475s = true;
            this.f22473q.getView().setTag(T.j.f16493K, null);
            AbstractC1803k abstractC1803k = this.f22476t;
            if (abstractC1803k != null) {
                abstractC1803k.d(this);
            }
        }
        this.f22474r.a();
    }

    @Override // androidx.lifecycle.InterfaceC1807o
    public void j(androidx.lifecycle.r rVar, AbstractC1803k.a aVar) {
        if (aVar == AbstractC1803k.a.ON_DESTROY) {
            a();
        } else {
            if (aVar != AbstractC1803k.a.ON_CREATE || this.f22475s) {
                return;
            }
            k(this.f22477u);
        }
    }

    @Override // G.InterfaceC0870x
    public void k(Function2 function2) {
        this.f22473q.setOnViewTreeOwnersAvailable(new a(function2));
    }
}
