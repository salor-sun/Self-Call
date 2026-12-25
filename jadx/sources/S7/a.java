package S7;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f16202i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f16203j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f16204k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f16205l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f16206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f16207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f16208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f16212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f16213h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.f16212g;
        if (z10) {
            int[] iArr = f16204k;
            iArr[0] = 0;
            iArr[1] = this.f16211f;
            iArr[2] = this.f16210e;
            iArr[3] = this.f16209d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f16204k;
            iArr2[0] = 0;
            iArr2[1] = this.f16209d;
            iArr2[2] = this.f16210e;
            iArr2[3] = this.f16211f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = f16205l;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.f16207b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f16204k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f16213h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.f16207b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f16202i;
        iArr[0] = this.f16211f;
        iArr[1] = this.f16210e;
        iArr[2] = this.f16209d;
        Paint paint = this.f16208c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f16203j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f16208c);
        canvas.restore();
    }

    public Paint c() {
        return this.f16206a;
    }

    public void d(int i10) {
        this.f16209d = X0.a.k(i10, 68);
        this.f16210e = X0.a.k(i10, 20);
        this.f16211f = X0.a.k(i10, 0);
        this.f16206a.setColor(this.f16209d);
    }

    public a(int i10) {
        this.f16212g = new Path();
        Paint paint = new Paint();
        this.f16213h = paint;
        this.f16206a = new Paint();
        d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f16207b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f16208c = new Paint(paint2);
    }
}
