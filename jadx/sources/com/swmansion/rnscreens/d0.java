package com.swmansion.rnscreens;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1763o0;
import androidx.core.view.D0;
import androidx.core.view.d1;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f33526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f33527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f33528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Integer f33529e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f33525a = new d0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static d f33530f = new d();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33531a;

        static {
            int[] iArr = new int[C2321s.g.values().length];
            try {
                iArr[C2321s.g.ORIENTATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2321s.g.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2321s.g.STYLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2321s.g.TRANSLUCENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C2321s.g.HIDDEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C2321s.g.ANIMATED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C2321s.g.NAVIGATION_BAR_COLOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C2321s.g.NAVIGATION_BAR_TRANSLUCENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C2321s.g.NAVIGATION_BAR_HIDDEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f33531a = iArr;
        }
    }

    public static final class b extends GuardedRunnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Activity f33532q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Integer f33533r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f33534s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, Integer num, boolean z10, JSExceptionHandler jSExceptionHandler) {
            super(jSExceptionHandler);
            this.f33532q = activity;
            this.f33533r = num;
            this.f33534s = z10;
            p026bb.n.d(jSExceptionHandler);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(Window window, ValueAnimator valueAnimator) {
            p026bb.n.g(valueAnimator, "animator");
            Object animatedValue = valueAnimator.getAnimatedValue();
            p026bb.n.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            window.setStatusBarColor(((Integer) animatedValue).intValue());
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            final Window window = this.f33532q.getWindow();
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(window.getStatusBarColor()), this.f33533r);
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.e0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d0.b.b(window, valueAnimator);
                }
            });
            if (this.f33534s) {
                valueAnimatorOfObject.setDuration(300L).setStartDelay(0L);
            } else {
                valueAnimatorOfObject.setDuration(0L).setStartDelay(300L);
            }
            valueAnimatorOfObject.start();
        }
    }

    public static final class c extends GuardedRunnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Activity f33535q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f33536r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Activity activity, boolean z10, JSExceptionHandler jSExceptionHandler) {
            super(jSExceptionHandler);
            this.f33535q = activity;
            this.f33536r = z10;
            p026bb.n.d(jSExceptionHandler);
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            View decorView = this.f33535q.getWindow().getDecorView();
            p026bb.n.f(decorView, "getDecorView(...)");
            if (this.f33536r) {
                C2313j c2313j = C2313j.f33647q;
                c2313j.e(decorView);
                c2313j.b(d0.f33530f);
            } else {
                C2313j.f33647q.g(d0.f33530f);
            }
            AbstractC1735a0.j0(decorView);
        }
    }

    public static final class d implements androidx.core.view.H {
        d() {
        }

        @Override // androidx.core.view.H
        public D0 a(View view, D0 d10) {
            p026bb.n.g(view, "v");
            p026bb.n.g(d10, "insets");
            D0 d0Y = AbstractC1735a0.Y(view, d10);
            p026bb.n.f(d0Y, "onApplyWindowInsets(...)");
            if (Build.VERSION.SDK_INT < 30) {
                D0 d0R = d0Y.r(d0Y.k(), 0, d0Y.l(), d0Y.j());
                p026bb.n.f(d0R, "replaceSystemWindowInsets(...)");
                return d0R;
            }
            X0.b bVarF = d0Y.f(D0.n.g());
            p026bb.n.f(bVarF, "getInsets(...)");
            D0 d0A = new D0.a().b(D0.n.g(), X0.b.c(bVarF.f18409a, 0, bVarF.f18411c, bVarF.f18412d)).a();
            p026bb.n.f(d0A, "build(...)");
            return d0A;
        }
    }

    private d0() {
    }

    private final boolean h(C2321s c2321s, C2321s.g gVar) {
        switch (a.f33531a[gVar.ordinal()]) {
            case 1:
                return c2321s.getScreenOrientation() != null;
            case 2:
                return c2321s.getStatusBarColor() != null;
            case 3:
                return c2321s.getStatusBarStyle() != null;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return c2321s.p() != null;
            case 5:
                return c2321s.o() != null;
            case 6:
                return c2321s.n() != null;
            case 7:
                return c2321s.getNavigationBarColor() != null;
            case 8:
                return c2321s.m() != null;
            case 9:
                return c2321s.l() != null;
            default:
                throw new Ma.n();
        }
    }

    private final C2321s i(C2321s c2321s, C2321s.g gVar) {
        A fragmentWrapper;
        if (c2321s == null || (fragmentWrapper = c2321s.getFragmentWrapper()) == null) {
            return null;
        }
        Iterator it = fragmentWrapper.getChildScreenContainers().iterator();
        while (it.hasNext()) {
            C2321s topScreen = ((C2323u) it.next()).getTopScreen();
            d0 d0Var = f33525a;
            C2321s c2321sI = d0Var.i(topScreen, gVar);
            if (c2321sI != null) {
                return c2321sI;
            }
            if (topScreen != null && d0Var.h(topScreen, gVar)) {
                return topScreen;
            }
        }
        return null;
    }

    private final C2321s j(C2321s c2321s, C2321s.g gVar) {
        for (ViewParent container = c2321s.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof C2321s) {
                C2321s c2321s2 = (C2321s) container;
                if (h(c2321s2, gVar)) {
                    return c2321s2;
                }
            }
        }
        return null;
    }

    private final C2321s k(C2321s c2321s, C2321s.g gVar) {
        C2321s c2321sI = i(c2321s, gVar);
        if (c2321sI != null) {
            return c2321sI;
        }
        return h(c2321s, gVar) ? c2321s : j(c2321s, gVar);
    }

    private final boolean l(int i10) {
        return ((double) 1) - ((((((double) Color.red(i10)) * 0.299d) + (((double) Color.green(i10)) * 0.587d)) + (((double) Color.blue(i10)) * 0.114d)) / ((double) 255)) < 0.5d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(boolean z10, d1 d1Var) {
        if (z10) {
            d1Var.a(D0.n.g());
        } else {
            d1Var.f(D0.n.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(Window window, int i10) {
        new d1(window, window.getDecorView()).c(f33525a.l(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(Activity activity, String str) {
        View decorView = activity.getWindow().getDecorView();
        p026bb.n.f(decorView, "getDecorView(...)");
        new d1(activity.getWindow(), decorView).d(p026bb.n.c(str, "dark"));
    }

    public final void e() {
        f33528d = true;
    }

    public final void f() {
        f33526b = true;
    }

    public final void g() {
        f33527c = true;
    }

    public final void m(C2321s c2321s, Activity activity, ReactContext reactContext) {
        Integer statusBarColor;
        Boolean boolN;
        p026bb.n.g(c2321s, "screen");
        if (activity == null || reactContext == null) {
            return;
        }
        if (f33529e == null) {
            f33529e = Integer.valueOf(activity.getWindow().getStatusBarColor());
        }
        C2321s c2321sK = k(c2321s, C2321s.g.COLOR);
        C2321s c2321sK2 = k(c2321s, C2321s.g.ANIMATED);
        if (c2321sK == null || (statusBarColor = c2321sK.getStatusBarColor()) == null) {
            statusBarColor = f33529e;
        }
        UiThreadUtil.runOnUiThread(new b(activity, statusBarColor, (c2321sK2 == null || (boolN = c2321sK2.n()) == null) ? false : boolN.booleanValue(), reactContext.getExceptionHandler()));
    }

    public final void o(C2321s c2321s, Activity activity) {
        Boolean boolO;
        p026bb.n.g(c2321s, "screen");
        if (activity == null) {
            return;
        }
        C2321s c2321sK = k(c2321s, C2321s.g.HIDDEN);
        final boolean zBooleanValue = (c2321sK == null || (boolO = c2321sK.o()) == null) ? false : boolO.booleanValue();
        Window window = activity.getWindow();
        final d1 d1Var = new d1(window, window.getDecorView());
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.a0
            @Override // java.lang.Runnable
            public final void run() {
                d0.n(zBooleanValue, d1Var);
            }
        });
    }

    public final void q(C2321s c2321s, Activity activity) {
        Integer navigationBarColor;
        p026bb.n.g(c2321s, "screen");
        if (activity == null) {
            return;
        }
        final Window window = activity.getWindow();
        C2321s c2321sK = k(c2321s, C2321s.g.NAVIGATION_BAR_COLOR);
        final int navigationBarColor2 = (c2321sK == null || (navigationBarColor = c2321sK.getNavigationBarColor()) == null) ? window.getNavigationBarColor() : navigationBarColor.intValue();
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.c0
            @Override // java.lang.Runnable
            public final void run() {
                d0.p(window, navigationBarColor2);
            }
        });
        window.setNavigationBarColor(navigationBarColor2);
    }

    public final void r(C2321s c2321s, Activity activity) {
        Boolean boolL;
        p026bb.n.g(c2321s, "screen");
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        C2321s c2321sK = k(c2321s, C2321s.g.NAVIGATION_BAR_HIDDEN);
        if (!((c2321sK == null || (boolL = c2321sK.l()) == null) ? false : boolL.booleanValue())) {
            new d1(window, window.getDecorView()).f(D0.n.f());
            return;
        }
        d1 d1Var = new d1(window, window.getDecorView());
        d1Var.a(D0.n.f());
        d1Var.e(2);
    }

    public final void s(C2321s c2321s, Activity activity) {
        Boolean boolM;
        p026bb.n.g(c2321s, "screen");
        if (activity == null || L8.b.f8586a.a()) {
            return;
        }
        Window window = activity.getWindow();
        C2321s c2321sK = k(c2321s, C2321s.g.NAVIGATION_BAR_TRANSLUCENT);
        if (c2321sK == null || (boolM = c2321sK.m()) == null) {
            return;
        }
        AbstractC1763o0.b(window, !boolM.booleanValue());
    }

    public final void t(C2321s c2321s, Activity activity) {
        Integer screenOrientation;
        p026bb.n.g(c2321s, "screen");
        if (activity == null) {
            return;
        }
        C2321s c2321sK = k(c2321s, C2321s.g.ORIENTATION);
        activity.setRequestedOrientation((c2321sK == null || (screenOrientation = c2321sK.getScreenOrientation()) == null) ? -1 : screenOrientation.intValue());
    }

    public final void v(C2321s c2321s, final Activity activity, ReactContext reactContext) {
        final String statusBarStyle;
        p026bb.n.g(c2321s, "screen");
        if (activity == null || reactContext == null) {
            return;
        }
        C2321s c2321sK = k(c2321s, C2321s.g.STYLE);
        if (c2321sK == null || (statusBarStyle = c2321sK.getStatusBarStyle()) == null) {
            statusBarStyle = "light";
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.b0
            @Override // java.lang.Runnable
            public final void run() {
                d0.u(activity, statusBarStyle);
            }
        });
    }

    public final void w(C2321s c2321s, Activity activity, ReactContext reactContext) {
        Boolean boolP;
        p026bb.n.g(c2321s, "screen");
        if (activity == null || reactContext == null || L8.b.f8586a.a()) {
            return;
        }
        C2321s c2321sK = k(c2321s, C2321s.g.TRANSLUCENT);
        UiThreadUtil.runOnUiThread(new c(activity, (c2321sK == null || (boolP = c2321sK.p()) == null) ? false : boolP.booleanValue(), reactContext.getExceptionHandler()));
    }

    public final void x(C2321s c2321s, Activity activity, ReactContext reactContext) {
        p026bb.n.g(c2321s, "screen");
        if (f33526b) {
            t(c2321s, activity);
        }
        if (f33527c) {
            m(c2321s, activity, reactContext);
            v(c2321s, activity, reactContext);
            w(c2321s, activity, reactContext);
            o(c2321s, activity);
        }
        if (f33528d) {
            q(c2321s, activity);
            s(c2321s, activity);
            r(c2321s, activity);
        }
    }
}
