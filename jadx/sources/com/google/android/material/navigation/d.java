package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.k;
import androidx.core.view.AbstractC1735a0;
import androidx.transition.C1872a;
import androidx.transition.r;
import androidx.transition.t;
import java.util.HashSet;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends ViewGroup implements k {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final int[] f32659V = {R.attr.state_checked};

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final int[] f32660W = {-16842910};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f32661A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ColorStateList f32662B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f32663C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f32664D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f32665E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Drawable f32666F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ColorStateList f32667G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f32668H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final SparseArray f32669I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f32670J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f32671K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f32672L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f32673M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f32674N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f32675O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f32676P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private T7.k f32677Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f32678R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private ColorStateList f32679S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private e f32680T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f32681U;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final t f32682q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View.OnClickListener f32683r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p073f1.e f32684s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final SparseArray f32685t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f32686u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private b[] f32687v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32688w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f32689x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ColorStateList f32690y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f32691z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g itemData = ((b) view).getItemData();
            if (d.this.f32681U.P(itemData, d.this.f32680T, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public d(Context context) {
        super(context);
        this.f32684s = new p073f1.f(5);
        this.f32685t = new SparseArray(5);
        this.f32688w = 0;
        this.f32689x = 0;
        this.f32669I = new SparseArray(5);
        this.f32670J = -1;
        this.f32671K = -1;
        this.f32672L = -1;
        this.f32678R = false;
        this.f32662B = e(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.f32682q = null;
        } else {
            C1872a c1872a = new C1872a();
            this.f32682q = c1872a;
            c1872a.u0(0);
            c1872a.c0(O7.d.f(getContext(), B7.a.f1300M, getResources().getInteger(B7.f.f1496b)));
            c1872a.e0(O7.d.g(getContext(), B7.a.f1307T, C7.a.f2534b));
            c1872a.m0(new com.google.android.material.internal.k());
        }
        this.f32683r = new a();
        AbstractC1735a0.v0(this, 1);
    }

    private Drawable f() {
        if (this.f32677Q == null || this.f32679S == null) {
            return null;
        }
        T7.g gVar = new T7.g(this.f32677Q);
        gVar.W(this.f32679S);
        return gVar;
    }

    private b getNewItem() {
        b bVar = (b) this.f32684s.b();
        return bVar == null ? g(getContext()) : bVar;
    }

    private boolean l(int i10) {
        return i10 != -1;
    }

    private void m() {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.f32681U.size(); i10++) {
            hashSet.add(Integer.valueOf(this.f32681U.getItem(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.f32669I.size(); i11++) {
            int iKeyAt = this.f32669I.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.f32669I.delete(iKeyAt);
            }
        }
    }

    private void q(int i10) {
        if (l(i10)) {
            return;
        }
        throw new IllegalArgumentException(i10 + " is not a valid view id");
    }

    private void setBadgeIfNeeded(b bVar) {
        D7.a aVar;
        int id = bVar.getId();
        if (l(id) && (aVar = (D7.a) this.f32669I.get(id)) != null) {
            bVar.setBadge(aVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(androidx.appcompat.view.menu.e eVar) {
        this.f32681U = eVar;
    }

    public void d() {
        removeAllViews();
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    this.f32684s.a(bVar);
                    bVar.h();
                }
            }
        }
        if (this.f32681U.size() == 0) {
            this.f32688w = 0;
            this.f32689x = 0;
            this.f32687v = null;
            return;
        }
        m();
        this.f32687v = new b[this.f32681U.size()];
        boolean zK = k(this.f32686u, this.f32681U.G().size());
        for (int i10 = 0; i10 < this.f32681U.size(); i10++) {
            this.f32680T.m(true);
            this.f32681U.getItem(i10).setCheckable(true);
            this.f32680T.m(false);
            b newItem = getNewItem();
            this.f32687v[i10] = newItem;
            newItem.setIconTintList(this.f32690y);
            newItem.setIconSize(this.f32691z);
            newItem.setTextColor(this.f32662B);
            newItem.setTextAppearanceInactive(this.f32663C);
            newItem.setTextAppearanceActive(this.f32664D);
            newItem.setTextAppearanceActiveBoldEnabled(this.f32665E);
            newItem.setTextColor(this.f32661A);
            int i11 = this.f32670J;
            if (i11 != -1) {
                newItem.setItemPaddingTop(i11);
            }
            int i12 = this.f32671K;
            if (i12 != -1) {
                newItem.setItemPaddingBottom(i12);
            }
            int i13 = this.f32672L;
            if (i13 != -1) {
                newItem.setActiveIndicatorLabelPadding(i13);
            }
            newItem.setActiveIndicatorWidth(this.f32674N);
            newItem.setActiveIndicatorHeight(this.f32675O);
            newItem.setActiveIndicatorMarginHorizontal(this.f32676P);
            newItem.setActiveIndicatorDrawable(f());
            newItem.setActiveIndicatorResizeable(this.f32678R);
            newItem.setActiveIndicatorEnabled(this.f32673M);
            Drawable drawable = this.f32666F;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f32668H);
            }
            newItem.setItemRippleColor(this.f32667G);
            newItem.setShifting(zK);
            newItem.setLabelVisibilityMode(this.f32686u);
            g gVar = (g) this.f32681U.getItem(i10);
            newItem.c(gVar, 0);
            newItem.setItemPosition(i10);
            int itemId = gVar.getItemId();
            newItem.setOnTouchListener((View.OnTouchListener) this.f32685t.get(itemId));
            newItem.setOnClickListener(this.f32683r);
            int i14 = this.f32688w;
            if (i14 != 0 && itemId == i14) {
                this.f32689x = i10;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f32681U.size() - 1, this.f32689x);
        this.f32689x = iMin;
        this.f32681U.getItem(iMin).setChecked(true);
    }

    public ColorStateList e(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListA = p113i.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(p099h.a.f36127v, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListA.getDefaultColor();
        int[] iArr = f32660W;
        return new ColorStateList(new int[][]{iArr, f32659V, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListA.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    protected abstract b g(Context context);

    public int getActiveIndicatorLabelPadding() {
        return this.f32672L;
    }

    SparseArray<D7.a> getBadgeDrawables() {
        return this.f32669I;
    }

    public ColorStateList getIconTintList() {
        return this.f32690y;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f32679S;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f32673M;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f32675O;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f32676P;
    }

    public T7.k getItemActiveIndicatorShapeAppearance() {
        return this.f32677Q;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f32674N;
    }

    public Drawable getItemBackground() {
        b[] bVarArr = this.f32687v;
        return (bVarArr == null || bVarArr.length <= 0) ? this.f32666F : bVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f32668H;
    }

    public int getItemIconSize() {
        return this.f32691z;
    }

    public int getItemPaddingBottom() {
        return this.f32671K;
    }

    public int getItemPaddingTop() {
        return this.f32670J;
    }

    public ColorStateList getItemRippleColor() {
        return this.f32667G;
    }

    public int getItemTextAppearanceActive() {
        return this.f32664D;
    }

    public int getItemTextAppearanceInactive() {
        return this.f32663C;
    }

    public ColorStateList getItemTextColor() {
        return this.f32661A;
    }

    public int getLabelVisibilityMode() {
        return this.f32686u;
    }

    protected androidx.appcompat.view.menu.e getMenu() {
        return this.f32681U;
    }

    public int getSelectedItemId() {
        return this.f32688w;
    }

    protected int getSelectedItemPosition() {
        return this.f32689x;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public b h(int i10) {
        q(i10);
        b[] bVarArr = this.f32687v;
        if (bVarArr == null) {
            return null;
        }
        for (b bVar : bVarArr) {
            if (bVar.getId() == i10) {
                return bVar;
            }
        }
        return null;
    }

    public D7.a i(int i10) {
        return (D7.a) this.f32669I.get(i10);
    }

    D7.a j(int i10) {
        q(i10);
        D7.a aVarF = (D7.a) this.f32669I.get(i10);
        if (aVarF == null) {
            aVarF = D7.a.f(getContext());
            this.f32669I.put(i10, aVarF);
        }
        b bVarH = h(i10);
        if (bVarH != null) {
            bVarH.setBadge(aVarF);
        }
        return aVarF;
    }

    protected boolean k(int i10, int i11) {
        if (i10 == -1) {
            return i11 > 3;
        }
        return i10 == 0;
    }

    void n(SparseArray sparseArray) {
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            if (this.f32669I.indexOfKey(iKeyAt) < 0) {
                this.f32669I.append(iKeyAt, (D7.a) sparseArray.get(iKeyAt));
            }
        }
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                D7.a aVar = (D7.a) this.f32669I.get(bVar.getId());
                if (aVar != null) {
                    bVar.setBadge(aVar);
                }
            }
        }
    }

    void o(int i10) {
        int size = this.f32681U.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.f32681U.getItem(i11);
            if (i10 == item.getItemId()) {
                this.f32688w = i10;
                this.f32689x = i11;
                item.setChecked(true);
                return;
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        B.m1(accessibilityNodeInfo).w0(B.e.b(1, this.f32681U.G().size(), false, 1));
    }

    public void p() {
        t tVar;
        androidx.appcompat.view.menu.e eVar = this.f32681U;
        if (eVar == null || this.f32687v == null) {
            return;
        }
        int size = eVar.size();
        if (size != this.f32687v.length) {
            d();
            return;
        }
        int i10 = this.f32688w;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.f32681U.getItem(i11);
            if (item.isChecked()) {
                this.f32688w = item.getItemId();
                this.f32689x = i11;
            }
        }
        if (i10 != this.f32688w && (tVar = this.f32682q) != null) {
            r.a(this, tVar);
        }
        boolean zK = k(this.f32686u, this.f32681U.G().size());
        for (int i12 = 0; i12 < size; i12++) {
            this.f32680T.m(true);
            this.f32687v[i12].setLabelVisibilityMode(this.f32686u);
            this.f32687v[i12].setShifting(zK);
            this.f32687v[i12].c((g) this.f32681U.getItem(i12), 0);
            this.f32680T.m(false);
        }
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f32672L = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setActiveIndicatorLabelPadding(i10);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f32690y = colorStateList;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f32679S = colorStateList;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setActiveIndicatorDrawable(f());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f32673M = z10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f32675O = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setActiveIndicatorHeight(i10);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f32676P = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setActiveIndicatorMarginHorizontal(i10);
            }
        }
    }

    protected void setItemActiveIndicatorResizeable(boolean z10) {
        this.f32678R = z10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(T7.k kVar) {
        this.f32677Q = kVar;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setActiveIndicatorDrawable(f());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f32674N = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setActiveIndicatorWidth(i10);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f32666F = drawable;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.f32668H = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemBackground(i10);
            }
        }
    }

    public void setItemIconSize(int i10) {
        this.f32691z = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setIconSize(i10);
            }
        }
    }

    public void setItemPaddingBottom(int i10) {
        this.f32671K = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemPaddingBottom(i10);
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        this.f32670J = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemPaddingTop(i10);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f32667G = colorStateList;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f32664D = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.f32661A;
                if (colorStateList != null) {
                    bVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f32665E = z10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceActiveBoldEnabled(z10);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f32663C = i10;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.f32661A;
                if (colorStateList != null) {
                    bVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f32661A = colorStateList;
        b[] bVarArr = this.f32687v;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.f32686u = i10;
    }

    public void setPresenter(e eVar) {
        this.f32680T = eVar;
    }
}
