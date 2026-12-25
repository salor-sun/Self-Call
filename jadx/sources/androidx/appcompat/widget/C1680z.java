package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: renamed from: androidx.appcompat.widget.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1680z extends C1675u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f21359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f21360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f21361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f21362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f21364i;

    C1680z(SeekBar seekBar) {
        super(seekBar);
        this.f21361f = null;
        this.f21362g = null;
        this.f21363h = false;
        this.f21364i = false;
        this.f21359d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f21360e;
        if (drawable != null) {
            if (this.f21363h || this.f21364i) {
                Drawable drawableR = Y0.a.r(drawable.mutate());
                this.f21360e = drawableR;
                if (this.f21363h) {
                    Y0.a.o(drawableR, this.f21361f);
                }
                if (this.f21364i) {
                    Y0.a.p(this.f21360e, this.f21362g);
                }
                if (this.f21360e.isStateful()) {
                    this.f21360e.setState(this.f21359d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C1675u
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        h0 h0VarV = h0.v(this.f21359d.getContext(), attributeSet, p099h.j.f36374T, i10, 0);
        SeekBar seekBar = this.f21359d;
        AbstractC1735a0.k0(seekBar, seekBar.getContext(), p099h.j.f36374T, attributeSet, h0VarV.r(), i10, 0);
        Drawable drawableH = h0VarV.h(p099h.j.f36378U);
        if (drawableH != null) {
            this.f21359d.setThumb(drawableH);
        }
        j(h0VarV.g(p099h.j.f36382V));
        if (h0VarV.s(p099h.j.f36390X)) {
            this.f21362g = O.e(h0VarV.k(p099h.j.f36390X, -1), this.f21362g);
            this.f21364i = true;
        }
        if (h0VarV.s(p099h.j.f36386W)) {
            this.f21361f = h0VarV.c(p099h.j.f36386W);
            this.f21363h = true;
        }
        h0VarV.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f21360e != null) {
            int max = this.f21359d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f21360e.getIntrinsicWidth();
                int intrinsicHeight = this.f21360e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f21360e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f21359d.getWidth() - this.f21359d.getPaddingLeft()) - this.f21359d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f21359d.getPaddingLeft(), this.f21359d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f21360e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f21360e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f21359d.getDrawableState())) {
            this.f21359d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f21360e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f21360e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f21360e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f21359d);
            Y0.a.m(drawable, this.f21359d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f21359d.getDrawableState());
            }
            f();
        }
        this.f21359d.invalidate();
    }
}
