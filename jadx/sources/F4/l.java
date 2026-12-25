package F4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class l extends g implements i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final Paint f5471A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f5472B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float f5473C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f5474D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f5475E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f5476F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f5477G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f5478H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Path f5479I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Path f5480J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final RectF f5481K;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    b f5482u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f5483v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RectF f5484w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Matrix f5485x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float[] f5486y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final float[] f5487z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5488a;

        static {
            int[] iArr = new int[b.values().length];
            f5488a = iArr;
            try {
                iArr[b.CLIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5488a[b.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum b {
        OVERLAY_COLOR,
        CLIPPING
    }

    public l(Drawable drawable) {
        super((Drawable) p132j4.k.g(drawable));
        this.f5482u = b.OVERLAY_COLOR;
        this.f5483v = new RectF();
        this.f5486y = new float[8];
        this.f5487z = new float[8];
        this.f5471A = new Paint(1);
        this.f5472B = false;
        this.f5473C = 0.0f;
        this.f5474D = 0;
        this.f5475E = 0;
        this.f5476F = 0.0f;
        this.f5477G = false;
        this.f5478H = false;
        this.f5479I = new Path();
        this.f5480J = new Path();
        this.f5481K = new RectF();
    }

    private void z() {
        float[] fArr;
        this.f5479I.reset();
        this.f5480J.reset();
        this.f5481K.set(getBounds());
        RectF rectF = this.f5481K;
        float f10 = this.f5476F;
        rectF.inset(f10, f10);
        if (this.f5482u == b.OVERLAY_COLOR) {
            this.f5479I.addRect(this.f5481K, Path.Direction.CW);
        }
        if (this.f5472B) {
            this.f5479I.addCircle(this.f5481K.centerX(), this.f5481K.centerY(), Math.min(this.f5481K.width(), this.f5481K.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.f5479I.addRoundRect(this.f5481K, this.f5486y, Path.Direction.CW);
        }
        RectF rectF2 = this.f5481K;
        float f11 = this.f5476F;
        rectF2.inset(-f11, -f11);
        RectF rectF3 = this.f5481K;
        float f12 = this.f5473C;
        rectF3.inset(f12 / 2.0f, f12 / 2.0f);
        if (this.f5472B) {
            this.f5480J.addCircle(this.f5481K.centerX(), this.f5481K.centerY(), Math.min(this.f5481K.width(), this.f5481K.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i10 = 0;
            while (true) {
                fArr = this.f5487z;
                if (i10 >= fArr.length) {
                    break;
                }
                fArr[i10] = (this.f5486y[i10] + this.f5476F) - (this.f5473C / 2.0f);
                i10++;
            }
            this.f5480J.addRoundRect(this.f5481K, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.f5481K;
        float f13 = this.f5473C;
        rectF4.inset((-f13) / 2.0f, (-f13) / 2.0f);
    }

    @Override // F4.i
    public void b(int i10, float f10) {
        this.f5474D = i10;
        this.f5473C = f10;
        z();
        invalidateSelf();
    }

    @Override // F4.i
    public void c(boolean z10) {
        this.f5472B = z10;
        z();
        invalidateSelf();
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f5483v.set(getBounds());
        int i10 = a.f5488a[this.f5482u.ordinal()];
        if (i10 == 1) {
            int iSave = canvas.save();
            canvas.clipPath(this.f5479I);
            super.draw(canvas);
            canvas.restoreToCount(iSave);
        } else if (i10 == 2) {
            if (this.f5477G) {
                RectF rectF = this.f5484w;
                if (rectF == null) {
                    this.f5484w = new RectF(this.f5483v);
                    this.f5485x = new Matrix();
                } else {
                    rectF.set(this.f5483v);
                }
                RectF rectF2 = this.f5484w;
                float f10 = this.f5473C;
                rectF2.inset(f10, f10);
                Matrix matrix = this.f5485x;
                if (matrix != null) {
                    matrix.setRectToRect(this.f5483v, this.f5484w, Matrix.ScaleToFit.FILL);
                }
                int iSave2 = canvas.save();
                canvas.clipRect(this.f5483v);
                canvas.concat(this.f5485x);
                super.draw(canvas);
                canvas.restoreToCount(iSave2);
            } else {
                super.draw(canvas);
            }
            this.f5471A.setStyle(Paint.Style.FILL);
            this.f5471A.setColor(this.f5475E);
            this.f5471A.setStrokeWidth(0.0f);
            this.f5471A.setFilterBitmap(x());
            this.f5479I.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f5479I, this.f5471A);
            if (this.f5472B) {
                float fWidth = ((this.f5483v.width() - this.f5483v.height()) + this.f5473C) / 2.0f;
                float fHeight = ((this.f5483v.height() - this.f5483v.width()) + this.f5473C) / 2.0f;
                if (fWidth > 0.0f) {
                    RectF rectF3 = this.f5483v;
                    float f11 = rectF3.left;
                    canvas.drawRect(f11, rectF3.top, f11 + fWidth, rectF3.bottom, this.f5471A);
                    RectF rectF4 = this.f5483v;
                    float f12 = rectF4.right;
                    canvas.drawRect(f12 - fWidth, rectF4.top, f12, rectF4.bottom, this.f5471A);
                }
                if (fHeight > 0.0f) {
                    RectF rectF5 = this.f5483v;
                    float f13 = rectF5.left;
                    float f14 = rectF5.top;
                    canvas.drawRect(f13, f14, rectF5.right, f14 + fHeight, this.f5471A);
                    RectF rectF6 = this.f5483v;
                    float f15 = rectF6.left;
                    float f16 = rectF6.bottom;
                    canvas.drawRect(f15, f16 - fHeight, rectF6.right, f16, this.f5471A);
                }
            }
        }
        if (this.f5474D != 0) {
            this.f5471A.setStyle(Paint.Style.STROKE);
            this.f5471A.setColor(this.f5474D);
            this.f5471A.setStrokeWidth(this.f5473C);
            this.f5479I.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f5480J, this.f5471A);
        }
    }

    @Override // F4.i
    public void i(float f10) {
        this.f5476F = f10;
        z();
        invalidateSelf();
    }

    @Override // F4.i
    public void j(float f10) {
        Arrays.fill(this.f5486y, f10);
        z();
        invalidateSelf();
    }

    @Override // F4.i
    public void m(boolean z10) {
        if (this.f5478H != z10) {
            this.f5478H = z10;
            invalidateSelf();
        }
    }

    @Override // F4.i
    public void n(boolean z10) {
        this.f5477G = z10;
        z();
        invalidateSelf();
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        z();
    }

    @Override // F4.i
    public void t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f5486y, 0.0f);
        } else {
            p132j4.k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f5486y, 0, 8);
        }
        z();
        invalidateSelf();
    }

    public boolean x() {
        return this.f5478H;
    }

    public void y(int i10) {
        this.f5475E = i10;
        invalidateSelf();
    }

    @Override // F4.i
    public void k(boolean z10) {
    }
}
