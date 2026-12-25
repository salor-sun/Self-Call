package p204o6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.J;
import p026bb.n;
import p260s6.e;
import p260s6.k;
import p260s6.l;
import p260s6.p;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f40513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f40514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f40515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f40516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p f40517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f40519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f40520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k f40521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RectF f40522j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f40523k;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40524a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.DASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40524a = iArr;
        }
    }

    public h(Context context, e eVar, int i10, float f10, p pVar, float f11) {
        n.g(context, "context");
        n.g(pVar, "outlineStyle");
        this.f40513a = context;
        this.f40514b = eVar;
        this.f40515c = 0.8f;
        this.f40516d = f10;
        this.f40517e = pVar;
        this.f40518f = i10;
        this.f40519g = f11;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i10);
        paint.setStrokeWidth(f11);
        paint.setPathEffect(d(pVar, f11));
        this.f40520h = paint;
        this.f40522j = new RectF();
        this.f40523k = new Path();
    }

    private final float a(float f10, float f11, float f12) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        return f10 + (f11 * 0.5f) + f12;
    }

    private final void b(Canvas canvas) {
        this.f40523k.addRect(this.f40522j, Path.Direction.CW);
        canvas.drawPath(this.f40523k, this.f40520h);
    }

    private final void c(Canvas canvas) {
        l lVar;
        l lVar2;
        l lVar3;
        l lVar4;
        l lVarB;
        l lVarA;
        l lVarD;
        l lVarC;
        k kVar = this.f40521i;
        if (kVar == null || (lVarC = kVar.c()) == null || (lVar = lVarC.c()) == null) {
            lVar = new l(0.0f, 0.0f);
        }
        k kVar2 = this.f40521i;
        if (kVar2 == null || (lVarD = kVar2.d()) == null || (lVar2 = lVarD.c()) == null) {
            lVar2 = new l(0.0f, 0.0f);
        }
        k kVar3 = this.f40521i;
        if (kVar3 == null || (lVarA = kVar3.a()) == null || (lVar3 = lVarA.c()) == null) {
            lVar3 = new l(0.0f, 0.0f);
        }
        k kVar4 = this.f40521i;
        if (kVar4 == null || (lVarB = kVar4.b()) == null || (lVar4 = lVarB.c()) == null) {
            lVar4 = new l(0.0f, 0.0f);
        }
        this.f40523k.addRoundRect(this.f40522j, new float[]{a(lVar.a(), this.f40519g, this.f40516d), a(lVar.b(), this.f40519g, this.f40516d), a(lVar2.a(), this.f40519g, this.f40516d), a(lVar2.b(), this.f40519g, this.f40516d), a(lVar4.a(), this.f40519g, this.f40516d), a(lVar4.b(), this.f40519g, this.f40516d), a(lVar3.a(), this.f40519g, this.f40516d), a(lVar3.b(), this.f40519g, this.f40516d)}, Path.Direction.CW);
        canvas.drawPath(this.f40523k, this.f40520h);
    }

    private final PathEffect d(p pVar, float f10) {
        int i10 = a.f40524a[pVar.ordinal()];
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

    private final void j() {
        this.f40522j.set(getBounds());
        RectF rectF = this.f40522j;
        float f10 = rectF.top;
        float f11 = this.f40519g;
        float f12 = this.f40516d;
        float f13 = this.f40515c;
        rectF.top = f10 - (((f11 * 0.5f) + f12) - f13);
        rectF.bottom += ((f11 * 0.5f) + f12) - f13;
        rectF.left -= ((f11 * 0.5f) + f12) - f13;
        rectF.right += ((f11 * 0.5f) + f12) - f13;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        k kVarD;
        n.g(canvas, "canvas");
        if (this.f40519g == 0.0f) {
            return;
        }
        this.f40523k.reset();
        e eVar = this.f40514b;
        if (eVar != null) {
            int layoutDirection = getLayoutDirection();
            Context context = this.f40513a;
            J j10 = J.f29976a;
            kVarD = eVar.d(layoutDirection, context, j10.f(getBounds().width()), j10.f(getBounds().height()));
        } else {
            kVarD = null;
        }
        this.f40521i = kVarD;
        j();
        k kVar = this.f40521i;
        if (kVar == null || kVar == null || !kVar.e()) {
            b(canvas);
        } else {
            c(canvas);
        }
    }

    public final void e(e eVar) {
        this.f40514b = eVar;
    }

    public final void f(int i10) {
        if (i10 != this.f40518f) {
            this.f40518f = i10;
            this.f40520h.setColor(i10);
            invalidateSelf();
        }
    }

    public final void g(float f10) {
        if (f10 == this.f40516d) {
            return;
        }
        this.f40516d = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f40520h.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    public final void h(p pVar) {
        n.g(pVar, "value");
        if (pVar != this.f40517e) {
            this.f40517e = pVar;
            this.f40520h.setPathEffect(d(pVar, this.f40519g));
            invalidateSelf();
        }
    }

    public final void i(float f10) {
        if (f10 == this.f40519g) {
            return;
        }
        this.f40519g = f10;
        this.f40520h.setStrokeWidth(f10);
        this.f40520h.setPathEffect(d(this.f40517e, f10));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f40520h.setAlpha(p055db.a.c((i10 / 255.0f) * (Color.alpha(this.f40518f) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f40520h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
