package androidx.compose.ui.platform;

import G.AbstractC0806b0;
import G.AbstractC0807b1;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.InterfaceC0877z0;
import G.W1;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G.W0 f22274a = G.H.h(null, a.f22280r, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final G.W0 f22275b = G.H.j(b.f22281r);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final G.W0 f22276c = G.H.i(e.f22284r);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final G.W0 f22277d = G.H.j(c.f22282r);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final G.W0 f22278e = G.H.j(d.f22283r);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final G.W0 f22279f = G.H.j(f.f22285r);

    static final class a extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f22280r = new a();

        a() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke() {
            N.i("LocalConfiguration");
            throw new Ma.g();
        }
    }

    static final class b extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f22281r = new b();

        b() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke() {
            N.i("LocalContext");
            throw new Ma.g();
        }
    }

    static final class c extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final c f22282r = new c();

        c() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p268t0.a invoke() {
            N.i("LocalImageVectorCache");
            throw new Ma.g();
        }
    }

    static final class d extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final d f22283r = new d();

        d() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p268t0.b invoke() {
            N.i("LocalResourceIdCache");
            throw new Ma.g();
        }
    }

    static final class e extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final e f22284r = new e();

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Resources c(G.E e10) {
            e10.f(N.f());
            return ((Context) e10.f(N.g())).getResources();
        }
    }

    static final class f extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final f f22285r = new f();

        f() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            N.i("LocalView");
            throw new Ma.g();
        }
    }

    static final class g extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC0877z0 f22286r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(InterfaceC0877z0 interfaceC0877z0) {
            super(1);
            this.f22286r = interfaceC0877z0;
        }

        public final void a(Configuration configuration) {
            N.c(this.f22286r, new Configuration(configuration));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Configuration) obj);
            return Ma.D.f10906a;
        }
    }

    static final class h extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ C1721t0 f22287r;

        public static final class a implements G.X {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C1721t0 f22288a;

            public a(C1721t0 c1721t0) {
                this.f22288a = c1721t0;
            }

            @Override // G.X
            public void a() {
                this.f22288a.e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(C1721t0 c1721t0) {
            super(1);
            this.f22287r = c1721t0;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final G.X c(G.Y y10) {
            return new a(this.f22287r);
        }
    }

    static final class i extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f22289r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ U f22290s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2 f22291t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(AndroidComposeView androidComposeView, U u10, Function2 function2) {
            super(2);
            this.f22289r = androidComposeView;
            this.f22290s = u10;
            this.f22291t = function2;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(1059770793, i10, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:144)");
            }
            AbstractC1716q0.a(this.f22289r, this.f22290s, this.f22291t, interfaceC0838m, 0);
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

    static final class j extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f22292r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2 f22293s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f22294t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(AndroidComposeView androidComposeView, Function2 function2, int i10) {
            super(2);
            this.f22292r = androidComposeView;
            this.f22293s = function2;
            this.f22294t = i10;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            N.a(this.f22292r, this.f22293s, interfaceC0838m, AbstractC0807b1.a(this.f22294t | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    static final class k extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Context f22295r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l f22296s;

        public static final class a implements G.X {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f22297a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f22298b;

            public a(Context context, l lVar) {
                this.f22297a = context;
                this.f22298b = lVar;
            }

            @Override // G.X
            public void a() {
                this.f22297a.getApplicationContext().unregisterComponentCallbacks(this.f22298b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Context context, l lVar) {
            super(1);
            this.f22295r = context;
            this.f22296s = lVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final G.X c(G.Y y10) {
            this.f22295r.getApplicationContext().registerComponentCallbacks(this.f22296s);
            return new a(this.f22295r, this.f22296s);
        }
    }

    public static final class l implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Configuration f22299q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p268t0.a f22300r;

        l(Configuration configuration, p268t0.a aVar) {
            this.f22299q = configuration;
            this.f22300r = aVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f22300r.b(this.f22299q.updateFrom(configuration));
            this.f22299q.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f22300r.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            this.f22300r.a();
        }
    }

    static final class m extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Context f22301r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ n f22302s;

        public static final class a implements G.X {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f22303a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f22304b;

            public a(Context context, n nVar) {
                this.f22303a = context;
                this.f22304b = nVar;
            }

            @Override // G.X
            public void a() {
                this.f22303a.getApplicationContext().unregisterComponentCallbacks(this.f22304b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Context context, n nVar) {
            super(1);
            this.f22301r = context;
            this.f22302s = nVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final G.X c(G.Y y10) {
            this.f22301r.getApplicationContext().registerComponentCallbacks(this.f22302s);
            return new a(this.f22301r, this.f22302s);
        }
    }

    public static final class n implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p268t0.b f22305q;

        n(p268t0.b bVar) {
            this.f22305q = bVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f22305q.a();
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f22305q.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            this.f22305q.a();
        }
    }

    public static final void a(AndroidComposeView androidComposeView, Function2 function2, InterfaceC0838m interfaceC0838m, int i10) {
        int i11;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-520299287);
        if ((i10 & 6) == 0) {
            i11 = (interfaceC0838mJ.E(androidComposeView) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= interfaceC0838mJ.E(function2) ? 32 : 16;
        }
        if (interfaceC0838mJ.p((i11 & 19) != 18, i11 & 1)) {
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-520299287, i11, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:99)");
            }
            Context context = androidComposeView.getContext();
            Object objC = interfaceC0838mJ.C();
            InterfaceC0838m.a aVar = InterfaceC0838m.f5942a;
            if (objC == aVar.a()) {
                objC = W1.d(new Configuration(context.getResources().getConfiguration()), null, 2, null);
                interfaceC0838mJ.u(objC);
            }
            InterfaceC0877z0 interfaceC0877z0 = (InterfaceC0877z0) objC;
            Object objC2 = interfaceC0838mJ.C();
            if (objC2 == aVar.a()) {
                objC2 = new g(interfaceC0877z0);
                interfaceC0838mJ.u(objC2);
            }
            androidComposeView.setConfigurationChangeObserver((Function1) objC2);
            Object objC3 = interfaceC0838mJ.C();
            if (objC3 == aVar.a()) {
                objC3 = new U(context);
                interfaceC0838mJ.u(objC3);
            }
            U u10 = (U) objC3;
            AndroidComposeView.b viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objC4 = interfaceC0838mJ.C();
            if (objC4 == aVar.a()) {
                objC4 = AbstractC1725v0.b(androidComposeView, viewTreeOwners.b());
                interfaceC0838mJ.u(objC4);
            }
            C1721t0 c1721t0 = (C1721t0) objC4;
            Ma.D d10 = Ma.D.f10906a;
            boolean zE = interfaceC0838mJ.E(c1721t0);
            Object objC5 = interfaceC0838mJ.C();
            if (zE || objC5 == aVar.a()) {
                objC5 = new h(c1721t0);
                interfaceC0838mJ.u(objC5);
            }
            AbstractC0806b0.a(d10, (Function1) objC5, interfaceC0838mJ, 6);
            Object objC6 = interfaceC0838mJ.C();
            if (objC6 == aVar.a()) {
                objC6 = G0.f22262a.a(context) ? new C1717r0(androidComposeView.getView()) : new Q0();
                interfaceC0838mJ.u(objC6);
            }
            G.H.d(new G.X0[]{f22274a.d(b(interfaceC0877z0)), f22275b.d(context), p339y1.b.c().d(viewTreeOwners.a()), X2.b.c().d(viewTreeOwners.b()), P.h.g().d(c1721t0), f22279f.d(androidComposeView.getView()), f22277d.d(j(context, b(interfaceC0877z0), interfaceC0838mJ, 0)), f22278e.d(k(context, interfaceC0838mJ, 0)), AbstractC1716q0.j().d(Boolean.valueOf(((Boolean) interfaceC0838mJ.R(AbstractC1716q0.k())).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release())), AbstractC1716q0.f().d((p058e0.a) objC6)}, O.g.e(1059770793, true, new i(androidComposeView, u10, function2), interfaceC0838mJ, 54), interfaceC0838mJ, G.X0.f5756i | 48);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new j(androidComposeView, function2, i10));
        }
    }

    private static final Configuration b(InterfaceC0877z0 interfaceC0877z0) {
        return (Configuration) interfaceC0877z0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(InterfaceC0877z0 interfaceC0877z0, Configuration configuration) {
        interfaceC0877z0.setValue(configuration);
    }

    public static final G.W0 f() {
        return f22274a;
    }

    public static final G.W0 g() {
        return f22275b;
    }

    public static final G.W0 h() {
        return f22279f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    private static final p268t0.a j(Context context, Configuration configuration, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-485908294, i10, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:180)");
        }
        Object objC = interfaceC0838m.C();
        InterfaceC0838m.a aVar = InterfaceC0838m.f5942a;
        if (objC == aVar.a()) {
            objC = new p268t0.a();
            interfaceC0838m.u(objC);
        }
        p268t0.a aVar2 = (p268t0.a) objC;
        Object objC2 = interfaceC0838m.C();
        Object obj = objC2;
        if (objC2 == aVar.a()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            interfaceC0838m.u(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objC3 = interfaceC0838m.C();
        if (objC3 == aVar.a()) {
            objC3 = new l(configuration3, aVar2);
            interfaceC0838m.u(objC3);
        }
        l lVar = (l) objC3;
        boolean zE = interfaceC0838m.E(context);
        Object objC4 = interfaceC0838m.C();
        if (zE || objC4 == aVar.a()) {
            objC4 = new k(context, lVar);
            interfaceC0838m.u(objC4);
        }
        AbstractC0806b0.a(aVar2, (Function1) objC4, interfaceC0838m, 0);
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return aVar2;
    }

    private static final p268t0.b k(Context context, InterfaceC0838m interfaceC0838m, int i10) {
        if (AbstractC0867w.L()) {
            AbstractC0867w.U(-1348507246, i10, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:150)");
        }
        Object objC = interfaceC0838m.C();
        InterfaceC0838m.a aVar = InterfaceC0838m.f5942a;
        if (objC == aVar.a()) {
            objC = new p268t0.b();
            interfaceC0838m.u(objC);
        }
        p268t0.b bVar = (p268t0.b) objC;
        Object objC2 = interfaceC0838m.C();
        if (objC2 == aVar.a()) {
            objC2 = new n(bVar);
            interfaceC0838m.u(objC2);
        }
        n nVar = (n) objC2;
        boolean zE = interfaceC0838m.E(context);
        Object objC3 = interfaceC0838m.C();
        if (zE || objC3 == aVar.a()) {
            objC3 = new m(context, nVar);
            interfaceC0838m.u(objC3);
        }
        AbstractC0806b0.a(bVar, (Function1) objC3, interfaceC0838m, 0);
        if (AbstractC0867w.L()) {
            AbstractC0867w.T();
        }
        return bVar;
    }
}
