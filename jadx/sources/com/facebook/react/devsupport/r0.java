package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.AbstractC2083p;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements E5.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f29509e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M5.e f29510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U f29511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Dialog f29512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p0 f29513d;

    public static final class a {

        /* JADX INFO: renamed from: com.facebook.react.devsupport.r0$a$a, reason: collision with other inner class name */
        public static final class C0403a implements LifecycleEventListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Runnable f29514q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ ReactContext f29515r;

            C0403a(Runnable runnable, ReactContext reactContext) {
                this.f29514q = runnable;
                this.f29515r = reactContext;
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostDestroy() {
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostPause() {
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostResume() {
                this.f29514q.run();
                this.f29515r.removeLifecycleEventListener(this);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(ReactContext reactContext, Runnable runnable) {
            reactContext.addLifecycleEventListener(new C0403a(runnable, reactContext));
        }

        private a() {
        }
    }

    public static final class b extends Dialog {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ r0 f29516q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, r0 r0Var, int i10) {
            super(activity, i10);
            this.f29516q = r0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D0 b(int i10, View view, D0 d10) {
            p026bb.n.g(view, "view");
            p026bb.n.g(d10, "windowInsetsCompat");
            X0.b bVarF = d10.f(i10);
            p026bb.n.f(bVarF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            p026bb.n.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).setMargins(bVarF.f18409a, bVarF.f18410b, bVarF.f18411c, bVarF.f18412d);
            return D0.f23353b;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            Window window = getWindow();
            if (window == null) {
                throw new IllegalStateException("Required value was null.");
            }
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
            final int iH = D0.n.h() | D0.n.b();
            p0 p0Var = this.f29516q.f29513d;
            if (p0Var == null) {
                throw new IllegalStateException("Required value was null.");
            }
            AbstractC1735a0.A0(p0Var, new androidx.core.view.H() { // from class: com.facebook.react.devsupport.s0
                @Override // androidx.core.view.H
                public final D0 a(View view, D0 d10) {
                    return r0.b.b(iH, view, d10);
                }
            });
        }

        @Override // android.app.Dialog, android.view.KeyEvent.Callback
        public boolean onKeyUp(int i10, KeyEvent keyEvent) {
            p026bb.n.g(keyEvent, "event");
            if (i10 == 82) {
                this.f29516q.f29510a.B();
                return true;
            }
            if (this.f29516q.f29511b.b(i10, getCurrentFocus())) {
                this.f29516q.f29510a.x();
            }
            return super.onKeyUp(i10, keyEvent);
        }
    }

    public r0(M5.e eVar) {
        p026bb.n.g(eVar, "devSupportManager");
        this.f29510a = eVar;
        this.f29511b = new U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(r0 r0Var) {
        r0Var.b();
    }

    @Override // E5.h
    public boolean a() {
        Dialog dialog = this.f29512c;
        return dialog != null && dialog.isShowing();
    }

    @Override // E5.h
    public void b() {
        String strL = this.f29510a.l();
        Activity activityA = this.f29510a.a();
        if (activityA == null || activityA.isFinishing()) {
            ReactContext reactContextI = this.f29510a.i();
            if (reactContextI != null) {
                f29509e.b(reactContextI, new Runnable() { // from class: com.facebook.react.devsupport.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.k(this.f29507q);
                    }
                });
                return;
            }
            if (strL == null) {
                strL = "N/A";
            }
            p146k4.a.m("ReactNative", "Unable to launch redbox because react activity and react context is not available, here is the error that redbox would've displayed: " + strL);
            return;
        }
        p0 p0Var = this.f29513d;
        if ((p0Var != null ? p0Var.getContext() : null) != activityA) {
            e(NativeRedBoxSpec.NAME);
        }
        p0 p0Var2 = this.f29513d;
        if (p0Var2 != null) {
            p0Var2.g();
        }
        if (this.f29512c == null) {
            b bVar = new b(activityA, this, AbstractC2083p.f29830c);
            bVar.requestWindowFeature(1);
            p0 p0Var3 = this.f29513d;
            if (p0Var3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            bVar.setContentView(p0Var3);
            this.f29512c = bVar;
        }
        Dialog dialog = this.f29512c;
        if (dialog != null) {
            dialog.show();
        }
    }

    @Override // E5.h
    public void c() {
        try {
            Dialog dialog = this.f29512c;
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (IllegalArgumentException e10) {
            p146k4.a.n("ReactNative", "RedBoxDialogSurfaceDelegate: error while dismissing dialog: ", e10);
        }
        f();
        this.f29512c = null;
    }

    @Override // E5.h
    public boolean d() {
        return this.f29513d != null;
    }

    @Override // E5.h
    public void e(String str) {
        p026bb.n.g(str, "appKey");
        this.f29510a.t();
        Activity activityA = this.f29510a.a();
        if (activityA != null && !activityA.isFinishing()) {
            p0 p0Var = new p0(activityA, this.f29510a, null);
            p0Var.d();
            this.f29513d = p0Var;
            return;
        }
        String strL = this.f29510a.l();
        if (strL == null) {
            strL = "N/A";
        }
        p146k4.a.m("ReactNative", "Unable to launch redbox because react activity is not available, here is the error that redbox would've displayed: " + strL);
    }

    @Override // E5.h
    public void f() {
        this.f29513d = null;
    }
}
