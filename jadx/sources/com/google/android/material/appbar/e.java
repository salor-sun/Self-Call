package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1769s;
import androidx.core.view.D0;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class e extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Rect f31916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f31917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f31918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f31919g;

    public e() {
        this.f31916d = new Rect();
        this.f31917e = new Rect();
        this.f31918f = 0;
    }

    private static int N(int i10) {
        if (i10 == 0) {
            return 8388659;
        }
        return i10;
    }

    @Override // com.google.android.material.appbar.f
    protected void F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        View viewH = H(coordinatorLayout.s(view));
        if (viewH == null) {
            super.F(coordinatorLayout, view, i10);
            this.f31918f = 0;
            return;
        }
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        Rect rect = this.f31916d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, viewH.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((coordinatorLayout.getHeight() + viewH.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        D0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && AbstractC1735a0.w(coordinatorLayout) && !AbstractC1735a0.w(view)) {
            rect.left += lastWindowInsets.k();
            rect.right -= lastWindowInsets.l();
        }
        Rect rect2 = this.f31917e;
        AbstractC1769s.a(N(fVar.f23305c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
        int I10 = I(viewH);
        view.layout(rect2.left, rect2.top - I10, rect2.right, rect2.bottom - I10);
        this.f31918f = rect2.top - viewH.getBottom();
    }

    abstract View H(List list);

    final int I(View view) {
        if (this.f31919g == 0) {
            return 0;
        }
        float fJ = J(view);
        int i10 = this.f31919g;
        return p002a1.a.b((int) (fJ * i10), 0, i10);
    }

    abstract float J(View view);

    public final int K() {
        return this.f31919g;
    }

    int L(View view) {
        return view.getMeasuredHeight();
    }

    final int M() {
        return this.f31918f;
    }

    public final void O(int i10) {
        this.f31919g = i10;
    }

    protected boolean P() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        View viewH;
        D0 lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (viewH = H(coordinatorLayout.s(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (AbstractC1735a0.w(viewH) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m() + lastWindowInsets.j();
        }
        int iL = size + L(viewH);
        int measuredHeight = viewH.getMeasuredHeight();
        if (P()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iL -= measuredHeight;
        }
        coordinatorLayout.L(view, i10, i11, View.MeasureSpec.makeMeasureSpec(iL, i14 == -1 ? 1073741824 : Integer.MIN_VALUE), i13);
        return true;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31916d = new Rect();
        this.f31917e = new Rect();
        this.f31918f = 0;
    }
}
