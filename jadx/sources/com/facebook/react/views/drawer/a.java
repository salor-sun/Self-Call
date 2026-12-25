package com.facebook.react.views.drawer;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p087g1.B;
import p218p6.p;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p227q1.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final b f30368m0 = new b(null);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f30369j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f30370k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f30371l0;

    /* JADX INFO: renamed from: com.facebook.react.views.drawer.a$a, reason: collision with other inner class name */
    public static final class C0412a extends C1734a {
        C0412a() {
        }

        @Override // androidx.core.view.C1734a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            n.g(view, "host");
            n.g(accessibilityEvent, "event");
            super.f(view, accessibilityEvent);
            Object tag = view.getTag(AbstractC2079l.f29598h);
            if (tag instanceof L.d) {
                accessibilityEvent.setClassName(L.d.j((L.d) tag));
            }
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, B b10) {
            n.g(view, "host");
            n.g(b10, "info");
            super.g(view, b10);
            L.d dVarH = L.d.h(view);
            if (dVarH != null) {
                b10.u0(L.d.j(dVarH));
            }
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ReactContext reactContext) {
        super(reactContext);
        n.g(reactContext, "reactContext");
        this.f30369j0 = 8388611;
        this.f30370k0 = -1;
        AbstractC1735a0.m0(this, new C0412a());
    }

    public final void W() {
        d(this.f30369j0);
    }

    public final void X() {
        I(this.f30369j0);
    }

    public final void Y() {
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            n.e(layoutParams, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout.LayoutParams");
            q1.a.f fVar = (q1.a.f) layoutParams;
            fVar.f41882a = this.f30369j0;
            ((ViewGroup.MarginLayoutParams) fVar).width = this.f30370k0;
            childAt.setLayoutParams(fVar);
            childAt.setClickable(true);
        }
    }

    @Override // p227q1.a, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n.g(motionEvent, "ev");
        try {
            if (!super.onInterceptTouchEvent(motionEvent)) {
                return false;
            }
            p.b(this, motionEvent);
            this.f30371l0 = true;
            return true;
        } catch (IllegalArgumentException e10) {
            p146k4.a.J("ReactNative", "Error intercepting touch event.", e10);
            return false;
        }
    }

    @Override // p227q1.a, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        n.g(motionEvent, "ev");
        if (motionEvent.getActionMasked() == 1 && this.f30371l0) {
            p.a(this, motionEvent);
            this.f30371l0 = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setDrawerPosition$ReactAndroid_release(int i10) {
        this.f30369j0 = i10;
        Y();
    }

    public final void setDrawerWidth$ReactAndroid_release(int i10) {
        this.f30370k0 = i10;
        Y();
    }
}
