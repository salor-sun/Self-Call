package H7;

import B7.e;
import B7.i;
import B7.j;
import B7.k;
import U.AbstractC1472a;
import U.AbstractC1473b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C1662g;
import androidx.appcompat.widget.h0;
import androidx.vectordrawable.graphics.drawable.c;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.material.drawable.d;
import com.google.android.material.internal.m;
import com.google.android.material.internal.p;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class b extends C1662g {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final int f6727O = j.f1586r;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final int[] f6728P = {B7.a.f1319c0};

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final int[] f6729Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final int[][] f6730R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final int f6731S;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private CharSequence f6732A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Drawable f6733B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Drawable f6734C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f6735D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    ColorStateList f6736E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    ColorStateList f6737F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private PorterDuff.Mode f6738G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f6739H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int[] f6740I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f6741J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private CharSequence f6742K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f6743L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final c f6744M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.b f6745N;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final LinkedHashSet f6746u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final LinkedHashSet f6747v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ColorStateList f6748w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6749x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6750y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6751z;

    class a extends androidx.vectordrawable.graphics.drawable.b {
        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = b.this.f6736E;
            if (colorStateList != null) {
                Y0.a.o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void c(Drawable drawable) {
            super.c(drawable);
            b bVar = b.this;
            ColorStateList colorStateList = bVar.f6736E;
            if (colorStateList != null) {
                Y0.a.n(drawable, colorStateList.getColorForState(bVar.f6740I, b.this.f6736E.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: renamed from: H7.b$b, reason: collision with other inner class name */
    static class C0090b extends View.BaseSavedState {
        public static final Parcelable.Creator<C0090b> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f6753q;

        /* JADX INFO: renamed from: H7.b$b$a */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0090b createFromParcel(Parcel parcel) {
                return new C0090b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0090b[] newArray(int i10) {
                return new C0090b[i10];
            }
        }

        /* synthetic */ C0090b(Parcel parcel, a aVar) {
            this(parcel);
        }

        private String a() {
            int i10 = this.f6753q;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : ReactProgressBarViewManager.PROP_INDETERMINATE;
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f6753q));
        }

        C0090b(Parcelable parcelable) {
            super(parcelable);
        }

        private C0090b(Parcel parcel) {
            super(parcel);
            this.f6753q = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = B7.a.f1317b0;
        f6729Q = new int[]{i10};
        f6730R = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f6731S = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1324f);
    }

    private boolean c(h0 h0Var) {
        return h0Var.n(k.f1715N3, 0) == f6731S && h0Var.n(k.f1724O3, 0) == 0;
    }

    private void e() {
        this.f6733B = d.c(this.f6733B, this.f6736E, androidx.core.widget.c.c(this));
        this.f6734C = d.c(this.f6734C, this.f6737F, this.f6738G);
        g();
        h();
        super.setButtonDrawable(d.a(this.f6733B, this.f6734C));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.f6742K != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        c cVar;
        if (this.f6735D) {
            c cVar2 = this.f6744M;
            if (cVar2 != null) {
                cVar2.f(this.f6745N);
                this.f6744M.b(this.f6745N);
            }
            Drawable drawable = this.f6733B;
            if (!(drawable instanceof AnimatedStateListDrawable) || (cVar = this.f6744M) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(e.f1463b, e.f1476h0, cVar, false);
            ((AnimatedStateListDrawable) this.f6733B).addTransition(e.f1477i, e.f1476h0, this.f6744M, false);
        }
    }

    private String getButtonStateDescription() {
        int i10 = this.f6739H;
        if (i10 == 1) {
            return getResources().getString(i.f1562t);
        }
        return i10 == 0 ? getResources().getString(i.f1564v) : getResources().getString(i.f1563u);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f6748w == null) {
            int[][] iArr = f6730R;
            int[] iArr2 = new int[iArr.length];
            int iD = J7.a.d(this, B7.a.f1328h);
            int iD2 = J7.a.d(this, B7.a.f1332j);
            int iD3 = J7.a.d(this, B7.a.f1341s);
            int iD4 = J7.a.d(this, B7.a.f1335m);
            iArr2[0] = J7.a.j(iD3, iD2, 1.0f);
            iArr2[1] = J7.a.j(iD3, iD, 1.0f);
            iArr2[2] = J7.a.j(iD3, iD4, 0.54f);
            iArr2[3] = J7.a.j(iD3, iD4, 0.38f);
            iArr2[4] = J7.a.j(iD3, iD4, 0.38f);
            this.f6748w = new ColorStateList(iArr, iArr2);
        }
        return this.f6748w;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f6736E;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f6733B;
        if (drawable != null && (colorStateList2 = this.f6736E) != null) {
            Y0.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f6734C;
        if (drawable2 == null || (colorStateList = this.f6737F) == null) {
            return;
        }
        Y0.a.o(drawable2, colorStateList);
    }

    public boolean d() {
        return this.f6751z;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f6733B;
    }

    public Drawable getButtonIconDrawable() {
        return this.f6734C;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f6737F;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f6738G;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f6736E;
    }

    public int getCheckedState() {
        return this.f6739H;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f6732A;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f6739H == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f6749x && this.f6736E == null && this.f6737F == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f6728P);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f6729Q);
        }
        this.f6740I = d.e(iArrOnCreateDrawableState);
        i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f6750y || !TextUtils.isEmpty(getText()) || (drawableA = androidx.core.widget.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (p.h(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            Y0.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f6732A));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0090b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0090b c0090b = (C0090b) parcelable;
        super.onRestoreInstanceState(c0090b.getSuperState());
        setCheckedState(c0090b.f6753q);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C0090b c0090b = new C0090b(super.onSaveInstanceState());
        c0090b.f6753q = getCheckedState();
        return c0090b;
    }

    @Override // androidx.appcompat.widget.C1662g, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(p113i.a.b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f6734C = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(p113i.a.b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f6737F == colorStateList) {
            return;
        }
        this.f6737F = colorStateList;
        e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f6738G == mode) {
            return;
        }
        this.f6738G = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f6736E == colorStateList) {
            return;
        }
        this.f6736E = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f6750y = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        AutofillManager autofillManagerA;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f6739H != i10) {
            this.f6739H = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            f();
            if (this.f6741J) {
                return;
            }
            this.f6741J = true;
            LinkedHashSet linkedHashSet = this.f6747v;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            }
            if (this.f6739H != 2 && (onCheckedChangeListener = this.f6743L) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerA = AbstractC1473b.a(getContext().getSystemService(AbstractC1472a.a()))) != null) {
                autofillManagerA.notifyValueChanged(this);
            }
            this.f6741J = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f6732A = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f6751z == z10) {
            return;
        }
        this.f6751z = z10;
        refreshDrawableState();
        Iterator it = this.f6746u.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f6743L = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f6742K = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f6749x = z10;
        if (z10) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f6727O;
        super(W7.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f6746u = new LinkedHashSet();
        this.f6747v = new LinkedHashSet();
        this.f6744M = c.a(getContext(), B7.d.f1428e);
        this.f6745N = new a();
        Context context2 = getContext();
        this.f6733B = androidx.core.widget.c.a(this);
        this.f6736E = getSuperButtonTintList();
        setSupportButtonTintList(null);
        h0 h0VarJ = m.j(context2, attributeSet, k.f1706M3, i10, i11, new int[0]);
        this.f6734C = h0VarJ.g(k.f1733P3);
        if (this.f6733B != null && m.g(context2) && c(h0VarJ)) {
            super.setButtonDrawable((Drawable) null);
            this.f6733B = p113i.a.b(context2, B7.d.f1427d);
            this.f6735D = true;
            if (this.f6734C == null) {
                this.f6734C = p113i.a.b(context2, B7.d.f1429f);
            }
        }
        this.f6737F = Q7.c.b(context2, h0VarJ, k.f1742Q3);
        this.f6738G = p.i(h0VarJ.k(k.f1751R3, -1), PorterDuff.Mode.SRC_IN);
        this.f6749x = h0VarJ.a(k.f1796W3, false);
        this.f6750y = h0VarJ.a(k.f1760S3, true);
        this.f6751z = h0VarJ.a(k.f1787V3, false);
        this.f6732A = h0VarJ.p(k.f1778U3);
        if (h0VarJ.s(k.f1769T3)) {
            setCheckedState(h0VarJ.k(k.f1769T3, 0));
        }
        h0VarJ.x();
        e();
    }

    @Override // androidx.appcompat.widget.C1662g, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f6733B = drawable;
        this.f6735D = false;
        e();
    }

    private void i() {
    }
}
