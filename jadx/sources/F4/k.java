package F4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class k extends Drawable implements i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float[] f5463s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float[] f5461q = new float[8];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final float[] f5462r = new float[8];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Paint f5464t = new Paint(1);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f5465u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f5466v = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f5467w = 0.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f5468x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f5469y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f5470z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final Path f5456A = new Path();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final Path f5457B = new Path();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f5458C = 0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final RectF f5459D = new RectF();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f5460E = 255;

    public k(int i10) {
        e(i10);
    }

    public static k a(ColorDrawable colorDrawable) {
        return new k(colorDrawable.getColor());
    }

    private void f() {
        float[] fArr;
        float[] fArr2;
        this.f5456A.reset();
        this.f5457B.reset();
        this.f5459D.set(getBounds());
        RectF rectF = this.f5459D;
        float f10 = this.f5466v;
        rectF.inset(f10 / 2.0f, f10 / 2.0f);
        int i10 = 0;
        if (this.f5465u) {
            this.f5457B.addCircle(this.f5459D.centerX(), this.f5459D.centerY(), Math.min(this.f5459D.width(), this.f5459D.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i11 = 0;
            while (true) {
                fArr = this.f5462r;
                if (i11 >= fArr.length) {
                    break;
                }
                fArr[i11] = (this.f5461q[i11] + this.f5467w) - (this.f5466v / 2.0f);
                i11++;
            }
            this.f5457B.addRoundRect(this.f5459D, fArr, Path.Direction.CW);
        }
        RectF rectF2 = this.f5459D;
        float f11 = this.f5466v;
        rectF2.inset((-f11) / 2.0f, (-f11) / 2.0f);
        float f12 = this.f5467w + (this.f5469y ? this.f5466v : 0.0f);
        this.f5459D.inset(f12, f12);
        if (this.f5465u) {
            this.f5456A.addCircle(this.f5459D.centerX(), this.f5459D.centerY(), Math.min(this.f5459D.width(), this.f5459D.height()) / 2.0f, Path.Direction.CW);
        } else if (this.f5469y) {
            if (this.f5463s == null) {
                this.f5463s = new float[8];
            }
            while (true) {
                fArr2 = this.f5463s;
                if (i10 >= fArr2.length) {
                    break;
                }
                fArr2[i10] = this.f5461q[i10] - this.f5466v;
                i10++;
            }
            this.f5456A.addRoundRect(this.f5459D, fArr2, Path.Direction.CW);
        } else {
            this.f5456A.addRoundRect(this.f5459D, this.f5461q, Path.Direction.CW);
        }
        float f13 = -f12;
        this.f5459D.inset(f13, f13);
    }

    @Override // F4.i
    public void b(int i10, float f10) {
        if (this.f5468x != i10) {
            this.f5468x = i10;
            invalidateSelf();
        }
        if (this.f5466v != f10) {
            this.f5466v = f10;
            f();
            invalidateSelf();
        }
    }

    @Override // F4.i
    public void c(boolean z10) {
        this.f5465u = z10;
        f();
        invalidateSelf();
    }

    public boolean d() {
        return this.f5470z;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f5464t.setColor(C0800e.c(this.f5458C, this.f5460E));
        this.f5464t.setStyle(Paint.Style.FILL);
        this.f5464t.setFilterBitmap(d());
        canvas.drawPath(this.f5456A, this.f5464t);
        if (this.f5466v != 0.0f) {
            this.f5464t.setColor(C0800e.c(this.f5468x, this.f5460E));
            this.f5464t.setStyle(Paint.Style.STROKE);
            this.f5464t.setStrokeWidth(this.f5466v);
            canvas.drawPath(this.f5457B, this.f5464t);
        }
    }

    public void e(int i10) {
        if (this.f5458C != i10) {
            this.f5458C = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f5460E;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return C0800e.b(C0800e.c(this.f5458C, this.f5460E));
    }

    @Override // F4.i
    public void i(float f10) {
        if (this.f5467w != f10) {
            this.f5467w = f10;
            f();
            invalidateSelf();
        }
    }

    @Override // F4.i
    public void j(float f10) {
        p132j4.k.c(f10 >= 0.0f, "radius should be non negative");
        Arrays.fill(this.f5461q, f10);
        f();
        invalidateSelf();
    }

    @Override // F4.i
    public void m(boolean z10) {
        if (this.f5470z != z10) {
            this.f5470z = z10;
            invalidateSelf();
        }
    }

    @Override // F4.i
    public void n(boolean z10) {
        if (this.f5469y != z10) {
            this.f5469y = z10;
            f();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        f();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f5460E) {
            this.f5460E = i10;
            invalidateSelf();
        }
    }

    @Override // F4.i
    public void t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f5461q, 0.0f);
        } else {
            p132j4.k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f5461q, 0, 8);
        }
        f();
        invalidateSelf();
    }

    @Override // F4.i
    public void k(boolean z10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
