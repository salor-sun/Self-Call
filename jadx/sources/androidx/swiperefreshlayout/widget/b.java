package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import p073f1.g;

/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Interpolator f25973w = new LinearInterpolator();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Interpolator f25974x = new p325x1.b();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int[] f25975y = {-16777216};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f25976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f25977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Resources f25978s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Animator f25979t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    float f25980u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f25981v;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f25982a;

        a(c cVar) {
            this.f25982a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f25982a);
            b.this.b(fFloatValue, this.f25982a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    class C0348b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f25984a;

        C0348b(c cVar) {
            this.f25984a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f25984a, true);
            this.f25984a.A();
            this.f25984a.l();
            b bVar = b.this;
            if (!bVar.f25981v) {
                bVar.f25980u += 1.0f;
                return;
            }
            bVar.f25981v = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f25984a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f25980u = 0.0f;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f25986a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f25987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f25988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f25989d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f25990e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f25991f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f25992g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f25993h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int[] f25994i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f25995j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f25996k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f25997l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f25998m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f25999n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Path f26000o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f26001p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f26002q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f26003r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f26004s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f26005t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f26006u;

        c() {
            Paint paint = new Paint();
            this.f25987b = paint;
            Paint paint2 = new Paint();
            this.f25988c = paint2;
            Paint paint3 = new Paint();
            this.f25989d = paint3;
            this.f25990e = 0.0f;
            this.f25991f = 0.0f;
            this.f25992g = 0.0f;
            this.f25993h = 5.0f;
            this.f26001p = 1.0f;
            this.f26005t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f25996k = this.f25990e;
            this.f25997l = this.f25991f;
            this.f25998m = this.f25992g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f25986a;
            float f10 = this.f26002q;
            float fMin = (this.f25993h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f26003r * this.f26001p) / 2.0f, this.f25993h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f25990e;
            float f12 = this.f25992g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f25991f + f12) * 360.0f) - f13;
            this.f25987b.setColor(this.f26006u);
            this.f25987b.setAlpha(this.f26005t);
            float f15 = this.f25993h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f25989d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f25987b);
            b(canvas, f13, f14, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f25999n) {
                Path path = this.f26000o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f26000o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f26003r * this.f26001p) / 2.0f;
                this.f26000o.moveTo(0.0f, 0.0f);
                this.f26000o.lineTo(this.f26003r * this.f26001p, 0.0f);
                Path path3 = this.f26000o;
                float f13 = this.f26003r;
                float f14 = this.f26001p;
                path3.lineTo((f13 * f14) / 2.0f, this.f26004s * f14);
                this.f26000o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f25993h / 2.0f));
                this.f26000o.close();
                this.f25988c.setColor(this.f26006u);
                this.f25988c.setAlpha(this.f26005t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f26000o, this.f25988c);
                canvas.restore();
            }
        }

        int c() {
            return this.f26005t;
        }

        float d() {
            return this.f25991f;
        }

        int e() {
            return this.f25994i[f()];
        }

        int f() {
            return (this.f25995j + 1) % this.f25994i.length;
        }

        float g() {
            return this.f25990e;
        }

        int h() {
            return this.f25994i[this.f25995j];
        }

        float i() {
            return this.f25997l;
        }

        float j() {
            return this.f25998m;
        }

        float k() {
            return this.f25996k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f25996k = 0.0f;
            this.f25997l = 0.0f;
            this.f25998m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i10) {
            this.f26005t = i10;
        }

        void o(float f10, float f11) {
            this.f26003r = (int) f10;
            this.f26004s = (int) f11;
        }

        void p(float f10) {
            if (f10 != this.f26001p) {
                this.f26001p = f10;
            }
        }

        void q(float f10) {
            this.f26002q = f10;
        }

        void r(int i10) {
            this.f26006u = i10;
        }

        void s(ColorFilter colorFilter) {
            this.f25987b.setColorFilter(colorFilter);
        }

        void t(int i10) {
            this.f25995j = i10;
            this.f26006u = this.f25994i[i10];
        }

        void u(int[] iArr) {
            this.f25994i = iArr;
            t(0);
        }

        void v(float f10) {
            this.f25991f = f10;
        }

        void w(float f10) {
            this.f25992g = f10;
        }

        void x(boolean z10) {
            if (this.f25999n != z10) {
                this.f25999n = z10;
            }
        }

        void y(float f10) {
            this.f25990e = f10;
        }

        void z(float f10) {
            this.f25993h = f10;
            this.f25987b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f25978s = ((Context) g.g(context)).getResources();
        c cVar = new c();
        this.f25976q = cVar;
        cVar.u(f25975y);
        k(2.5f);
        m();
    }

    private void a(float f10, c cVar) {
        n(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) ((((i11 >> 24) & 255) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & 255) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & 255) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & 255) - i15))));
    }

    private void h(float f10) {
        this.f25977r = f10;
    }

    private void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f25976q;
        float f14 = this.f25978s.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void m() {
        c cVar = this.f25976q;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f25973w);
        valueAnimatorOfFloat.addListener(new C0348b(cVar));
        this.f25979t = valueAnimatorOfFloat;
    }

    void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f25981v) {
            a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fJ = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (f25974x.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - f25974x.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f11 = fJ + (0.20999998f * f10);
            float f12 = (f10 + this.f25980u) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f11);
            h(f12);
        }
    }

    public void d(boolean z10) {
        this.f25976q.x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f25977r, bounds.exactCenterX(), bounds.exactCenterY());
        this.f25976q.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f25976q.p(f10);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f25976q.u(iArr);
        this.f25976q.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f25976q.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f25976q.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f25979t.isRunning();
    }

    public void j(float f10, float f11) {
        this.f25976q.y(f10);
        this.f25976q.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f25976q.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        if (i10 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.r(c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f25976q.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f25976q.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f25979t.cancel();
        this.f25976q.A();
        if (this.f25976q.d() != this.f25976q.g()) {
            this.f25981v = true;
            this.f25979t.setDuration(666L);
            this.f25979t.start();
        } else {
            this.f25976q.t(0);
            this.f25976q.m();
            this.f25979t.setDuration(1332L);
            this.f25979t.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f25979t.cancel();
        h(0.0f);
        this.f25976q.x(false);
        this.f25976q.t(0);
        this.f25976q.m();
        invalidateSelf();
    }
}
