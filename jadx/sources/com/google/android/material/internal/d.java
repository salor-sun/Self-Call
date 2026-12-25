package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.T;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends T {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Drawable f32576F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Rect f32577G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Rect f32578H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f32579I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected boolean f32580J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    boolean f32581K;

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f32577G = new Rect();
        this.f32578H = new Rect();
        this.f32579I = 119;
        this.f32580J = true;
        this.f32581K = false;
        TypedArray typedArrayI = m.i(context, attributeSet, B7.k.f1947m2, i10, 0, new int[0]);
        this.f32579I = typedArrayI.getInt(B7.k.f1965o2, this.f32579I);
        Drawable drawable = typedArrayI.getDrawable(B7.k.f1956n2);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f32580J = typedArrayI.getBoolean(B7.k.f1974p2, true);
        typedArrayI.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f32576F;
        if (drawable != null) {
            if (this.f32581K) {
                this.f32581K = false;
                Rect rect = this.f32577G;
                Rect rect2 = this.f32578H;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f32580J) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f32579I, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f32576F;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f32576F;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f32576F.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f32576F;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f32579I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f32576F;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.T, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f32581K = z10 | this.f32581K;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f32581K = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f32576F;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f32576F);
            }
            this.f32576F = drawable;
            this.f32581K = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f32579I == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.f32579I != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f32579I = i10;
            if (i10 == 119 && this.f32576F != null) {
                this.f32576F.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f32576F;
    }
}
