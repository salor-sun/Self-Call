package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes2.dex */
abstract class f extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f31920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31922c;

    public f() {
        this.f31921b = 0;
        this.f31922c = 0;
    }

    public int E() {
        g gVar = this.f31920a;
        if (gVar != null) {
            return gVar.b();
        }
        return 0;
    }

    protected void F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        coordinatorLayout.K(view, i10);
    }

    public boolean G(int i10) {
        g gVar = this.f31920a;
        if (gVar != null) {
            return gVar.e(i10);
        }
        this.f31921b = i10;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        F(coordinatorLayout, view, i10);
        if (this.f31920a == null) {
            this.f31920a = new g(view);
        }
        this.f31920a.c();
        this.f31920a.a();
        int i11 = this.f31921b;
        if (i11 != 0) {
            this.f31920a.e(i11);
            this.f31921b = 0;
        }
        int i12 = this.f31922c;
        if (i12 == 0) {
            return true;
        }
        this.f31920a.d(i12);
        this.f31922c = 0;
        return true;
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31921b = 0;
        this.f31922c = 0;
    }
}
