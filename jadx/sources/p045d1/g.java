package p045d1;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f34072b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f34073a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a(Activity activity) {
            n.g(activity, "<this>");
            g gVar = new g(activity, null);
            gVar.b();
            return gVar;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f34074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f34075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f34076c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f34077d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f34078e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f34079f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f34080g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private e f34081h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private s f34082i;

        public static final class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ s f34084r;

            a(s sVar) {
                this.f34084r = sVar;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                n.g(view, "view");
                if (view.isAttachedToWindow()) {
                    view.removeOnLayoutChangeListener(this);
                    if (!b.this.h().a()) {
                        b.this.d(this.f34084r);
                    } else {
                        b.this.f34082i = this.f34084r;
                    }
                }
            }
        }

        public b(Activity activity) {
            n.g(activity, "activity");
            this.f34074a = activity;
            this.f34080g = new d() { // from class: d1.h
                @Override // d1.g.d
                public final boolean a() {
                    return g.b.l();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(s sVar, e eVar) {
            n.g(sVar, "$splashScreenViewProvider");
            n.g(eVar, "$finalListener");
            sVar.a().bringToFront();
            eVar.a(sVar);
        }

        private final void f(View view, Drawable drawable) {
            float dimension;
            ImageView imageView = (ImageView) view.findViewById(p045d1.e.f34070a);
            if (this.f34079f) {
                Drawable drawableB = p113i.a.b(imageView.getContext(), p045d1.d.f34069a);
                dimension = imageView.getResources().getDimension(p045d1.c.f34068b) * 0.6666667f;
                if (drawableB != null) {
                    imageView.setBackground(new p045d1.a(drawableB, dimension));
                }
            } else {
                dimension = imageView.getResources().getDimension(p045d1.c.f34067a) * 0.6666667f;
            }
            imageView.setImageDrawable(new p045d1.a(drawable, dimension));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean l() {
            return false;
        }

        public final void d(final s sVar) {
            n.g(sVar, "splashScreenViewProvider");
            final e eVar = this.f34081h;
            if (eVar == null) {
                return;
            }
            this.f34081h = null;
            sVar.a().postOnAnimation(new Runnable() { // from class: d1.i
                @Override // java.lang.Runnable
                public final void run() {
                    g.b.e(sVar, eVar);
                }
            });
        }

        public final Activity g() {
            return this.f34074a;
        }

        public final d h() {
            return this.f34080g;
        }

        public void i() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = this.f34074a.getTheme();
            if (theme.resolveAttribute(p045d1.b.f34066d, typedValue, true)) {
                this.f34076c = Integer.valueOf(typedValue.resourceId);
                this.f34077d = Integer.valueOf(typedValue.data);
            }
            if (theme.resolveAttribute(p045d1.b.f34065c, typedValue, true)) {
                this.f34078e = p113i.a.b(this.f34074a, typedValue.resourceId);
            }
            if (theme.resolveAttribute(p045d1.b.f34064b, typedValue, true)) {
                this.f34079f = typedValue.resourceId == p045d1.c.f34068b;
            }
            n.f(theme, "currentTheme");
            k(theme, typedValue);
        }

        public void j(e eVar) {
            n.g(eVar, "exitAnimationListener");
            this.f34081h = eVar;
            s sVar = new s(this.f34074a);
            Integer num = this.f34076c;
            Integer num2 = this.f34077d;
            View viewA = sVar.a();
            if (num != null && num.intValue() != 0) {
                viewA.setBackgroundResource(num.intValue());
            } else if (num2 != null) {
                viewA.setBackgroundColor(num2.intValue());
            } else {
                viewA.setBackground(this.f34074a.getWindow().getDecorView().getBackground());
            }
            Drawable drawable = this.f34078e;
            if (drawable != null) {
                f(viewA, drawable);
            }
            viewA.addOnLayoutChangeListener(new a(sVar));
        }

        protected final void k(Resources.Theme theme, TypedValue typedValue) {
            n.g(theme, "currentTheme");
            n.g(typedValue, "typedValue");
            if (theme.resolveAttribute(p045d1.b.f34063a, typedValue, true)) {
                int i10 = typedValue.resourceId;
                this.f34075b = i10;
                if (i10 != 0) {
                    this.f34074a.setTheme(i10);
                }
            }
        }
    }

    public interface d {
        boolean a();
    }

    public interface e {
        void a(s sVar);
    }

    public /* synthetic */ g(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.f34073a.i();
    }

    public final void c(e eVar) {
        n.g(eVar, "listener");
        this.f34073a.j(eVar);
    }

    private g(Activity activity) {
        this.f34073a = Build.VERSION.SDK_INT >= 31 ? new c(activity) : new b(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f34085j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final ViewGroup.OnHierarchyChangeListener f34086k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Activity activity) {
            super(activity);
            n.g(activity, "activity");
            this.f34085j = true;
            this.f34086k = new a(activity);
        }

        private final void n() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = g().getTheme();
            Window window = g().getWindow();
            if (theme.resolveAttribute(R.attr.statusBarColor, typedValue, true)) {
                window.setStatusBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.navigationBarColor, typedValue, true)) {
                window.setNavigationBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                if (typedValue.data != 0) {
                    window.addFlags(Integer.MIN_VALUE);
                } else {
                    window.clearFlags(Integer.MIN_VALUE);
                }
            }
            View decorView = window.getDecorView();
            n.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) decorView;
            n.f(theme, "theme");
            w.a(theme, viewGroup, typedValue);
            viewGroup.setOnHierarchyChangeListener(null);
            window.setDecorFitsSystemWindows(this.f34085j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(c cVar, e eVar, SplashScreenView splashScreenView) {
            n.g(cVar, "this$0");
            n.g(eVar, "$exitAnimationListener");
            n.g(splashScreenView, "splashScreenView");
            if (Build.VERSION.SDK_INT < 33) {
                cVar.n();
            }
            eVar.a(new s(splashScreenView, cVar.g()));
        }

        @Override // d1.g.b
        public void i() {
            Resources.Theme theme = g().getTheme();
            n.f(theme, "activity.theme");
            k(theme, new TypedValue());
            if (Build.VERSION.SDK_INT < 33) {
                View decorView = g().getWindow().getDecorView();
                n.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) decorView).setOnHierarchyChangeListener(this.f34086k);
            }
        }

        @Override // d1.g.b
        public void j(final e eVar) {
            n.g(eVar, "exitAnimationListener");
            g().getSplashScreen().setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: d1.p
                @Override // android.window.SplashScreen.OnExitAnimationListener
                public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                    g.c.q(this.f34091a, eVar, splashScreenView);
                }
            });
        }

        public final boolean o(SplashScreenView splashScreenView) {
            n.g(splashScreenView, "child");
            WindowInsets windowInsetsBuild = j.a().build();
            n.f(windowInsetsBuild, "Builder().build()");
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            return (windowInsetsBuild == splashScreenView.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect) && rect.isEmpty()) ? false : true;
        }

        public final void p(boolean z10) {
            this.f34085j = z10;
        }

        public static final class a implements ViewGroup.OnHierarchyChangeListener {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Activity f34088r;

            a(Activity activity) {
                this.f34088r = activity;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                if (q.a(view2)) {
                    c cVar = c.this;
                    cVar.p(cVar.o(r.a(view2)));
                    View decorView = this.f34088r.getWindow().getDecorView();
                    n.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
            }
        }
    }
}
