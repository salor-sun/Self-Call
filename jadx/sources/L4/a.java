package L4;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p091g5.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements K4.a, K4.c.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0137a f8555r = new C0137a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Class f8556s = a.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f8557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f8558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K4.d f8559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f8560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final N4.a f8562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final N4.b f8563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f8564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bitmap.Config f8565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f8566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f8567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f8568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f8569m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Path f8570n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Matrix f8571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private K4.a.InterfaceC0128a f8573q;

    /* JADX INFO: renamed from: L4.a$a, reason: collision with other inner class name */
    public static final class C0137a {
        public /* synthetic */ C0137a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0137a() {
        }
    }

    public a(d dVar, b bVar, K4.d dVar2, c cVar, boolean z10, N4.a aVar, N4.b bVar2, X4.d dVar3) {
        n.g(dVar, "platformBitmapFactory");
        n.g(bVar, "bitmapFrameCache");
        n.g(dVar2, "animationInformation");
        n.g(cVar, "bitmapFrameRenderer");
        this.f8557a = dVar;
        this.f8558b = bVar;
        this.f8559c = dVar2;
        this.f8560d = cVar;
        this.f8561e = z10;
        this.f8562f = aVar;
        this.f8563g = bVar2;
        this.f8564h = null;
        this.f8565i = Bitmap.Config.ARGB_8888;
        this.f8566j = new Paint(6);
        this.f8570n = new Path();
        this.f8571o = new Matrix();
        this.f8572p = -1;
        s();
    }

    private final void o(int i10, Bitmap bitmap, Canvas canvas) {
        Rect rect = this.f8567k;
        if (rect == null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f8566j);
        } else if (t(i10, bitmap, rect.width(), rect.height())) {
            canvas.drawPath(this.f8570n, this.f8566j);
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.f8566j);
        }
    }

    private final boolean p(int i10, p188n4.a aVar, Canvas canvas, int i11) {
        if (aVar == null || !p188n4.a.U(aVar)) {
            return false;
        }
        Object objM = aVar.M();
        n.f(objM, "get(...)");
        o(i10, (Bitmap) objM, canvas);
        if (i11 == 3 || this.f8561e) {
            return true;
        }
        this.f8558b.j(i10, aVar, i11);
        return true;
    }

    private final boolean q(Canvas canvas, int i10, int i11) throws Throwable {
        p188n4.a aVarI;
        boolean zP;
        p188n4.a aVar = null;
        try {
            boolean z10 = false;
            int i12 = 1;
            if (this.f8561e) {
                N4.a aVar2 = this.f8562f;
                p188n4.a aVarD = aVar2 != null ? aVar2.d(i10, canvas.getWidth(), canvas.getHeight()) : null;
                if (aVarD != null) {
                    try {
                        if (aVarD.T()) {
                            Object objM = aVarD.M();
                            n.f(objM, "get(...)");
                            o(i10, (Bitmap) objM, canvas);
                            p188n4.a.E(aVarD);
                            return true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        aVar = aVarD;
                        p188n4.a.E(aVar);
                        throw th;
                    }
                }
                N4.a aVar3 = this.f8562f;
                if (aVar3 != null) {
                    aVar3.b(canvas.getWidth(), canvas.getHeight(), null);
                }
                p188n4.a.E(aVarD);
                return false;
            }
            if (i11 == 0) {
                aVarI = this.f8558b.i(i10);
                zP = p(i10, aVarI, canvas, 0);
            } else if (i11 == 1) {
                aVarI = this.f8558b.h(i10, this.f8568l, this.f8569m);
                if (r(i10, aVarI) && p(i10, aVarI, canvas, 1)) {
                    z10 = true;
                }
                zP = z10;
                i12 = 2;
            } else if (i11 == 2) {
                try {
                    aVarI = this.f8557a.b(this.f8568l, this.f8569m, this.f8565i);
                    if (r(i10, aVarI) && p(i10, aVarI, canvas, 2)) {
                        z10 = true;
                    }
                    zP = z10;
                    i12 = 3;
                } catch (RuntimeException e10) {
                    p146k4.a.F(f8556s, "Failed to create frame bitmap", e10);
                    p188n4.a.E(null);
                    return false;
                }
            } else {
                if (i11 != 3) {
                    p188n4.a.E(null);
                    return false;
                }
                aVarI = this.f8558b.f(i10);
                zP = p(i10, aVarI, canvas, 3);
                i12 = -1;
            }
            p188n4.a.E(aVarI);
            return (zP || i12 == -1) ? zP : q(canvas, i10, i12);
        } catch (Throwable th2) {
            th = th2;
            p188n4.a.E(aVar);
            throw th;
        }
    }

    private final boolean r(int i10, p188n4.a aVar) {
        if (aVar == null || !aVar.T()) {
            return false;
        }
        c cVar = this.f8560d;
        Object objM = aVar.M();
        n.f(objM, "get(...)");
        boolean zA = cVar.a(i10, (Bitmap) objM);
        if (!zA) {
            p188n4.a.E(aVar);
        }
        return zA;
    }

    private final void s() {
        int iE = this.f8560d.e();
        this.f8568l = iE;
        if (iE == -1) {
            Rect rect = this.f8567k;
            this.f8568l = rect != null ? rect.width() : -1;
        }
        int iC = this.f8560d.c();
        this.f8569m = iC;
        if (iC == -1) {
            Rect rect2 = this.f8567k;
            this.f8569m = rect2 != null ? rect2.height() : -1;
        }
    }

    private final boolean t(int i10, Bitmap bitmap, float f10, float f11) {
        if (this.f8564h == null) {
            return false;
        }
        if (i10 == this.f8572p) {
            return true;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.f8571o.setRectToRect(new RectF(0.0f, 0.0f, this.f8568l, this.f8569m), new RectF(0.0f, 0.0f, f10, f11), Matrix.ScaleToFit.FILL);
        bitmapShader.setLocalMatrix(this.f8571o);
        this.f8566j.setShader(bitmapShader);
        this.f8570n.addRoundRect(new RectF(0.0f, 0.0f, f10, f11), this.f8564h, Path.Direction.CW);
        this.f8572p = i10;
        return true;
    }

    @Override // K4.d
    public int a() {
        return this.f8559c.a();
    }

    @Override // K4.d
    public int b() {
        return this.f8559c.b();
    }

    @Override // K4.a
    public int c() {
        return this.f8569m;
    }

    @Override // K4.a
    public void clear() {
        if (!this.f8561e) {
            this.f8558b.clear();
            return;
        }
        N4.a aVar = this.f8562f;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // K4.a
    public void d(Rect rect) {
        this.f8567k = rect;
        this.f8560d.d(rect);
        s();
    }

    @Override // K4.a
    public int e() {
        return this.f8568l;
    }

    @Override // K4.a
    public void f(ColorFilter colorFilter) {
        this.f8566j.setColorFilter(colorFilter);
    }

    @Override // K4.d
    public int g() {
        return this.f8559c.g();
    }

    @Override // K4.a
    public boolean h(Drawable drawable, Canvas canvas, int i10) throws Throwable {
        N4.b bVar;
        N4.a aVar;
        n.g(drawable, "parent");
        n.g(canvas, "canvas");
        boolean zQ = q(canvas, i10, 0);
        if (!this.f8561e && (bVar = this.f8563g) != null && (aVar = this.f8562f) != null) {
            N4.a.C0163a.f(aVar, bVar, this.f8558b, this, i10, null, 16, null);
        }
        return zQ;
    }

    @Override // K4.c.b
    public void i() {
        if (!this.f8561e) {
            clear();
            return;
        }
        N4.a aVar = this.f8562f;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // K4.a
    public void j(K4.a.InterfaceC0128a interfaceC0128a) {
        this.f8573q = interfaceC0128a;
    }

    @Override // K4.d
    public int k() {
        return this.f8559c.k();
    }

    @Override // K4.d
    public int l(int i10) {
        return this.f8559c.l(i10);
    }

    @Override // K4.a
    public void m(int i10) {
        this.f8566j.setAlpha(i10);
    }

    @Override // K4.d
    public int n() {
        return this.f8559c.n();
    }
}
