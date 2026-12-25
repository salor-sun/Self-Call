package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* JADX INFO: renamed from: androidx.appcompat.widget.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1676v extends RadioButton implements androidx.core.widget.k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1665j f21353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C1660e f21354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C f21355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C1669n f21356t;

    public C1676v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p099h.a.f36097E);
    }

    private C1669n getEmojiTextViewHelper() {
        if (this.f21356t == null) {
            this.f21356t = new C1669n(this);
        }
        return this.f21356t;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1660e c1660e = this.f21354r;
        if (c1660e != null) {
            c1660e.b();
        }
        C c10 = this.f21355s;
        if (c10 != null) {
            c10.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1660e c1660e = this.f21354r;
        if (c1660e != null) {
            return c1660e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1660e c1660e = this.f21354r;
        if (c1660e != null) {
            return c1660e.d();
        }
        return null;
    }

    @Override // androidx.core.widget.k
    public ColorStateList getSupportButtonTintList() {
        C1665j c1665j = this.f21353q;
        if (c1665j != null) {
            return c1665j.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C1665j c1665j = this.f21353q;
        if (c1665j != null) {
            return c1665j.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f21355s.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f21355s.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1660e c1660e = this.f21354r;
        if (c1660e != null) {
            c1660e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1660e c1660e = this.f21354r;
        if (c1660e != null) {
            c1660e.g(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C1665j c1665j = this.f21353q;
        if (c1665j != null) {
            c1665j.e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C c10 = this.f21355s;
        if (c10 != null) {
            c10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C c10 = this.f21355s;
        if (c10 != null) {
            c10.p();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1660e c1660e = this.f21354r;
        if (c1660e != null) {
            c1660e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1660e c1660e = this.f21354r;
        if (c1660e != null) {
            c1660e.j(mode);
        }
    }

    @Override // androidx.core.widget.k
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C1665j c1665j = this.f21353q;
        if (c1665j != null) {
            c1665j.f(colorStateList);
        }
    }

    @Override // androidx.core.widget.k
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C1665j c1665j = this.f21353q;
        if (c1665j != null) {
            c1665j.g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f21355s.w(colorStateList);
        this.f21355s.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f21355s.x(mode);
        this.f21355s.b();
    }

    public C1676v(Context context, AttributeSet attributeSet, int i10) {
        super(e0.b(context), attributeSet, i10);
        d0.a(this, getContext());
        C1665j c1665j = new C1665j(this);
        this.f21353q = c1665j;
        c1665j.d(attributeSet, i10);
        C1660e c1660e = new C1660e(this);
        this.f21354r = c1660e;
        c1660e.e(attributeSet, i10);
        C c10 = new C(this);
        this.f21355s = c10;
        c10.m(attributeSet, i10);
        getEmojiTextViewHelper().c(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(p113i.a.b(getContext(), i10));
    }
}
