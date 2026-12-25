package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class D implements r {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f24174y = new b(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final D f24175z = new D();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f24176q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f24177r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f24180u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f24178s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f24179t = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C1811t f24181v = new C1811t(this);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f24182w = new Runnable() { // from class: androidx.lifecycle.C
        @Override // java.lang.Runnable
        public final void run() {
            D.i(this.f24173q);
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final F.a f24183x = new d();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24184a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            p026bb.n.g(activity, "activity");
            p026bb.n.g(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a() {
            return D.f24175z;
        }

        public final void b(Context context) {
            p026bb.n.g(context, "context");
            D.f24175z.h(context);
        }

        private b() {
        }
    }

    public static final class c extends AbstractC1799g {

        public static final class a extends AbstractC1799g {
            final /* synthetic */ D this$0;

            a(D d10) {
                this.this$0 = d10;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                p026bb.n.g(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                p026bb.n.g(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.AbstractC1799g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            p026bb.n.g(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                F.INSTANCE.b(activity).e(D.this.f24183x);
            }
        }

        @Override // androidx.lifecycle.AbstractC1799g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            p026bb.n.g(activity, "activity");
            D.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            p026bb.n.g(activity, "activity");
            a.a(activity, new a(D.this));
        }

        @Override // androidx.lifecycle.AbstractC1799g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            p026bb.n.g(activity, "activity");
            D.this.g();
        }
    }

    public static final class d implements F.a {
        d() {
        }

        @Override // androidx.lifecycle.F.a
        public void a() {
        }

        @Override // androidx.lifecycle.F.a
        public void b() {
            D.this.e();
        }

        @Override // androidx.lifecycle.F.a
        public void c() {
            D.this.f();
        }
    }

    private D() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(D d10) {
        d10.k();
        d10.l();
    }

    public final void d() {
        int i10 = this.f24177r - 1;
        this.f24177r = i10;
        if (i10 == 0) {
            Handler handler = this.f24180u;
            p026bb.n.d(handler);
            handler.postDelayed(this.f24182w, 700L);
        }
    }

    public final void e() {
        int i10 = this.f24177r + 1;
        this.f24177r = i10;
        if (i10 == 1) {
            if (this.f24178s) {
                this.f24181v.i(AbstractC1803k.a.ON_RESUME);
                this.f24178s = false;
            } else {
                Handler handler = this.f24180u;
                p026bb.n.d(handler);
                handler.removeCallbacks(this.f24182w);
            }
        }
    }

    public final void f() {
        int i10 = this.f24176q + 1;
        this.f24176q = i10;
        if (i10 == 1 && this.f24179t) {
            this.f24181v.i(AbstractC1803k.a.ON_START);
            this.f24179t = false;
        }
    }

    public final void g() {
        this.f24176q--;
        l();
    }

    public final void h(Context context) {
        p026bb.n.g(context, "context");
        this.f24180u = new Handler();
        this.f24181v.i(AbstractC1803k.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        p026bb.n.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void k() {
        if (this.f24177r == 0) {
            this.f24178s = true;
            this.f24181v.i(AbstractC1803k.a.ON_PAUSE);
        }
    }

    public final void l() {
        if (this.f24176q == 0 && this.f24178s) {
            this.f24181v.i(AbstractC1803k.a.ON_STOP);
            this.f24179t = true;
        }
    }

    @Override // androidx.lifecycle.r
    public AbstractC1803k y() {
        return this.f24181v;
    }
}
