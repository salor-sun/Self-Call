package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.D0;
import com.facebook.react.uimanager.C2113m0;

/* JADX INFO: renamed from: com.swmansion.rnscreens.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2307d extends Toolbar {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final W f33519n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private X0.b f33520o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f33521p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f33522q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final Choreographer.FrameCallback f33523r0;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.d$a */
    public static final class a implements Choreographer.FrameCallback {
        a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            C2307d.this.f33522q0 = false;
            C2307d c2307d = C2307d.this;
            c2307d.measure(View.MeasureSpec.makeMeasureSpec(c2307d.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(C2307d.this.getHeight(), Integer.MIN_VALUE));
            C2307d c2307d2 = C2307d.this;
            c2307d2.layout(c2307d2.getLeft(), C2307d.this.getTop(), C2307d.this.getRight(), C2307d.this.getBottom());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307d(Context context, W w10) {
        super(context);
        p026bb.n.g(context, "context");
        p026bb.n.g(w10, "config");
        this.f33519n0 = w10;
        X0.b bVar = X0.b.f18408e;
        p026bb.n.f(bVar, "NONE");
        this.f33520o0 = bVar;
        this.f33523r0 = new a();
    }

    private final void V(int i10, int i11, int i12, int i13) {
        W();
        setPadding(i10, i11, i12, i13);
    }

    private final void W() {
        this.f33521p0 = getShouldAvoidDisplayCutout();
    }

    private final boolean getShouldApplyTopInset() {
        return this.f33519n0.i();
    }

    private final boolean getShouldAvoidDisplayCutout() {
        return this.f33519n0.i();
    }

    public final void X() {
        setContentInsetStartWithNavigation(this.f33519n0.getPreferredContentInsetStartWithNavigation());
        L(this.f33519n0.getPreferredContentInsetStart(), this.f33519n0.getPreferredContentInsetEnd());
    }

    public final W getConfig() {
        return this.f33519n0;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        WindowInsets rootWindowInsets = getRootWindowInsets();
        X0.b bVarB = L8.d.b(this, D0.n.b(), rootWindowInsets, false, 4, null);
        X0.b bVarB2 = L8.d.b(this, D0.n.h(), rootWindowInsets, false, 4, null);
        X0.b bVarA = L8.d.a(this, D0.n.h(), rootWindowInsets, true);
        X0.b bVarC = X0.b.c(bVarB.f18409a + bVarB2.f18409a, 0, bVarB.f18411c + bVarB2.f18411c, 0);
        p026bb.n.f(bVarC, "of(...)");
        X0.b bVarC2 = X0.b.c(0, Math.max(bVarB.f18410b, getShouldApplyTopInset() ? bVarA.f18410b : 0), 0, Math.max(bVarB.f18412d, 0));
        p026bb.n.f(bVarC2, "of(...)");
        X0.b bVarA2 = X0.b.a(bVarC, bVarC2);
        p026bb.n.f(bVarA2, "add(...)");
        if (!p026bb.n.c(this.f33520o0, bVarA2)) {
            this.f33520o0 = bVarA2;
            V(bVarA2.f18409a, bVarA2.f18410b, bVarA2.f18411c, bVarA2.f18412d);
        }
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f33519n0.k(this, z10 || this.f33521p0);
        this.f33521p0 = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        Window window;
        WindowManager.LayoutParams attributes;
        super.requestLayout();
        Context context = getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        Activity currentActivity = ((C2113m0) context).getCurrentActivity();
        Integer numValueOf = (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : Integer.valueOf(attributes.softInputMode);
        if (Build.VERSION.SDK_INT > 29 || numValueOf == null || numValueOf.intValue() != 32 || this.f33522q0 || this.f33523r0 == null) {
            return;
        }
        this.f33522q0 = true;
        com.facebook.react.modules.core.b.f29661f.a().k(com.facebook.react.modules.core.b.a.NATIVE_ANIMATED_MODULE, this.f33523r0);
    }
}
