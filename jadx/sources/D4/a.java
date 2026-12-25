package D4;

import E4.b;
import F4.q;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements b {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f3455F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f3456G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f3457H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f3458I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f3459J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f3460K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private String f3461L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f3464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f3465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3466s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f3467t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3468u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f3469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private q f3470w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3472y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f3473z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private HashMap f3471x = new HashMap();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f3450A = 80;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Paint f3451B = new Paint(1);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Matrix f3452C = new Matrix();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Rect f3453D = new Rect();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final RectF f3454E = new RectF();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f3462M = -1;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f3463N = 0;

    public a() {
        i();
    }

    private void c(Canvas canvas, String str, Object obj) {
        e(canvas, str, String.valueOf(obj), -1);
    }

    private void d(Canvas canvas, String str, String str2) {
        e(canvas, str, str2, -1);
    }

    private void e(Canvas canvas, String str, String str2, int i10) {
        String str3 = str + ": ";
        float fMeasureText = this.f3451B.measureText(str3);
        float fMeasureText2 = this.f3451B.measureText(str2);
        this.f3451B.setColor(1711276032);
        int i11 = this.f3458I;
        int i12 = this.f3459J;
        canvas.drawRect(i11 - 4, i12 + 8, i11 + fMeasureText + fMeasureText2 + 4.0f, i12 + this.f3457H + 8, this.f3451B);
        this.f3451B.setColor(-1);
        canvas.drawText(str3, this.f3458I, this.f3459J, this.f3451B);
        this.f3451B.setColor(i10);
        canvas.drawText(str2, this.f3458I + fMeasureText, this.f3459J, this.f3451B);
        this.f3459J += this.f3457H;
    }

    private static String g(String str, Object... objArr) {
        return objArr == null ? str : String.format(Locale.US, str, objArr);
    }

    private void h(Rect rect, int i10, int i11) {
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / i11, rect.height() / i10)));
        this.f3451B.setTextSize(iMin);
        int i12 = iMin + 8;
        this.f3457H = i12;
        int i13 = this.f3450A;
        if (i13 == 80) {
            this.f3457H = i12 * (-1);
        }
        this.f3455F = rect.left + 10;
        this.f3456G = i13 == 80 ? rect.bottom - 10 : rect.top + 20;
    }

    @Override // E4.b
    public void a(long j10) {
        this.f3460K = j10;
        invalidateSelf();
    }

    public void b(String str, String str2) {
        this.f3471x.put(str, str2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.f3451B.setStyle(Paint.Style.STROKE);
        this.f3451B.setStrokeWidth(2.0f);
        this.f3451B.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f3451B);
        Paint paint = this.f3451B;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f3451B.setColor(this.f3463N);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f3451B);
        this.f3451B.setStyle(style);
        this.f3451B.setStrokeWidth(0.0f);
        this.f3451B.setColor(-1);
        this.f3458I = this.f3455F;
        this.f3459J = this.f3456G;
        String str = this.f3465r;
        if (str != null) {
            d(canvas, "IDs", g("%s, %s", this.f3464q, str));
        } else {
            d(canvas, "ID", this.f3464q);
        }
        d(canvas, "D", g("%dx%d", Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height())));
        if (bounds.height() > 0) {
            c(canvas, "DAR", Float.valueOf(bounds.width() / bounds.height()));
        }
        e(canvas, "I", g("%dx%d", Integer.valueOf(this.f3466s), Integer.valueOf(this.f3467t)), f(this.f3466s, this.f3467t, this.f3470w));
        int i10 = this.f3467t;
        if (i10 > 0) {
            c(canvas, "IAR", Float.valueOf(this.f3466s / i10));
        }
        d(canvas, "I", g("%d KiB", Integer.valueOf(this.f3468u / IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET)));
        String str2 = this.f3469v;
        if (str2 != null) {
            d(canvas, "i format", str2);
        }
        int i11 = this.f3472y;
        if (i11 > 0) {
            d(canvas, "anim", g("f %d, l %d", Integer.valueOf(i11), Integer.valueOf(this.f3473z)));
        }
        q qVar = this.f3470w;
        if (qVar != null) {
            c(canvas, "scale", qVar);
        }
        long j10 = this.f3460K;
        if (j10 >= 0) {
            d(canvas, "t", g("%d ms", Long.valueOf(j10)));
        }
        String str3 = this.f3461L;
        if (str3 != null) {
            e(canvas, "origin", str3, this.f3462M);
        }
        for (Map.Entry entry : this.f3471x.entrySet()) {
            d(canvas, (String) entry.getKey(), (String) entry.getValue());
        }
    }

    int f(int i10, int i11, q qVar) {
        int i12;
        int i13;
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth > 0 && iHeight > 0 && i10 > 0 && i11 > 0) {
            if (qVar != null) {
                Rect rect = this.f3453D;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth;
                rect.bottom = iHeight;
                this.f3452C.reset();
                i12 = i10;
                i13 = i11;
                qVar.a(this.f3452C, this.f3453D, i12, i13, 0.0f, 0.0f);
                RectF rectF = this.f3454E;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i12;
                rectF.bottom = i13;
                this.f3452C.mapRect(rectF);
                int iWidth2 = (int) this.f3454E.width();
                int iHeight2 = (int) this.f3454E.height();
                iWidth = Math.min(iWidth, iWidth2);
                iHeight = Math.min(iHeight, iHeight2);
            } else {
                i12 = i10;
                i13 = i11;
            }
            float f10 = iWidth;
            float f11 = f10 * 0.1f;
            float f12 = f10 * 0.5f;
            float f13 = iHeight;
            float f14 = 0.1f * f13;
            float f15 = f13 * 0.5f;
            int iAbs = Math.abs(i12 - iWidth);
            int iAbs2 = Math.abs(i13 - iHeight);
            float f16 = iAbs;
            if (f16 < f11 && iAbs2 < f14) {
                return -16711936;
            }
            if (f16 < f12 && iAbs2 < f15) {
                return -256;
            }
        }
        return -65536;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void i() {
        this.f3466s = -1;
        this.f3467t = -1;
        this.f3468u = -1;
        this.f3471x = new HashMap();
        this.f3472y = -1;
        this.f3473z = -1;
        this.f3469v = null;
        j(null);
        this.f3460K = -1L;
        this.f3461L = null;
        this.f3462M = -1;
        invalidateSelf();
    }

    public void j(String str) {
        if (str == null) {
            str = "none";
        }
        this.f3464q = str;
        invalidateSelf();
    }

    public void k(int i10, int i11) {
        this.f3466s = i10;
        this.f3467t = i11;
        invalidateSelf();
    }

    public void l(int i10) {
        this.f3468u = i10;
    }

    public void m(q qVar) {
        this.f3470w = qVar;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        h(rect, 9, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
