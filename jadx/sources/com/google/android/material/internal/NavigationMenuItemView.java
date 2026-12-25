package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.T;
import androidx.appcompat.widget.m0;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationMenuItemView extends d implements androidx.appcompat.view.menu.k.a {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final int[] f32486W = {R.attr.state_checked};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f32487L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f32488M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    boolean f32489N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    boolean f32490O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final CheckedTextView f32491P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private FrameLayout f32492Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f32493R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private ColorStateList f32494S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f32495T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private Drawable f32496U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final C1734a f32497V;

    class a extends C1734a {
        a() {
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            b10.s0(NavigationMenuItemView.this.f32489N);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private StateListDrawable A() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(p099h.a.f36125t, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f32486W, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean B() {
        return this.f32493R.getTitle() == null && this.f32493R.getIcon() == null && this.f32493R.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f32492Q == null) {
                this.f32492Q = (FrameLayout) ((ViewStub) findViewById(B7.e.f1469e)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f32492Q.removeAllViews();
            this.f32492Q.addView(view);
        }
    }

    private void z() {
        if (B()) {
            this.f32491P.setVisibility(8);
            FrameLayout frameLayout = this.f32492Q;
            if (frameLayout != null) {
                T.a aVar = (T.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f32492Q.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f32491P.setVisibility(0);
        FrameLayout frameLayout2 = this.f32492Q;
        if (frameLayout2 != null) {
            T.a aVar2 = (T.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f32492Q.setLayoutParams(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(androidx.appcompat.view.menu.g gVar, int i10) {
        this.f32493R = gVar;
        if (gVar.getItemId() > 0) {
            setId(gVar.getItemId());
        }
        setVisibility(gVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            AbstractC1735a0.q0(this, A());
        }
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setTitle(gVar.getTitle());
        setIcon(gVar.getIcon());
        setActionView(gVar.getActionView());
        setContentDescription(gVar.getContentDescription());
        m0.a(this, gVar.getTooltipText());
        z();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.g getItemData() {
        return this.f32493R;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.g gVar = this.f32493R;
        if (gVar != null && gVar.isCheckable() && this.f32493R.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f32486W);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f32489N != z10) {
            this.f32489N = z10;
            this.f32497V.l(this.f32491P, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f32491P.setChecked(z10);
        CheckedTextView checkedTextView = this.f32491P;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f32490O) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f32495T) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = Y0.a.r(drawable).mutate();
                Y0.a.o(drawable, this.f32494S);
            }
            int i10 = this.f32487L;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f32488M) {
            if (this.f32496U == null) {
                Drawable drawableF = W0.h.f(getResources(), B7.d.f1434k, getContext().getTheme());
                this.f32496U = drawableF;
                if (drawableF != null) {
                    int i11 = this.f32487L;
                    drawableF.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f32496U;
        }
        androidx.core.widget.i.i(this.f32491P, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f32491P.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f32487L = i10;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f32494S = colorStateList;
        this.f32495T = colorStateList != null;
        androidx.appcompat.view.menu.g gVar = this.f32493R;
        if (gVar != null) {
            setIcon(gVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f32491P.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f32488M = z10;
    }

    public void setTextAppearance(int i10) {
        androidx.core.widget.i.o(this.f32491P, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f32491P.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f32491P.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f32490O = true;
        a aVar = new a();
        this.f32497V = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(B7.g.f1499b, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(B7.c.f1400j));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(B7.e.f1471f);
        this.f32491P = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        AbstractC1735a0.m0(checkedTextView, aVar);
    }
}
