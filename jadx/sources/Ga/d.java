package Ga;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import expo.modules.splashscreen.SplashScreenOptions;
import p026bb.n;
import p045d1.g;
import p045d1.r;
import p045d1.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f6410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static g f6411d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6408a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f6409b = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ReactMarker.MarkerListener f6412e = new ReactMarker.MarkerListener() { // from class: Ga.a
        @Override // com.facebook.react.bridge.ReactMarker.MarkerListener
        public final void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i10) {
            d.i(reactMarkerConstants, str, i10);
        }
    };

    public static final class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f6413q;

        a(View view) {
            this.f6413q = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (d.f6409b) {
                return false;
            }
            this.f6413q.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    private d() {
    }

    private final void e(SplashScreenOptions splashScreenOptions) {
        if (f6411d == null) {
            return;
        }
        final long duration = splashScreenOptions.getDuration();
        g gVar = f6411d;
        if (gVar == null) {
            n.t("splashScreen");
            gVar = null;
        }
        gVar.c(new g.e() { // from class: Ga.b
            @Override // d1.g.e
            public final void a(s sVar) {
                d.g(duration, sVar);
            }
        });
    }

    static /* synthetic */ void f(d dVar, SplashScreenOptions splashScreenOptions, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            splashScreenOptions = new SplashScreenOptions();
        }
        dVar.e(splashScreenOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(long j10, final s sVar) {
        n.g(sVar, "splashScreenViewProvider");
        final View viewA = sVar.a();
        viewA.animate().setDuration(j10).alpha(0.0f).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: Ga.c
            @Override // java.lang.Runnable
            public final void run() {
                d.h(sVar, viewA);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(s sVar, View view) {
        if (Build.VERSION.SDK_INT < 31) {
            sVar.b();
        } else {
            n.e(view, "null cannot be cast to non-null type android.window.SplashScreenView");
            r.a(view).remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ReactMarkerConstants reactMarkerConstants, String str, int i10) {
        n.g(reactMarkerConstants, "name");
        if (reactMarkerConstants != ReactMarkerConstants.CONTENT_APPEARED || f6410c) {
            return;
        }
        f6408a.j();
    }

    public final void j() {
        f6409b = false;
    }

    public final void k(Activity activity) {
        n.g(activity, "activity");
        f6411d = g.f34072b.a(activity);
        ReactMarker.addListener(f6412e);
        View viewFindViewById = activity.findViewById(R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new a(viewFindViewById));
        f(this, null, 1, null);
    }

    public final void l(boolean z10) {
        f6410c = z10;
    }

    public final void m(SplashScreenOptions splashScreenOptions) {
        n.g(splashScreenOptions, "options");
        e(splashScreenOptions);
    }

    public final void n() {
        ReactMarker.removeListener(f6412e);
    }
}
