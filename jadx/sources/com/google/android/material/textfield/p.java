package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.AbstractC1735a0;
import p087g1.AbstractC2414c;

/* JADX INFO: loaded from: classes2.dex */
class p extends s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final boolean f32885s = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f32887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f32888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AutoCompleteTextView f32889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f32890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnFocusChangeListener f32891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AbstractC2414c.b f32892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f32893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f32894m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f32895n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f32896o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessibilityManager f32897p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f32898q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f32899r;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.this.r();
            p.this.f32899r.start();
        }
    }

    p(r rVar) {
        super(rVar);
        this.f32890i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f32881q.J();
            }
        };
        this.f32891j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                p.y(this.f32882a, view, z10);
            }
        };
        this.f32892k = new AbstractC2414c.b() { // from class: com.google.android.material.textfield.n
            @Override // p087g1.AbstractC2414c.b
            public final void onTouchExplorationStateChanged(boolean z10) {
                p.w(this.f32883a, z10);
            }
        };
        this.f32896o = Long.MAX_VALUE;
        this.f32887f = O7.d.f(rVar.getContext(), B7.a.f1302O, 67);
        this.f32886e = O7.d.f(rVar.getContext(), B7.a.f1302O, 50);
        this.f32888g = O7.d.g(rVar.getContext(), B7.a.f1306S, C7.a.f2533a);
    }

    public static /* synthetic */ void A(p pVar) {
        pVar.K();
        pVar.H(false);
    }

    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f32888g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p.x(this.f32878a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void F() {
        this.f32899r = E(this.f32887f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorE = E(this.f32886e, 1.0f, 0.0f);
        this.f32898q = valueAnimatorE;
        valueAnimatorE.addListener(new a());
    }

    private boolean G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f32896o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    private void H(boolean z10) {
        if (this.f32895n != z10) {
            this.f32895n = z10;
            this.f32899r.cancel();
            this.f32898q.start();
        }
    }

    private void I() {
        this.f32889h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return p.z(this.f32879q, view, motionEvent);
            }
        });
        if (f32885s) {
            this.f32889h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    p.A(this.f32880a);
                }
            });
        }
        this.f32889h.setThreshold(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f32889h == null) {
            return;
        }
        if (G()) {
            this.f32894m = false;
        }
        if (this.f32894m) {
            this.f32894m = false;
            return;
        }
        if (f32885s) {
            H(!this.f32895n);
        } else {
            this.f32895n = !this.f32895n;
            r();
        }
        if (!this.f32895n) {
            this.f32889h.dismissDropDown();
        } else {
            this.f32889h.requestFocus();
            this.f32889h.showDropDown();
        }
    }

    private void K() {
        this.f32894m = true;
        this.f32896o = System.currentTimeMillis();
    }

    public static /* synthetic */ void v(p pVar) {
        boolean zIsPopupShowing = pVar.f32889h.isPopupShowing();
        pVar.H(zIsPopupShowing);
        pVar.f32894m = zIsPopupShowing;
    }

    public static /* synthetic */ void w(p pVar, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = pVar.f32889h;
        if (autoCompleteTextView == null || q.a(autoCompleteTextView)) {
            return;
        }
        AbstractC1735a0.v0(pVar.f32934d, z10 ? 2 : 1);
    }

    public static /* synthetic */ void x(p pVar, ValueAnimator valueAnimator) {
        pVar.getClass();
        pVar.f32934d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(p pVar, View view, boolean z10) {
        pVar.f32893l = z10;
        pVar.r();
        if (z10) {
            return;
        }
        pVar.H(false);
        pVar.f32894m = false;
    }

    public static /* synthetic */ boolean z(p pVar, View view, MotionEvent motionEvent) {
        pVar.getClass();
        if (motionEvent.getAction() == 1) {
            if (pVar.G()) {
                pVar.f32894m = false;
            }
            pVar.J();
            pVar.K();
        }
        return false;
    }

    @Override // com.google.android.material.textfield.s
    public void a(Editable editable) {
        if (this.f32897p.isTouchExplorationEnabled() && q.a(this.f32889h) && !this.f32934d.hasFocus()) {
            this.f32889h.dismissDropDown();
        }
        this.f32889h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                p.v(this.f32884q);
            }
        });
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return B7.i.f1549g;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return f32885s ? B7.d.f1430g : B7.d.f1431h;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f32891j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f32890i;
    }

    @Override // com.google.android.material.textfield.s
    public AbstractC2414c.b h() {
        return this.f32892k;
    }

    @Override // com.google.android.material.textfield.s
    boolean i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.s
    boolean j() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean k() {
        return this.f32893l;
    }

    @Override // com.google.android.material.textfield.s
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean m() {
        return this.f32895n;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f32889h = D(editText);
        I();
        this.f32931a.setErrorIconDrawable((Drawable) null);
        if (!q.a(editText) && this.f32897p.isTouchExplorationEnabled()) {
            AbstractC1735a0.v0(this.f32934d, 2);
        }
        this.f32931a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.s
    public void o(View view, p087g1.B b10) {
        if (!q.a(this.f32889h)) {
            b10.u0(Spinner.class.getName());
        }
        if (b10.c0()) {
            b10.H0(null);
        }
    }

    @Override // com.google.android.material.textfield.s
    public void p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f32897p.isEnabled() || q.a(this.f32889h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f32895n && !this.f32889h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            J();
            K();
        }
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        F();
        this.f32897p = (AccessibilityManager) this.f32933c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.s
    boolean t() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        AutoCompleteTextView autoCompleteTextView = this.f32889h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f32885s) {
                this.f32889h.setOnDismissListener(null);
            }
        }
    }
}
