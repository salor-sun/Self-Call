package com.google.android.material.navigation;

import B7.k;
import T7.g;
import T7.h;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.widget.h0;
import androidx.core.view.AbstractC1735a0;
import com.google.android.material.internal.m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.material.navigation.c f32699q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.material.navigation.d f32700r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final e f32701s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MenuInflater f32702t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f32703u;

    class a implements androidx.appcompat.view.menu.e.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            f.a(f.this);
            return (f.this.f32703u == null || f.this.f32703u.a(menuItem)) ? false : true;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
        }
    }

    public interface b {
    }

    public interface c {
        boolean a(MenuItem menuItem);
    }

    static class d extends p171m1.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f32705s;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel, ClassLoader classLoader) {
            this.f32705s = parcel.readBundle(classLoader);
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f32705s);
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            b(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }
    }

    public f(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(W7.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        e eVar = new e();
        this.f32701s = eVar;
        Context context2 = getContext();
        h0 h0VarJ = m.j(context2, attributeSet, k.f1716N4, i10, i11, k.f1834a5, k.f1815Y4);
        com.google.android.material.navigation.c cVar = new com.google.android.material.navigation.c(context2, getClass(), getMaxItemCount());
        this.f32699q = cVar;
        com.google.android.material.navigation.d dVarC = c(context2);
        this.f32700r = dVarC;
        eVar.b(dVarC);
        eVar.a(1);
        dVarC.setPresenter(eVar);
        cVar.b(eVar);
        eVar.l(getContext(), cVar);
        if (h0VarJ.s(k.f1779U4)) {
            dVarC.setIconTintList(h0VarJ.c(k.f1779U4));
        } else {
            dVarC.setIconTintList(dVarC.e(R.attr.textColorSecondary));
        }
        setItemIconSize(h0VarJ.f(k.f1770T4, getResources().getDimensionPixelSize(B7.c.f1399i0)));
        if (h0VarJ.s(k.f1834a5)) {
            setItemTextAppearanceInactive(h0VarJ.n(k.f1834a5, 0));
        }
        if (h0VarJ.s(k.f1815Y4)) {
            setItemTextAppearanceActive(h0VarJ.n(k.f1815Y4, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(h0VarJ.a(k.f1824Z4, true));
        if (h0VarJ.s(k.f1844b5)) {
            setItemTextColor(h0VarJ.c(k.f1844b5));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListF = com.google.android.material.drawable.d.f(background);
        if (background == null || colorStateListF != null) {
            g gVar = new g(T7.k.e(context2, attributeSet, i10, i11).m());
            if (colorStateListF != null) {
                gVar.W(colorStateListF);
            }
            gVar.L(context2);
            AbstractC1735a0.q0(this, gVar);
        }
        if (h0VarJ.s(k.f1797W4)) {
            setItemPaddingTop(h0VarJ.f(k.f1797W4, 0));
        }
        if (h0VarJ.s(k.f1788V4)) {
            setItemPaddingBottom(h0VarJ.f(k.f1788V4, 0));
        }
        if (h0VarJ.s(k.f1725O4)) {
            setActiveIndicatorLabelPadding(h0VarJ.f(k.f1725O4, 0));
        }
        if (h0VarJ.s(k.f1743Q4)) {
            setElevation(h0VarJ.f(k.f1743Q4, 0));
        }
        Y0.a.o(getBackground().mutate(), Q7.c.b(context2, h0VarJ, k.f1734P4));
        setLabelVisibilityMode(h0VarJ.l(k.f1854c5, -1));
        int iN = h0VarJ.n(k.f1761S4, 0);
        if (iN != 0) {
            dVarC.setItemBackgroundRes(iN);
        } else {
            setItemRippleColor(Q7.c.b(context2, h0VarJ, k.f1806X4));
        }
        int iN2 = h0VarJ.n(k.f1752R4, 0);
        if (iN2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iN2, k.f1662H4);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(k.f1680J4, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(k.f1671I4, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(k.f1698L4, 0));
            setItemActiveIndicatorColor(Q7.c.a(context2, typedArrayObtainStyledAttributes, k.f1689K4));
            setItemActiveIndicatorShapeAppearance(T7.k.b(context2, typedArrayObtainStyledAttributes.getResourceId(k.f1707M4, 0), 0).m());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (h0VarJ.s(k.f1864d5)) {
            f(h0VarJ.n(k.f1864d5, 0));
        }
        h0VarJ.x();
        addView(dVarC);
        cVar.W(new a());
    }

    static /* synthetic */ b a(f fVar) {
        fVar.getClass();
        return null;
    }

    private MenuInflater getMenuInflater() {
        if (this.f32702t == null) {
            this.f32702t = new androidx.appcompat.view.g(getContext());
        }
        return this.f32702t;
    }

    protected abstract com.google.android.material.navigation.d c(Context context);

    public D7.a d(int i10) {
        return this.f32700r.i(i10);
    }

    public D7.a e(int i10) {
        return this.f32700r.j(i10);
    }

    public void f(int i10) {
        this.f32701s.m(true);
        getMenuInflater().inflate(i10, this.f32699q);
        this.f32701s.m(false);
        this.f32701s.i(true);
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f32700r.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f32700r.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f32700r.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f32700r.getItemActiveIndicatorMarginHorizontal();
    }

    public T7.k getItemActiveIndicatorShapeAppearance() {
        return this.f32700r.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f32700r.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f32700r.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f32700r.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f32700r.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f32700r.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f32700r.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f32700r.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f32700r.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f32700r.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f32700r.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f32700r.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f32700r.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f32699q;
    }

    public androidx.appcompat.view.menu.k getMenuView() {
        return this.f32700r;
    }

    public e getPresenter() {
        return this.f32701s;
    }

    public int getSelectedItemId() {
        return this.f32700r.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.a());
        this.f32699q.T(dVar.f32705s);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        dVar.f32705s = bundle;
        this.f32699q.V(bundle);
        return dVar;
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f32700r.setActiveIndicatorLabelPadding(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.d(this, f10);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f32700r.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f32700r.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f32700r.setItemActiveIndicatorHeight(i10);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f32700r.setItemActiveIndicatorMarginHorizontal(i10);
    }

    public void setItemActiveIndicatorShapeAppearance(T7.k kVar) {
        this.f32700r.setItemActiveIndicatorShapeAppearance(kVar);
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f32700r.setItemActiveIndicatorWidth(i10);
    }

    public void setItemBackground(Drawable drawable) {
        this.f32700r.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        this.f32700r.setItemBackgroundRes(i10);
    }

    public void setItemIconSize(int i10) {
        this.f32700r.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f32700r.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i10) {
        this.f32700r.setItemPaddingBottom(i10);
    }

    public void setItemPaddingTop(int i10) {
        this.f32700r.setItemPaddingTop(i10);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f32700r.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f32700r.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f32700r.setItemTextAppearanceActiveBoldEnabled(z10);
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f32700r.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f32700r.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f32700r.getLabelVisibilityMode() != i10) {
            this.f32700r.setLabelVisibilityMode(i10);
            this.f32701s.i(false);
        }
    }

    public void setOnItemReselectedListener(b bVar) {
    }

    public void setOnItemSelectedListener(c cVar) {
        this.f32703u = cVar;
    }

    public void setSelectedItemId(int i10) {
        MenuItem menuItemFindItem = this.f32699q.findItem(i10);
        if (menuItemFindItem == null || this.f32699q.P(menuItemFindItem, this.f32701s, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
