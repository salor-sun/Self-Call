package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.InterfaceC2103h0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f33372g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactContext f33373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A8.i f33374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC0627d f33375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewGroup f33376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33378f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewGroup b(ViewGroup viewGroup) {
            UiThreadUtil.assertOnUiThread();
            ViewParent parent = viewGroup;
            while (parent != null && !(parent instanceof InterfaceC2103h0)) {
                parent = parent.getParent();
            }
            if (parent != null) {
                return (ViewGroup) parent;
            }
            throw new IllegalStateException(("View " + viewGroup + " has not been mounted under ReactRootView").toString());
        }

        private a() {
        }
    }

    public final class b extends AbstractC0627d {
        public b(int i10) {
            I0(i10);
        }

        private final void U0(MotionEvent motionEvent) {
            A8.i iVarP;
            if (S() == 0 && (!k.this.f33377e || (iVarP = P()) == null || !iVarP.v())) {
                p();
                k.this.f33377e = false;
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 10) {
                B();
            }
        }

        @Override // A8.AbstractC0627d
        protected void j0() {
            k.this.f33377e = true;
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setAction(3);
            if (k.this.f() instanceof InterfaceC2103h0) {
                InterfaceC2103h0 interfaceC2103h0 = (InterfaceC2103h0) k.this.f();
                ViewGroup viewGroupF = k.this.f();
                p026bb.n.d(motionEventObtain);
                interfaceC2103h0.b(viewGroupF, motionEventObtain);
            }
            motionEventObtain.recycle();
        }

        @Override // A8.AbstractC0627d
        protected void l0(MotionEvent motionEvent, MotionEvent motionEvent2) {
            p026bb.n.g(motionEvent, "event");
            p026bb.n.g(motionEvent2, "sourceEvent");
            U0(motionEvent);
        }

        @Override // A8.AbstractC0627d
        protected void m0(MotionEvent motionEvent, MotionEvent motionEvent2) {
            p026bb.n.g(motionEvent, "event");
            p026bb.n.g(motionEvent2, "sourceEvent");
            U0(motionEvent);
        }
    }

    public k(ReactContext reactContext, ViewGroup viewGroup) {
        p026bb.n.g(reactContext, "context");
        p026bb.n.g(viewGroup, "wrappedView");
        this.f33373a = reactContext;
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        NativeModule nativeModule = reactContext.getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        p026bb.n.d(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        i registry = rNGestureHandlerModule.getRegistry();
        ViewGroup viewGroupB = f33372g.b(viewGroup);
        this.f33376d = viewGroupB;
        Log.i("ReactNative", "[GESTURE HANDLER] Initialize gesture handler for root view " + viewGroupB);
        A8.i iVar = new A8.i(viewGroup, registry, new o());
        iVar.F(0.1f);
        this.f33374b = iVar;
        b bVar = new b(-id);
        this.f33375c = bVar;
        registry.j(bVar);
        registry.c(bVar.T(), id, 3);
        rNGestureHandlerModule.registerRootHelper(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(k kVar) {
        kVar.k();
    }

    private final void k() {
        AbstractC0627d abstractC0627d = this.f33375c;
        if (abstractC0627d == null || abstractC0627d.S() != 2) {
            return;
        }
        abstractC0627d.k();
        abstractC0627d.B();
    }

    public final void d(View view) {
        p026bb.n.g(view, "view");
        A8.i iVar = this.f33374b;
        if (iVar != null) {
            iVar.f(view);
        }
    }

    public final boolean e(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "ev");
        this.f33378f = true;
        A8.i iVar = this.f33374b;
        p026bb.n.d(iVar);
        iVar.B(motionEvent);
        this.f33378f = false;
        return this.f33377e;
    }

    public final ViewGroup f() {
        return this.f33376d;
    }

    public final void g(int i10, boolean z10) {
        if (z10) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.j
                @Override // java.lang.Runnable
                public final void run() {
                    k.h(this.f33371q);
                }
            });
        }
    }

    public final void i() {
        if (this.f33374b == null || this.f33378f) {
            return;
        }
        k();
    }

    public final void j() {
        Log.i("ReactNative", "[GESTURE HANDLER] Tearing down gesture handler registered for root view " + this.f33376d);
        ReactContext reactContext = this.f33373a;
        p026bb.n.e(reactContext, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        NativeModule nativeModule = ((C2113m0) reactContext).b().getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        p026bb.n.d(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        i registry = rNGestureHandlerModule.getRegistry();
        AbstractC0627d abstractC0627d = this.f33375c;
        p026bb.n.d(abstractC0627d);
        registry.g(abstractC0627d.T());
        rNGestureHandlerModule.unregisterRootHelper(this);
    }
}
