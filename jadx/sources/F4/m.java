package F4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends Drawable implements i, C {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    float[] f5492A;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    RectF f5497F;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    Matrix f5503L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    Matrix f5504M;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private D f5510S;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Drawable f5511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f5512r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f5513s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected float f5514t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final Path f5515u = new Path();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f5516v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f5517w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final Path f5518x = new Path();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float[] f5519y = new float[8];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final float[] f5520z = new float[8];

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final RectF f5493B = new RectF();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final RectF f5494C = new RectF();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final RectF f5495D = new RectF();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final RectF f5496E = new RectF();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final Matrix f5498G = new Matrix();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    final Matrix f5499H = new Matrix();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    final Matrix f5500I = new Matrix();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    final Matrix f5501J = new Matrix();

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    final Matrix f5502K = new Matrix();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    final Matrix f5505N = new Matrix();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f5506O = 0.0f;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f5507P = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f5508Q = false;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f5509R = true;

    m(Drawable drawable) {
        this.f5511q = drawable;
    }

    private static Matrix a(Matrix matrix) {
        if (matrix == null) {
            return null;
        }
        return new Matrix(matrix);
    }

    private static boolean e(Matrix matrix, Matrix matrix2) {
        if (matrix == null && matrix2 == null) {
            return true;
        }
        if (matrix == null || matrix2 == null) {
            return false;
        }
        return matrix.equals(matrix2);
    }

    @Override // F4.i
    public void b(int i10, float f10) {
        if (this.f5517w == i10 && this.f5514t == f10) {
            return;
        }
        this.f5517w = i10;
        this.f5514t = f10;
        this.f5509R = true;
        invalidateSelf();
    }

    @Override // F4.i
    public void c(boolean z10) {
        this.f5512r = z10;
        this.f5509R = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f5511q.clearColorFilter();
    }

    public boolean d() {
        return this.f5508Q;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (p301v5.b.d()) {
            p301v5.b.a("RoundedDrawable#draw");
        }
        this.f5511q.draw(canvas);
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }

    boolean f() {
        return this.f5512r || this.f5513s || this.f5514t > 0.0f;
    }

    protected void g() {
        float[] fArr;
        if (this.f5509R) {
            this.f5518x.reset();
            RectF rectF = this.f5493B;
            float f10 = this.f5514t;
            rectF.inset(f10 / 2.0f, f10 / 2.0f);
            if (this.f5512r) {
                this.f5518x.addCircle(this.f5493B.centerX(), this.f5493B.centerY(), Math.min(this.f5493B.width(), this.f5493B.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i10 = 0;
                while (true) {
                    fArr = this.f5520z;
                    if (i10 >= fArr.length) {
                        break;
                    }
                    fArr[i10] = (this.f5519y[i10] + this.f5506O) - (this.f5514t / 2.0f);
                    i10++;
                }
                this.f5518x.addRoundRect(this.f5493B, fArr, Path.Direction.CW);
            }
            RectF rectF2 = this.f5493B;
            float f11 = this.f5514t;
            rectF2.inset((-f11) / 2.0f, (-f11) / 2.0f);
            this.f5515u.reset();
            float f12 = this.f5506O + (this.f5507P ? this.f5514t : 0.0f);
            this.f5493B.inset(f12, f12);
            if (this.f5512r) {
                this.f5515u.addCircle(this.f5493B.centerX(), this.f5493B.centerY(), Math.min(this.f5493B.width(), this.f5493B.height()) / 2.0f, Path.Direction.CW);
            } else if (this.f5507P) {
                if (this.f5492A == null) {
                    this.f5492A = new float[8];
                }
                for (int i11 = 0; i11 < this.f5520z.length; i11++) {
                    this.f5492A[i11] = this.f5519y[i11] - this.f5514t;
                }
                this.f5515u.addRoundRect(this.f5493B, this.f5492A, Path.Direction.CW);
            } else {
                this.f5515u.addRoundRect(this.f5493B, this.f5519y, Path.Direction.CW);
            }
            float f13 = -f12;
            this.f5493B.inset(f13, f13);
            this.f5515u.setFillType(Path.FillType.WINDING);
            this.f5509R = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f5511q.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f5511q.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f5511q.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f5511q.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f5511q.getOpacity();
    }

    @Override // F4.C
    public void h(D d10) {
        this.f5510S = d10;
    }

    @Override // F4.i
    public void i(float f10) {
        if (this.f5506O != f10) {
            this.f5506O = f10;
            this.f5509R = true;
            invalidateSelf();
        }
    }

    @Override // F4.i
    public void j(float f10) {
        p132j4.k.i(f10 >= 0.0f);
        Arrays.fill(this.f5519y, f10);
        this.f5513s = f10 != 0.0f;
        this.f5509R = true;
        invalidateSelf();
    }

    protected void l() {
        Matrix matrix;
        Matrix matrix2;
        D d10 = this.f5510S;
        if (d10 != null) {
            d10.d(this.f5500I);
            this.f5510S.o(this.f5493B);
        } else {
            this.f5500I.reset();
            this.f5493B.set(getBounds());
        }
        this.f5495D.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        this.f5496E.set(this.f5511q.getBounds());
        Matrix matrix3 = this.f5498G;
        RectF rectF = this.f5495D;
        RectF rectF2 = this.f5496E;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix3.setRectToRect(rectF, rectF2, scaleToFit);
        if (this.f5507P) {
            RectF rectF3 = this.f5497F;
            if (rectF3 == null) {
                this.f5497F = new RectF(this.f5493B);
            } else {
                rectF3.set(this.f5493B);
            }
            RectF rectF4 = this.f5497F;
            float f10 = this.f5514t;
            rectF4.inset(f10, f10);
            if (this.f5503L == null) {
                this.f5503L = new Matrix();
            }
            this.f5503L.setRectToRect(this.f5493B, this.f5497F, scaleToFit);
        } else {
            Matrix matrix4 = this.f5503L;
            if (matrix4 != null) {
                matrix4.reset();
            }
        }
        if (!this.f5500I.equals(this.f5501J) || !this.f5498G.equals(this.f5499H) || ((matrix2 = this.f5503L) != null && !e(matrix2, this.f5504M))) {
            this.f5516v = true;
            this.f5500I.invert(this.f5502K);
            this.f5505N.set(this.f5500I);
            if (this.f5507P && (matrix = this.f5503L) != null) {
                this.f5505N.postConcat(matrix);
            }
            this.f5505N.preConcat(this.f5498G);
            this.f5501J.set(this.f5500I);
            this.f5499H.set(this.f5498G);
            if (this.f5507P) {
                Matrix matrix5 = this.f5504M;
                if (matrix5 == null) {
                    this.f5504M = a(this.f5503L);
                } else {
                    matrix5.set(this.f5503L);
                }
            } else {
                Matrix matrix6 = this.f5504M;
                if (matrix6 != null) {
                    matrix6.reset();
                }
            }
        }
        if (this.f5493B.equals(this.f5494C)) {
            return;
        }
        this.f5509R = true;
        this.f5494C.set(this.f5493B);
    }

    @Override // F4.i
    public void m(boolean z10) {
        if (this.f5508Q != z10) {
            this.f5508Q = z10;
            invalidateSelf();
        }
    }

    @Override // F4.i
    public void n(boolean z10) {
        if (this.f5507P != z10) {
            this.f5507P = z10;
            this.f5509R = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f5511q.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f5511q.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i10, PorterDuff.Mode mode) {
        this.f5511q.setColorFilter(i10, mode);
    }

    @Override // F4.i
    public void t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f5519y, 0.0f);
            this.f5513s = false;
        } else {
            p132j4.k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f5519y, 0, 8);
            this.f5513s = false;
            for (int i10 = 0; i10 < 8; i10++) {
                this.f5513s |= fArr[i10] > 0.0f;
            }
        }
        this.f5509R = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5511q.setColorFilter(colorFilter);
    }

    public void k(boolean z10) {
    }
}
