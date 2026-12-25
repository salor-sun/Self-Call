package F4;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: F4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0796a extends Drawable implements Drawable.Callback, D, C {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private D f5403q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Drawable[] f5405s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final InterfaceC0798c[] f5406t;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C0799d f5404r = new C0799d();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Rect f5407u = new Rect();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5408v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f5409w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f5410x = false;

    /* JADX INFO: renamed from: F4.a$a, reason: collision with other inner class name */
    class C0073a implements InterfaceC0798c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f5411q;

        C0073a(int i10) {
            this.f5411q = i10;
        }

        @Override // F4.InterfaceC0798c
        public Drawable g(Drawable drawable) {
            return AbstractC0796a.this.f(this.f5411q, drawable);
        }

        @Override // F4.InterfaceC0798c
        public Drawable s() {
            return AbstractC0796a.this.b(this.f5411q);
        }
    }

    public AbstractC0796a(Drawable[] drawableArr) {
        int i10 = 0;
        p132j4.k.g(drawableArr);
        this.f5405s = drawableArr;
        while (true) {
            Drawable[] drawableArr2 = this.f5405s;
            if (i10 >= drawableArr2.length) {
                this.f5406t = new InterfaceC0798c[drawableArr2.length];
                return;
            } else {
                C0800e.d(drawableArr2[i10], this, this);
                i10++;
            }
        }
    }

    private InterfaceC0798c a(int i10) {
        return new C0073a(i10);
    }

    public Drawable b(int i10) {
        p132j4.k.b(Boolean.valueOf(i10 >= 0));
        p132j4.k.b(Boolean.valueOf(i10 < this.f5405s.length));
        return this.f5405s[i10];
    }

    public InterfaceC0798c c(int i10) {
        p132j4.k.b(Boolean.valueOf(i10 >= 0));
        p132j4.k.b(Boolean.valueOf(i10 < this.f5406t.length));
        InterfaceC0798c[] interfaceC0798cArr = this.f5406t;
        if (interfaceC0798cArr[i10] == null) {
            interfaceC0798cArr[i10] = a(i10);
        }
        return this.f5406t[i10];
    }

    @Override // F4.D
    public void d(Matrix matrix) {
        D d10 = this.f5403q;
        if (d10 != null) {
            d10.d(matrix);
        } else {
            matrix.reset();
        }
    }

    public int e() {
        return this.f5405s.length;
    }

    public Drawable f(int i10, Drawable drawable) {
        p132j4.k.b(Boolean.valueOf(i10 >= 0));
        p132j4.k.b(Boolean.valueOf(i10 < this.f5405s.length));
        Drawable drawable2 = this.f5405s[i10];
        if (drawable != drawable2) {
            if (drawable != null && this.f5410x) {
                drawable.mutate();
            }
            C0800e.d(this.f5405s[i10], null, null);
            C0800e.d(drawable, null, null);
            C0800e.e(drawable, this.f5404r);
            C0800e.a(drawable, this);
            C0800e.d(drawable, this, this);
            this.f5409w = false;
            this.f5405s[i10] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i10 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i10++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i10 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i10++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f5405s.length == 0) {
            return -2;
        }
        int i10 = 1;
        int iResolveOpacity = -1;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return iResolveOpacity;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int i10 = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        Rect rect2 = this.f5407u;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i10++;
        }
    }

    @Override // F4.C
    public void h(D d10) {
        this.f5403q = d10;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!this.f5409w) {
            this.f5408v = false;
            int i10 = 0;
            while (true) {
                Drawable[] drawableArr = this.f5405s;
                boolean z10 = true;
                if (i10 >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i10];
                boolean z11 = this.f5408v;
                if (drawable == null || !drawable.isStateful()) {
                    z10 = false;
                }
                this.f5408v = z11 | z10;
                i10++;
            }
            this.f5409w = true;
        }
        return this.f5408v;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                this.f5410x = true;
                return this;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.mutate();
            }
            i10++;
        }
    }

    @Override // F4.D
    public void o(RectF rectF) {
        D d10 = this.f5403q;
        if (d10 != null) {
            d10.o(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        int i11 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i11 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i11];
            if (drawable != null && drawable.setLevel(i10)) {
                z10 = true;
            }
            i11++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null && drawable.setState(iArr)) {
                z10 = true;
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5404r.c(colorFilter);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f5404r.d(z10);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setDither(z10);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f5404r.e(z10);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setFilterBitmap(z10);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setHotspot(f10, f11);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f5405s;
            if (i10 >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setVisible(z10, z11);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
