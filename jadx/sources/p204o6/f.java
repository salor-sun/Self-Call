package p204o6;

import Na.AbstractC1199u;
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
import java.util.ArrayList;
import p026bb.n;
import p055db.a;
import p111hb.g;
import p260s6.c;
import p260s6.e;
import p260s6.k;
import p260s6.l;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f40503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f40505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f40506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f40507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f40508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f40509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f40510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f40511i;

    public f(Context context, int i10, float f10, float f11, float f12, float f13, c cVar, e eVar) {
        n.g(context, "context");
        this.f40503a = context;
        this.f40504b = i10;
        this.f40505c = f10;
        this.f40506d = f11;
        this.f40507e = f12;
        this.f40508f = f13;
        this.f40509g = cVar;
        this.f40510h = eVar;
        Paint paint = new Paint();
        paint.setColor(i10);
        float fX = C2118p.f30205a.x(f12 * 0.5f);
        if (fX > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(fX, BlurMaskFilter.Blur.NORMAL));
        }
        this.f40511i = paint;
    }

    private final RectF a() {
        RectF rectFA;
        c cVar = this.f40509g;
        if (cVar == null || (rectFA = cVar.a(getLayoutDirection(), this.f40503a)) == null) {
            return null;
        }
        J j10 = J.f29976a;
        return new RectF(j10.b(rectFA.left), j10.b(rectFA.top), j10.b(rectFA.right), j10.b(rectFA.bottom));
    }

    private final k b() {
        k kVarD;
        e eVar = this.f40510h;
        if (eVar != null) {
            int layoutDirection = getLayoutDirection();
            Context context = this.f40503a;
            J j10 = J.f29976a;
            kVarD = eVar.d(layoutDirection, context, j10.e(getBounds().width()), j10.e(getBounds().height()));
        } else {
            kVarD = null;
        }
        if (kVarD == null || !kVarD.e()) {
            return null;
        }
        J j11 = J.f29976a;
        return new k(new l(j11.b(kVarD.c().a()), j11.b(kVarD.c().b())), new l(j11.b(kVarD.d().a()), j11.b(kVarD.d().b())), new l(j11.b(kVarD.a().a()), j11.b(kVarD.a().b())), new l(j11.b(kVarD.b().a()), j11.b(kVarD.b().b())));
    }

    private final float c(float f10, Float f11) {
        return g.d(f10 - (f11 != null ? f11.floatValue() : 0.0f), 0.0f);
    }

    public final void d(c cVar) {
        this.f40509g = cVar;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        n.g(canvas, "canvas");
        k kVarB = b();
        RectF rectFA = a();
        RectF rectF = new RectF(getBounds().left + (rectFA != null ? rectFA.left : 0.0f), getBounds().top + (rectFA != null ? rectFA.top : 0.0f), getBounds().right - (rectFA != null ? rectFA.right : 0.0f), getBounds().bottom - (rectFA != null ? rectFA.bottom : 0.0f));
        float[] fArr = kVarB != null ? new float[]{c(kVarB.c().a(), rectFA != null ? Float.valueOf(rectFA.left) : null), c(kVarB.c().b(), rectFA != null ? Float.valueOf(rectFA.top) : null), c(kVarB.d().a(), rectFA != null ? Float.valueOf(rectFA.right) : null), c(kVarB.d().b(), rectFA != null ? Float.valueOf(rectFA.top) : null), c(kVarB.b().a(), rectFA != null ? Float.valueOf(rectFA.right) : null), c(kVarB.b().b(), rectFA != null ? Float.valueOf(rectFA.bottom) : null), c(kVarB.a().a(), rectFA != null ? Float.valueOf(rectFA.left) : null), c(kVarB.a().b(), rectFA != null ? Float.valueOf(rectFA.bottom) : null)} : null;
        J j10 = J.f29976a;
        float fB = j10.b(this.f40505c);
        float fB2 = j10.b(this.f40506d);
        float fB3 = j10.b(this.f40508f);
        RectF rectF2 = new RectF(rectF);
        if (2 * fB3 > rectF.width()) {
            rectF2.setEmpty();
        } else {
            rectF2.inset(fB3, fB3);
        }
        rectF2.offset(fB, fB2);
        float fX = C2118p.f30205a.x(this.f40507e);
        RectF rectF3 = new RectF(rectF2);
        rectF3.set(rectF);
        float f10 = -fX;
        rectF3.inset(f10, f10);
        rectF3.union(new RectF(rectF2));
        int iSave = canvas.save();
        if (fArr != null) {
            Path path = new Path();
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(path);
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f11 : fArr) {
                arrayList.add(Float.valueOf(c.a(f11, -fB3)));
            }
            canvas2 = canvas;
            canvas2.drawDoubleRoundRect(rectF3, g.f40512a, rectF2, AbstractC1199u.S0(arrayList), this.f40511i);
        } else {
            canvas2 = canvas;
            canvas2.clipRect(rectF);
            canvas2.drawDoubleRoundRect(rectF3, g.f40512a, rectF2, g.f40512a, this.f40511i);
        }
        canvas2.restoreToCount(iSave);
    }

    public final void e(e eVar) {
        this.f40510h = eVar;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f40511i.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f40511i.setAlpha(a.c((i10 / 255.0f) * (Color.alpha(this.f40504b) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f40511i.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
