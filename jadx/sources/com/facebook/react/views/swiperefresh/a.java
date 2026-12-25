package com.facebook.react.views.swiperefresh;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p218p6.p;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends androidx.swiperefreshlayout.widget.c {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final C0416a f30625r0 = new C0416a(null);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f30626k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f30627l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f30628m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final int f30629n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private float f30630o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f30631p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f30632q0;

    /* JADX INFO: renamed from: com.facebook.react.views.swiperefresh.a$a, reason: collision with other inner class name */
    private static final class C0416a {
        public /* synthetic */ C0416a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0416a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ReactContext reactContext) {
        super(reactContext);
        n.g(reactContext, "reactContext");
        this.f30629n0 = ViewConfiguration.get(reactContext).getScaledTouchSlop();
    }

    private final boolean B(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f30630o0 = motionEvent.getX();
            this.f30631p0 = false;
        } else if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.f30630o0);
            if (this.f30631p0 || fAbs > this.f30629n0) {
                this.f30631p0 = true;
                return false;
            }
        }
        return true;
    }

    @Override // androidx.swiperefreshlayout.widget.c
    public boolean d() {
        View childAt = getChildAt(0);
        return childAt != null ? childAt.canScrollVertically(-1) : super.d();
    }

    @Override // androidx.swiperefreshlayout.widget.c, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n.g(motionEvent, "ev");
        if (!B(motionEvent) || !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        p.b(this, motionEvent);
        this.f30632q0 = true;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    @Override // androidx.swiperefreshlayout.widget.c, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f30626k0) {
            return;
        }
        this.f30626k0 = true;
        setProgressViewOffset(this.f30628m0);
        setRefreshing(this.f30627l0);
    }

    @Override // androidx.swiperefreshlayout.widget.c, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        n.g(motionEvent, "ev");
        if (motionEvent.getActionMasked() == 1 && this.f30632q0) {
            p.a(this, motionEvent);
            this.f30632q0 = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public final void setProgressViewOffset(float f10) {
        this.f30628m0 = f10;
        if (this.f30626k0) {
            int progressCircleDiameter = getProgressCircleDiameter();
            s(false, Math.round(J.i(f10)) - progressCircleDiameter, Math.round(J.i(f10 + 64.0f)) - progressCircleDiameter);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.c
    public void setRefreshing(boolean z10) {
        this.f30627l0 = z10;
        if (this.f30626k0) {
            super.setRefreshing(z10);
        }
    }
}
