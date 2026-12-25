package p049d5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import p020b5.b;
import p020b5.c;
import p020b5.d;
import p020b5.e;

/* JADX INFO: loaded from: classes.dex */
public class a implements p020b5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p063e5.a f34261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f34262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f34263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f34264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f34265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f34266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f34267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b[] f34268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Rect f34269i = new Rect();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Rect f34270j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f34271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Paint f34272l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f34273m;

    public a(p063e5.a aVar, e eVar, Rect rect, boolean z10) {
        this.f34261a = aVar;
        this.f34262b = eVar;
        c cVarD = eVar.d();
        this.f34263c = cVarD;
        int[] iArrO = cVarD.o();
        this.f34265e = iArrO;
        aVar.a(iArrO);
        this.f34267g = aVar.c(iArrO);
        this.f34266f = aVar.b(iArrO);
        this.f34264d = m(cVarD, rect);
        this.f34271k = z10;
        this.f34268h = new b[cVarD.a()];
        for (int i10 = 0; i10 < this.f34263c.a(); i10++) {
            this.f34268h[i10] = this.f34263c.c(i10);
        }
        Paint paint = new Paint();
        this.f34272l = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    private synchronized void l() {
        Bitmap bitmap = this.f34273m;
        if (bitmap != null) {
            bitmap.recycle();
            this.f34273m = null;
        }
    }

    private static Rect m(c cVar, Rect rect) {
        return rect == null ? new Rect(0, 0, cVar.getWidth(), cVar.getHeight()) : new Rect(0, 0, Math.min(rect.width(), cVar.getWidth()), Math.min(rect.height(), cVar.getHeight()));
    }

    private void n(Canvas canvas, float f10, float f11, b bVar) {
        if (bVar.f27059g == b.EnumC0364b.DISPOSE_TO_BACKGROUND) {
            int iCeil = (int) Math.ceil(bVar.f27056d * f10);
            int iCeil2 = (int) Math.ceil(bVar.f27057e * f11);
            int iCeil3 = (int) Math.ceil(bVar.f27054b * f10);
            int iCeil4 = (int) Math.ceil(bVar.f27055c * f11);
            canvas.drawRect(new Rect(iCeil3, iCeil4, iCeil + iCeil3, iCeil2 + iCeil4), this.f34272l);
        }
    }

    private synchronized Bitmap o(int i10, int i11) {
        try {
            Bitmap bitmap = this.f34273m;
            if (bitmap != null && (bitmap.getWidth() < i10 || this.f34273m.getHeight() < i11)) {
                l();
            }
            if (this.f34273m == null) {
                this.f34273m = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            }
            this.f34273m.eraseColor(0);
        } catch (Throwable th) {
            throw th;
        }
        return this.f34273m;
    }

    private void p(Canvas canvas, d dVar) {
        int width;
        int height;
        int iC;
        int iD;
        if (this.f34271k) {
            float fMax = Math.max(dVar.getWidth() / Math.min(dVar.getWidth(), canvas.getWidth()), dVar.getHeight() / Math.min(dVar.getHeight(), canvas.getHeight()));
            width = (int) (dVar.getWidth() / fMax);
            height = (int) (dVar.getHeight() / fMax);
            iC = (int) (dVar.c() / fMax);
            iD = (int) (dVar.d() / fMax);
        } else {
            width = dVar.getWidth();
            height = dVar.getHeight();
            iC = dVar.c();
            iD = dVar.d();
        }
        synchronized (this) {
            Bitmap bitmapO = o(width, height);
            this.f34273m = bitmapO;
            dVar.b(width, height, bitmapO);
            canvas.save();
            canvas.translate(iC, iD);
            canvas.drawBitmap(this.f34273m, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
        }
    }

    private void q(Canvas canvas, d dVar) {
        double dWidth = ((double) this.f34264d.width()) / ((double) this.f34263c.getWidth());
        double dHeight = ((double) this.f34264d.height()) / ((double) this.f34263c.getHeight());
        int iRound = (int) Math.round(((double) dVar.getWidth()) * dWidth);
        int iRound2 = (int) Math.round(((double) dVar.getHeight()) * dHeight);
        int iC = (int) (((double) dVar.c()) * dWidth);
        int iD = (int) (((double) dVar.d()) * dHeight);
        synchronized (this) {
            try {
                int iWidth = this.f34264d.width();
                int iHeight = this.f34264d.height();
                o(iWidth, iHeight);
                Bitmap bitmap = this.f34273m;
                if (bitmap != null) {
                    dVar.b(iRound, iRound2, bitmap);
                }
                this.f34269i.set(0, 0, iWidth, iHeight);
                this.f34270j.set(iC, iD, iWidth + iC, iHeight + iD);
                Bitmap bitmap2 = this.f34273m;
                if (bitmap2 != null) {
                    canvas.drawBitmap(bitmap2, this.f34269i, this.f34270j, (Paint) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void r(Canvas canvas, d dVar, b bVar, b bVar2) {
        Rect rect = this.f34264d;
        if (rect == null || rect.width() <= 0 || this.f34264d.height() <= 0) {
            return;
        }
        float width = canvas.getWidth() / this.f34264d.width();
        if (bVar2 != null) {
            n(canvas, width, width, bVar2);
        }
        int width2 = dVar.getWidth();
        int height = dVar.getHeight();
        Rect rect2 = new Rect(0, 0, width2, height);
        int i10 = (int) (width2 * width);
        int i11 = (int) (height * width);
        int iC = (int) (dVar.c() * width);
        int iD = (int) (dVar.d() * width);
        Rect rect3 = new Rect(iC, iD, i10 + iC, i11 + iD);
        if (bVar.f27058f == b.a.NO_BLEND) {
            canvas.drawRect(rect3, this.f34272l);
        }
        synchronized (this) {
            Bitmap bitmapO = o(width2, height);
            dVar.b(width2, height, bitmapO);
            canvas.drawBitmap(bitmapO, rect2, rect3, (Paint) null);
        }
    }

    private void s(Canvas canvas, d dVar, b bVar, b bVar2) {
        float f10;
        float f11;
        float f12;
        float f13;
        int width = this.f34263c.getWidth();
        int height = this.f34263c.getHeight();
        float f14 = width;
        float f15 = height;
        int width2 = dVar.getWidth();
        int height2 = dVar.getHeight();
        int iC = dVar.c();
        int iD = dVar.d();
        if (f14 > canvas.getWidth() || f15 > canvas.getHeight()) {
            int iMin = Math.min(canvas.getWidth(), width);
            int iMin2 = Math.min(canvas.getHeight(), height);
            float f16 = f14 / f15;
            if (iMin > iMin2) {
                f11 = iMin;
                f10 = f11 / f16;
            } else {
                f10 = iMin2;
                f11 = f10 * f16;
            }
            f12 = f11 / f14;
            f13 = f10 / f15;
            width2 = (int) Math.ceil(dVar.getWidth() * f12);
            height2 = (int) Math.ceil(dVar.getHeight() * f13);
            iC = (int) Math.ceil(dVar.c() * f12);
            iD = (int) Math.ceil(dVar.d() * f13);
        } else {
            f12 = 1.0f;
            f13 = 1.0f;
        }
        Rect rect = new Rect(0, 0, width2, height2);
        Rect rect2 = new Rect(iC, iD, iC + width2, iD + height2);
        if (bVar2 != null) {
            n(canvas, f12, f13, bVar2);
        }
        if (bVar.f27058f == b.a.NO_BLEND) {
            canvas.drawRect(rect2, this.f34272l);
        }
        synchronized (this) {
            Bitmap bitmapO = o(width2, height2);
            dVar.b(width2, height2, bitmapO);
            canvas.drawBitmap(bitmapO, rect, rect2, (Paint) null);
        }
    }

    @Override // p020b5.a
    public int a() {
        return this.f34263c.a();
    }

    @Override // p020b5.a
    public int b() {
        return this.f34263c.b();
    }

    @Override // p020b5.a
    public b c(int i10) {
        return this.f34268h[i10];
    }

    @Override // p020b5.a
    public int d() {
        return this.f34267g;
    }

    @Override // p020b5.a
    public void e(int i10, Canvas canvas) {
        d dVarN = this.f34263c.n(i10);
        try {
            if (dVarN.getWidth() > 0 && dVarN.getHeight() > 0) {
                if (this.f34263c.l()) {
                    q(canvas, dVarN);
                } else {
                    p(canvas, dVarN);
                }
            }
        } finally {
            dVarN.a();
        }
    }

    @Override // p020b5.a
    public p020b5.a f(Rect rect) {
        return m(this.f34263c, rect).equals(this.f34264d) ? this : new a(this.f34261a, this.f34262b, rect, this.f34271k);
    }

    @Override // p020b5.a
    public int g(int i10) {
        return this.f34265e[i10];
    }

    @Override // p020b5.a
    public int getHeight() {
        return this.f34263c.getHeight();
    }

    @Override // p020b5.a
    public int getWidth() {
        return this.f34263c.getWidth();
    }

    @Override // p020b5.a
    public int h() {
        return this.f34264d.height();
    }

    @Override // p020b5.a
    public void i(int i10, Canvas canvas) {
        d dVarN = this.f34263c.n(i10);
        b bVarC = this.f34263c.c(i10);
        b bVarC2 = i10 == 0 ? null : this.f34263c.c(i10 - 1);
        try {
            if (dVarN.getWidth() > 0 && dVarN.getHeight() > 0) {
                if (this.f34263c.l()) {
                    s(canvas, dVarN, bVarC, bVarC2);
                } else {
                    r(canvas, dVarN, bVarC, bVarC2);
                }
            }
        } finally {
            dVarN.a();
        }
    }

    @Override // p020b5.a
    public int j() {
        return this.f34264d.width();
    }

    @Override // p020b5.a
    public e k() {
        return this.f34262b;
    }
}
