package com.google.android.material.snackbar;

import B7.c;
import B7.e;
import O7.d;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: loaded from: classes2.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f32762q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Button f32763r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final TimeInterpolator f32764s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f32765t;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32764s = d.g(context, B7.a.f1305R, C7.a.f2534b);
    }

    private static void a(View view, int i10, int i11) {
        if (AbstractC1735a0.T(view)) {
            AbstractC1735a0.B0(view, AbstractC1735a0.E(view), i10, AbstractC1735a0.D(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean b(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f32762q.getPaddingTop() == i11 && this.f32762q.getPaddingBottom() == i12) {
            return z10;
        }
        a(this.f32762q, i11, i12);
        return true;
    }

    public Button getActionView() {
        return this.f32763r;
    }

    public TextView getMessageView() {
        return this.f32762q;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f32762q = (TextView) findViewById(e.f1459Y);
        this.f32763r = (Button) findViewById(e.f1458X);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(c.f1404l);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(c.f1402k);
        Layout layout = this.f32762q.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f32765t <= 0 || this.f32763r.getMeasuredWidth() <= this.f32765t) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f32765t = i10;
    }
}
