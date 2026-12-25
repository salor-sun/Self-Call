package F4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class j extends m {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static boolean f5449Z = false;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Paint f5450T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final Paint f5451U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Bitmap f5452V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private WeakReference f5453W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f5454X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private RectF f5455Y;

    public j(Resources resources, Bitmap bitmap, Paint paint, boolean z10) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.f5450T = paint2;
        Paint paint3 = new Paint(1);
        this.f5451U = paint3;
        this.f5455Y = null;
        this.f5452V = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
        this.f5454X = z10;
    }

    public static boolean o() {
        return f5449Z;
    }

    private void p() {
        Shader shader;
        WeakReference weakReference = this.f5453W;
        if (weakReference == null || weakReference.get() != this.f5452V) {
            this.f5453W = new WeakReference(this.f5452V);
            if (this.f5452V != null) {
                Paint paint = this.f5450T;
                Bitmap bitmap = this.f5452V;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f5516v = true;
            }
        }
        if (this.f5516v && (shader = this.f5450T.getShader()) != null) {
            shader.setLocalMatrix(this.f5505N);
            this.f5516v = false;
        }
        this.f5450T.setFilterBitmap(d());
    }

    @Override // F4.m, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (p301v5.b.d()) {
            p301v5.b.a("RoundedBitmapDrawable#draw");
        }
        if (!f()) {
            super.draw(canvas);
            if (p301v5.b.d()) {
                p301v5.b.b();
                return;
            }
            return;
        }
        l();
        g();
        p();
        int iSave = canvas.save();
        canvas.concat(this.f5502K);
        if (this.f5454X || this.f5455Y == null) {
            canvas.drawPath(this.f5515u, this.f5450T);
        } else {
            int iSave2 = canvas.save();
            canvas.clipRect(this.f5455Y);
            canvas.drawPath(this.f5515u, this.f5450T);
            canvas.restoreToCount(iSave2);
        }
        float f10 = this.f5514t;
        if (f10 > 0.0f) {
            this.f5451U.setStrokeWidth(f10);
            this.f5451U.setColor(C0800e.c(this.f5517w, this.f5450T.getAlpha()));
            canvas.drawPath(this.f5518x, this.f5451U);
        }
        canvas.restoreToCount(iSave);
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
    }

    @Override // F4.m
    boolean f() {
        return super.f() && this.f5452V != null;
    }

    @Override // F4.m, F4.i
    public void k(boolean z10) {
        this.f5454X = z10;
    }

    @Override // F4.m
    protected void l() {
        super.l();
        if (this.f5454X) {
            return;
        }
        if (this.f5455Y == null) {
            this.f5455Y = new RectF();
        }
        this.f5505N.mapRect(this.f5455Y, this.f5495D);
    }

    @Override // F4.m, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        super.setAlpha(i10);
        if (i10 != this.f5450T.getAlpha()) {
            this.f5450T.setAlpha(i10);
            super.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // F4.m, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f5450T.setColorFilter(colorFilter);
    }
}
