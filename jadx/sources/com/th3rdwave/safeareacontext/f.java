package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends com.facebook.react.views.view.g implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private p012ab.o f33863L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private a f33864M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private c f33865N;

    public f(Context context) {
        super(context);
    }

    private final void L() {
        a aVarE;
        p012ab.o oVar = this.f33863L;
        if (oVar == null || (aVarE = h.e(this)) == null) {
            return;
        }
        View rootView = getRootView();
        p026bb.n.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        c cVarA = h.a((ViewGroup) rootView, this);
        if (cVarA == null) {
            return;
        }
        if (p026bb.n.c(this.f33864M, aVarE) && p026bb.n.c(this.f33865N, cVarA)) {
            return;
        }
        oVar.r(this, aVarE, cVarA);
        this.f33864M = aVarE;
        this.f33865N = cVarA;
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        L();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        L();
        return true;
    }

    public final void setOnInsetsChangeHandler(p012ab.o oVar) {
        this.f33863L = oVar;
        L();
    }
}
