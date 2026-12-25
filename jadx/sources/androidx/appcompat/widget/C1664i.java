package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: renamed from: androidx.appcompat.widget.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1664i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f21250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f21251b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f21252c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21253d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21254e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21255f;

    C1664i(CheckedTextView checkedTextView) {
        this.f21250a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f21250a);
        if (drawableA != null) {
            if (this.f21253d || this.f21254e) {
                Drawable drawableMutate = Y0.a.r(drawableA).mutate();
                if (this.f21253d) {
                    Y0.a.o(drawableMutate, this.f21251b);
                }
                if (this.f21254e) {
                    Y0.a.p(drawableMutate, this.f21252c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f21250a.getDrawableState());
                }
                this.f21250a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f21251b;
    }

    PorterDuff.Mode c() {
        return this.f21252c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f21250a.getContext(), attributeSet, p099h.j.f36356P0, i10, 0);
        CheckedTextView checkedTextView = this.f21250a;
        AbstractC1735a0.k0(checkedTextView, checkedTextView.getContext(), p099h.j.f36356P0, attributeSet, h0VarV.r(), i10, 0);
        try {
            if (h0VarV.s(p099h.j.f36366R0) && (iN2 = h0VarV.n(p099h.j.f36366R0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f21250a;
                    checkedTextView2.setCheckMarkDrawable(p113i.a.b(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(p099h.j.f36361Q0)) {
                        CheckedTextView checkedTextView3 = this.f21250a;
                        checkedTextView3.setCheckMarkDrawable(p113i.a.b(checkedTextView3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(p099h.j.f36361Q0) && (iN = h0VarV.n(p099h.j.f36361Q0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f21250a;
                checkedTextView4.setCheckMarkDrawable(p113i.a.b(checkedTextView4.getContext(), iN));
            }
            if (h0VarV.s(p099h.j.f36371S0)) {
                androidx.core.widget.b.b(this.f21250a, h0VarV.c(p099h.j.f36371S0));
            }
            if (h0VarV.s(p099h.j.f36375T0)) {
                androidx.core.widget.b.c(this.f21250a, O.e(h0VarV.k(p099h.j.f36375T0, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f21255f) {
            this.f21255f = false;
        } else {
            this.f21255f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f21251b = colorStateList;
        this.f21253d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f21252c = mode;
        this.f21254e = true;
        a();
    }
}
