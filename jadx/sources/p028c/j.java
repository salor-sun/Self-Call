package p028c;

import Ma.D;
import U0.k;
import U0.s;
import U0.u;
import W2.m;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.A;
import androidx.core.view.C1779x;
import androidx.core.view.InterfaceC1777w;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.C1811t;
import androidx.lifecycle.F;
import androidx.lifecycle.InterfaceC1801i;
import androidx.lifecycle.InterfaceC1807o;
import androidx.lifecycle.K;
import androidx.lifecycle.O;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import androidx.lifecycle.X;
import androidx.lifecycle.r;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends U0.j implements r, V, InterfaceC1801i, W2.i, y, p071f.f, V0.d, V0.e, U0.r, s, InterfaceC1777w, u {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final c f27461L = new c(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p071f.e f27462A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final CopyOnWriteArrayList f27463B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final CopyOnWriteArrayList f27464C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final CopyOnWriteArrayList f27465D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final CopyOnWriteArrayList f27466E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final CopyOnWriteArrayList f27467F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final CopyOnWriteArrayList f27468G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f27469H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f27470I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Lazy f27471J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Lazy f27472K;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p057e.a f27473s = new p057e.a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C1779x f27474t = new C1779x(new Runnable() { // from class: c.d
        @Override // java.lang.Runnable
        public final void run() {
            j.Y(this.f27454q);
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final W2.h f27475u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private U f27476v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final e f27477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Lazy f27478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f27479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AtomicInteger f27480z;

    public static final class a implements InterfaceC1807o {
        a() {
        }

        @Override // androidx.lifecycle.InterfaceC1807o
        public void j(r rVar, AbstractC1803k.a aVar) {
            n.g(rVar, "source");
            n.g(aVar, "event");
            j.this.U();
            j.this.y().d(this);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f27482a = new b();

        private b() {
        }

        public final OnBackInvokedDispatcher a(Activity activity) {
            n.g(activity, "activity");
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            n.f(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            return onBackInvokedDispatcher;
        }
    }

    private static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f27483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private U f27484b;

        public final U a() {
            return this.f27484b;
        }

        public final void b(Object obj) {
            this.f27483a = obj;
        }

        public final void c(U u10) {
            this.f27484b = u10;
        }
    }

    private interface e extends Executor {
        void U(View view);

        void s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class f implements e, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final long f27485q = SystemClock.uptimeMillis() + ((long) 10000);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Runnable f27486r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f27487s;

        public f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(f fVar) {
            Runnable runnable = fVar.f27486r;
            if (runnable != null) {
                n.d(runnable);
                runnable.run();
                fVar.f27486r = null;
            }
        }

        @Override // c.j.e
        public void U(View view) {
            n.g(view, "view");
            if (this.f27487s) {
                return;
            }
            this.f27487s = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            n.g(runnable, "runnable");
            this.f27486r = runnable;
            View decorView = j.this.getWindow().getDecorView();
            n.f(decorView, "window.decorView");
            if (!this.f27487s) {
                decorView.postOnAnimation(new Runnable() { // from class: c.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.f.c(this.f27494q);
                    }
                });
            } else if (n.c(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f27486r;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f27485q) {
                    this.f27487s = false;
                    j.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f27486r = null;
            if (j.this.V().c()) {
                this.f27487s = false;
                j.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // c.j.e
        public void s() {
            j.this.getWindow().getDecorView().removeCallbacks(this);
            j.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public static final class g extends p071f.e {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void s(g gVar, int i10, p085g.a.C0468a c0468a) {
            gVar.f(i10, c0468a.a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void t(g gVar, int i10, IntentSender.SendIntentException sendIntentException) {
            gVar.e(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
        }

        @Override // p071f.e
        public void i(final int i10, p085g.a aVar, Object obj, U0.e eVar) {
            Bundle bundleC;
            final int i11;
            n.g(aVar, "contract");
            j jVar = j.this;
            final p085g.a.C0468a c0468aB = aVar.b(jVar, obj);
            if (c0468aB != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: c.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.g.s(this.f27495q, i10, c0468aB);
                    }
                });
                return;
            }
            Intent intentA = aVar.a(jVar, obj);
            if (intentA.getExtras() != null) {
                Bundle extras = intentA.getExtras();
                n.d(extras);
                if (extras.getClassLoader() == null) {
                    intentA.setExtrasClassLoader(jVar.getClassLoader());
                }
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleC = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleC = eVar != null ? eVar.c() : null;
            }
            Bundle bundle = bundleC;
            if (n.c("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                U0.b.q(jVar, stringArrayExtra, i10);
                return;
            }
            if (!n.c("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentA.getAction())) {
                U0.b.s(jVar, intentA, i10, bundle);
                return;
            }
            p071f.g gVar = (p071f.g) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                n.d(gVar);
                i11 = i10;
                try {
                    U0.b.t(jVar, gVar.d(), i11, gVar.a(), gVar.b(), gVar.c(), 0, bundle);
                } catch (IntentSender.SendIntentException e10) {
                    e = e10;
                    final IntentSender.SendIntentException sendIntentException = e;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: c.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            j.g.t(this.f27498q, i11, sendIntentException);
                        }
                    });
                }
            } catch (IntentSender.SendIntentException e11) {
                e = e11;
                i11 = i10;
            }
        }
    }

    static final class h extends p implements p012ab.a {
        h() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final O invoke() {
            Application application = j.this.getApplication();
            j jVar = j.this;
            return new O(application, jVar, jVar.getIntent() != null ? j.this.getIntent().getExtras() : null);
        }
    }

    static final class i extends p implements p012ab.a {

        static final class a extends p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ j f27492r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j jVar) {
                super(0);
                this.f27492r = jVar;
            }

            public final void a() {
                this.f27492r.reportFullyDrawn();
            }

            @Override // p012ab.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return D.f10906a;
            }
        }

        i() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t invoke() {
            return new t(j.this.f27477w, new a(j.this));
        }
    }

    /* JADX INFO: renamed from: c.j$j, reason: collision with other inner class name */
    static final class C0374j extends p implements p012ab.a {
        C0374j() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(j jVar) {
            try {
                j.super.onBackPressed();
            } catch (IllegalStateException e10) {
                if (!n.c(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e10;
                }
            } catch (NullPointerException e11) {
                if (!n.c(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e11;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(j jVar, w wVar) {
            jVar.P(wVar);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final w invoke() {
            final j jVar = j.this;
            final w wVar = new w(new Runnable() { // from class: c.n
                @Override // java.lang.Runnable
                public final void run() {
                    j.C0374j.e(jVar);
                }
            });
            final j jVar2 = j.this;
            if (Build.VERSION.SDK_INT >= 33) {
                if (!n.c(Looper.myLooper(), Looper.getMainLooper())) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: c.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            j.C0374j.f(jVar2, wVar);
                        }
                    });
                    return wVar;
                }
                jVar2.P(wVar);
            }
            return wVar;
        }
    }

    public j() {
        W2.h hVarB = W2.h.f18203c.b(this);
        this.f27475u = hVarB;
        this.f27477w = T();
        this.f27478x = Ma.j.b(new i());
        this.f27480z = new AtomicInteger();
        this.f27462A = new g();
        this.f27463B = new CopyOnWriteArrayList();
        this.f27464C = new CopyOnWriteArrayList();
        this.f27465D = new CopyOnWriteArrayList();
        this.f27466E = new CopyOnWriteArrayList();
        this.f27467F = new CopyOnWriteArrayList();
        this.f27468G = new CopyOnWriteArrayList();
        if (y() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        y().a(new InterfaceC1807o() { // from class: c.e
            @Override // androidx.lifecycle.InterfaceC1807o
            public final void j(r rVar, AbstractC1803k.a aVar) {
                j.H(this.f27455q, rVar, aVar);
            }
        });
        y().a(new InterfaceC1807o() { // from class: c.f
            @Override // androidx.lifecycle.InterfaceC1807o
            public final void j(r rVar, AbstractC1803k.a aVar) {
                j.I(this.f27456q, rVar, aVar);
            }
        });
        y().a(new a());
        hVarB.c();
        K.c(this);
        j().c("android:support:activity-result", new W2.f.b() { // from class: c.g
            @Override // W2.f.b
            public final Bundle a() {
                return j.J(this.f27457a);
            }
        });
        R(new p057e.b() { // from class: c.h
            @Override // p057e.b
            public final void a(Context context) {
                j.K(this.f27458a, context);
            }
        });
        this.f27471J = Ma.j.b(new h());
        this.f27472K = Ma.j.b(new C0374j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(j jVar, r rVar, AbstractC1803k.a aVar) {
        Window window;
        View viewPeekDecorView;
        n.g(rVar, "<anonymous parameter 0>");
        n.g(aVar, "event");
        if (aVar != AbstractC1803k.a.ON_STOP || (window = jVar.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(j jVar, r rVar, AbstractC1803k.a aVar) {
        n.g(rVar, "<anonymous parameter 0>");
        n.g(aVar, "event");
        if (aVar == AbstractC1803k.a.ON_DESTROY) {
            jVar.f27473s.b();
            if (!jVar.isChangingConfigurations()) {
                jVar.g().a();
            }
            jVar.f27477w.s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle J(j jVar) {
        Bundle bundle = new Bundle();
        jVar.f27462A.k(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(j jVar, Context context) {
        n.g(context, "it");
        Bundle bundleA = jVar.j().a("android:support:activity-result");
        if (bundleA != null) {
            jVar.f27462A.j(bundleA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(final w wVar) {
        y().a(new InterfaceC1807o() { // from class: c.i
            @Override // androidx.lifecycle.InterfaceC1807o
            public final void j(r rVar, AbstractC1803k.a aVar) {
                j.Q(wVar, this, rVar, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(w wVar, j jVar, r rVar, AbstractC1803k.a aVar) {
        n.g(rVar, "<anonymous parameter 0>");
        n.g(aVar, "event");
        if (aVar == AbstractC1803k.a.ON_CREATE) {
            wVar.n(b.f27482a.a(jVar));
        }
    }

    private final e T() {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U() {
        if (this.f27476v == null) {
            d dVar = (d) getLastNonConfigurationInstance();
            if (dVar != null) {
                this.f27476v = dVar.a();
            }
            if (this.f27476v == null) {
                this.f27476v = new U();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(j jVar) {
        jVar.X();
    }

    public final void R(p057e.b bVar) {
        n.g(bVar, "listener");
        this.f27473s.a(bVar);
    }

    public final void S(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27465D.add(aVar);
    }

    public t V() {
        return (t) this.f27478x.getValue();
    }

    public void W() {
        View decorView = getWindow().getDecorView();
        n.f(decorView, "window.decorView");
        W.b(decorView, this);
        View decorView2 = getWindow().getDecorView();
        n.f(decorView2, "window.decorView");
        X.b(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        n.f(decorView3, "window.decorView");
        m.b(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        n.f(decorView4, "window.decorView");
        B.a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        n.f(decorView5, "window.decorView");
        A.a(decorView5, this);
    }

    public void X() {
        invalidateOptionsMenu();
    }

    public Object Z() {
        return null;
    }

    @Override // U0.r
    public final void a(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27466E.remove(aVar);
    }

    public final p071f.c a0(p085g.a aVar, p071f.b bVar) {
        n.g(aVar, "contract");
        n.g(bVar, "callback");
        return b0(aVar, this.f27462A, bVar);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        W();
        e eVar = this.f27477w;
        View decorView = getWindow().getDecorView();
        n.f(decorView, "window.decorView");
        eVar.U(decorView);
        super.addContentView(view, layoutParams);
    }

    public final p071f.c b0(p085g.a aVar, p071f.e eVar, p071f.b bVar) {
        n.g(aVar, "contract");
        n.g(eVar, "registry");
        n.g(bVar, "callback");
        return eVar.l("activity_rq#" + this.f27480z.getAndIncrement(), this, aVar, bVar);
    }

    @Override // U0.r
    public final void c(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27466E.add(aVar);
    }

    @Override // V0.d
    public final void d(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27463B.remove(aVar);
    }

    @Override // p071f.f
    public final p071f.e e() {
        return this.f27462A;
    }

    @Override // androidx.lifecycle.V
    public U g() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        U();
        U u10 = this.f27476v;
        n.d(u10);
        return u10;
    }

    @Override // V0.e
    public final void h(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27464C.add(aVar);
    }

    @Override // V0.e
    public final void i(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27464C.remove(aVar);
    }

    @Override // W2.i
    public final W2.f j() {
        return this.f27475u.b();
    }

    @Override // U0.s
    public final void l(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27467F.remove(aVar);
    }

    @Override // p028c.y
    public final w n() {
        return (w) this.f27472K.getValue();
    }

    @Override // androidx.core.view.InterfaceC1777w
    public void o(A a10) {
        n.g(a10, "provider");
        this.f27474t.f(a10);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        if (this.f27462A.e(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        n().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        n.g(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f27463B.iterator();
        while (it.hasNext()) {
            ((p073f1.a) it.next()).accept(configuration);
        }
    }

    @Override // U0.j, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f27475u.d(bundle);
        this.f27473s.c(this);
        super.onCreate(bundle);
        F.INSTANCE.c(this);
        int i10 = this.f27479y;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i10, Menu menu) {
        n.g(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        this.f27474t.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        n.g(menuItem, "item");
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 0) {
            return this.f27474t.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10) {
        if (this.f27469H) {
            return;
        }
        Iterator it = this.f27466E.iterator();
        while (it.hasNext()) {
            ((p073f1.a) it.next()).accept(new k(z10));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        n.g(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f27465D.iterator();
        while (it.hasNext()) {
            ((p073f1.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        n.g(menu, "menu");
        this.f27474t.c(menu);
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10) {
        if (this.f27470I) {
            return;
        }
        Iterator it = this.f27467F.iterator();
        while (it.hasNext()) {
            ((p073f1.a) it.next()).accept(new u(z10));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i10, View view, Menu menu) {
        n.g(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        this.f27474t.e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        n.g(strArr, "permissions");
        n.g(iArr, "grantResults");
        if (this.f27462A.e(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        d dVar;
        Object objZ = Z();
        U uA = this.f27476v;
        if (uA == null && (dVar = (d) getLastNonConfigurationInstance()) != null) {
            uA = dVar.a();
        }
        if (uA == null && objZ == null) {
            return null;
        }
        d dVar2 = new d();
        dVar2.b(objZ);
        dVar2.c(uA);
        return dVar2;
    }

    @Override // U0.j, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        n.g(bundle, "outState");
        if (y() instanceof C1811t) {
            AbstractC1803k abstractC1803kY = y();
            n.e(abstractC1803kY, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((C1811t) abstractC1803kY).n(AbstractC1803k.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f27475u.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator it = this.f27464C.iterator();
        while (it.hasNext()) {
            ((p073f1.a) it.next()).accept(Integer.valueOf(i10));
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f27468G.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC1801i
    public T.c r() {
        return (T.c) this.f27471J.getValue();
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (p018b3.a.h()) {
                p018b3.a.c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            V().b();
        } finally {
            p018b3.a.f();
        }
    }

    @Override // androidx.lifecycle.InterfaceC1801i
    public B1.a s() {
        B1.b bVar = new B1.b(null, 1, null);
        if (getApplication() != null) {
            B1.a.c cVar = T.a.f24219h;
            Application application = getApplication();
            n.f(application, "application");
            bVar.c(cVar, application);
        }
        bVar.c(K.f24197a, this);
        bVar.c(K.f24198b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            bVar.c(K.f24199c, extras);
        }
        return bVar;
    }

    @Override // android.app.Activity
    public void setContentView(int i10) {
        W();
        e eVar = this.f27477w;
        View decorView = getWindow().getDecorView();
        n.f(decorView, "window.decorView");
        eVar.U(decorView);
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i10) {
        n.g(intent, "intent");
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        n.g(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13);
    }

    @Override // V0.d
    public final void t(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27463B.add(aVar);
    }

    @Override // U0.s
    public final void u(p073f1.a aVar) {
        n.g(aVar, "listener");
        this.f27467F.add(aVar);
    }

    @Override // androidx.core.view.InterfaceC1777w
    public void x(A a10) {
        n.g(a10, "provider");
        this.f27474t.a(a10);
    }

    @Override // U0.j, androidx.lifecycle.r
    public AbstractC1803k y() {
        return super.y();
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        n.g(intent, "intent");
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        n.g(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        n.g(configuration, "newConfig");
        this.f27469H = true;
        try {
            super.onMultiWindowModeChanged(z10, configuration);
            this.f27469H = false;
            Iterator it = this.f27466E.iterator();
            while (it.hasNext()) {
                ((p073f1.a) it.next()).accept(new k(z10, configuration));
            }
        } catch (Throwable th) {
            this.f27469H = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10, Configuration configuration) {
        n.g(configuration, "newConfig");
        this.f27470I = true;
        try {
            super.onPictureInPictureModeChanged(z10, configuration);
            this.f27470I = false;
            Iterator it = this.f27467F.iterator();
            while (it.hasNext()) {
                ((p073f1.a) it.next()).accept(new u(z10, configuration));
            }
        } catch (Throwable th) {
            this.f27470I = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        W();
        e eVar = this.f27477w;
        View decorView = getWindow().getDecorView();
        n.f(decorView, "window.decorView");
        eVar.U(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        W();
        e eVar = this.f27477w;
        View decorView = getWindow().getDecorView();
        n.f(decorView, "window.decorView");
        eVar.U(decorView);
        super.setContentView(view, layoutParams);
    }
}
