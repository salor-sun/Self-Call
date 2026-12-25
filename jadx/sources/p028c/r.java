package p028c;

import W2.f;
import W2.h;
import W2.i;
import W2.m;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.C1811t;
import androidx.lifecycle.W;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public class r extends Dialog implements androidx.lifecycle.r, y, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C1811t f27505q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h f27506r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final w f27507s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, int i10) {
        super(context, i10);
        n.g(context, "context");
        this.f27506r = h.f18203c.b(this);
        this.f27507s = new w(new Runnable() { // from class: c.q
            @Override // java.lang.Runnable
            public final void run() {
                r.d(this.f27504q);
            }
        });
    }

    private final C1811t b() {
        C1811t c1811t = this.f27505q;
        if (c1811t != null) {
            return c1811t;
        }
        C1811t c1811t2 = new C1811t(this);
        this.f27505q = c1811t2;
        return c1811t2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(r rVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        n.g(view, "view");
        c();
        super.addContentView(view, layoutParams);
    }

    public void c() {
        Window window = getWindow();
        n.d(window);
        View decorView = window.getDecorView();
        n.f(decorView, "window!!.decorView");
        W.b(decorView, this);
        Window window2 = getWindow();
        n.d(window2);
        View decorView2 = window2.getDecorView();
        n.f(decorView2, "window!!.decorView");
        B.a(decorView2, this);
        Window window3 = getWindow();
        n.d(window3);
        View decorView3 = window3.getDecorView();
        n.f(decorView3, "window!!.decorView");
        m.b(decorView3, this);
    }

    @Override // W2.i
    public f j() {
        return this.f27506r.b();
    }

    @Override // p028c.y
    public final w n() {
        return this.f27507s;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f27507s.k();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            w wVar = this.f27507s;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            n.f(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            wVar.n(onBackInvokedDispatcher);
        }
        this.f27506r.d(bundle);
        b().i(AbstractC1803k.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        n.f(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f27506r.e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        b().i(AbstractC1803k.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        b().i(AbstractC1803k.a.ON_DESTROY);
        this.f27505q = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        c();
        super.setContentView(i10);
    }

    @Override // androidx.lifecycle.r
    public AbstractC1803k y() {
        return b();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        n.g(view, "view");
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        n.g(view, "view");
        c();
        super.setContentView(view, layoutParams);
    }
}
