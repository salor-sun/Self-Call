package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1665j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f21257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f21258b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f21259c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21260d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21261e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21262f;

    C1665j(CompoundButton compoundButton) {
        this.f21257a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f21257a);
        if (drawableA != null) {
            if (this.f21260d || this.f21261e) {
                Drawable drawableMutate = Y0.a.r(drawableA).mutate();
                if (this.f21260d) {
                    Y0.a.o(drawableMutate, this.f21258b);
                }
                if (this.f21261e) {
                    Y0.a.p(drawableMutate, this.f21259c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f21257a.getDrawableState());
                }
                this.f21257a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f21258b;
    }

    PorterDuff.Mode c() {
        return this.f21259c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f21257a.getContext(), attributeSet, p099h.j.f36379U0, i10, 0);
        CompoundButton compoundButton = this.f21257a;
        AbstractC1735a0.k0(compoundButton, compoundButton.getContext(), p099h.j.f36379U0, attributeSet, h0VarV.r(), i10, 0);
        try {
            if (h0VarV.s(p099h.j.f36387W0) && (iN2 = h0VarV.n(p099h.j.f36387W0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f21257a;
                    compoundButton2.setButtonDrawable(p113i.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(p099h.j.f36383V0)) {
                        CompoundButton compoundButton3 = this.f21257a;
                        compoundButton3.setButtonDrawable(p113i.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(p099h.j.f36383V0) && (iN = h0VarV.n(p099h.j.f36383V0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f21257a;
                compoundButton4.setButtonDrawable(p113i.a.b(compoundButton4.getContext(), iN));
            }
            if (h0VarV.s(p099h.j.f36391X0)) {
                androidx.core.widget.c.d(this.f21257a, h0VarV.c(p099h.j.f36391X0));
            }
            if (h0VarV.s(p099h.j.f36395Y0)) {
                androidx.core.widget.c.e(this.f21257a, O.e(h0VarV.k(p099h.j.f36395Y0, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f21262f) {
            this.f21262f = false;
        } else {
            this.f21262f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f21258b = colorStateList;
        this.f21260d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f21259c = mode;
        this.f21261e = true;
        a();
    }
}
