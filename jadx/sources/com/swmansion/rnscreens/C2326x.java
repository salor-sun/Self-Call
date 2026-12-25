package com.swmansion.rnscreens;

import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1765p0;
import androidx.core.view.D0;
import com.facebook.react.bridge.ReactContext;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.swmansion.rnscreens.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2326x extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final a f33815U = new a(null);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final ReactContext f33816L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f33817M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f33818N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f33819O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f33820P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f33821Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f33822R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final c f33823S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private b f33824T;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.x$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.x$b */
    public static final class b extends BottomSheetBehavior.f {
        b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
            p026bb.n.g(view, "bottomSheet");
            C2326x.this.f33820P = Math.max(f10, 0.0f);
            if (C2326x.this.f33819O) {
                return;
            }
            C2326x c2326x = C2326x.this;
            int i10 = c2326x.f33817M;
            int reactHeight = C2326x.this.getReactHeight();
            C2326x c2326x2 = C2326x.this;
            c2326x.W(i10, reactHeight, c2326x2.d0(c2326x2.f33820P), C2326x.this.f33821Q);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            p026bb.n.g(view, "bottomSheet");
            if (C8.k.f2573a.b(i10)) {
                if (i10 == 3 || i10 == 4 || i10 == 6) {
                    C2326x c2326x = C2326x.this;
                    c2326x.W(c2326x.f33817M, C2326x.this.getReactHeight(), C2326x.this.c0(i10), C2326x.this.f33821Q);
                }
                C2326x.this.f33818N = i10;
            }
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.x$c */
    public static final class c extends C1765p0.b {
        c() {
            super(0);
        }

        @Override // androidx.core.view.C1765p0.b
        public void onEnd(C1765p0 c1765p0) {
            p026bb.n.g(c1765p0, "animation");
            C2326x.this.f33819O = false;
        }

        @Override // androidx.core.view.C1765p0.b
        public D0 onProgress(D0 d10, List list) {
            p026bb.n.g(d10, "insets");
            p026bb.n.g(list, "runningAnimations");
            C2326x.this.f33821Q = d10.f(D0.n.c()).f18412d - d10.f(D0.n.f()).f18412d;
            C2326x c2326x = C2326x.this;
            int i10 = c2326x.f33817M;
            int reactHeight = C2326x.this.getReactHeight();
            C2326x c2326x2 = C2326x.this;
            c2326x.W(i10, reactHeight, c2326x2.d0(c2326x2.f33820P), C2326x.this.f33821Q);
            return d10;
        }

        @Override // androidx.core.view.C1765p0.b
        public C1765p0.a onStart(C1765p0 c1765p0, C1765p0.a aVar) {
            p026bb.n.g(c1765p0, "animation");
            p026bb.n.g(aVar, "bounds");
            C2326x.this.f33819O = true;
            C1765p0.a aVarOnStart = super.onStart(c1765p0, aVar);
            p026bb.n.f(aVarOnStart, "onStart(...)");
            return aVarOnStart;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2326x(ReactContext reactContext) {
        super(reactContext);
        p026bb.n.g(reactContext, "reactContext");
        this.f33816L = reactContext;
        this.f33818N = 5;
        c cVar = new c();
        this.f33823S = cVar;
        Activity currentActivity = reactContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Context detached from activity while creating ScreenFooter");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        p026bb.n.f(decorView, "getDecorView(...)");
        AbstractC1735a0.H0(decorView, cVar);
        this.f33824T = new b();
    }

    public static /* synthetic */ void X(C2326x c2326x, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        c2326x.W(i10, i11, i12, i13);
    }

    private final C2321s a0() {
        C2321s screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final BottomSheetBehavior b0() {
        BottomSheetBehavior<C2321s> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            return sheetBehavior;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int c0(int i10) {
        BottomSheetBehavior bottomSheetBehaviorB0 = b0();
        if (i10 == 3) {
            return bottomSheetBehaviorB0.n0();
        }
        if (i10 == 4) {
            return this.f33817M - bottomSheetBehaviorB0.p0();
        }
        if (i10 == 5) {
            return this.f33817M;
        }
        if (i10 == 6) {
            return (int) (this.f33817M * (1 - bottomSheetBehaviorB0.o0()));
        }
        throw new IllegalArgumentException("[RNScreens] use of stable-state method for unstable state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int d0(float f10) {
        C2321s screenParent = getScreenParent();
        return screenParent != null ? screenParent.getTop() : (int) N7.a.b(c0(4), c0(3), f10);
    }

    private final boolean getHasReceivedInitialLayoutFromParent() {
        return this.f33817M > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getReactHeight() {
        return getMeasuredHeight();
    }

    private final int getReactWidth() {
        return getMeasuredWidth();
    }

    private final C2321s getScreenParent() {
        ViewParent parent = getParent();
        if (parent instanceof C2321s) {
            return (C2321s) parent;
        }
        return null;
    }

    private final BottomSheetBehavior<C2321s> getSheetBehavior() {
        return a0().getSheetBehavior();
    }

    public final void W(int i10, int i11, int i12, int i13) {
        int iMax = ((i10 - i11) - i12) - Math.max(i13, 0);
        int reactHeight = getReactHeight();
        setTop(Math.max(iMax, 0));
        setBottom(getTop() + reactHeight);
    }

    public final void Y(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this.f33817M = i14;
        X(this, i14, getReactHeight(), c0(b0().q0()), 0, 8, null);
    }

    public final void Z(BottomSheetBehavior bottomSheetBehavior) {
        p026bb.n.g(bottomSheetBehavior, "behavior");
        if (this.f33822R) {
            return;
        }
        bottomSheetBehavior.Y(this.f33824T);
        this.f33822R = true;
    }

    public final void e0(BottomSheetBehavior bottomSheetBehavior) {
        p026bb.n.g(bottomSheetBehavior, "behavior");
        if (this.f33822R) {
            bottomSheetBehavior.A0(this.f33824T);
            this.f33822R = false;
        }
    }

    public final ReactContext getReactContext() {
        return this.f33816L;
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        BottomSheetBehavior<C2321s> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            Z(sheetBehavior);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BottomSheetBehavior<C2321s> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            e0(sheetBehavior);
        }
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (getHasReceivedInitialLayoutFromParent()) {
            W(this.f33817M, i13 - i11, c0(b0().q0()), this.f33821Q);
        }
    }
}
