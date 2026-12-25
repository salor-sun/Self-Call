package com.swmansion.rnscreens;

import Ma.InterfaceC1149a;
import Na.AbstractC1199u;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1747g0;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.swmansion.rnscreens.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2321s extends AbstractC2310g implements C2324v.a, F8.b {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final b f33717d0 = new b(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private c f33718A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private d f33719B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f33720C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Integer f33721D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f33722E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Boolean f33723F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f33724G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f33725H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f33726I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f33727J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f33728K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private List f33729L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f33730M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f33731N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f33732O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f33733P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f33734Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private C2326x f33735R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private String f33736S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Boolean f33737T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private Boolean f33738U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Integer f33739V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Integer f33740W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Boolean f33741a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Boolean f33742b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f33743c0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C2113m0 f33744u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private A f33745v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C2323u f33746w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f33747x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f33748y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e f33749z;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.s$a */
    public enum a {
        INACTIVE,
        TRANSITIONING_OR_BELOW_TOP,
        ON_TOP;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33754u = Ta.a.a(a());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.s$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.s$c */
    public enum c {
        PUSH,
        POP;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33758t = Ta.a.a(a());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.s$d */
    public enum d {
        DEFAULT,
        NONE,
        FADE,
        SLIDE_FROM_BOTTOM,
        SLIDE_FROM_RIGHT,
        SLIDE_FROM_LEFT,
        FADE_FROM_BOTTOM,
        IOS_FROM_RIGHT,
        IOS_FROM_LEFT;


        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33759A = Ta.a.a(a());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.s$e */
    public enum e {
        PUSH,
        MODAL,
        TRANSPARENT_MODAL,
        FORM_SHEET;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33775v = Ta.a.a(a());
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.s$f */
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33776a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.TRANSPARENT_MODAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.FORM_SHEET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33776a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.s$g */
    public enum g {
        ORIENTATION,
        COLOR,
        STYLE,
        TRANSLUCENT,
        HIDDEN,
        ANIMATED,
        NAVIGATION_BAR_COLOR,
        NAVIGATION_BAR_TRANSLUCENT,
        NAVIGATION_BAR_HIDDEN;


        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33777A = Ta.a.a(a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2321s(C2113m0 c2113m0) {
        super(c2113m0);
        p026bb.n.g(c2113m0, "reactContext");
        this.f33744u = c2113m0;
        this.f33749z = e.PUSH;
        this.f33718A = c.POP;
        this.f33719B = d.DEFAULT;
        this.f33720C = true;
        this.f33728K = true;
        this.f33729L = AbstractC1199u.r(Double.valueOf(1.0d));
        this.f33730M = -1;
        this.f33732O = true;
        this.f33733P = 24.0f;
        setLayoutParams(new WindowManager.LayoutParams(2));
        this.f33743c0 = true;
    }

    private final void e(int i10, int i11, int i12) {
        b(i10, i11, i12);
    }

    private final void f(int i10, boolean z10) {
        int iE = C2121q0.e(this.f33744u);
        EventDispatcher reactEventDispatcher = getReactEventDispatcher();
        if (reactEventDispatcher != null) {
            reactEventDispatcher.d(new D8.s(iE, getId(), i10, z10));
        }
    }

    @InterfaceC1149a
    public static /* synthetic */ void getNavigationBarColor$annotations() {
    }

    @InterfaceC1149a
    public static /* synthetic */ void getStatusBarColor$annotations() {
    }

    private final void h(ViewGroup viewGroup) {
        for (View view : AbstractC1747g0.a(viewGroup)) {
            viewGroup.endViewTransition(view);
            if (view instanceof W) {
                h(((W) view).getToolbar());
            }
            if (view instanceof ViewGroup) {
                h((ViewGroup) view);
            }
        }
    }

    private final boolean i(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof WebView) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && i((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    private final boolean k() {
        return this.f33746w instanceof L;
    }

    private final void r(int i10) {
        Context context = getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int iE = C2121q0.e(reactContext);
        EventDispatcher eventDispatcherC = C2121q0.c(reactContext, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new D8.d(iE, getId(), i10));
        }
    }

    private final void y(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if ((viewGroup instanceof androidx.swiperefreshlayout.widget.c) && (childAt instanceof ImageView)) {
                    viewGroup.addView(new View(getContext()), i10);
                } else if (childAt != null) {
                    viewGroup.startViewTransition(childAt);
                }
                if (childAt instanceof W) {
                    y(((W) childAt).getToolbar());
                }
                if (childAt instanceof ViewGroup) {
                    y((ViewGroup) childAt);
                }
            }
        }
    }

    @Override // com.swmansion.rnscreens.C2324v.a
    public void a(boolean z10, int i10, int i11, int i12, int i13) {
        BottomSheetBehavior<C2321s> sheetBehavior;
        int i14 = i13 - i11;
        if (C8.l.d(this) && C8.l.b(this) && (sheetBehavior = getSheetBehavior()) != null) {
            C8.a.b(sheetBehavior, Integer.valueOf(i14), false, 2, null);
        }
    }

    public final void d(int i10) {
        C2307d toolbar;
        setImportantForAccessibility(i10);
        W headerConfig = getHeaderConfig();
        if (headerConfig == null || (toolbar = headerConfig.getToolbar()) == null) {
            return;
        }
        toolbar.setImportantForAccessibility(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        p026bb.n.g(sparseArray, "container");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        p026bb.n.g(sparseArray, "container");
    }

    public final void g() {
        if (this.f33724G) {
            this.f33724G = false;
            h(this);
        }
    }

    public final a getActivityState() {
        return this.f33747x;
    }

    @Override // F8.b
    public androidx.fragment.app.i getAssociatedFragment() {
        return getFragment();
    }

    public final C2323u getContainer() {
        return this.f33746w;
    }

    public final C2324v getContentWrapper() {
        Object next;
        Iterator it = AbstractC1747g0.a(this).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((View) next) instanceof C2324v));
        if (next instanceof C2324v) {
            return (C2324v) next;
        }
        return null;
    }

    public final C2326x getFooter() {
        return this.f33735R;
    }

    public final androidx.fragment.app.i getFragment() {
        A a10 = this.f33745v;
        if (a10 != null) {
            return a10.c();
        }
        return null;
    }

    public final A getFragmentWrapper() {
        return this.f33745v;
    }

    public final W getHeaderConfig() {
        Object next;
        Iterator it = AbstractC1747g0.a(this).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((View) next) instanceof W));
        if (next instanceof W) {
            return (W) next;
        }
        return null;
    }

    public final boolean getNativeBackButtonDismissalEnabled() {
        return this.f33743c0;
    }

    public final Integer getNavigationBarColor() {
        return this.f33740W;
    }

    public final C2113m0 getReactContext() {
        return this.f33744u;
    }

    public final EventDispatcher getReactEventDispatcher() {
        return C2121q0.c(this.f33744u, getId());
    }

    public final c getReplaceAnimation() {
        return this.f33718A;
    }

    public final String getScreenId() {
        return this.f33722E;
    }

    public final Integer getScreenOrientation() {
        return this.f33721D;
    }

    public final BottomSheetBehavior<C2321s> getSheetBehavior() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
        CoordinatorLayout.c cVarE = fVar != null ? fVar.e() : null;
        if (cVarE instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) cVarE;
        }
        return null;
    }

    public final boolean getSheetClosesOnTouchOutside() {
        return this.f33732O;
    }

    public final float getSheetCornerRadius() {
        return this.f33727J;
    }

    public final List<Double> getSheetDetents() {
        return this.f33729L;
    }

    public final float getSheetElevation() {
        return this.f33733P;
    }

    public final boolean getSheetExpandsWhenScrolledToEdge() {
        return this.f33728K;
    }

    public final int getSheetInitialDetentIndex() {
        return this.f33731N;
    }

    public final int getSheetLargestUndimmedDetentIndex() {
        return this.f33730M;
    }

    public final boolean getShouldTriggerPostponedTransitionAfterLayout() {
        return this.f33734Q;
    }

    public final d getStackAnimation() {
        return this.f33719B;
    }

    public final e getStackPresentation() {
        return this.f33749z;
    }

    public final Integer getStatusBarColor() {
        return this.f33739V;
    }

    public final String getStatusBarStyle() {
        return this.f33736S;
    }

    public final boolean j() {
        return this.f33724G;
    }

    public final Boolean l() {
        return this.f33742b0;
    }

    public final Boolean m() {
        return this.f33741a0;
    }

    public final Boolean n() {
        return this.f33723F;
    }

    public final Boolean o() {
        return this.f33737T;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        androidx.fragment.app.i fragment;
        T tA;
        C8.j jVarZ2;
        super.onAttachedToWindow();
        if (!C8.l.d(this) || (fragment = getFragment()) == null || (tA = E8.a.a(fragment)) == null || (jVarZ2 = tA.getSheetDelegate()) == null) {
            return;
        }
        C2313j.f33647q.b(jVarZ2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10 && k() && !C8.l.d(this)) {
            e(i12 - i10, i13 - i11, i11);
            r(i11);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (C8.l.d(this)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final Boolean p() {
        return this.f33738U;
    }

    public final boolean q() {
        int i10 = f.f33776a[this.f33749z.ordinal()];
        return i10 == 1 || i10 == 2;
    }

    public final void s(boolean z10) {
        if (C8.l.d(this) && k()) {
            if (z10) {
                e(getWidth(), getHeight(), getTop());
            }
            C2326x c2326x = this.f33735R;
            if (c2326x != null) {
                int left = getLeft();
                int top = getTop();
                int right = getRight();
                int bottom = getBottom();
                C2323u c2323u = this.f33746w;
                p026bb.n.d(c2323u);
                c2326x.Y(z10, left, top, right, bottom, c2323u.getHeight());
            }
        }
    }

    public final void setActivityState(a aVar) {
        p026bb.n.g(aVar, "activityState");
        a aVar2 = this.f33747x;
        if (aVar == aVar2) {
            return;
        }
        if ((this.f33746w instanceof L) && aVar2 != null) {
            p026bb.n.d(aVar2);
            if (aVar.compareTo(aVar2) < 0) {
                throw new IllegalStateException("[RNScreens] activityState can only progress in NativeStack");
            }
        }
        this.f33747x = aVar;
        C2323u c2323u = this.f33746w;
        if (c2323u != null) {
            c2323u.q();
        }
    }

    public final void setBeingRemoved(boolean z10) {
        this.f33724G = z10;
    }

    public final void setContainer(C2323u c2323u) {
        this.f33746w = c2323u;
    }

    public final void setFooter(C2326x c2326x) {
        BottomSheetBehavior<C2321s> sheetBehavior;
        if (c2326x == null && this.f33735R != null) {
            BottomSheetBehavior<C2321s> sheetBehavior2 = getSheetBehavior();
            if (sheetBehavior2 != null) {
                C2326x c2326x2 = this.f33735R;
                p026bb.n.d(c2326x2);
                c2326x2.e0(sheetBehavior2);
            }
        } else if (c2326x != null && (sheetBehavior = getSheetBehavior()) != null) {
            c2326x.Z(sheetBehavior);
        }
        this.f33735R = c2326x;
    }

    public final void setFragmentWrapper(A a10) {
        this.f33745v = a10;
    }

    public final void setGestureEnabled(boolean z10) {
        this.f33720C = z10;
    }

    @Override // android.view.View
    public void setLayerType(int i10, Paint paint) {
    }

    public final void setNativeBackButtonDismissalEnabled(boolean z10) {
        this.f33743c0 = z10;
    }

    public final void setNavigationBarColor(Integer num) {
        if (num != null) {
            d0.f33525a.e();
        }
        this.f33740W = num;
        A a10 = this.f33745v;
        if (a10 != null) {
            d0.f33525a.q(this, a10.b());
        }
    }

    public final void setNavigationBarHidden(Boolean bool) {
        if (bool != null) {
            d0.f33525a.e();
        }
        this.f33742b0 = bool;
        A a10 = this.f33745v;
        if (a10 != null) {
            d0.f33525a.r(this, a10.b());
        }
    }

    public final void setNavigationBarTranslucent(Boolean bool) {
        if (bool != null) {
            d0.f33525a.e();
        }
        this.f33741a0 = bool;
        A a10 = this.f33745v;
        if (a10 != null) {
            d0.f33525a.s(this, a10.b());
        }
    }

    public final void setReplaceAnimation(c cVar) {
        p026bb.n.g(cVar, "<set-?>");
        this.f33718A = cVar;
    }

    public final void setScreenId(String str) {
        this.f33722E = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    public final void setScreenOrientation(String str) {
        int i10;
        if (str == null) {
            this.f33721D = null;
            return;
        }
        d0 d0Var = d0.f33525a;
        d0Var.f();
        switch (str) {
            case "portrait_down":
                i10 = 9;
                break;
            case "all":
                i10 = 10;
                break;
            case "portrait":
                i10 = 7;
                break;
            case "landscape":
                i10 = 6;
                break;
            case "portrait_up":
                i10 = 1;
                break;
            case "landscape_left":
                i10 = 8;
                break;
            case "landscape_right":
                i10 = 0;
                break;
            default:
                i10 = -1;
                break;
        }
        this.f33721D = Integer.valueOf(i10);
        A a10 = this.f33745v;
        if (a10 != null) {
            d0Var.t(this, a10.b());
        }
    }

    public final void setSheetClosesOnTouchOutside(boolean z10) {
        this.f33732O = z10;
    }

    public final void setSheetCornerRadius(float f10) {
        if (this.f33727J == f10) {
            return;
        }
        this.f33727J = f10;
        this.f33726I = true;
    }

    public final void setSheetDetents(List<Double> list) {
        p026bb.n.g(list, "<set-?>");
        this.f33729L = list;
    }

    public final void setSheetElevation(float f10) {
        this.f33733P = f10;
    }

    public final void setSheetExpandsWhenScrolledToEdge(boolean z10) {
        this.f33728K = z10;
    }

    public final void setSheetGrabberVisible(boolean z10) {
        this.f33725H = z10;
    }

    public final void setSheetInitialDetentIndex(int i10) {
        this.f33731N = i10;
    }

    public final void setSheetLargestUndimmedDetentIndex(int i10) {
        this.f33730M = i10;
    }

    public final void setShouldTriggerPostponedTransitionAfterLayout(boolean z10) {
        this.f33734Q = z10;
    }

    public final void setStackAnimation(d dVar) {
        p026bb.n.g(dVar, "<set-?>");
        this.f33719B = dVar;
    }

    public final void setStackPresentation(e eVar) {
        p026bb.n.g(eVar, "<set-?>");
        this.f33749z = eVar;
    }

    public final void setStatusBarAnimated(Boolean bool) {
        this.f33723F = bool;
    }

    public final void setStatusBarColor(Integer num) {
        if (num != null) {
            d0.f33525a.g();
        }
        this.f33739V = num;
        A a10 = this.f33745v;
        if (a10 != null) {
            d0.f33525a.m(this, a10.b(), a10.q());
        }
    }

    public final void setStatusBarHidden(Boolean bool) {
        if (bool != null) {
            d0.f33525a.g();
        }
        this.f33737T = bool;
        A a10 = this.f33745v;
        if (a10 != null) {
            d0.f33525a.o(this, a10.b());
        }
    }

    public final void setStatusBarStyle(String str) {
        if (str != null) {
            d0.f33525a.g();
        }
        this.f33736S = str;
        A a10 = this.f33745v;
        if (a10 != null) {
            d0.f33525a.v(this, a10.b(), a10.q());
        }
    }

    public final void setStatusBarTranslucent(Boolean bool) {
        if (bool != null) {
            d0.f33525a.g();
        }
        this.f33738U = bool;
        A a10 = this.f33745v;
        if (a10 != null) {
            d0.f33525a.w(this, a10.b(), a10.q());
        }
    }

    public final void setTransitioning(boolean z10) {
        if (this.f33748y == z10) {
            return;
        }
        this.f33748y = z10;
        boolean zI = i(this);
        if (!zI || getLayerType() == 2) {
            super.setLayerType((!z10 || zI) ? 0 : 2, null);
        }
    }

    public final void t() {
        if (this.f33726I) {
            this.f33726I = false;
            u();
        }
    }

    public final void u() {
        if (this.f33749z != e.FORM_SHEET || getBackground() == null) {
            return;
        }
        Drawable background = getBackground();
        T7.g gVar = background instanceof T7.g ? (T7.g) background : null;
        if (gVar != null) {
            float fG = com.facebook.react.uimanager.J.g(this.f33727J);
            T7.k.b bVar = new T7.k.b();
            bVar.y(0, fG);
            bVar.D(0, fG);
            gVar.setShapeAppearanceModel(bVar.m());
        }
    }

    public final void v(int i10, boolean z10) {
        f(i10, z10);
        if (z10) {
            b(getWidth(), getHeight(), getTop());
        }
    }

    public final void w(C2324v c2324v) {
        p026bb.n.g(c2324v, "wrapper");
        c2324v.setDelegate$react_native_screens_release(this);
    }

    public final void x() {
        if (this.f33724G) {
            return;
        }
        this.f33724G = true;
        y(this);
    }
}
