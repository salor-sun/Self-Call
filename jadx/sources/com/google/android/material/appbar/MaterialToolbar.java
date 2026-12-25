package com.google.android.material.appbar;

import B7.j;
import B7.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC1735a0;
import com.google.android.material.internal.m;
import com.google.android.material.internal.n;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final int f31892s0 = j.f1593y;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final ImageView.ScaleType[] f31893t0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Integer f31894n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f31895o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f31896p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private ImageView.ScaleType f31897q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Boolean f31898r0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1331i0);
    }

    private Pair U(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void V(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : com.google.android.material.drawable.d.f(background);
        if (colorStateListValueOf != null) {
            T7.g gVar = new T7.g();
            gVar.W(colorStateListValueOf);
            gVar.L(context);
            gVar.V(AbstractC1735a0.u(this));
            AbstractC1735a0.q0(this, gVar);
        }
    }

    private void W(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    private void X() {
        if (this.f31895o0 || this.f31896p0) {
            TextView textViewE = n.e(this);
            TextView textViewC = n.c(this);
            if (textViewE == null && textViewC == null) {
                return;
            }
            Pair pairU = U(textViewE, textViewC);
            if (this.f31895o0 && textViewE != null) {
                W(textViewE, pairU);
            }
            if (!this.f31896p0 || textViewC == null) {
                return;
            }
            W(textViewC, pairU);
        }
    }

    private Drawable Y(Drawable drawable) {
        if (drawable == null || this.f31894n0 == null) {
            return drawable;
        }
        Drawable drawableR = Y0.a.r(drawable.mutate());
        Y0.a.n(drawableR, this.f31894n0.intValue());
        return drawableR;
    }

    private void Z() {
        ImageView imageViewB = n.b(this);
        if (imageViewB != null) {
            Boolean bool = this.f31898r0;
            if (bool != null) {
                imageViewB.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f31897q0;
            if (scaleType != null) {
                imageViewB.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f31897q0;
    }

    public Integer getNavigationIconTint() {
        return this.f31894n0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        T7.h.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        X();
        Z();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        T7.h.d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f31898r0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f31898r0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f31897q0 != scaleType) {
            this.f31897q0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(Y(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f31894n0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f31896p0 != z10) {
            this.f31896p0 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f31895o0 != z10) {
            this.f31895o0 = z10;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void z(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof androidx.appcompat.view.menu.e;
        if (z10) {
            ((androidx.appcompat.view.menu.e) menu).i0();
        }
        super.z(i10);
        if (z10) {
            ((androidx.appcompat.view.menu.e) menu).h0();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f31892s0;
        super(W7.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayI = m.i(context2, attributeSet, k.f2003s4, i10, i11, new int[0]);
        if (typedArrayI.hasValue(k.f2030v4)) {
            setNavigationIconTint(typedArrayI.getColor(k.f2030v4, -1));
        }
        this.f31895o0 = typedArrayI.getBoolean(k.f2048x4, false);
        this.f31896p0 = typedArrayI.getBoolean(k.f2039w4, false);
        int i12 = typedArrayI.getInt(k.f2021u4, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f31893t0;
            if (i12 < scaleTypeArr.length) {
                this.f31897q0 = scaleTypeArr[i12];
            }
        }
        if (typedArrayI.hasValue(k.f2012t4)) {
            this.f31898r0 = Boolean.valueOf(typedArrayI.getBoolean(k.f2012t4, false));
        }
        typedArrayI.recycle();
        V(context2);
    }
}
