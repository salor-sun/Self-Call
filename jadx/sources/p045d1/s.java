package p045d1;

import Ma.j;
import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.window.SplashScreenView;
import kotlin.Lazy;
import p026bb.n;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f34093a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f34094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lazy f34095b;

        /* JADX INFO: renamed from: d1.s$a$a, reason: collision with other inner class name */
        static final class C0444a extends p implements p012ab.a {
            C0444a() {
                super(0);
            }

            @Override // p012ab.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ViewGroup invoke() {
                View viewInflate = View.inflate(a.this.b(), f.f34071a, null);
                n.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewInflate;
            }
        }

        public a(Activity activity) {
            n.g(activity, "activity");
            this.f34094a = activity;
            this.f34095b = j.b(new C0444a());
        }

        private final ViewGroup d() {
            return (ViewGroup) this.f34095b.getValue();
        }

        public void a() {
            View rootView = ((ViewGroup) this.f34094a.findViewById(R.id.content)).getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup != null) {
                viewGroup.addView(d());
            }
        }

        public final Activity b() {
            return this.f34094a;
        }

        public ViewGroup c() {
            return d();
        }

        public void e() {
            ViewParent parent = c().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(c());
            }
        }
    }

    public s(Activity activity) {
        n.g(activity, "ctx");
        a bVar = Build.VERSION.SDK_INT >= 31 ? new b(activity) : new a(activity);
        bVar.a();
        this.f34093a = bVar;
    }

    public final View a() {
        return this.f34093a.c();
    }

    public final void b() {
        this.f34093a.e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(SplashScreenView splashScreenView, Activity activity) {
        this(activity);
        n.g(splashScreenView, "platformView");
        n.g(activity, "ctx");
        a aVar = this.f34093a;
        n.e(aVar, "null cannot be cast to non-null type androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl31");
        ((b) aVar).h(splashScreenView);
    }

    private static final class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SplashScreenView f34097c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity) {
            super(activity);
            n.g(activity, "activity");
        }

        @Override // d1.s.a
        public void e() {
            f().remove();
            if (Build.VERSION.SDK_INT < 33) {
                Resources.Theme theme = b().getTheme();
                n.f(theme, "activity.theme");
                View decorView = b().getWindow().getDecorView();
                n.f(decorView, "activity.window.decorView");
                w.b(theme, decorView, null, 4, null);
            }
        }

        public final SplashScreenView f() {
            SplashScreenView splashScreenView = this.f34097c;
            if (splashScreenView != null) {
                return splashScreenView;
            }
            n.t("platformView");
            return null;
        }

        @Override // d1.s.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SplashScreenView c() {
            return f();
        }

        public final void h(SplashScreenView splashScreenView) {
            n.g(splashScreenView, "<set-?>");
            this.f34097c = splashScreenView;
        }

        @Override // d1.s.a
        public void a() {
        }
    }
}
