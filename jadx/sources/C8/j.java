package C8;

import Na.AbstractC1199u;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.D0;
import androidx.core.view.H;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1807o;
import androidx.lifecycle.r;
import com.facebook.react.uimanager.C2113m0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.AbstractC2316m;
import com.swmansion.rnscreens.C2313j;
import com.swmansion.rnscreens.C2314k;
import com.swmansion.rnscreens.C2315l;
import com.swmansion.rnscreens.C2317n;
import com.swmansion.rnscreens.C2321s;
import com.swmansion.rnscreens.C2323u;
import com.swmansion.rnscreens.C2324v;
import com.swmansion.rnscreens.C2326x;
import com.swmansion.rnscreens.T;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements InterfaceC1807o, H {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f2562x = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2321s f2563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AbstractC2316m f2565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2567u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final c f2568v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final b f2569w;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final class b extends BottomSheetBehavior.f {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
            n.g(view, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            n.g(view, "bottomSheet");
            if (i10 == 4 && D0.y(view.getRootWindowInsets()).q(D0.n.c())) {
                view.requestFocus();
                ((InputMethodManager) j.this.f().getReactContext().getSystemService(InputMethodManager.class)).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    private final class c extends BottomSheetBehavior.f {
        public c() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
            n.g(view, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            n.g(view, "bottomSheet");
            j.this.m(i10);
        }
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2572a;

        static {
            int[] iArr = new int[AbstractC1803k.a.values().length];
            try {
                iArr[AbstractC1803k.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC1803k.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC1803k.a.ON_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2572a = iArr;
        }
    }

    public j(C2321s c2321s) {
        n.g(c2321s, "screen");
        this.f2563q = c2321s;
        this.f2565s = C2315l.f33656a;
        this.f2566t = c2321s.getSheetInitialDetentIndex();
        this.f2567u = k.f2573a.c(c2321s.getSheetInitialDetentIndex(), c2321s.getSheetDetents().size());
        c cVar = new c();
        this.f2568v = cVar;
        this.f2569w = new b();
        c2321s.getFragment();
        androidx.fragment.app.i fragment = c2321s.getFragment();
        n.d(fragment);
        fragment.y().a(this);
        BottomSheetBehavior bottomSheetBehaviorG = g();
        if (bottomSheetBehaviorG == null) {
            throw new IllegalStateException("[RNScreens] Sheet delegate accepts screen with initialized sheet behaviour only.");
        }
        bottomSheetBehaviorG.Y(cVar);
    }

    public static /* synthetic */ BottomSheetBehavior d(j jVar, BottomSheetBehavior bottomSheetBehavior, AbstractC2316m abstractC2316m, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            abstractC2316m = C2315l.f33656a;
        }
        if ((i11 & 4) != 0) {
            i10 = jVar.f2566t;
        }
        return jVar.c(bottomSheetBehavior, abstractC2316m, i10);
    }

    private final BottomSheetBehavior g() {
        return this.f2563q.getSheetBehavior();
    }

    private final T h() {
        androidx.fragment.app.i fragment = this.f2563q.getFragment();
        n.e(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
        return (T) fragment;
    }

    private final void i() {
        C2313j.f33647q.g(this);
    }

    private final void k() {
        C2313j.f33647q.b(this);
    }

    private final void l() {
        C2313j.f33647q.e(n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(int i10) {
        k kVar = k.f2573a;
        boolean zB = kVar.b(i10);
        if (zB) {
            this.f2567u = i10;
            this.f2566t = kVar.a(i10, this.f2563q.getSheetDetents().size());
        }
        this.f2563q.v(this.f2566t, zB);
        if (o(i10)) {
            h().v2();
        }
    }

    private final View n() {
        Activity currentActivity = this.f2563q.getReactContext().getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Attempt to access activity on detached context");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        n.f(decorView, "getDecorView(...)");
        return decorView;
    }

    private final boolean o(int i10) {
        return i10 == 5;
    }

    private final Integer p() {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        DisplayMetrics displayMetrics;
        C2323u container = this.f2563q.getContainer();
        if (container != null) {
            return Integer.valueOf(container.getHeight());
        }
        C2113m0 reactContext = this.f2563q.getReactContext();
        Resources resources = reactContext.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return Integer.valueOf(displayMetrics.heightPixels);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Object systemService = reactContext.getSystemService("window");
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                return Integer.valueOf(bounds.height());
            }
        }
        return null;
    }

    @Override // androidx.core.view.H
    public D0 a(View view, D0 d10) {
        n.g(view, "v");
        n.g(d10, "insets");
        boolean zQ = d10.q(D0.n.c());
        X0.b bVarF = d10.f(D0.n.c());
        n.f(bVarF, "getInsets(...)");
        if (zQ) {
            this.f2564r = true;
            this.f2565s = new C2317n(bVarF.f18412d);
            BottomSheetBehavior bottomSheetBehaviorG = g();
            if (bottomSheetBehaviorG != null) {
                d(this, bottomSheetBehaviorG, this.f2565s, 0, 4, null);
            }
            X0.b bVarF2 = d10.f(D0.n.f());
            n.f(bVarF2, "getInsets(...)");
            D0 d0A = new D0.a(d10).b(D0.n.f(), X0.b.c(bVarF2.f18409a, bVarF2.f18410b, bVarF2.f18411c, 0)).a();
            n.f(d0A, "build(...)");
            return d0A;
        }
        BottomSheetBehavior bottomSheetBehaviorG2 = g();
        if (bottomSheetBehaviorG2 != null) {
            if (this.f2564r) {
                d(this, bottomSheetBehaviorG2, C2314k.f33654a, 0, 4, null);
            } else {
                AbstractC2316m abstractC2316m = this.f2565s;
                C2315l c2315l = C2315l.f33656a;
                if (!n.c(abstractC2316m, c2315l)) {
                    d(this, bottomSheetBehaviorG2, c2315l, 0, 4, null);
                }
            }
        }
        this.f2565s = C2315l.f33656a;
        this.f2564r = false;
        X0.b bVarF3 = d10.f(D0.n.f());
        n.f(bVarF3, "getInsets(...)");
        D0 d0A2 = new D0.a(d10).b(D0.n.f(), X0.b.c(bVarF3.f18409a, bVarF3.f18410b, bVarF3.f18411c, 0)).a();
        n.f(d0A2, "build(...)");
        return d0A2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x014f  */
    public final BottomSheetBehavior c(BottomSheetBehavior bottomSheetBehavior, AbstractC2316m abstractC2316m, int i10) {
        Integer numValueOf;
        n.g(bottomSheetBehavior, "behavior");
        n.g(abstractC2316m, "keyboardState");
        Integer numP = p();
        if (numP == null) {
            throw new IllegalStateException("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
        }
        bottomSheetBehavior.K0(true);
        bottomSheetBehavior.F0(true);
        bottomSheetBehavior.Y(this.f2568v);
        C2326x footer = this.f2563q.getFooter();
        if (footer != null) {
            footer.Z(bottomSheetBehavior);
        }
        if (abstractC2316m instanceof C2315l) {
            int size = this.f2563q.getSheetDetents().size();
            if (size != 1) {
                if (size == 2) {
                    return C8.a.e(bottomSheetBehavior, Integer.valueOf(k.f2573a.c(i10, this.f2563q.getSheetDetents().size())), Integer.valueOf((int) (this.f2563q.getSheetDetents().get(0).doubleValue() * ((double) numP.intValue()))), Integer.valueOf((int) (this.f2563q.getSheetDetents().get(1).doubleValue() * ((double) numP.intValue()))));
                }
                if (size == 3) {
                    return C8.a.c(bottomSheetBehavior, Integer.valueOf(k.f2573a.c(i10, this.f2563q.getSheetDetents().size())), Integer.valueOf((int) (this.f2563q.getSheetDetents().get(0).doubleValue() * ((double) numP.intValue()))), Float.valueOf((float) (this.f2563q.getSheetDetents().get(1).doubleValue() / this.f2563q.getSheetDetents().get(2).doubleValue())), Integer.valueOf((int) ((((double) 1) - this.f2563q.getSheetDetents().get(2).doubleValue()) * ((double) numP.intValue()))));
                }
                throw new IllegalStateException("[RNScreens] Invalid detent count " + this.f2563q.getSheetDetents().size() + ". Expected at most 3.");
            }
            if (l.b(this.f2563q)) {
                C2324v contentWrapper = this.f2563q.getContentWrapper();
                if (contentWrapper != null) {
                    numValueOf = Integer.valueOf(contentWrapper.getHeight());
                    if (!l.a(contentWrapper)) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = Integer.valueOf((int) (((Number) AbstractC1199u.j0(this.f2563q.getSheetDetents())).doubleValue() * ((double) numP.intValue())));
            }
            C8.a.b(bottomSheetBehavior, numValueOf, false, 2, null);
            return bottomSheetBehavior;
        }
        if (!(abstractC2316m instanceof C2317n)) {
            if (!(abstractC2316m instanceof C2314k)) {
                throw new Ma.n();
            }
            bottomSheetBehavior.A0(this.f2569w);
            int size2 = this.f2563q.getSheetDetents().size();
            if (size2 == 1) {
                return C8.a.a(bottomSheetBehavior, Integer.valueOf((int) (((Number) AbstractC1199u.j0(this.f2563q.getSheetDetents())).doubleValue() * ((double) numP.intValue()))), false);
            }
            if (size2 == 2) {
                return C8.a.f(bottomSheetBehavior, null, Integer.valueOf((int) (this.f2563q.getSheetDetents().get(0).doubleValue() * ((double) numP.intValue()))), Integer.valueOf((int) (this.f2563q.getSheetDetents().get(1).doubleValue() * ((double) numP.intValue()))), 1, null);
            }
            if (size2 == 3) {
                return C8.a.d(bottomSheetBehavior, null, Integer.valueOf((int) (this.f2563q.getSheetDetents().get(0).doubleValue() * ((double) numP.intValue()))), Float.valueOf((float) (this.f2563q.getSheetDetents().get(1).doubleValue() / this.f2563q.getSheetDetents().get(2).doubleValue())), Integer.valueOf((int) ((((double) 1) - this.f2563q.getSheetDetents().get(2).doubleValue()) * ((double) numP.intValue()))), 1, null);
            }
            throw new IllegalStateException("[RNScreens] Invalid detent count " + this.f2563q.getSheetDetents().size() + ". Expected at most 3.");
        }
        int size3 = this.f2563q.getSheetDetents().size();
        if (size3 == 1) {
            bottomSheetBehavior.Y(this.f2569w);
            return bottomSheetBehavior;
        }
        if (size3 == 2) {
            C8.a.f(bottomSheetBehavior, 3, null, null, 6, null);
            bottomSheetBehavior.Y(this.f2569w);
            return bottomSheetBehavior;
        }
        if (size3 == 3) {
            C8.a.d(bottomSheetBehavior, 3, null, null, null, 14, null);
            bottomSheetBehavior.Y(this.f2569w);
            return bottomSheetBehavior;
        }
        throw new IllegalStateException("[RNScreens] Invalid detent count " + this.f2563q.getSheetDetents().size() + ". Expected at most 3.");
    }

    public final C2321s f() {
        return this.f2563q;
    }

    @Override // androidx.lifecycle.InterfaceC1807o
    public void j(r rVar, AbstractC1803k.a aVar) {
        n.g(rVar, "source");
        n.g(aVar, "event");
        int i10 = d.f2572a[aVar.ordinal()];
        if (i10 == 1) {
            l();
        } else if (i10 == 2) {
            k();
        } else {
            if (i10 != 3) {
                return;
            }
            i();
        }
    }
}
