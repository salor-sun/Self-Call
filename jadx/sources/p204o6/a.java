package p204o6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.J;
import java.util.List;
import p026bb.n;
import p260s6.c;
import p260s6.e;
import p260s6.k;
import p260s6.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f40421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f40422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f40423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f40424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f40425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f40426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f40427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RectF f40429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Path f40430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f40431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Paint f40432l;

    public a(Context context, e eVar, c cVar) {
        n.g(context, "context");
        this.f40421a = context;
        this.f40422b = eVar;
        this.f40423c = cVar;
        this.f40424d = 0.8f;
        this.f40427g = true;
        this.f40429i = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f40428h);
        this.f40432l = paint;
    }

    private final RectF a() {
        float fB;
        float fB2;
        float fB3;
        c cVar = this.f40423c;
        RectF rectFA = cVar != null ? cVar.a(getLayoutDirection(), this.f40421a) : null;
        float fB4 = 0.0f;
        if (rectFA != null) {
            fB = J.f29976a.b(rectFA.left);
        } else {
            fB = 0.0f;
        }
        if (rectFA != null) {
            fB2 = J.f29976a.b(rectFA.top);
        } else {
            fB2 = 0.0f;
        }
        if (rectFA != null) {
            fB3 = J.f29976a.b(rectFA.right);
        } else {
            fB3 = 0.0f;
        }
        if (rectFA != null) {
            fB4 = J.f29976a.b(rectFA.bottom);
        }
        return new RectF(fB, fB2, fB3, fB4);
    }

    private final Shader c() {
        List<p260s6.a> list = this.f40431k;
        Shader composeShader = null;
        if (list != null) {
            for (p260s6.a aVar : list) {
                Rect bounds = getBounds();
                n.f(bounds, "getBounds(...)");
                Shader shaderA = aVar.a(bounds);
                composeShader = composeShader == null ? shaderA : new ComposeShader(shaderA, composeShader, PorterDuff.Mode.SRC_OVER);
            }
        }
        return composeShader;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    private final void h() {
        k kVarD;
        boolean z10;
        Path path;
        l lVarA;
        l lVarA2;
        l lVarB;
        l lVarB2;
        l lVarD;
        l lVarD2;
        l lVarC;
        l lVarC2;
        e eVar;
        k kVar;
        if (this.f40427g) {
            this.f40427g = false;
            this.f40429i.set(getBounds());
            this.f40425e = a();
            e eVar2 = this.f40422b;
            if (eVar2 != null) {
                int layoutDirection = getLayoutDirection();
                Context context = this.f40421a;
                J j10 = J.f29976a;
                kVarD = eVar2.d(layoutDirection, context, j10.f(getBounds().width()), j10.f(getBounds().height()));
            } else {
                kVarD = null;
            }
            this.f40426f = kVarD;
            RectF rectF = this.f40425e;
            float fB = 0.0f;
            if (n.a(rectF != null ? Float.valueOf(rectF.left) : null, 0.0f)) {
                RectF rectF2 = this.f40425e;
                if (n.a(rectF2 != null ? Float.valueOf(rectF2.top) : null, 0.0f)) {
                    RectF rectF3 = this.f40425e;
                    if (n.a(rectF3 != null ? Float.valueOf(rectF3.right) : null, 0.0f)) {
                        RectF rectF4 = this.f40425e;
                        if (n.a(rectF4 != null ? Float.valueOf(rectF4.bottom) : null, 0.0f)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            k kVar2 = this.f40426f;
            if (kVar2 != null && kVar2.e() && (kVar = this.f40426f) != null && !kVar.f()) {
                Path path2 = this.f40430j;
                if (path2 == null) {
                    path2 = new Path();
                }
                this.f40430j = path2;
                path2.reset();
            }
            if (z10 && (eVar = this.f40422b) != null && eVar.c()) {
                RectF rectF5 = this.f40429i;
                float f10 = rectF5.left;
                float f11 = this.f40424d;
                rectF5.left = f10 + f11;
                rectF5.top += f11;
                rectF5.right -= f11;
                rectF5.bottom -= f11;
            }
            e eVar3 = this.f40422b;
            if (eVar3 == null || !eVar3.c()) {
                return;
            }
            k kVar3 = this.f40426f;
            if ((kVar3 == null || !kVar3.f()) && (path = this.f40430j) != null) {
                RectF rectF6 = this.f40429i;
                k kVar4 = this.f40426f;
                float fB2 = (kVar4 == null || (lVarC2 = kVar4.c()) == null) ? 0.0f : J.f29976a.b(lVarC2.a());
                k kVar5 = this.f40426f;
                float fB3 = (kVar5 == null || (lVarC = kVar5.c()) == null) ? 0.0f : J.f29976a.b(lVarC.b());
                k kVar6 = this.f40426f;
                float fB4 = (kVar6 == null || (lVarD2 = kVar6.d()) == null) ? 0.0f : J.f29976a.b(lVarD2.a());
                k kVar7 = this.f40426f;
                float fB5 = (kVar7 == null || (lVarD = kVar7.d()) == null) ? 0.0f : J.f29976a.b(lVarD.b());
                k kVar8 = this.f40426f;
                float fB6 = (kVar8 == null || (lVarB2 = kVar8.b()) == null) ? 0.0f : J.f29976a.b(lVarB2.a());
                k kVar9 = this.f40426f;
                float fB7 = (kVar9 == null || (lVarB = kVar9.b()) == null) ? 0.0f : J.f29976a.b(lVarB.b());
                k kVar10 = this.f40426f;
                float fB8 = (kVar10 == null || (lVarA2 = kVar10.a()) == null) ? 0.0f : J.f29976a.b(lVarA2.a());
                k kVar11 = this.f40426f;
                if (kVar11 != null && (lVarA = kVar11.a()) != null) {
                    fB = J.f29976a.b(lVarA.b());
                }
                path.addRoundRect(rectF6, new float[]{fB2, fB3, fB4, fB5, fB6, fB7, fB8, fB}, Path.Direction.CW);
            }
        }
    }

    public final int b() {
        return this.f40428h;
    }

    public final void d(int i10) {
        if (this.f40428h != i10) {
            this.f40428h = i10;
            this.f40432l.setColor(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        e eVar;
        l lVarC;
        l lVarC2;
        e eVar2;
        l lVarC3;
        l lVarC4;
        n.g(canvas, "canvas");
        h();
        canvas.save();
        float fB = 0.0f;
        if (this.f40432l.getAlpha() != 0) {
            k kVar = this.f40426f;
            if (kVar == null || !kVar.f() || (eVar2 = this.f40422b) == null || !eVar2.c()) {
                e eVar3 = this.f40422b;
                if (eVar3 == null || !eVar3.c()) {
                    canvas.drawRect(this.f40429i, this.f40432l);
                } else {
                    Path path = this.f40430j;
                    if (path == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.drawPath(path, this.f40432l);
                }
            } else {
                RectF rectF = this.f40429i;
                k kVar2 = this.f40426f;
                float fB2 = (kVar2 == null || (lVarC4 = kVar2.c()) == null) ? 0.0f : J.f29976a.b(lVarC4.a());
                k kVar3 = this.f40426f;
                canvas.drawRoundRect(rectF, fB2, (kVar3 == null || (lVarC3 = kVar3.c()) == null) ? 0.0f : J.f29976a.b(lVarC3.b()), this.f40432l);
            }
        }
        this.f40432l.setAlpha(255);
        List list = this.f40431k;
        if (list != null && list != null && (!list.isEmpty())) {
            this.f40432l.setShader(c());
            k kVar4 = this.f40426f;
            if (kVar4 == null || !kVar4.f() || (eVar = this.f40422b) == null || !eVar.c()) {
                e eVar4 = this.f40422b;
                if (eVar4 == null || !eVar4.c()) {
                    canvas.drawRect(this.f40429i, this.f40432l);
                } else {
                    Path path2 = this.f40430j;
                    if (path2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.drawPath(path2, this.f40432l);
                }
            } else {
                RectF rectF2 = this.f40429i;
                k kVar5 = this.f40426f;
                float fB3 = (kVar5 == null || (lVarC2 = kVar5.c()) == null) ? 0.0f : J.f29976a.b(lVarC2.a());
                k kVar6 = this.f40426f;
                if (kVar6 != null && (lVarC = kVar6.c()) != null) {
                    fB = J.f29976a.b(lVarC.b());
                }
                canvas.drawRoundRect(rectF2, fB3, fB, this.f40432l);
            }
            this.f40432l.setShader(null);
        }
        this.f40432l.setAlpha(Color.alpha(this.f40428h));
        canvas.restore();
    }

    public final void e(List list) {
        if (n.c(this.f40431k, list)) {
            return;
        }
        this.f40431k = list;
        invalidateSelf();
    }

    public final void f(c cVar) {
        this.f40423c = cVar;
    }

    public final void g(e eVar) {
        this.f40422b = eVar;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f40432l.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f40427g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        n.g(rect, "bounds");
        super.onBoundsChange(rect);
        this.f40427g = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f40432l.setAlpha(p055db.a.c((i10 / 255.0f) * (Color.alpha(this.f40428h) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
