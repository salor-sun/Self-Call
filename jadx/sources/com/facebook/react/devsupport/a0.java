package com.facebook.react.devsupport;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements E5.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M5.e f29420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f29421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Z f29422c;

    public a0(M5.e eVar) {
        p026bb.n.g(eVar, "devSupportManager");
        this.f29420a = eVar;
    }

    @Override // E5.h
    public boolean a() {
        Z z10 = this.f29422c;
        if (z10 != null) {
            return z10.isShowing();
        }
        return false;
    }

    @Override // E5.h
    public void b() {
        if (a() || !d()) {
            return;
        }
        Activity activityA = this.f29420a.a();
        if (activityA == null || activityA.isFinishing()) {
            p288u6.d.a("Unable to launch logbox because react activity is not available, here is the error that logbox would've displayed: ");
            return;
        }
        Z z10 = new Z(activityA, this.f29421b);
        this.f29422c = z10;
        z10.setCancelable(false);
        z10.show();
    }

    @Override // E5.h
    public void c() {
        Z z10;
        if (a() && (z10 = this.f29422c) != null) {
            z10.dismiss();
        }
        View view = this.f29421b;
        ViewGroup viewGroup = (ViewGroup) (view != null ? view.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView(this.f29421b);
        }
        this.f29422c = null;
    }

    @Override // E5.h
    public boolean d() {
        return this.f29421b != null;
    }

    @Override // E5.h
    public void e(String str) {
        p026bb.n.g(str, "appKey");
        A5.a.b(p026bb.n.c(str, "LogBox"), "This surface manager can only create LogBox React application");
        View viewB = this.f29420a.b("LogBox");
        this.f29421b = viewB;
        if (viewB == null) {
            p288u6.d.a("Unable to launch logbox because react was unable to create the root view");
        }
    }

    @Override // E5.h
    public void f() {
        View view = this.f29421b;
        if (view != null) {
            this.f29420a.e(view);
            this.f29421b = null;
        }
    }
}
