package p204o6;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.C2118p;
import com.facebook.react.uimanager.J;
import p026bb.n;
import p055db.a;
import p260s6.e;
import p260s6.k;
import p260s6.l;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f40525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f40527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f40528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f40529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f40530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f40531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f40532h;

    public i(Context context, int i10, float f10, float f11, float f12, float f13, e eVar) {
        n.g(context, "context");
        this.f40525a = context;
        this.f40526b = i10;
        this.f40527c = f10;
        this.f40528d = f11;
        this.f40529e = f12;
        this.f40530f = f13;
        this.f40531g = eVar;
        Paint paint = new Paint();
        paint.setColor(i10);
        float fX = C2118p.f30205a.x(f12 * 0.5f);
        if (fX > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(fX, BlurMaskFilter.Blur.NORMAL));
        }
        this.f40532h = paint;
    }

    private final void a(Canvas canvas, RectF rectF) {
        canvas.clipOutRect(getBounds());
        canvas.drawRect(rectF, this.f40532h);
    }

    private final void b(Canvas canvas, RectF rectF, float f10, k kVar) {
        RectF rectF2 = new RectF(getBounds());
        rectF2.inset(0.4f, 0.4f);
        Path path = new Path();
        float[] fArr = {kVar.c().a(), kVar.c().b(), kVar.d().a(), kVar.d().b(), kVar.b().a(), kVar.b().b(), kVar.a().a(), kVar.a().b()};
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF2, fArr, direction);
        canvas.clipOutPath(path);
        Path path2 = new Path();
        path2.addRoundRect(rectF, new float[]{c.a(kVar.c().a(), f10), c.a(kVar.c().b(), f10), c.a(kVar.d().a(), f10), c.a(kVar.d().b(), f10), c.a(kVar.b().a(), f10), c.a(kVar.b().b(), f10), c.a(kVar.a().a(), f10), c.a(kVar.a().b(), f10)}, direction);
        canvas.drawPath(path2, this.f40532h);
    }

    public final void c(e eVar) {
        this.f40531g = eVar;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        k kVarD;
        n.g(canvas, "canvas");
        J j10 = J.f29976a;
        float fE = j10.e(getBounds().width());
        float fE2 = j10.e(getBounds().height());
        e eVar = this.f40531g;
        k kVar = (eVar == null || (kVarD = eVar.d(getLayoutDirection(), this.f40525a, fE, fE2)) == null) ? null : new k(new l(j10.b(kVarD.c().a()), j10.b(kVarD.c().b())), new l(j10.b(kVarD.d().a()), j10.b(kVarD.d().b())), new l(j10.b(kVarD.a().a()), j10.b(kVarD.a().b())), new l(j10.b(kVarD.b().a()), j10.b(kVarD.b().b())));
        float fB = j10.b(this.f40530f);
        RectF rectF = new RectF(getBounds());
        float f10 = -fB;
        rectF.inset(f10, f10);
        rectF.offset(j10.b(this.f40527c), j10.b(this.f40528d));
        int iSave = canvas.save();
        if (kVar == null || !kVar.e()) {
            a(canvas, rectF);
        } else {
            b(canvas, rectF, fB, kVar);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f40532h.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f40532h.setAlpha(a.c((i10 / 255.0f) * (Color.alpha(this.f40526b) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f40532h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
