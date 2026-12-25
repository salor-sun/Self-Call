package com.google.android.material.button;

import B7.j;
import Q7.c;
import T7.h;
import T7.k;
import T7.n;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C1661f;
import androidx.core.view.AbstractC1735a0;
import androidx.core.widget.i;
import com.google.android.material.internal.m;
import com.google.android.material.internal.p;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButton extends C1661f implements Checkable, n {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final int[] f32061H = {R.attr.state_checkable};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final int[] f32062I = {R.attr.state_checked};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final int f32063J = j.f1584p;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f32064A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f32065B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f32066C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f32067D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f32068E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f32069F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f32070G;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.material.button.a f32071t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final LinkedHashSet f32072u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a f32073v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private PorterDuff.Mode f32074w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorStateList f32075x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f32076y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f32077z;

    interface a {
        void a(MaterialButton materialButton, boolean z10);
    }

    static class b extends p171m1.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f32078s;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel) {
            this.f32078s = parcel.readInt() == 1;
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f32078s ? 1 : 0);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            b(parcel);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1289B);
    }

    private boolean b() {
        int i10 = this.f32070G;
        return i10 == 3 || i10 == 4;
    }

    private boolean c() {
        int i10 = this.f32070G;
        return i10 == 1 || i10 == 2;
    }

    private boolean d() {
        int i10 = this.f32070G;
        return i10 == 16 || i10 == 32;
    }

    private boolean e() {
        return AbstractC1735a0.z(this) == 1;
    }

    private boolean f() {
        com.google.android.material.button.a aVar = this.f32071t;
        return (aVar == null || aVar.o()) ? false : true;
    }

    private void g() {
        if (c()) {
            i.i(this, this.f32076y, null, null, null);
        } else if (b()) {
            i.i(this, null, null, this.f32076y, null);
        } else if (d()) {
            i.i(this, null, this.f32076y, null, null);
        }
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    private void h(boolean z10) {
        Drawable drawable = this.f32076y;
        if (drawable != null) {
            Drawable drawableMutate = Y0.a.r(drawable).mutate();
            this.f32076y = drawableMutate;
            Y0.a.o(drawableMutate, this.f32075x);
            PorterDuff.Mode mode = this.f32074w;
            if (mode != null) {
                Y0.a.p(this.f32076y, mode);
            }
            int intrinsicWidth = this.f32064A;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f32076y.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f32064A;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f32076y.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f32076y;
            int i10 = this.f32065B;
            int i11 = this.f32066C;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f32076y.setVisible(true, z10);
        }
        if (z10) {
            g();
            return;
        }
        Drawable[] drawableArrA = i.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        if ((!c() || drawable3 == this.f32076y) && ((!b() || drawable5 == this.f32076y) && (!d() || drawable4 == this.f32076y))) {
            return;
        }
        g();
    }

    private void i(int i10, int i11) {
        if (this.f32076y == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.f32065B = 0;
                if (this.f32070G == 16) {
                    this.f32066C = 0;
                    h(false);
                    return;
                }
                int intrinsicHeight = this.f32064A;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f32076y.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f32067D) - getPaddingBottom()) / 2);
                if (this.f32066C != iMax) {
                    this.f32066C = iMax;
                    h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f32066C = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f32070G;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f32065B = 0;
            h(false);
            return;
        }
        int intrinsicWidth = this.f32064A;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f32076y.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - AbstractC1735a0.D(this)) - intrinsicWidth) - this.f32067D) - AbstractC1735a0.E(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (e() != (this.f32070G == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f32065B != textLayoutWidth) {
            this.f32065B = textLayoutWidth;
            h(false);
        }
    }

    public boolean a() {
        com.google.android.material.button.a aVar = this.f32071t;
        return aVar != null && aVar.p();
    }

    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f32077z)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f32077z;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (f()) {
            return this.f32071t.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f32076y;
    }

    public int getIconGravity() {
        return this.f32070G;
    }

    public int getIconPadding() {
        return this.f32067D;
    }

    public int getIconSize() {
        return this.f32064A;
    }

    public ColorStateList getIconTint() {
        return this.f32075x;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f32074w;
    }

    public int getInsetBottom() {
        return this.f32071t.c();
    }

    public int getInsetTop() {
        return this.f32071t.d();
    }

    public ColorStateList getRippleColor() {
        if (f()) {
            return this.f32071t.h();
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        if (f()) {
            return this.f32071t.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (f()) {
            return this.f32071t.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (f()) {
            return this.f32071t.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.C1661f
    public ColorStateList getSupportBackgroundTintList() {
        return f() ? this.f32071t.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.C1661f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return f() ? this.f32071t.m() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f32068E;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f()) {
            h.f(this, this.f32071t.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f32061H);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f32062I);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.C1661f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.C1661f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.C1661f, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.a());
        setChecked(bVar.f32078s);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f32078s = this.f32068E;
        return bVar;
    }

    @Override // androidx.appcompat.widget.C1661f, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f32071t.q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f32076y != null) {
            if (this.f32076y.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    void setA11yClassName(String str) {
        this.f32077z = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (f()) {
            this.f32071t.s(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.C1661f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f32071t.t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.C1661f, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? p113i.a.b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (f()) {
            this.f32071t.u(z10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (a() && isEnabled() && this.f32068E != z10) {
            this.f32068E = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).n(this, this.f32068E);
            }
            if (this.f32069F) {
                return;
            }
            this.f32069F = true;
            Iterator it = this.f32072u.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
            this.f32069F = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (f()) {
            this.f32071t.v(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (f()) {
            this.f32071t.f().V(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f32076y != drawable) {
            this.f32076y = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f32070G != i10) {
            this.f32070G = i10;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f32067D != i10) {
            this.f32067D = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? p113i.a.b(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f32064A != i10) {
            this.f32064A = i10;
            h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f32075x != colorStateList) {
            this.f32075x = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f32074w != mode) {
            this.f32074w = mode;
            h(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(p113i.a.a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.f32071t.w(i10);
    }

    public void setInsetTop(int i10) {
        this.f32071t.x(i10);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(a aVar) {
        this.f32073v = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        a aVar = this.f32073v;
        if (aVar != null) {
            aVar.a(this, z10);
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (f()) {
            this.f32071t.y(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (f()) {
            setRippleColor(p113i.a.a(getContext(), i10));
        }
    }

    @Override // T7.n
    public void setShapeAppearanceModel(k kVar) {
        if (!f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f32071t.z(kVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (f()) {
            this.f32071t.A(z10);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (f()) {
            this.f32071t.B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (f()) {
            setStrokeColor(p113i.a.a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (f()) {
            this.f32071t.C(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.C1661f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (f()) {
            this.f32071t.D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.C1661f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (f()) {
            this.f32071t.E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f32071t.F(z10);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f32068E);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f32063J;
        super(W7.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f32072u = new LinkedHashSet();
        this.f32068E = false;
        this.f32069F = false;
        Context context2 = getContext();
        TypedArray typedArrayI = m.i(context2, attributeSet, B7.k.f1741Q2, i10, i11, new int[0]);
        this.f32067D = typedArrayI.getDimensionPixelSize(B7.k.f1862d3, 0);
        this.f32074w = p.i(typedArrayI.getInt(B7.k.f1892g3, -1), PorterDuff.Mode.SRC_IN);
        this.f32075x = c.a(getContext(), typedArrayI, B7.k.f1882f3);
        this.f32076y = c.e(getContext(), typedArrayI, B7.k.f1842b3);
        this.f32070G = typedArrayI.getInteger(B7.k.f1852c3, 1);
        this.f32064A = typedArrayI.getDimensionPixelSize(B7.k.f1872e3, 0);
        com.google.android.material.button.a aVar = new com.google.android.material.button.a(this, k.e(context2, attributeSet, i10, i11).m());
        this.f32071t = aVar;
        aVar.r(typedArrayI);
        typedArrayI.recycle();
        setCompoundDrawablePadding(this.f32067D);
        h(this.f32076y != null);
    }
}
