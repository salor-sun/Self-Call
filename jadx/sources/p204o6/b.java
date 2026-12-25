package p204o6;

import Ma.D;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.facebook.react.uimanager.C2109k0;
import com.facebook.react.uimanager.C2120q;
import com.facebook.react.uimanager.J;
import p026bb.E;
import p026bb.n;
import p026bb.r;
import p069eb.d;
import p111hb.g;
import p125ib.k;
import p260s6.c;
import p260s6.e;
import p260s6.f;
import p260s6.h;
import p260s6.l;
import p260s6.o;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final /* synthetic */ k[] f40433z = {E.d(new r(b.class, "borderStyle", "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f40434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2109k0 f40435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f40436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f40437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f40438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer[] f40439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f40440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p260s6.k f40441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f40442i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f40443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Path f40444k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Paint f40445l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f40446m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Path f40447n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Path f40448o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Path f40449p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f40450q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Path f40451r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PointF f40452s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private PointF f40453t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PointF f40454u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private PointF f40455v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RectF f40456w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RectF f40457x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private RectF f40458y;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40459a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.DASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40459a = iArr;
        }
    }

    /* JADX INFO: renamed from: o6.b$b, reason: collision with other inner class name */
    public static final class C0541b extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f40460b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0541b(Object obj, b bVar) {
            super(obj);
            this.f40460b = bVar;
        }

        @Override // p069eb.b
        protected void c(k kVar, Object obj, Object obj2) {
            n.g(kVar, "property");
            if (n.c(obj, obj2)) {
                return;
            }
            this.f40460b.f40446m = true;
            this.f40460b.invalidateSelf();
        }
    }

    public b(Context context, C2109k0 c2109k0, e eVar, c cVar, f fVar) {
        n.g(context, "context");
        this.f40434a = context;
        this.f40435b = c2109k0;
        this.f40436c = eVar;
        this.f40437d = cVar;
        this.f40438e = m(fVar);
        this.f40440g = new h(0, 0, 0, 0, 15, null);
        this.f40442i = 255;
        this.f40443j = 0.8f;
        this.f40445l = new Paint(1);
        this.f40446m = true;
    }

    private final RectF b() {
        RectF rectFA;
        c cVar = this.f40437d;
        if (cVar == null || (rectFA = cVar.a(getLayoutDirection(), this.f40434a)) == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        return new RectF(Float.isNaN(rectFA.left) ? 0.0f : J.f29976a.b(rectFA.left), Float.isNaN(rectFA.top) ? 0.0f : J.f29976a.b(rectFA.top), Float.isNaN(rectFA.right) ? 0.0f : J.f29976a.b(rectFA.right), Float.isNaN(rectFA.bottom) ? 0.0f : J.f29976a.b(rectFA.bottom));
    }

    private final void c(Canvas canvas, int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        if (i10 == 0) {
            return;
        }
        if (this.f40444k == null) {
            this.f40444k = new Path();
        }
        this.f40445l.setColor(n(i10, this.f40442i));
        Path path = this.f40444k;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.f40444k;
        if (path2 != null) {
            path2.moveTo(f10, f11);
        }
        Path path3 = this.f40444k;
        if (path3 != null) {
            path3.lineTo(f12, f13);
        }
        Path path4 = this.f40444k;
        if (path4 != null) {
            path4.lineTo(f14, f15);
        }
        Path path5 = this.f40444k;
        if (path5 != null) {
            path5.lineTo(f16, f17);
        }
        Path path6 = this.f40444k;
        if (path6 != null) {
            path6.lineTo(f10, f11);
        }
        Path path7 = this.f40444k;
        if (path7 != null) {
            canvas.drawPath(path7, this.f40445l);
        }
    }

    private final void d(Canvas canvas) {
        RectF rectFB = b();
        int iC = p055db.a.c(rectFB.left);
        int iC2 = p055db.a.c(rectFB.top);
        int iC3 = p055db.a.c(rectFB.right);
        int iC4 = p055db.a.c(rectFB.bottom);
        if (iC > 0 || iC3 > 0 || iC2 > 0 || iC4 > 0) {
            Rect bounds = getBounds();
            n.f(bounds, "getBounds(...)");
            int i10 = bounds.left;
            int i11 = bounds.top;
            int iF = f(iC, iC2, iC3, iC4, this.f40440g.b(), this.f40440g.d(), this.f40440g.c(), this.f40440g.a());
            if (iF == 0) {
                this.f40445l.setAntiAlias(false);
                int iWidth = bounds.width();
                int iHeight = bounds.height();
                if (iC > 0) {
                    float f10 = i10;
                    float f11 = i10 + iC;
                    int i12 = i11 + iHeight;
                    c(canvas, this.f40440g.b(), f10, i11, f11, i11 + iC2, f11, i12 - iC4, f10, i12);
                }
                if (iC2 > 0) {
                    float f12 = i11;
                    float f13 = i10 + iC;
                    float f14 = i11 + iC2;
                    int i13 = i10 + iWidth;
                    c(canvas, this.f40440g.d(), i10, f12, f13, f14, i13 - iC3, f14, i13, f12);
                }
                if (iC3 > 0) {
                    int i14 = i10 + iWidth;
                    float f15 = i14;
                    int i15 = i11 + iHeight;
                    float f16 = i14 - iC3;
                    c(canvas, this.f40440g.c(), f15, i11, f15, i15, f16, i15 - iC4, f16, i11 + iC2);
                }
                if (iC4 > 0) {
                    int i16 = i11 + iHeight;
                    float f17 = i16;
                    int i17 = i10 + iWidth;
                    float f18 = i16 - iC4;
                    c(canvas, this.f40440g.a(), i10, f17, i17, f17, i17 - iC3, f18, i10 + iC, f18);
                }
                this.f40445l.setAntiAlias(true);
                return;
            }
            if (Color.alpha(iF) != 0) {
                int i18 = bounds.right;
                int i19 = bounds.bottom;
                this.f40445l.setColor(n(iF, this.f40442i));
                this.f40445l.setStyle(Paint.Style.STROKE);
                Path path = new Path();
                this.f40447n = path;
                if (iC > 0) {
                    path.reset();
                    int iC5 = p055db.a.c(rectFB.left);
                    v(iC5);
                    this.f40445l.setStrokeWidth(iC5);
                    Path path2 = this.f40447n;
                    if (path2 != null) {
                        path2.moveTo((iC5 / 2) + i10, i11);
                    }
                    Path path3 = this.f40447n;
                    if (path3 != null) {
                        path3.lineTo((iC5 / 2) + i10, i19);
                    }
                    Path path4 = this.f40447n;
                    if (path4 != null) {
                        canvas.drawPath(path4, this.f40445l);
                    }
                }
                if (iC2 > 0) {
                    Path path5 = this.f40447n;
                    if (path5 != null) {
                        path5.reset();
                    }
                    int iC6 = p055db.a.c(rectFB.top);
                    v(iC6);
                    this.f40445l.setStrokeWidth(iC6);
                    Path path6 = this.f40447n;
                    if (path6 != null) {
                        path6.moveTo(i10, (iC6 / 2) + i11);
                    }
                    Path path7 = this.f40447n;
                    if (path7 != null) {
                        path7.lineTo(i18, (iC6 / 2) + i11);
                    }
                    Path path8 = this.f40447n;
                    if (path8 != null) {
                        canvas.drawPath(path8, this.f40445l);
                    }
                }
                if (iC3 > 0) {
                    Path path9 = this.f40447n;
                    if (path9 != null) {
                        path9.reset();
                    }
                    int iC7 = p055db.a.c(rectFB.right);
                    v(iC7);
                    this.f40445l.setStrokeWidth(iC7);
                    Path path10 = this.f40447n;
                    if (path10 != null) {
                        path10.moveTo(i18 - (iC7 / 2), i11);
                    }
                    Path path11 = this.f40447n;
                    if (path11 != null) {
                        path11.lineTo(i18 - (iC7 / 2), i19);
                    }
                    Path path12 = this.f40447n;
                    if (path12 != null) {
                        canvas.drawPath(path12, this.f40445l);
                    }
                }
                if (iC4 > 0) {
                    Path path13 = this.f40447n;
                    if (path13 != null) {
                        path13.reset();
                    }
                    int iC8 = p055db.a.c(rectFB.bottom);
                    v(iC8);
                    this.f40445l.setStrokeWidth(iC8);
                    Path path14 = this.f40447n;
                    if (path14 != null) {
                        path14.moveTo(i10, i19 - (iC8 / 2));
                    }
                    Path path15 = this.f40447n;
                    if (path15 != null) {
                        path15.lineTo(i18, i19 - (iC8 / 2));
                    }
                    Path path16 = this.f40447n;
                    if (path16 != null) {
                        canvas.drawPath(path16, this.f40445l);
                    }
                }
            }
        }
    }

    private final void e(Canvas canvas) {
        PointF pointF;
        PointF pointF2;
        l lVarC;
        l lVarC2;
        l lVarC3;
        l lVarC4;
        t();
        canvas.save();
        Path path = this.f40450q;
        if (path == null) {
            throw new IllegalStateException("Required value was null.");
        }
        canvas.clipPath(path);
        RectF rectFB = b();
        float fB = 0.0f;
        if (rectFB.top > 0.0f || rectFB.bottom > 0.0f || rectFB.left > 0.0f || rectFB.right > 0.0f) {
            float fJ = j();
            int iG = g(o.ALL);
            if (rectFB.top != fJ || rectFB.bottom != fJ || rectFB.left != fJ || rectFB.right != fJ || this.f40440g.b() != iG || this.f40440g.d() != iG || this.f40440g.c() != iG || this.f40440g.a() != iG) {
                this.f40445l.setStyle(Paint.Style.FILL);
                if (Build.VERSION.SDK_INT >= 26) {
                    Path path2 = this.f40451r;
                    if (path2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.clipOutPath(path2);
                } else {
                    Path path3 = this.f40451r;
                    if (path3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.clipPath(path3, Region.Op.DIFFERENCE);
                }
                RectF rectF = this.f40457x;
                if (rectF == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                float f10 = rectF.left;
                float f11 = rectF.right;
                float f12 = rectF.top;
                float f13 = rectF.bottom;
                PointF pointF3 = this.f40454u;
                if (pointF3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF4 = this.f40455v;
                if (pointF4 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF5 = this.f40452s;
                if (pointF5 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF6 = this.f40453t;
                if (pointF6 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (rectFB.left > 0.0f) {
                    float f14 = this.f40443j;
                    float f15 = f14 + f13;
                    pointF2 = pointF6;
                    pointF = pointF4;
                    c(canvas, this.f40440g.b(), f10, f12 - f14, pointF3.x, pointF3.y - f14, pointF5.x, pointF5.y + f14, f10, f15);
                } else {
                    pointF = pointF4;
                    pointF2 = pointF6;
                }
                if (rectFB.top > fB) {
                    float f16 = this.f40443j;
                    c(canvas, this.f40440g.d(), f10 - f16, f12, pointF3.x - f16, pointF3.y, pointF.x + f16, pointF.y, f11 + f16, f12);
                }
                if (rectFB.right > fB) {
                    float f17 = this.f40443j;
                    c(canvas, this.f40440g.c(), f11, f12 - f17, pointF.x, pointF.y - f17, pointF2.x, pointF2.y + f17, f11, f13 + f17);
                }
                if (rectFB.bottom > 0) {
                    float f18 = this.f40443j;
                    c(canvas, this.f40440g.a(), f10 - f18, f13, pointF5.x - f18, pointF5.y, pointF2.x + f18, pointF2.y, f11 + f18, f13);
                }
            } else if (fJ > 0.0f) {
                this.f40445l.setColor(n(iG, this.f40442i));
                this.f40445l.setStyle(Paint.Style.STROKE);
                this.f40445l.setStrokeWidth(fJ);
                p260s6.k kVar = this.f40441h;
                if (kVar == null || !kVar.f()) {
                    Path path4 = this.f40449p;
                    if (path4 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.drawPath(path4, this.f40445l);
                } else {
                    RectF rectF2 = this.f40458y;
                    if (rectF2 != null) {
                        p260s6.k kVar2 = this.f40441h;
                        float fA = ((kVar2 == null || (lVarC3 = kVar2.c()) == null || (lVarC4 = lVarC3.c()) == null) ? 0.0f : lVarC4.a()) - (rectFB.left * 0.5f);
                        p260s6.k kVar3 = this.f40441h;
                        if (kVar3 != null && (lVarC = kVar3.c()) != null && (lVarC2 = lVarC.c()) != null) {
                            fB = lVarC2.b();
                        }
                        canvas.drawRoundRect(rectF2, fA, fB - (rectFB.top * 0.5f), this.f40445l);
                    }
                }
            }
        }
        canvas.restore();
    }

    private final int f(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (Color.alpha(i14) >= 255 && Color.alpha(i15) >= 255 && Color.alpha(i16) >= 255 && Color.alpha(i17) >= 255) {
            int i18 = (i13 > 0 ? i17 : -1) & (i10 > 0 ? i14 : -1) & (i11 > 0 ? i15 : -1) & (i12 > 0 ? i16 : -1);
            if (i10 <= 0) {
                i14 = 0;
            }
            if (i11 <= 0) {
                i15 = 0;
            }
            int i19 = i14 | i15;
            if (i12 <= 0) {
                i16 = 0;
            }
            int i20 = i19 | i16;
            if (i13 <= 0) {
                i17 = 0;
            }
            if (i18 == (i20 | i17)) {
                return i18;
            }
        }
        return 0;
    }

    private final void i(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, PointF pointF) {
        double d18 = 2;
        double d19 = (d10 + d12) / d18;
        double d20 = (d11 + d13) / d18;
        double d21 = d14 - d19;
        double d22 = d15 - d20;
        double dAbs = Math.abs(d12 - d10) / d18;
        double dAbs2 = Math.abs(d13 - d11) / d18;
        double d23 = ((d17 - d20) - d22) / ((d16 - d19) - d21);
        double d24 = d22 - (d21 * d23);
        double d25 = dAbs2 * dAbs2;
        double d26 = dAbs * dAbs;
        double d27 = d25 + (d26 * d23 * d23);
        double d28 = d18 * dAbs * dAbs * d24 * d23;
        double d29 = d18 * d27;
        double dSqrt = ((-d28) / d29) - Math.sqrt(((-(d26 * ((d24 * d24) - d25))) / d27) + Math.pow(d28 / d29, 2.0d));
        double d30 = (d23 * dSqrt) + d24;
        double d31 = dSqrt + d19;
        double d32 = d30 + d20;
        if (Double.isNaN(d31) || Double.isNaN(d32)) {
            return;
        }
        pointF.x = (float) d31;
        pointF.y = (float) d32;
    }

    private final float j() {
        C2109k0 c2109k0 = this.f40435b;
        float fB = c2109k0 != null ? c2109k0.b(8) : Float.NaN;
        if (Float.isNaN(fB)) {
            return 0.0f;
        }
        return fB;
    }

    private final float k(float f10, float f11) {
        return g.d(f10 - f11, 0.0f);
    }

    private final PathEffect l(f fVar, float f10) {
        int i10 = a.f40459a[fVar.ordinal()];
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            float f11 = f10 * 3;
            return new DashPathEffect(new float[]{f11, f11, f11, f11}, 0.0f);
        }
        if (i10 == 3) {
            return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
        }
        throw new Ma.n();
    }

    private final d m(Object obj) {
        return new C0541b(obj, this);
    }

    private final int n(int i10, int i11) {
        if (i11 == 255) {
            return i10;
        }
        if (i11 == 0) {
            return i10 & 16777215;
        }
        return (i10 & 16777215) | ((((i10 >>> 24) * ((i11 + (i11 >> 7)) >> 7)) >> 8) << 24);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02f8  */
    private final void t() {
        p260s6.k kVarD;
        l lVar;
        l lVar2;
        l lVar3;
        l lVar4;
        char c10;
        char c11;
        Path path;
        int i10;
        Path path2;
        Path path3;
        l lVarB;
        l lVarA;
        l lVarD;
        l lVarC;
        if (this.f40446m) {
            this.f40446m = false;
            Path path4 = this.f40451r;
            if (path4 == null) {
                path4 = new Path();
            }
            this.f40451r = path4;
            Path path5 = this.f40450q;
            if (path5 == null) {
                path5 = new Path();
            }
            this.f40450q = path5;
            this.f40448o = new Path();
            RectF rectF = this.f40456w;
            if (rectF == null) {
                rectF = new RectF();
            }
            this.f40456w = rectF;
            RectF rectF2 = this.f40457x;
            if (rectF2 == null) {
                rectF2 = new RectF();
            }
            this.f40457x = rectF2;
            RectF rectF3 = this.f40458y;
            if (rectF3 == null) {
                rectF3 = new RectF();
            }
            this.f40458y = rectF3;
            Path path6 = this.f40451r;
            if (path6 != null) {
                path6.reset();
                D d10 = D.f10906a;
            }
            Path path7 = this.f40450q;
            if (path7 != null) {
                path7.reset();
                D d11 = D.f10906a;
            }
            RectF rectF4 = this.f40456w;
            if (rectF4 != null) {
                rectF4.set(getBounds());
                D d12 = D.f10906a;
            }
            RectF rectF5 = this.f40457x;
            if (rectF5 != null) {
                rectF5.set(getBounds());
                D d13 = D.f10906a;
            }
            RectF rectF6 = this.f40458y;
            if (rectF6 != null) {
                rectF6.set(getBounds());
                D d14 = D.f10906a;
            }
            RectF rectFB = b();
            if (Color.alpha(this.f40440g.b()) != 0 || Color.alpha(this.f40440g.d()) != 0 || Color.alpha(this.f40440g.c()) != 0 || Color.alpha(this.f40440g.a()) != 0) {
                RectF rectF7 = this.f40456w;
                if (rectF7 != null) {
                    rectF7.top = rectF7 != null ? rectF7.top + rectFB.top : 0.0f;
                    D d15 = D.f10906a;
                }
                if (rectF7 != null) {
                    rectF7.bottom = rectF7 != null ? rectF7.bottom - rectFB.bottom : 0.0f;
                    D d16 = D.f10906a;
                }
                if (rectF7 != null) {
                    rectF7.left = rectF7 != null ? rectF7.left + rectFB.left : 0.0f;
                    D d17 = D.f10906a;
                }
                if (rectF7 != null) {
                    rectF7.right = rectF7 != null ? rectF7.right - rectFB.right : 0.0f;
                    D d18 = D.f10906a;
                }
            }
            RectF rectF8 = this.f40458y;
            if (rectF8 != null) {
                rectF8.top = rectF8 != null ? rectF8.top + (rectFB.top * 0.5f) : 0.0f;
                D d19 = D.f10906a;
            }
            if (rectF8 != null) {
                rectF8.bottom = rectF8 != null ? rectF8.bottom - (rectFB.bottom * 0.5f) : 0.0f;
                D d20 = D.f10906a;
            }
            if (rectF8 != null) {
                rectF8.left = rectF8 != null ? rectF8.left + (rectFB.left * 0.5f) : 0.0f;
                D d21 = D.f10906a;
            }
            if (rectF8 != null) {
                rectF8.right = rectF8 != null ? rectF8.right - (rectFB.right * 0.5f) : 0.0f;
                D d22 = D.f10906a;
            }
            e eVar = this.f40436c;
            if (eVar != null) {
                int layoutDirection = getLayoutDirection();
                Context context = this.f40434a;
                RectF rectF9 = this.f40457x;
                float fE = rectF9 != null ? J.f29976a.e(rectF9.width()) : 0.0f;
                RectF rectF10 = this.f40457x;
                kVarD = eVar.d(layoutDirection, context, fE, rectF10 != null ? J.f29976a.e(rectF10.height()) : 0.0f);
            } else {
                kVarD = null;
            }
            this.f40441h = kVarD;
            if (kVarD == null || (lVarC = kVarD.c()) == null || (lVar = lVarC.c()) == null) {
                lVar = new l(0.0f, 0.0f);
            }
            p260s6.k kVar = this.f40441h;
            if (kVar == null || (lVarD = kVar.d()) == null || (lVar2 = lVarD.c()) == null) {
                lVar2 = new l(0.0f, 0.0f);
            }
            p260s6.k kVar2 = this.f40441h;
            if (kVar2 == null || (lVarA = kVar2.a()) == null || (lVar3 = lVarA.c()) == null) {
                lVar3 = new l(0.0f, 0.0f);
            }
            p260s6.k kVar3 = this.f40441h;
            if (kVar3 == null || (lVarB = kVar3.b()) == null || (lVar4 = lVarB.c()) == null) {
                lVar4 = new l(0.0f, 0.0f);
            }
            float fK = k(lVar.a(), rectFB.left);
            float fK2 = k(lVar.b(), rectFB.top);
            float fK3 = k(lVar2.a(), rectFB.right);
            float fK4 = k(lVar2.b(), rectFB.top);
            float fK5 = k(lVar4.a(), rectFB.right);
            float fK6 = k(lVar4.b(), rectFB.bottom);
            float fK7 = k(lVar3.a(), rectFB.left);
            float fK8 = k(lVar3.b(), rectFB.bottom);
            RectF rectF11 = this.f40456w;
            if (rectF11 == null || (path3 = this.f40451r) == null) {
                c10 = 7;
            } else {
                c10 = 7;
                path3.addRoundRect(rectF11, new float[]{fK, fK2, fK3, fK4, fK5, fK6, fK7, fK8}, Path.Direction.CW);
                D d23 = D.f10906a;
            }
            RectF rectF12 = this.f40457x;
            if (rectF12 == null || (path2 = this.f40450q) == null) {
                c11 = 5;
            } else {
                float fA = lVar.a();
                float fB = lVar.b();
                float fA2 = lVar2.a();
                float fB2 = lVar2.b();
                float fA3 = lVar4.a();
                float fB3 = lVar4.b();
                float fA4 = lVar3.a();
                float fB4 = lVar3.b();
                c11 = 5;
                float[] fArr = new float[8];
                fArr[0] = fA;
                fArr[1] = fB;
                fArr[2] = fA2;
                fArr[3] = fB2;
                fArr[4] = fA3;
                fArr[5] = fB3;
                fArr[6] = fA4;
                fArr[c10] = fB4;
                path2.addRoundRect(rectF12, fArr, Path.Direction.CW);
                D d24 = D.f10906a;
            }
            C2109k0 c2109k0 = this.f40435b;
            float fA5 = c2109k0 != null ? c2109k0.a(8) / 2.0f : 0.0f;
            Path path8 = this.f40448o;
            if (path8 != null) {
                RectF rectF13 = new RectF(getBounds());
                float fA6 = lVar.a() + fA5;
                float fB5 = lVar.b() + fA5;
                float fA7 = lVar2.a() + fA5;
                float fB6 = lVar2.b() + fA5;
                float fA8 = lVar4.a() + fA5;
                float fB7 = lVar4.b() + fA5;
                float fA9 = lVar3.a() + fA5;
                float fB8 = lVar3.b() + fA5;
                float[] fArr2 = new float[8];
                fArr2[0] = fA6;
                fArr2[1] = fB5;
                fArr2[2] = fA7;
                fArr2[3] = fB6;
                fArr2[4] = fA8;
                fArr2[c11] = fB7;
                fArr2[r13] = fA9;
                fArr2[c10] = fB8;
                path8.addRoundRect(rectF13, fArr2, Path.Direction.CW);
                D d25 = D.f10906a;
            }
            p260s6.k kVar4 = this.f40441h;
            if (kVar4 == null || !kVar4.f()) {
                Path path9 = this.f40449p;
                if (path9 == null) {
                    path9 = new Path();
                }
                this.f40449p = path9;
                path9.reset();
                D d26 = D.f10906a;
                RectF rectF14 = this.f40458y;
                if (rectF14 == null || (path = this.f40449p) == null) {
                    i10 = 2;
                } else {
                    float fA10 = lVar.a() - (rectFB.left * 0.5f);
                    float fB9 = lVar.b() - (rectFB.top * 0.5f);
                    float fA11 = lVar2.a() - (rectFB.right * 0.5f);
                    float fB10 = lVar2.b() - (rectFB.top * 0.5f);
                    float fA12 = lVar4.a() - (rectFB.right * 0.5f);
                    float fB11 = lVar4.b() - (rectFB.bottom * 0.5f);
                    i10 = 2;
                    float fA13 = lVar3.a() - (rectFB.left * 0.5f);
                    float fB12 = lVar3.b() - (rectFB.bottom * 0.5f);
                    float[] fArr3 = new float[8];
                    fArr3[0] = fA10;
                    fArr3[1] = fB9;
                    fArr3[2] = fA11;
                    fArr3[3] = fB10;
                    fArr3[4] = fA12;
                    fArr3[c11] = fB11;
                    fArr3[r13] = fA13;
                    fArr3[c10] = fB12;
                    path.addRoundRect(rectF14, fArr3, Path.Direction.CW);
                    D d27 = D.f10906a;
                }
            } else {
                i10 = 2;
            }
            RectF rectF15 = this.f40456w;
            RectF rectF16 = this.f40457x;
            if (rectF15 == null || rectF16 == null) {
                return;
            }
            PointF pointF = this.f40454u;
            if (pointF == null) {
                pointF = new PointF();
            }
            this.f40454u = pointF;
            pointF.x = rectF15.left;
            D d28 = D.f10906a;
            pointF.y = rectF15.top;
            D d29 = D.f10906a;
            float f10 = rectF15.left;
            float f11 = rectF15.top;
            float f12 = i10;
            i(f10, f11, (fK * f12) + f10, (f12 * fK2) + f11, rectF16.left, rectF16.top, f10, f11, pointF);
            D d30 = D.f10906a;
            PointF pointF2 = this.f40452s;
            if (pointF2 == null) {
                pointF2 = new PointF();
            }
            this.f40452s = pointF2;
            pointF2.x = rectF15.left;
            D d31 = D.f10906a;
            pointF2.y = rectF15.bottom;
            D d32 = D.f10906a;
            float f13 = rectF15.left;
            float f14 = rectF15.bottom;
            float f15 = 2;
            i(f13, f14 - (fK8 * f15), (f15 * fK7) + f13, f14, rectF16.left, rectF16.bottom, f13, f14, pointF2);
            D d33 = D.f10906a;
            PointF pointF3 = this.f40455v;
            if (pointF3 == null) {
                pointF3 = new PointF();
            }
            this.f40455v = pointF3;
            pointF3.x = rectF15.right;
            D d34 = D.f10906a;
            pointF3.y = rectF15.top;
            D d35 = D.f10906a;
            float f16 = rectF15.right;
            float f17 = 2;
            float f18 = rectF15.top;
            i(f16 - (fK3 * f17), f18, f16, (f17 * fK4) + f18, rectF16.right, rectF16.top, f16, f18, pointF3);
            D d36 = D.f10906a;
            PointF pointF4 = this.f40453t;
            if (pointF4 == null) {
                pointF4 = new PointF();
            }
            this.f40453t = pointF4;
            pointF4.x = rectF15.right;
            D d37 = D.f10906a;
            pointF4.y = rectF15.bottom;
            D d38 = D.f10906a;
            float f19 = rectF15.right;
            float f20 = 2;
            float f21 = rectF15.bottom;
            i(f19 - (fK5 * f20), f21 - (f20 * fK6), f19, f21, rectF16.right, rectF16.bottom, f19, f21, pointF4);
            D d39 = D.f10906a;
        }
    }

    private final void u() {
        f fVarH = h();
        if (fVarH != null) {
            this.f40445l.setPathEffect(h() != null ? l(fVarH, j()) : null);
        }
    }

    private final void v(int i10) {
        f fVarH = h();
        if (fVarH != null) {
            this.f40445l.setPathEffect(h() != null ? l(fVarH, i10) : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        h hVarC;
        n.g(canvas, "canvas");
        u();
        Integer[] numArr = this.f40439f;
        if (numArr == null || (hVarC = p260s6.b.c(numArr, getLayoutDirection(), this.f40434a)) == null) {
            hVarC = this.f40440g;
        }
        this.f40440g = hVarC;
        e eVar = this.f40436c;
        if (eVar == null || !eVar.c()) {
            d(canvas);
        } else {
            e(canvas);
        }
    }

    public final int g(o oVar) {
        Integer num;
        n.g(oVar, "position");
        Integer[] numArr = this.f40439f;
        if (numArr == null || (num = numArr[oVar.ordinal()]) == null) {
            return -16777216;
        }
        return num.intValue();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (Pa.a.h(Color.alpha(n(this.f40440g.b(), this.f40442i)), Color.alpha(n(this.f40440g.d(), this.f40442i)), Color.alpha(n(this.f40440g.c(), this.f40442i)), Color.alpha(n(this.f40440g.a(), this.f40442i))) == 0) {
            return -2;
        }
        return Pa.a.i(Color.alpha(n(this.f40440g.b(), this.f40442i)), Color.alpha(n(this.f40440g.d(), this.f40442i)), Color.alpha(n(this.f40440g.c(), this.f40442i)), Color.alpha(n(this.f40440g.a(), this.f40442i))) == 255 ? -1 : -3;
    }

    public final f h() {
        return (f) this.f40438e.a(this, f40433z[0]);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f40446m = true;
        super.invalidateSelf();
    }

    public final void o(o oVar, Integer num) {
        n.g(oVar, "position");
        Integer[] numArrB = this.f40439f;
        if (numArrB == null) {
            numArrB = p260s6.b.b(null, 1, null);
        }
        this.f40439f = numArrB;
        if (numArrB != null) {
            numArrB[oVar.ordinal()] = num;
        }
        this.f40446m = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        n.g(rect, "bounds");
        super.onBoundsChange(rect);
        this.f40446m = true;
    }

    public final void p(c cVar) {
        this.f40437d = cVar;
    }

    public final void q(e eVar) {
        this.f40436c = eVar;
    }

    public final void r(f fVar) {
        this.f40438e.b(this, f40433z[0], fVar);
    }

    public final void s(int i10, float f10) {
        C2109k0 c2109k0 = this.f40435b;
        if (C2120q.b(c2109k0 != null ? Float.valueOf(c2109k0.b(i10)) : null, Float.valueOf(f10))) {
            return;
        }
        C2109k0 c2109k1 = this.f40435b;
        if (c2109k1 != null) {
            c2109k1.c(i10, f10);
        }
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) {
            this.f40446m = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f40442i = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
