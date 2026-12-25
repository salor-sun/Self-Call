package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.h0;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1775v;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes2.dex */
class z extends LinearLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TextInputLayout f32985q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final TextView f32986r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f32987s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final CheckableImageButton f32988t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ColorStateList f32989u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private PorterDuff.Mode f32990v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32991w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView.ScaleType f32992x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnLongClickListener f32993y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f32994z;

    z(TextInputLayout textInputLayout, h0 h0Var) {
        super(textInputLayout.getContext());
        this.f32985q = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(B7.g.f1501d, (ViewGroup) this, false);
        this.f32988t = checkableImageButton;
        t.e(checkableImageButton);
        androidx.appcompat.widget.D d10 = new androidx.appcompat.widget.D(getContext());
        this.f32986r = d10;
        j(h0Var);
        i(h0Var);
        addView(checkableImageButton);
        addView(d10);
    }

    private void C() {
        int i10 = (this.f32987s == null || this.f32994z) ? 8 : 0;
        setVisibility((this.f32988t.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f32986r.setVisibility(i10);
        this.f32985q.m0();
    }

    private void i(h0 h0Var) {
        this.f32986r.setVisibility(8);
        this.f32986r.setId(B7.e.f1472f0);
        this.f32986r.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        AbstractC1735a0.o0(this.f32986r, 1);
        o(h0Var.n(B7.k.f1683J7, 0));
        if (h0Var.s(B7.k.f1692K7)) {
            p(h0Var.c(B7.k.f1692K7));
        }
        n(h0Var.p(B7.k.f1674I7));
    }

    private void j(h0 h0Var) {
        if (Q7.c.j(getContext())) {
            AbstractC1775v.c((ViewGroup.MarginLayoutParams) this.f32988t.getLayoutParams(), 0);
        }
        u(null);
        v(null);
        if (h0Var.s(B7.k.f1746Q7)) {
            this.f32989u = Q7.c.b(getContext(), h0Var, B7.k.f1746Q7);
        }
        if (h0Var.s(B7.k.f1755R7)) {
            this.f32990v = com.google.android.material.internal.p.i(h0Var.k(B7.k.f1755R7, -1), null);
        }
        if (h0Var.s(B7.k.f1719N7)) {
            s(h0Var.g(B7.k.f1719N7));
            if (h0Var.s(B7.k.f1710M7)) {
                r(h0Var.p(B7.k.f1710M7));
            }
            q(h0Var.a(B7.k.f1701L7, true));
        }
        t(h0Var.f(B7.k.f1728O7, getResources().getDimensionPixelSize(B7.c.f1397h0)));
        if (h0Var.s(B7.k.f1737P7)) {
            w(t.b(h0Var.k(B7.k.f1737P7, -1)));
        }
    }

    void A(p087g1.B b10) {
        if (this.f32986r.getVisibility() != 0) {
            b10.g1(this.f32988t);
        } else {
            b10.J0(this.f32986r);
            b10.g1(this.f32986r);
        }
    }

    void B() {
        EditText editText = this.f32985q.f32838t;
        if (editText == null) {
            return;
        }
        AbstractC1735a0.B0(this.f32986r, k() ? 0 : AbstractC1735a0.E(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(B7.c.f1370O), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.f32987s;
    }

    ColorStateList b() {
        return this.f32986r.getTextColors();
    }

    int c() {
        return AbstractC1735a0.E(this) + AbstractC1735a0.E(this.f32986r) + (k() ? this.f32988t.getMeasuredWidth() + AbstractC1775v.a((ViewGroup.MarginLayoutParams) this.f32988t.getLayoutParams()) : 0);
    }

    TextView d() {
        return this.f32986r;
    }

    CharSequence e() {
        return this.f32988t.getContentDescription();
    }

    Drawable f() {
        return this.f32988t.getDrawable();
    }

    int g() {
        return this.f32991w;
    }

    ImageView.ScaleType h() {
        return this.f32992x;
    }

    boolean k() {
        return this.f32988t.getVisibility() == 0;
    }

    void l(boolean z10) {
        this.f32994z = z10;
        C();
    }

    void m() {
        t.d(this.f32985q, this.f32988t, this.f32989u);
    }

    void n(CharSequence charSequence) {
        this.f32987s = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f32986r.setText(charSequence);
        C();
    }

    void o(int i10) {
        androidx.core.widget.i.o(this.f32986r, i10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        B();
    }

    void p(ColorStateList colorStateList) {
        this.f32986r.setTextColor(colorStateList);
    }

    void q(boolean z10) {
        this.f32988t.setCheckable(z10);
    }

    void r(CharSequence charSequence) {
        if (e() != charSequence) {
            this.f32988t.setContentDescription(charSequence);
        }
    }

    void s(Drawable drawable) {
        this.f32988t.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f32985q, this.f32988t, this.f32989u, this.f32990v);
            z(true);
            m();
        } else {
            z(false);
            u(null);
            v(null);
            r(null);
        }
    }

    void t(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f32991w) {
            this.f32991w = i10;
            t.g(this.f32988t, i10);
        }
    }

    void u(View.OnClickListener onClickListener) {
        t.h(this.f32988t, onClickListener, this.f32993y);
    }

    void v(View.OnLongClickListener onLongClickListener) {
        this.f32993y = onLongClickListener;
        t.i(this.f32988t, onLongClickListener);
    }

    void w(ImageView.ScaleType scaleType) {
        this.f32992x = scaleType;
        t.j(this.f32988t, scaleType);
    }

    void x(ColorStateList colorStateList) {
        if (this.f32989u != colorStateList) {
            this.f32989u = colorStateList;
            t.a(this.f32985q, this.f32988t, colorStateList, this.f32990v);
        }
    }

    void y(PorterDuff.Mode mode) {
        if (this.f32990v != mode) {
            this.f32990v = mode;
            t.a(this.f32985q, this.f32988t, this.f32989u, mode);
        }
    }

    void z(boolean z10) {
        if (k() != z10) {
            this.f32988t.setVisibility(z10 ? 0 : 8);
            B();
            C();
        }
    }
}
