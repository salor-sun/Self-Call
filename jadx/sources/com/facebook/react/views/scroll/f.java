package com.facebook.react.views.scroll;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final boolean f30485L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(context);
        p026bb.n.g(context, "context");
        this.f30485L = com.facebook.react.modules.i18nmanager.a.f29713a.a().i(context);
    }

    @Override // com.facebook.react.views.view.g, com.facebook.react.uimanager.N
    public boolean getRemoveClippedSubviews() {
        return super.getRemoveClippedSubviews();
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f30485L) {
            setLeft(0);
            setTop(i11);
            setRight(i12 - i10);
            setBottom(i13);
        }
    }

    @Override // com.facebook.react.views.view.g
    public void setRemoveClippedSubviews(boolean z10) {
        if (this.f30485L) {
            super.setRemoveClippedSubviews(false);
        } else {
            super.setRemoveClippedSubviews(z10);
        }
    }
}
