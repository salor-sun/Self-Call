package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: renamed from: com.google.android.material.textfield.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2301f extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f32866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f32867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TimeInterpolator f32868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f32869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f32870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnFocusChangeListener f32871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AnimatorSet f32872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f32873m;

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C2301f.this.f32932b.a0(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C2301f.this.f32932b.a0(false);
        }
    }

    C2301f(r rVar) {
        super(rVar);
        this.f32870j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2301f.v(this.f32860q, view);
            }
        };
        this.f32871k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C2301f c2301f = this.f32861a;
                c2301f.A(c2301f.E());
            }
        };
        this.f32865e = O7.d.f(rVar.getContext(), B7.a.f1302O, 100);
        this.f32866f = O7.d.f(rVar.getContext(), B7.a.f1302O, 150);
        this.f32867g = O7.d.g(rVar.getContext(), B7.a.f1306S, C7.a.f2533a);
        this.f32868h = O7.d.g(rVar.getContext(), B7.a.f1305R, C7.a.f2536d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z10) {
        boolean z11 = this.f32932b.F() == z10;
        if (z10 && !this.f32872l.isRunning()) {
            this.f32873m.cancel();
            this.f32872l.start();
            if (z11) {
                this.f32872l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f32872l.cancel();
        this.f32873m.start();
        if (z11) {
            this.f32873m.end();
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f32867g);
        valueAnimatorOfFloat.setDuration(this.f32865e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C2301f.x(this.f32862a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f32868h);
        valueAnimatorOfFloat.setDuration(this.f32866f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C2301f.y(this.f32864a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void D() {
        ValueAnimator valueAnimatorC = C();
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f32872l = animatorSet;
        animatorSet.playTogether(valueAnimatorC, valueAnimatorB);
        this.f32872l.addListener(new a());
        ValueAnimator valueAnimatorB2 = B(1.0f, 0.0f);
        this.f32873m = valueAnimatorB2;
        valueAnimatorB2.addListener(new b());
    }

    private boolean E() {
        EditText editText = this.f32869i;
        if (editText != null) {
            return (editText.hasFocus() || this.f32934d.hasFocus()) && this.f32869i.getText().length() > 0;
        }
        return false;
    }

    public static /* synthetic */ void v(C2301f c2301f, View view) {
        EditText editText = c2301f.f32869i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        c2301f.r();
    }

    public static /* synthetic */ void x(C2301f c2301f, ValueAnimator valueAnimator) {
        c2301f.getClass();
        c2301f.f32934d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(C2301f c2301f, ValueAnimator valueAnimator) {
        c2301f.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c2301f.f32934d.setScaleX(fFloatValue);
        c2301f.f32934d.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.s
    void a(Editable editable) {
        if (this.f32932b.w() != null) {
            return;
        }
        A(E());
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return B7.i.f1547e;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return B7.d.f1432i;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f32871k;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f32870j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener g() {
        return this.f32871k;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f32869i = editText;
        this.f32931a.setEndIconVisible(E());
    }

    @Override // com.google.android.material.textfield.s
    void q(boolean z10) {
        if (this.f32932b.w() == null) {
            return;
        }
        A(z10);
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        D();
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        EditText editText = this.f32869i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f32863q.A(true);
                }
            });
        }
    }
}
