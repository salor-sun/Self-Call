package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: renamed from: androidx.appcompat.widget.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1671p extends ImageButton {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1660e f21309q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C1672q f21310r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f21311s;

    public C1671p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p099h.a.f36093A);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1660e c1660e = this.f21309q;
        if (c1660e != null) {
            c1660e.b();
        }
        C1672q c1672q = this.f21310r;
        if (c1672q != null) {
            c1672q.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1660e c1660e = this.f21309q;
        if (c1660e != null) {
            return c1660e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1660e c1660e = this.f21309q;
        if (c1660e != null) {
            return c1660e.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C1672q c1672q = this.f21310r;
        if (c1672q != null) {
            return c1672q.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C1672q c1672q = this.f21310r;
        if (c1672q != null) {
            return c1672q.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f21310r.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1660e c1660e = this.f21309q;
        if (c1660e != null) {
            c1660e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1660e c1660e = this.f21309q;
        if (c1660e != null) {
            c1660e.g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C1672q c1672q = this.f21310r;
        if (c1672q != null) {
            c1672q.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C1672q c1672q = this.f21310r;
        if (c1672q != null && drawable != null && !this.f21311s) {
            c1672q.h(drawable);
        }
        super.setImageDrawable(drawable);
        C1672q c1672q2 = this.f21310r;
        if (c1672q2 != null) {
            c1672q2.c();
            if (this.f21311s) {
                return;
            }
            this.f21310r.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f21311s = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f21310r.i(i10);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C1672q c1672q = this.f21310r;
        if (c1672q != null) {
            c1672q.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1660e c1660e = this.f21309q;
        if (c1660e != null) {
            c1660e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1660e c1660e = this.f21309q;
        if (c1660e != null) {
            c1660e.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C1672q c1672q = this.f21310r;
        if (c1672q != null) {
            c1672q.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C1672q c1672q = this.f21310r;
        if (c1672q != null) {
            c1672q.k(mode);
        }
    }

    public C1671p(Context context, AttributeSet attributeSet, int i10) {
        super(e0.b(context), attributeSet, i10);
        this.f21311s = false;
        d0.a(this, getContext());
        C1660e c1660e = new C1660e(this);
        this.f21309q = c1660e;
        c1660e.e(attributeSet, i10);
        C1672q c1672q = new C1672q(this);
        this.f21310r = c1672q;
        c1672q.g(attributeSet, i10);
    }
}
