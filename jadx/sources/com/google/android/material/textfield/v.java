package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.C1659d;
import androidx.appcompat.widget.U;
import androidx.core.view.AbstractC1735a0;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class v extends C1659d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f32969A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ColorStateList f32970B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final U f32971u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AccessibilityManager f32972v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Rect f32973w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f32974x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f32975y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f32976z;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            v vVar = v.this;
            v.this.l(i10 < 0 ? vVar.f32971u.v() : vVar.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = v.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = v.this.f32971u.y();
                    i10 = v.this.f32971u.x();
                    j10 = v.this.f32971u.w();
                }
                onItemClickListener.onItemClick(v.this.f32971u.o(), view, i10, j10);
            }
            v.this.f32971u.dismiss();
        }
    }

    private class b extends ArrayAdapter {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ColorStateList f32978q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private ColorStateList f32979r;

        b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            f();
        }

        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            int colorForState = v.this.f32970B.getColorForState(iArr2, 0);
            int colorForState2 = v.this.f32970B.getColorForState(iArr, 0);
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{J7.a.i(v.this.f32969A, colorForState), J7.a.i(v.this.f32969A, colorForState2), v.this.f32969A});
        }

        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(v.this.f32969A);
            if (this.f32979r == null) {
                return colorDrawable;
            }
            Y0.a.o(colorDrawable, this.f32978q);
            return new RippleDrawable(this.f32979r, colorDrawable, null);
        }

        private boolean c() {
            return v.this.f32969A != 0;
        }

        private boolean d() {
            return v.this.f32970B != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{v.this.f32970B.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.f32979r = e();
            this.f32978q = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                AbstractC1735a0.q0(textView, v.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1316b);
    }

    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        return i() || h();
    }

    private boolean h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f32972v;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f32972v.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean i() {
        AccessibilityManager accessibilityManager = this.f32972v;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutF = f();
        int i10 = 0;
        if (adapter == null || textInputLayoutF == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f32971u.x()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutF);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableG = this.f32971u.g();
        if (drawableG != null) {
            drawableG.getPadding(this.f32973w);
            Rect rect = this.f32973w;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutF.getEndIconView().getMeasuredWidth();
    }

    private void k() {
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null) {
            textInputLayoutF.p0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.f32971u.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f32976z;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutF = f();
        return (textInputLayoutF == null || !textInputLayoutF.R()) ? super.getHint() : textInputLayoutF.getHint();
    }

    public float getPopupElevation() {
        return this.f32975y;
    }

    public int getSimpleItemSelectedColor() {
        return this.f32969A;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f32970B;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null && textInputLayoutF.R() && super.getHint() == null && com.google.android.material.internal.e.d()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f32971u.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), j()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t10) {
        super.setAdapter(t10);
        this.f32971u.m(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        U u10 = this.f32971u;
        if (u10 != null) {
            u10.p(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f32976z = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof T7.g) {
            ((T7.g) dropDownBackground).W(this.f32976z);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f32971u.M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        k();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f32969A = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f32970B = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.f32971u.b();
        } else {
            super.showDropDown();
        }
    }

    public v(Context context, AttributeSet attributeSet, int i10) {
        super(W7.a.c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f32973w = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.m.i(context2, attributeSet, B7.k.f1669I2, i10, B7.j.f1575g, new int[0]);
        if (typedArrayI.hasValue(B7.k.f1678J2) && typedArrayI.getInt(B7.k.f1678J2, 0) == 0) {
            setKeyListener(null);
        }
        this.f32974x = typedArrayI.getResourceId(B7.k.f1705M2, B7.g.f1509l);
        this.f32975y = typedArrayI.getDimensionPixelOffset(B7.k.f1687K2, B7.c.f1393f0);
        if (typedArrayI.hasValue(B7.k.f1696L2)) {
            this.f32976z = ColorStateList.valueOf(typedArrayI.getColor(B7.k.f1696L2, 0));
        }
        this.f32969A = typedArrayI.getColor(B7.k.f1714N2, 0);
        this.f32970B = Q7.c.a(context2, typedArrayI, B7.k.f1723O2);
        this.f32972v = (AccessibilityManager) context2.getSystemService("accessibility");
        U u10 = new U(context2);
        this.f32971u = u10;
        u10.J(true);
        u10.D(this);
        u10.I(2);
        u10.m(getAdapter());
        u10.L(new a());
        if (typedArrayI.hasValue(B7.k.f1732P2)) {
            setSimpleItems(typedArrayI.getResourceId(B7.k.f1732P2, 0));
        }
        typedArrayI.recycle();
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f32974x, strArr));
    }
}
