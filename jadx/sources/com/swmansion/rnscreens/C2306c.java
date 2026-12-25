package com.swmansion.rnscreens;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: com.swmansion.rnscreens.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2306c extends SearchView {

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private SearchView.l f33512G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private View.OnClickListener f33513H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private p028c.v f33514I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private final C2311h f33515J0;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.c$a */
    public static final class a extends p028c.v {
        a() {
            super(true);
        }

        @Override // p028c.v
        public void d() {
            C2306c.this.setIconified(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306c(Context context, androidx.fragment.app.i iVar) {
        super(context);
        p026bb.n.g(context, "context");
        p026bb.n.g(iVar, "fragment");
        a aVar = new a();
        this.f33514I0 = aVar;
        this.f33515J0 = new C2311h(iVar, aVar);
        super.setOnSearchClickListener(new View.OnClickListener() { // from class: com.swmansion.rnscreens.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2306c.m0(this.f33506q, view);
            }
        });
        super.setOnCloseListener(new SearchView.l() { // from class: com.swmansion.rnscreens.b
            @Override // androidx.appcompat.widget.SearchView.l
            public final boolean a() {
                return C2306c.n0(this.f33509a);
            }
        });
        setMaxWidth(Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(C2306c c2306c, View view) {
        View.OnClickListener onClickListener = c2306c.f33513H0;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        c2306c.f33515J0.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n0(C2306c c2306c) {
        SearchView.l lVar = c2306c.f33512G0;
        boolean zA = lVar != null ? lVar.a() : false;
        c2306c.f33515J0.c();
        return zA;
    }

    public final boolean getOverrideBackAction() {
        return this.f33515J0.a();
    }

    public final void o0() {
        b0("", false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (J()) {
            return;
        }
        this.f33515J0.b();
    }

    @Override // androidx.appcompat.widget.SearchView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f33515J0.c();
    }

    public final void p0() {
        setIconified(false);
        requestFocusFromTouch();
    }

    @Override // androidx.appcompat.widget.SearchView
    public void setOnCloseListener(SearchView.l lVar) {
        this.f33512G0 = lVar;
    }

    @Override // androidx.appcompat.widget.SearchView
    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f33513H0 = onClickListener;
    }

    public final void setOverrideBackAction(boolean z10) {
        this.f33515J0.d(z10);
    }

    public final void setText(String str) {
        p026bb.n.g(str, "text");
        b0(str, false);
    }
}
