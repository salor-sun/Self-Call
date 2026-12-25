package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.h0;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1775v;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p087g1.AbstractC2414c;

/* JADX INFO: loaded from: classes2.dex */
class r extends LinearLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f32901A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private PorterDuff.Mode f32902B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f32903C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ImageView.ScaleType f32904D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private View.OnLongClickListener f32905E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private CharSequence f32906F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final TextView f32907G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f32908H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private EditText f32909I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final AccessibilityManager f32910J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private AbstractC2414c.b f32911K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final TextWatcher f32912L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final TextInputLayout.f f32913M;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final TextInputLayout f32914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final FrameLayout f32915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final CheckableImageButton f32916s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f32917t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f32918u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnLongClickListener f32919v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final CheckableImageButton f32920w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final d f32921x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f32922y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final LinkedHashSet f32923z;

    class a extends com.google.android.material.internal.l {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.l, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            r.this.m().b(charSequence, i10, i11, i12);
        }
    }

    class b implements TextInputLayout.f {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            if (r.this.f32909I == textInputLayout.getEditText()) {
                return;
            }
            if (r.this.f32909I != null) {
                r.this.f32909I.removeTextChangedListener(r.this.f32912L);
                if (r.this.f32909I.getOnFocusChangeListener() == r.this.m().e()) {
                    r.this.f32909I.setOnFocusChangeListener(null);
                }
            }
            r.this.f32909I = textInputLayout.getEditText();
            if (r.this.f32909I != null) {
                r.this.f32909I.addTextChangedListener(r.this.f32912L);
            }
            r.this.m().n(r.this.f32909I);
            r rVar = r.this;
            rVar.h0(rVar.m());
        }
    }

    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.M();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f32927a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f32928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f32929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f32930d;

        d(r rVar, h0 h0Var) {
            this.f32928b = rVar;
            this.f32929c = h0Var.n(B7.k.f1866d7, 0);
            this.f32930d = h0Var.n(B7.k.f1611B7, 0);
        }

        private s b(int i10) {
            if (i10 == -1) {
                return new C2302g(this.f32928b);
            }
            if (i10 == 0) {
                return new w(this.f32928b);
            }
            if (i10 == 1) {
                return new y(this.f32928b, this.f32930d);
            }
            if (i10 == 2) {
                return new C2301f(this.f32928b);
            }
            if (i10 == 3) {
                return new p(this.f32928b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        s c(int i10) {
            s sVar = (s) this.f32927a.get(i10);
            if (sVar != null) {
                return sVar;
            }
            s sVarB = b(i10);
            this.f32927a.append(i10, sVarB);
            return sVarB;
        }
    }

    r(TextInputLayout textInputLayout, h0 h0Var) {
        super(textInputLayout.getContext());
        this.f32922y = 0;
        this.f32923z = new LinkedHashSet();
        this.f32912L = new a();
        b bVar = new b();
        this.f32913M = bVar;
        this.f32910J = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f32914q = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f32915r = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonI = i(this, layoutInflaterFrom, B7.e.f1462a0);
        this.f32916s = checkableImageButtonI;
        CheckableImageButton checkableImageButtonI2 = i(frameLayout, layoutInflaterFrom, B7.e.f1460Z);
        this.f32920w = checkableImageButtonI2;
        this.f32921x = new d(this, h0Var);
        androidx.appcompat.widget.D d10 = new androidx.appcompat.widget.D(getContext());
        this.f32907G = d10;
        C(h0Var);
        B(h0Var);
        D(h0Var);
        frameLayout.addView(checkableImageButtonI2);
        addView(d10);
        addView(frameLayout);
        addView(checkableImageButtonI);
        textInputLayout.i(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B(h0 h0Var) {
        if (!h0Var.s(B7.k.f1620C7)) {
            if (h0Var.s(B7.k.f1906h7)) {
                this.f32901A = Q7.c.b(getContext(), h0Var, B7.k.f1906h7);
            }
            if (h0Var.s(B7.k.f1916i7)) {
                this.f32902B = com.google.android.material.internal.p.i(h0Var.k(B7.k.f1916i7, -1), null);
            }
        }
        if (h0Var.s(B7.k.f1886f7)) {
            U(h0Var.k(B7.k.f1886f7, 0));
            if (h0Var.s(B7.k.f1856c7)) {
                Q(h0Var.p(B7.k.f1856c7));
            }
            O(h0Var.a(B7.k.f1846b7, true));
        } else if (h0Var.s(B7.k.f1620C7)) {
            if (h0Var.s(B7.k.f1629D7)) {
                this.f32901A = Q7.c.b(getContext(), h0Var, B7.k.f1629D7);
            }
            if (h0Var.s(B7.k.f1638E7)) {
                this.f32902B = com.google.android.material.internal.p.i(h0Var.k(B7.k.f1638E7, -1), null);
            }
            U(h0Var.a(B7.k.f1620C7, false) ? 1 : 0);
            Q(h0Var.p(B7.k.f1602A7));
        }
        T(h0Var.f(B7.k.f1876e7, getResources().getDimensionPixelSize(B7.c.f1397h0)));
        if (h0Var.s(B7.k.f1896g7)) {
            X(t.b(h0Var.k(B7.k.f1896g7, -1)));
        }
    }

    private void C(h0 h0Var) {
        if (h0Var.s(B7.k.f1961n7)) {
            this.f32917t = Q7.c.b(getContext(), h0Var, B7.k.f1961n7);
        }
        if (h0Var.s(B7.k.f1970o7)) {
            this.f32918u = com.google.android.material.internal.p.i(h0Var.k(B7.k.f1970o7, -1), null);
        }
        if (h0Var.s(B7.k.f1952m7)) {
            c0(h0Var.g(B7.k.f1952m7));
        }
        this.f32916s.setContentDescription(getResources().getText(B7.i.f1548f));
        AbstractC1735a0.v0(this.f32916s, 2);
        this.f32916s.setClickable(false);
        this.f32916s.setPressable(false);
        this.f32916s.setFocusable(false);
    }

    private void D(h0 h0Var) {
        this.f32907G.setVisibility(8);
        this.f32907G.setId(B7.e.f1474g0);
        this.f32907G.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        AbstractC1735a0.o0(this.f32907G, 1);
        q0(h0Var.n(B7.k.f1773T7, 0));
        if (h0Var.s(B7.k.f1782U7)) {
            r0(h0Var.c(B7.k.f1782U7));
        }
        p0(h0Var.p(B7.k.f1764S7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        AccessibilityManager accessibilityManager;
        AbstractC2414c.b bVar = this.f32911K;
        if (bVar == null || (accessibilityManager = this.f32910J) == null) {
            return;
        }
        AbstractC2414c.c(accessibilityManager, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f32911K == null || this.f32910J == null || !AbstractC1735a0.Q(this)) {
            return;
        }
        AbstractC2414c.a(this.f32910J, this.f32911K);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(s sVar) {
        if (this.f32909I == null) {
            return;
        }
        if (sVar.e() != null) {
            this.f32909I.setOnFocusChangeListener(sVar.e());
        }
        if (sVar.g() != null) {
            this.f32920w.setOnFocusChangeListener(sVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(B7.g.f1500c, viewGroup, false);
        checkableImageButton.setId(i10);
        t.e(checkableImageButton);
        if (Q7.c.j(getContext())) {
            AbstractC1775v.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i10) {
        Iterator it = this.f32923z.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private void s0(s sVar) {
        sVar.s();
        this.f32911K = sVar.h();
        g();
    }

    private int t(s sVar) {
        int i10 = this.f32921x.f32929c;
        return i10 == 0 ? sVar.d() : i10;
    }

    private void t0(s sVar) {
        M();
        this.f32911K = null;
        sVar.u();
    }

    private void u0(boolean z10) {
        if (!z10 || n() == null) {
            t.a(this.f32914q, this.f32920w, this.f32901A, this.f32902B);
            return;
        }
        Drawable drawableMutate = Y0.a.r(n()).mutate();
        Y0.a.n(drawableMutate, this.f32914q.getErrorCurrentTextColors());
        this.f32920w.setImageDrawable(drawableMutate);
    }

    private void v0() {
        this.f32915r.setVisibility((this.f32920w.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility((F() || G() || ((this.f32906F == null || this.f32908H) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void w0() {
        this.f32916s.setVisibility(s() != null && this.f32914q.N() && this.f32914q.b0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.f32914q.m0();
    }

    private void y0() {
        int visibility = this.f32907G.getVisibility();
        int i10 = (this.f32906F == null || this.f32908H) ? 8 : 0;
        if (visibility != i10) {
            m().q(i10 == 0);
        }
        v0();
        this.f32907G.setVisibility(i10);
        this.f32914q.m0();
    }

    boolean A() {
        return this.f32922y != 0;
    }

    boolean E() {
        return A() && this.f32920w.isChecked();
    }

    boolean F() {
        return this.f32915r.getVisibility() == 0 && this.f32920w.getVisibility() == 0;
    }

    boolean G() {
        return this.f32916s.getVisibility() == 0;
    }

    void H(boolean z10) {
        this.f32908H = z10;
        y0();
    }

    void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.f32914q.b0());
        }
    }

    void J() {
        t.d(this.f32914q, this.f32920w, this.f32901A);
    }

    void K() {
        t.d(this.f32914q, this.f32916s, this.f32917t);
    }

    void L(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        s sVarM = m();
        boolean z12 = true;
        if (!sVarM.l() || (zIsChecked = this.f32920w.isChecked()) == sVarM.m()) {
            z11 = false;
        } else {
            this.f32920w.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!sVarM.j() || (zIsActivated = this.f32920w.isActivated()) == sVarM.k()) {
            z12 = z11;
        } else {
            N(!zIsActivated);
        }
        if (z10 || z12) {
            J();
        }
    }

    void N(boolean z10) {
        this.f32920w.setActivated(z10);
    }

    void O(boolean z10) {
        this.f32920w.setCheckable(z10);
    }

    void P(int i10) {
        Q(i10 != 0 ? getResources().getText(i10) : null);
    }

    void Q(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f32920w.setContentDescription(charSequence);
        }
    }

    void R(int i10) {
        S(i10 != 0 ? p113i.a.b(getContext(), i10) : null);
    }

    void S(Drawable drawable) {
        this.f32920w.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f32914q, this.f32920w, this.f32901A, this.f32902B);
            J();
        }
    }

    void T(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f32903C) {
            this.f32903C = i10;
            t.g(this.f32920w, i10);
            t.g(this.f32916s, i10);
        }
    }

    void U(int i10) {
        if (this.f32922y == i10) {
            return;
        }
        t0(m());
        int i11 = this.f32922y;
        this.f32922y = i10;
        j(i11);
        a0(i10 != 0);
        s sVarM = m();
        R(t(sVarM));
        P(sVarM.c());
        O(sVarM.l());
        if (!sVarM.i(this.f32914q.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f32914q.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        s0(sVarM);
        V(sVarM.f());
        EditText editText = this.f32909I;
        if (editText != null) {
            sVarM.n(editText);
            h0(sVarM);
        }
        t.a(this.f32914q, this.f32920w, this.f32901A, this.f32902B);
        L(true);
    }

    void V(View.OnClickListener onClickListener) {
        t.h(this.f32920w, onClickListener, this.f32905E);
    }

    void W(View.OnLongClickListener onLongClickListener) {
        this.f32905E = onLongClickListener;
        t.i(this.f32920w, onLongClickListener);
    }

    void X(ImageView.ScaleType scaleType) {
        this.f32904D = scaleType;
        t.j(this.f32920w, scaleType);
        t.j(this.f32916s, scaleType);
    }

    void Y(ColorStateList colorStateList) {
        if (this.f32901A != colorStateList) {
            this.f32901A = colorStateList;
            t.a(this.f32914q, this.f32920w, colorStateList, this.f32902B);
        }
    }

    void Z(PorterDuff.Mode mode) {
        if (this.f32902B != mode) {
            this.f32902B = mode;
            t.a(this.f32914q, this.f32920w, this.f32901A, mode);
        }
    }

    void a0(boolean z10) {
        if (F() != z10) {
            this.f32920w.setVisibility(z10 ? 0 : 8);
            v0();
            x0();
            this.f32914q.m0();
        }
    }

    void b0(int i10) {
        c0(i10 != 0 ? p113i.a.b(getContext(), i10) : null);
        K();
    }

    void c0(Drawable drawable) {
        this.f32916s.setImageDrawable(drawable);
        w0();
        t.a(this.f32914q, this.f32916s, this.f32917t, this.f32918u);
    }

    void d0(View.OnClickListener onClickListener) {
        t.h(this.f32916s, onClickListener, this.f32919v);
    }

    void e0(View.OnLongClickListener onLongClickListener) {
        this.f32919v = onLongClickListener;
        t.i(this.f32916s, onLongClickListener);
    }

    void f0(ColorStateList colorStateList) {
        if (this.f32917t != colorStateList) {
            this.f32917t = colorStateList;
            t.a(this.f32914q, this.f32916s, colorStateList, this.f32918u);
        }
    }

    void g0(PorterDuff.Mode mode) {
        if (this.f32918u != mode) {
            this.f32918u = mode;
            t.a(this.f32914q, this.f32916s, this.f32917t, mode);
        }
    }

    void h() {
        this.f32920w.performClick();
        this.f32920w.jumpDrawablesToCurrentState();
    }

    void i0(int i10) {
        j0(i10 != 0 ? getResources().getText(i10) : null);
    }

    void j0(CharSequence charSequence) {
        this.f32920w.setContentDescription(charSequence);
    }

    CheckableImageButton k() {
        if (G()) {
            return this.f32916s;
        }
        if (A() && F()) {
            return this.f32920w;
        }
        return null;
    }

    void k0(int i10) {
        l0(i10 != 0 ? p113i.a.b(getContext(), i10) : null);
    }

    CharSequence l() {
        return this.f32920w.getContentDescription();
    }

    void l0(Drawable drawable) {
        this.f32920w.setImageDrawable(drawable);
    }

    s m() {
        return this.f32921x.c(this.f32922y);
    }

    void m0(boolean z10) {
        if (z10 && this.f32922y != 1) {
            U(1);
        } else {
            if (z10) {
                return;
            }
            U(0);
        }
    }

    Drawable n() {
        return this.f32920w.getDrawable();
    }

    void n0(ColorStateList colorStateList) {
        this.f32901A = colorStateList;
        t.a(this.f32914q, this.f32920w, colorStateList, this.f32902B);
    }

    int o() {
        return this.f32903C;
    }

    void o0(PorterDuff.Mode mode) {
        this.f32902B = mode;
        t.a(this.f32914q, this.f32920w, this.f32901A, mode);
    }

    int p() {
        return this.f32922y;
    }

    void p0(CharSequence charSequence) {
        this.f32906F = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f32907G.setText(charSequence);
        y0();
    }

    ImageView.ScaleType q() {
        return this.f32904D;
    }

    void q0(int i10) {
        androidx.core.widget.i.o(this.f32907G, i10);
    }

    CheckableImageButton r() {
        return this.f32920w;
    }

    void r0(ColorStateList colorStateList) {
        this.f32907G.setTextColor(colorStateList);
    }

    Drawable s() {
        return this.f32916s.getDrawable();
    }

    CharSequence u() {
        return this.f32920w.getContentDescription();
    }

    Drawable v() {
        return this.f32920w.getDrawable();
    }

    CharSequence w() {
        return this.f32906F;
    }

    ColorStateList x() {
        return this.f32907G.getTextColors();
    }

    void x0() {
        if (this.f32914q.f32838t == null) {
            return;
        }
        AbstractC1735a0.B0(this.f32907G, getContext().getResources().getDimensionPixelSize(B7.c.f1370O), this.f32914q.f32838t.getPaddingTop(), (F() || G()) ? 0 : AbstractC1735a0.D(this.f32914q.f32838t), this.f32914q.f32838t.getPaddingBottom());
    }

    int y() {
        return AbstractC1735a0.D(this) + AbstractC1735a0.D(this.f32907G) + ((F() || G()) ? this.f32920w.getMeasuredWidth() + AbstractC1775v.b((ViewGroup.MarginLayoutParams) this.f32920w.getLayoutParams()) : 0);
    }

    TextView z() {
        return this.f32907G;
    }
}
