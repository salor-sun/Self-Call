package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class u {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f32935A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Typeface f32936B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f32940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f32941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f32942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f32943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout f32944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f32945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f32946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f32947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f32948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f32949m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f32950n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f32951o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f32952p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f32953q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f32954r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f32955s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f32956t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f32957u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f32958v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f32959w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f32960x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f32961y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f32962z;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f32963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f32964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f32965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f32966d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f32963a = i10;
            this.f32964b = textView;
            this.f32965c = i11;
            this.f32966d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.f32950n = this.f32963a;
            u.this.f32948l = null;
            TextView textView = this.f32964b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f32965c == 1 && u.this.f32954r != null) {
                    u.this.f32954r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f32966d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f32966d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f32966d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f32966d.setAlpha(0.0f);
            }
        }
    }

    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = u.this.f32944h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public u(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f32943g = context;
        this.f32944h = textInputLayout;
        this.f32949m = context.getResources().getDimensionPixelSize(B7.c.f1406m);
        this.f32937a = O7.d.f(context, B7.a.f1303P, 217);
        this.f32938b = O7.d.f(context, B7.a.f1300M, 167);
        this.f32939c = O7.d.f(context, B7.a.f1303P, 167);
        this.f32940d = O7.d.g(context, B7.a.f1304Q, C7.a.f2536d);
        int i10 = B7.a.f1304Q;
        TimeInterpolator timeInterpolator = C7.a.f2533a;
        this.f32941e = O7.d.g(context, i10, timeInterpolator);
        this.f32942f = O7.d.g(context, B7.a.f1306S, timeInterpolator);
    }

    private void D(int i10, int i11) {
        TextView textViewM;
        TextView textViewM2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM2 = m(i11)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM = m(i10)) != null) {
            textViewM.setVisibility(4);
            if (i10 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f32950n = i11;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, CharSequence charSequence) {
        if (AbstractC1735a0.R(this.f32944h) && this.f32944h.isEnabled()) {
            return (this.f32951o == this.f32950n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    private void S(int i10, int i11, boolean z10) {
        u uVar;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f32948l = animatorSet;
            ArrayList arrayList = new ArrayList();
            uVar = this;
            uVar.i(arrayList, this.f32960x, this.f32961y, 2, i10, i11);
            uVar.i(arrayList, uVar.f32953q, uVar.f32954r, 1, i10, i11);
            C7.b.a(animatorSet, arrayList);
            animatorSet.addListener(uVar.new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            uVar = this;
            D(i10, i11);
        }
        uVar.f32944h.n0();
        uVar.f32944h.s0(z10);
        uVar.f32944h.y0();
    }

    private boolean g() {
        return (this.f32945i == null || this.f32944h.getEditText() == null) ? false : true;
    }

    private void i(List list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorJ = j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorJ.setStartDelay(this.f32939c);
            }
            list.add(objectAnimatorJ);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorK = k(textView);
            objectAnimatorK.setStartDelay(this.f32939c);
            list.add(objectAnimatorK);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f32938b : this.f32939c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f32941e : this.f32942f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f32949m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f32937a);
        objectAnimatorOfFloat.setInterpolator(this.f32940d);
        return objectAnimatorOfFloat;
    }

    private TextView m(int i10) {
        if (i10 == 1) {
            return this.f32954r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f32961y;
    }

    private int v(boolean z10, int i10, int i11) {
        return z10 ? this.f32943g.getResources().getDimensionPixelSize(i10) : i11;
    }

    private boolean y(int i10) {
        return (i10 != 1 || this.f32954r == null || TextUtils.isEmpty(this.f32952p)) ? false : true;
    }

    boolean A() {
        return this.f32953q;
    }

    boolean B() {
        return this.f32960x;
    }

    void C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f32945i == null) {
            return;
        }
        if (!z(i10) || (frameLayout = this.f32947k) == null) {
            this.f32945i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f32946j - 1;
        this.f32946j = i11;
        O(this.f32945i, i11);
    }

    void E(int i10) {
        this.f32956t = i10;
        TextView textView = this.f32954r;
        if (textView != null) {
            AbstractC1735a0.o0(textView, i10);
        }
    }

    void F(CharSequence charSequence) {
        this.f32955s = charSequence;
        TextView textView = this.f32954r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void G(boolean z10) {
        if (this.f32953q == z10) {
            return;
        }
        h();
        if (z10) {
            androidx.appcompat.widget.D d10 = new androidx.appcompat.widget.D(this.f32943g);
            this.f32954r = d10;
            d10.setId(B7.e.f1466c0);
            this.f32954r.setTextAlignment(5);
            Typeface typeface = this.f32936B;
            if (typeface != null) {
                this.f32954r.setTypeface(typeface);
            }
            H(this.f32957u);
            I(this.f32958v);
            F(this.f32955s);
            E(this.f32956t);
            this.f32954r.setVisibility(4);
            e(this.f32954r, 0);
        } else {
            w();
            C(this.f32954r, 0);
            this.f32954r = null;
            this.f32944h.n0();
            this.f32944h.y0();
        }
        this.f32953q = z10;
    }

    void H(int i10) {
        this.f32957u = i10;
        TextView textView = this.f32954r;
        if (textView != null) {
            this.f32944h.a0(textView, i10);
        }
    }

    void I(ColorStateList colorStateList) {
        this.f32958v = colorStateList;
        TextView textView = this.f32954r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void J(int i10) {
        this.f32962z = i10;
        TextView textView = this.f32961y;
        if (textView != null) {
            androidx.core.widget.i.o(textView, i10);
        }
    }

    void K(boolean z10) {
        if (this.f32960x == z10) {
            return;
        }
        h();
        if (z10) {
            androidx.appcompat.widget.D d10 = new androidx.appcompat.widget.D(this.f32943g);
            this.f32961y = d10;
            d10.setId(B7.e.f1468d0);
            this.f32961y.setTextAlignment(5);
            Typeface typeface = this.f32936B;
            if (typeface != null) {
                this.f32961y.setTypeface(typeface);
            }
            this.f32961y.setVisibility(4);
            AbstractC1735a0.o0(this.f32961y, 1);
            J(this.f32962z);
            L(this.f32935A);
            e(this.f32961y, 1);
            this.f32961y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f32961y, 1);
            this.f32961y = null;
            this.f32944h.n0();
            this.f32944h.y0();
        }
        this.f32960x = z10;
    }

    void L(ColorStateList colorStateList) {
        this.f32935A = colorStateList;
        TextView textView = this.f32961y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void N(Typeface typeface) {
        if (typeface != this.f32936B) {
            this.f32936B = typeface;
            M(this.f32954r, typeface);
            M(this.f32961y, typeface);
        }
    }

    void Q(CharSequence charSequence) {
        h();
        this.f32952p = charSequence;
        this.f32954r.setText(charSequence);
        int i10 = this.f32950n;
        if (i10 != 1) {
            this.f32951o = 1;
        }
        S(i10, this.f32951o, P(this.f32954r, charSequence));
    }

    void R(CharSequence charSequence) {
        h();
        this.f32959w = charSequence;
        this.f32961y.setText(charSequence);
        int i10 = this.f32950n;
        if (i10 != 2) {
            this.f32951o = 2;
        }
        S(i10, this.f32951o, P(this.f32961y, charSequence));
    }

    void e(TextView textView, int i10) {
        if (this.f32945i == null && this.f32947k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f32943g);
            this.f32945i = linearLayout;
            linearLayout.setOrientation(0);
            this.f32944h.addView(this.f32945i, -1, -2);
            this.f32947k = new FrameLayout(this.f32943g);
            this.f32945i.addView(this.f32947k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f32944h.getEditText() != null) {
                f();
            }
        }
        if (z(i10)) {
            this.f32947k.setVisibility(0);
            this.f32947k.addView(textView);
        } else {
            this.f32945i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f32945i.setVisibility(0);
        this.f32946j++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f32944h.getEditText();
            boolean zJ = Q7.c.j(this.f32943g);
            AbstractC1735a0.B0(this.f32945i, v(zJ, B7.c.f1368M, AbstractC1735a0.E(editText)), v(zJ, B7.c.f1369N, this.f32943g.getResources().getDimensionPixelSize(B7.c.f1367L)), v(zJ, B7.c.f1368M, AbstractC1735a0.D(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f32948l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return y(this.f32951o);
    }

    int n() {
        return this.f32956t;
    }

    CharSequence o() {
        return this.f32955s;
    }

    CharSequence p() {
        return this.f32952p;
    }

    int q() {
        TextView textView = this.f32954r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList r() {
        TextView textView = this.f32954r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f32959w;
    }

    View t() {
        return this.f32961y;
    }

    int u() {
        TextView textView = this.f32961y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void w() {
        this.f32952p = null;
        h();
        if (this.f32950n == 1) {
            if (!this.f32960x || TextUtils.isEmpty(this.f32959w)) {
                this.f32951o = 0;
            } else {
                this.f32951o = 2;
            }
        }
        S(this.f32950n, this.f32951o, P(this.f32954r, ""));
    }

    void x() {
        h();
        int i10 = this.f32950n;
        if (i10 == 2) {
            this.f32951o = 0;
        }
        S(i10, this.f32951o, P(this.f32961y, ""));
    }

    boolean z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
