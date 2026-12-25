package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: renamed from: androidx.appcompat.widget.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1672q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f21324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f21325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f21326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f21327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21328e = 0;

    public C1672q(ImageView imageView) {
        this.f21324a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f21327d == null) {
            this.f21327d = new f0();
        }
        f0 f0Var = this.f21327d;
        f0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f21324a);
        if (colorStateListA != null) {
            f0Var.f21237d = true;
            f0Var.f21234a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f21324a);
        if (modeB != null) {
            f0Var.f21236c = true;
            f0Var.f21235b = modeB;
        }
        if (!f0Var.f21237d && !f0Var.f21236c) {
            return false;
        }
        C1666k.i(drawable, f0Var, this.f21324a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f21325b != null;
    }

    void b() {
        if (this.f21324a.getDrawable() != null) {
            this.f21324a.getDrawable().setLevel(this.f21328e);
        }
    }

    void c() {
        Drawable drawable = this.f21324a.getDrawable();
        if (drawable != null) {
            O.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            f0 f0Var = this.f21326c;
            if (f0Var != null) {
                C1666k.i(drawable, f0Var, this.f21324a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f21325b;
            if (f0Var2 != null) {
                C1666k.i(drawable, f0Var2, this.f21324a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        f0 f0Var = this.f21326c;
        if (f0Var != null) {
            return f0Var.f21234a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        f0 f0Var = this.f21326c;
        if (f0Var != null) {
            return f0Var.f21235b;
        }
        return null;
    }

    boolean f() {
        return !(this.f21324a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int iN;
        h0 h0VarV = h0.v(this.f21324a.getContext(), attributeSet, p099h.j.f36355P, i10, 0);
        ImageView imageView = this.f21324a;
        AbstractC1735a0.k0(imageView, imageView.getContext(), p099h.j.f36355P, attributeSet, h0VarV.r(), i10, 0);
        try {
            Drawable drawable = this.f21324a.getDrawable();
            if (drawable == null && (iN = h0VarV.n(p099h.j.f36360Q, -1)) != -1 && (drawable = p113i.a.b(this.f21324a.getContext(), iN)) != null) {
                this.f21324a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                O.b(drawable);
            }
            if (h0VarV.s(p099h.j.f36365R)) {
                androidx.core.widget.e.c(this.f21324a, h0VarV.c(p099h.j.f36365R));
            }
            if (h0VarV.s(p099h.j.f36370S)) {
                androidx.core.widget.e.d(this.f21324a, O.e(h0VarV.k(p099h.j.f36370S, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void h(Drawable drawable) {
        this.f21328e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable drawableB = p113i.a.b(this.f21324a.getContext(), i10);
            if (drawableB != null) {
                O.b(drawableB);
            }
            this.f21324a.setImageDrawable(drawableB);
        } else {
            this.f21324a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f21326c == null) {
            this.f21326c = new f0();
        }
        f0 f0Var = this.f21326c;
        f0Var.f21234a = colorStateList;
        f0Var.f21237d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f21326c == null) {
            this.f21326c = new f0();
        }
        f0 f0Var = this.f21326c;
        f0Var.f21235b = mode;
        f0Var.f21236c = true;
        c();
    }
}
