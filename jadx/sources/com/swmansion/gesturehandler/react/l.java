package com.swmansion.gesturehandler.react;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.InterfaceC2103h0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final a f33380N = new a(null);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f33381L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private k f33382M;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(ViewGroup viewGroup) {
            UiThreadUtil.assertOnUiThread();
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof l) {
                    return true;
                }
                if (parent instanceof InterfaceC2103h0) {
                    return false;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public l(Context context) {
        super(context);
    }

    public final void L(View view) {
        p026bb.n.g(view, "view");
        k kVar = this.f33382M;
        if (kVar != null) {
            kVar.d(view);
        }
    }

    public final void M() {
        k kVar = this.f33382M;
        if (kVar != null) {
            kVar.j();
        }
    }

    @Override // com.facebook.react.views.view.g, android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "event");
        if (this.f33381L) {
            k kVar = this.f33382M;
            p026bb.n.d(kVar);
            if (kVar.e(motionEvent)) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "ev");
        if (this.f33381L) {
            k kVar = this.f33382M;
            p026bb.n.d(kVar);
            if (kVar.e(motionEvent)) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean zB = f33380N.b(this);
        this.f33381L = !zB;
        if (zB) {
            Log.i("ReactNative", "[GESTURE HANDLER] Gesture handler is already enabled for a parent view");
        }
        if (this.f33381L && this.f33382M == null) {
            Context context = getContext();
            p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            this.f33382M = new k((ReactContext) context, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (this.f33381L) {
            k kVar = this.f33382M;
            p026bb.n.d(kVar);
            kVar.i();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }
}
