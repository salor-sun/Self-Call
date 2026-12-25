package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class r extends ImageView {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1660e f21336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C1672q f21337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f21338s;

    public r(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1660e c1660e = this.f21336q;
        if (c1660e != null) {
            c1660e.b();
        }
        C1672q c1672q = this.f21337r;
        if (c1672q != null) {
            c1672q.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1660e c1660e = this.f21336q;
        if (c1660e != null) {
            return c1660e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1660e c1660e = this.f21336q;
        if (c1660e != null) {
            return c1660e.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C1672q c1672q = this.f21337r;
        if (c1672q != null) {
            return c1672q.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C1672q c1672q = this.f21337r;
        if (c1672q != null) {
            return c1672q.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f21337r.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1660e c1660e = this.f21336q;
        if (c1660e != null) {
            c1660e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1660e c1660e = this.f21336q;
        if (c1660e != null) {
            c1660e.g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C1672q c1672q = this.f21337r;
        if (c1672q != null) {
            c1672q.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C1672q c1672q = this.f21337r;
        if (c1672q != null && drawable != null && !this.f21338s) {
            c1672q.h(drawable);
        }
        super.setImageDrawable(drawable);
        C1672q c1672q2 = this.f21337r;
        if (c1672q2 != null) {
            c1672q2.c();
            if (this.f21338s) {
                return;
            }
            this.f21337r.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f21338s = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        C1672q c1672q = this.f21337r;
        if (c1672q != null) {
            c1672q.i(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C1672q c1672q = this.f21337r;
        if (c1672q != null) {
            c1672q.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1660e c1660e = this.f21336q;
        if (c1660e != null) {
            c1660e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1660e c1660e = this.f21336q;
        if (c1660e != null) {
            c1660e.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C1672q c1672q = this.f21337r;
        if (c1672q != null) {
            c1672q.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C1672q c1672q = this.f21337r;
        if (c1672q != null) {
            c1672q.k(mode);
        }
    }

    public r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public r(Context context, AttributeSet attributeSet, int i10) {
        super(e0.b(context), attributeSet, i10);
        this.f21338s = false;
        d0.a(this, getContext());
        C1660e c1660e = new C1660e(this);
        this.f21336q = c1660e;
        c1660e.e(attributeSet, i10);
        C1672q c1672q = new C1672q(this);
        this.f21337r = c1672q;
        c1672q.g(attributeSet, i10);
    }
}
