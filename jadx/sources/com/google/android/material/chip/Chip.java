package com.google.android.material.chip;

import B7.i;
import B7.j;
import B7.k;
import Q7.d;
import Q7.f;
import T7.h;
import T7.n;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.C1662g;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.m;
import com.google.android.material.internal.p;
import java.util.List;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
public class Chip extends C1662g implements com.google.android.material.chip.a.InterfaceC0422a, n, Checkable {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final int f32188M = j.f1585q;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final Rect f32189N = new Rect();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final int[] f32190O = {R.attr.state_selected};

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final int[] f32191P = {R.attr.state_checkable};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f32192A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f32193B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f32194C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f32195D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f32196E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f32197F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f32198G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final c f32199H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f32200I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Rect f32201J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final RectF f32202K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final f f32203L;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.material.chip.a f32204u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private InsetDrawable f32205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RippleDrawable f32206w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f32207x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f32208y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f32209z;

    class a extends f {
        a() {
        }

        @Override // Q7.f
        public void a(int i10) {
        }

        @Override // Q7.f
        public void b(Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            chip.setText(chip.f32204u.J2() ? Chip.this.f32204u.e1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f32204u != null) {
                Chip.this.f32204u.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    private class c extends p185n1.a {
        c(Chip chip) {
            super(chip);
        }

        @Override // p185n1.a
        protected int B(float f10, float f11) {
            return (Chip.this.n() && Chip.this.getCloseIconTouchBounds().contains(f10, f11)) ? 1 : 0;
        }

        @Override // p185n1.a
        protected void C(List list) {
            list.add(0);
            if (Chip.this.n() && Chip.this.s() && Chip.this.f32207x != null) {
                list.add(1);
            }
        }

        @Override // p185n1.a
        protected boolean J(int i10, int i11, Bundle bundle) {
            if (i11 != 16) {
                return false;
            }
            if (i10 == 0) {
                return Chip.this.performClick();
            }
            if (i10 == 1) {
                return Chip.this.t();
            }
            return false;
        }

        @Override // p185n1.a
        protected void M(B b10) {
            b10.s0(Chip.this.r());
            b10.v0(Chip.this.isClickable());
            b10.u0(Chip.this.getAccessibilityClassName());
            b10.d1(Chip.this.getText());
        }

        @Override // p185n1.a
        protected void N(int i10, B b10) {
            if (i10 != 1) {
                b10.y0("");
                b10.q0(Chip.f32189N);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                b10.y0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                b10.y0(Chip.this.getContext().getString(i.f1565w, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            b10.q0(Chip.this.getCloseIconTouchBoundsInt());
            b10.b(B.a.f35632i);
            b10.C0(Chip.this.isEnabled());
        }

        @Override // p185n1.a
        protected void O(int i10, boolean z10) {
            if (i10 == 1) {
                Chip.this.f32194C = z10;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1326g);
    }

    private void A() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f32204u) == null) {
            return;
        }
        int iG0 = (int) (aVar.G0() + this.f32204u.g1() + this.f32204u.n0());
        int iL0 = (int) (this.f32204u.L0() + this.f32204u.h1() + this.f32204u.j0());
        if (this.f32205v != null) {
            Rect rect = new Rect();
            this.f32205v.getPadding(rect);
            iL0 += rect.left;
            iG0 += rect.right;
        }
        AbstractC1735a0.B0(this, iL0, getPaddingTop(), iG0, getPaddingBottom());
    }

    private void B() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.n(getContext(), paint, this.f32203L);
        }
    }

    private void C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", AppStateModule.APP_STATE_BACKGROUND) != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    public static /* synthetic */ void b(Chip chip, CompoundButton compoundButton, boolean z10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f32208y;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f32202K.setEmpty();
        if (n() && this.f32207x != null) {
            this.f32204u.V0(this.f32202K);
        }
        return this.f32202K;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f32201J.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f32201J;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.f1();
        }
        return null;
    }

    private void j(com.google.android.material.chip.a aVar) {
        aVar.m2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    private int[] k() {
        ?? IsEnabled = isEnabled();
        int i10 = IsEnabled;
        if (this.f32194C) {
            i10 = IsEnabled + 1;
        }
        int i11 = i10;
        if (this.f32193B) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (this.f32192A) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (isChecked()) {
            i13 = i12 + 1;
        }
        int[] iArr = new int[i13];
        int i14 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i14 = 1;
        }
        if (this.f32194C) {
            iArr[i14] = 16842908;
            i14++;
        }
        if (this.f32193B) {
            iArr[i14] = 16843623;
            i14++;
        }
        if (this.f32192A) {
            iArr[i14] = 16842919;
            i14++;
        }
        if (isChecked()) {
            iArr[i14] = 16842913;
        }
        return iArr;
    }

    private void m() {
        if (getBackgroundDrawable() == this.f32205v && this.f32204u.getCallback() == null) {
            this.f32204u.setCallback(this.f32205v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        com.google.android.material.chip.a aVar = this.f32204u;
        return (aVar == null || aVar.O0() == null) ? false : true;
    }

    private void o(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayI = m.i(context, attributeSet, k.f1748R0, i10, f32188M, new int[0]);
        this.f32195D = typedArrayI.getBoolean(k.f2045x1, false);
        this.f32197F = (int) Math.ceil(typedArrayI.getDimension(k.f1937l1, (float) Math.ceil(p.c(getContext(), 48))));
        typedArrayI.recycle();
    }

    private void p() {
        setOutlineProvider(new b());
    }

    private void q(int i10, int i11, int i12, int i13) {
        this.f32205v = new InsetDrawable((Drawable) this.f32204u, i10, i11, i12, i13);
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f32193B != z10) {
            this.f32193B = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f32192A != z10) {
            this.f32192A = z10;
            refreshDrawableState();
        }
    }

    private void u() {
        if (this.f32205v != null) {
            this.f32205v = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            y();
        }
    }

    private void w(com.google.android.material.chip.a aVar) {
        if (aVar != null) {
            aVar.m2(null);
        }
    }

    private void x() {
        if (n() && s() && this.f32207x != null) {
            AbstractC1735a0.m0(this, this.f32199H);
            this.f32200I = true;
        } else {
            AbstractC1735a0.m0(this, null);
            this.f32200I = false;
        }
    }

    private void y() {
        if (R7.b.f15464a) {
            z();
            return;
        }
        this.f32204u.I2(true);
        AbstractC1735a0.q0(this, getBackgroundDrawable());
        A();
        m();
    }

    private void z() {
        this.f32206w = new RippleDrawable(R7.b.d(this.f32204u.c1()), getBackgroundDrawable(), null);
        this.f32204u.I2(false);
        AbstractC1735a0.q0(this, this.f32206w);
        A();
    }

    @Override // com.google.android.material.chip.a.InterfaceC0422a
    public void a() {
        l(this.f32197F);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f32200I) {
            return this.f32199H.v(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f32200I) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f32199H.w(keyEvent) || this.f32199H.A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.C1662g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f32204u;
        if ((aVar == null || !aVar.m1()) ? false : this.f32204u.i2(k())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f32198G)) {
            return this.f32198G;
        }
        if (!r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f32205v;
        return insetDrawable == null ? this.f32204u : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.C0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.D0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.E0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return Math.max(0.0f, aVar.F0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f32204u;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.G0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.H0();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.I0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.J0();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.K0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.L0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.M0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.N0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.O0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.P0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.Q0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.R0();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.S0();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.U0();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.Y0();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f32200I && (this.f32199H.A() == 1 || this.f32199H.x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C7.c getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.Z0();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.a1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.b1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.c1();
        }
        return null;
    }

    public T7.k getShapeAppearanceModel() {
        return this.f32204u.B();
    }

    public C7.c getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.d1();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.g1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            return aVar.h1();
        }
        return 0.0f;
    }

    public boolean l(int i10) {
        this.f32197F = i10;
        if (!v()) {
            if (this.f32205v != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int iMax = Math.max(0, i10 - this.f32204u.getIntrinsicHeight());
        int iMax2 = Math.max(0, i10 - this.f32204u.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f32205v != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f32205v != null) {
            Rect rect = new Rect();
            this.f32205v.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                y();
                return true;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        q(i11, i12, i11, i12);
        y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.f(this, this.f32204u);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f32190O);
        }
        if (r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f32191P);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f32200I) {
            this.f32199H.I(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(r());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f32196E != i10) {
            this.f32196E = i10;
            A();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f32192A) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f32192A) {
                    t();
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    public boolean r() {
        com.google.android.material.chip.a aVar = this.f32204u;
        return aVar != null && aVar.l1();
    }

    public boolean s() {
        com.google.android.material.chip.a aVar = this.f32204u;
        return aVar != null && aVar.n1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f32198G = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f32206w) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.C1662g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f32206w) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.C1662g, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.u1(z10);
        }
    }

    public void setCheckableResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.v1(i10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar == null) {
            this.f32209z = z10;
        } else if (aVar.l1()) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.w1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.x1(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.y1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.z1(i10);
        }
    }

    public void setCheckedIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.A1(i10);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.C1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.D1(i10);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.E1(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.F1(i10);
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f32204u;
        if (aVar2 != aVar) {
            w(aVar2);
            this.f32204u = aVar;
            aVar.x2(false);
            j(this.f32204u);
            l(this.f32197F);
        }
    }

    public void setChipEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.G1(f10);
        }
    }

    public void setChipEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.H1(i10);
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.I1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.J1(i10);
        }
    }

    public void setChipIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.K1(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.L1(i10);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.M1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.N1(i10);
        }
    }

    public void setChipIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.O1(i10);
        }
    }

    public void setChipMinHeight(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.Q1(f10);
        }
    }

    public void setChipMinHeightResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.R1(i10);
        }
    }

    public void setChipStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.S1(f10);
        }
    }

    public void setChipStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.T1(i10);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.U1(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.V1(i10);
        }
    }

    public void setChipStrokeWidth(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.W1(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.X1(i10);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.Z1(drawable);
        }
        x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.a2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.b2(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.c2(i10);
        }
    }

    public void setCloseIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.d2(i10);
        }
        x();
    }

    public void setCloseIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.e2(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.f2(i10);
        }
    }

    public void setCloseIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.g2(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.h2(i10);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.j2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.k2(i10);
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // androidx.appcompat.widget.C1662g, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.C1662g, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.V(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f32204u == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.n2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f32195D = z10;
        l(this.f32197F);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(C7.c cVar) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.o2(cVar);
        }
    }

    public void setHideMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.p2(i10);
        }
    }

    public void setIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.q2(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.r2(i10);
        }
    }

    public void setIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.s2(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.t2(i10);
        }
    }

    public void setInternalOnCheckedChangeListener(com.google.android.material.internal.f fVar) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f32204u == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.u2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f32208y = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f32207x = onClickListener;
        x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.v2(colorStateList);
        }
        if (this.f32204u.j1()) {
            return;
        }
        z();
    }

    public void setRippleColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.w2(i10);
            if (this.f32204u.j1()) {
                return;
            }
            z();
        }
    }

    @Override // T7.n
    public void setShapeAppearanceModel(T7.k kVar) {
        this.f32204u.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(C7.c cVar) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.y2(cVar);
        }
    }

    public void setShowMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.z2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.J2() ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f32204u;
        if (aVar2 != null) {
            aVar2.A2(charSequence);
        }
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.B2(dVar);
        }
        B();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.D2(f10);
        }
    }

    public void setTextEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.E2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.F2(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics()));
        }
        B();
    }

    public void setTextStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.G2(f10);
        }
    }

    public void setTextStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.H2(i10);
        }
    }

    public boolean t() {
        boolean z10 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f32207x;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z10 = true;
        }
        if (this.f32200I) {
            this.f32199H.U(1, 1);
        }
        return z10;
    }

    public boolean v() {
        return this.f32195D;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f32188M;
        super(W7.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f32201J = new Rect();
        this.f32202K = new RectF();
        this.f32203L = new a();
        Context context2 = getContext();
        C(attributeSet);
        com.google.android.material.chip.a aVarS0 = com.google.android.material.chip.a.s0(context2, attributeSet, i10, i11);
        o(context2, attributeSet, i10);
        setChipDrawable(aVarS0);
        aVarS0.V(AbstractC1735a0.u(this));
        TypedArray typedArrayI = m.i(context2, attributeSet, k.f1748R0, i10, i11, new int[0]);
        boolean zHasValue = typedArrayI.hasValue(k.f1614C1);
        typedArrayI.recycle();
        this.f32199H = new c(this);
        x();
        if (!zHasValue) {
            p();
        }
        setChecked(this.f32209z);
        setText(aVarS0.e1());
        setEllipsize(aVarS0.Y0());
        B();
        if (!this.f32204u.J2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        A();
        if (v()) {
            setMinHeight(this.f32197F);
        }
        this.f32196E = AbstractC1735a0.z(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: I7.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip.b(this.f7599a, compoundButton, z10);
            }
        });
    }

    public void setCloseIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.l2(z10);
        }
        x();
    }

    public void setCheckedIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.B1(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.P1(z10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.C2(i10);
        }
        B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        com.google.android.material.chip.a aVar = this.f32204u;
        if (aVar != null) {
            aVar.C2(i10);
        }
        B();
    }
}
