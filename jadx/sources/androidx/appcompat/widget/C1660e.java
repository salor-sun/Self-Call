package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: renamed from: androidx.appcompat.widget.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1660e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f21221a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f21224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f21225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f21226f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21223c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1666k f21222b = C1666k.b();

    C1660e(View view) {
        this.f21221a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f21226f == null) {
            this.f21226f = new f0();
        }
        f0 f0Var = this.f21226f;
        f0Var.a();
        ColorStateList colorStateListR = AbstractC1735a0.r(this.f21221a);
        if (colorStateListR != null) {
            f0Var.f21237d = true;
            f0Var.f21234a = colorStateListR;
        }
        PorterDuff.Mode modeS = AbstractC1735a0.s(this.f21221a);
        if (modeS != null) {
            f0Var.f21236c = true;
            f0Var.f21235b = modeS;
        }
        if (!f0Var.f21237d && !f0Var.f21236c) {
            return false;
        }
        C1666k.i(drawable, f0Var, this.f21221a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f21224d != null;
    }

    void b() {
        Drawable background = this.f21221a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            f0 f0Var = this.f21225e;
            if (f0Var != null) {
                C1666k.i(background, f0Var, this.f21221a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f21224d;
            if (f0Var2 != null) {
                C1666k.i(background, f0Var2, this.f21221a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        f0 f0Var = this.f21225e;
        if (f0Var != null) {
            return f0Var.f21234a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        f0 f0Var = this.f21225e;
        if (f0Var != null) {
            return f0Var.f21235b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i10) {
        h0 h0VarV = h0.v(this.f21221a.getContext(), attributeSet, p099h.j.f36334K3, i10, 0);
        View view = this.f21221a;
        AbstractC1735a0.k0(view, view.getContext(), p099h.j.f36334K3, attributeSet, h0VarV.r(), i10, 0);
        try {
            if (h0VarV.s(p099h.j.f36339L3)) {
                this.f21223c = h0VarV.n(p099h.j.f36339L3, -1);
                ColorStateList colorStateListF = this.f21222b.f(this.f21221a.getContext(), this.f21223c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (h0VarV.s(p099h.j.f36344M3)) {
                AbstractC1735a0.r0(this.f21221a, h0VarV.c(p099h.j.f36344M3));
            }
            if (h0VarV.s(p099h.j.f36349N3)) {
                AbstractC1735a0.s0(this.f21221a, O.e(h0VarV.k(p099h.j.f36349N3, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void f(Drawable drawable) {
        this.f21223c = -1;
        h(null);
        b();
    }

    void g(int i10) {
        this.f21223c = i10;
        C1666k c1666k = this.f21222b;
        h(c1666k != null ? c1666k.f(this.f21221a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f21224d == null) {
                this.f21224d = new f0();
            }
            f0 f0Var = this.f21224d;
            f0Var.f21234a = colorStateList;
            f0Var.f21237d = true;
        } else {
            this.f21224d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f21225e == null) {
            this.f21225e = new f0();
        }
        f0 f0Var = this.f21225e;
        f0Var.f21234a = colorStateList;
        f0Var.f21237d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f21225e == null) {
            this.f21225e = new f0();
        }
        f0 f0Var = this.f21225e;
        f0Var.f21235b = mode;
        f0Var.f21236c = true;
        b();
    }
}
