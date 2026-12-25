package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.AbstractC1735a0;
import com.google.android.material.internal.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f33018A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final float f33019B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Paint f33020C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final RectF f33021D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final int f33022E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f33023F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f33024G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private b f33025H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private double f33026I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f33027J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f33028K;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f33029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final TimeInterpolator f33030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ValueAnimator f33031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f33032t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f33033u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f33034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f33035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f33036x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f33037y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List f33038z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface b {
        void a(float f10, boolean z10);
    }

    public interface c {
        void f(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1294G);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.r(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f10, float f11) {
        this.f33028K = N7.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) i(2)) + p.c(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i10 = i(this.f33028K);
        float f10 = width;
        float f11 = i10;
        float fCos = (((float) Math.cos(this.f33026I)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f33026I))) + f12;
        this.f33020C.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f33018A, this.f33020C);
        double dSin = Math.sin(this.f33026I);
        double dCos = Math.cos(this.f33026I);
        double d10 = i10 - this.f33018A;
        this.f33020C.setStrokeWidth(this.f33022E);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f33020C);
        canvas.drawCircle(f10, f12, this.f33019B, this.f33020C);
    }

    private int g(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    private int i(int i10) {
        return i10 == 2 ? Math.round(this.f33027J * 0.66f) : this.f33027J;
    }

    private Pair k(float f10) {
        float fH = h();
        if (Math.abs(fH - f10) > 180.0f) {
            if (fH > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fH < 180.0f && f10 > 180.0f) {
                fH += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fH), Float.valueOf(f10));
    }

    private boolean l(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float fG = g(f10, f11);
        boolean z13 = false;
        boolean z14 = h() != fG;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f33032t) {
            z13 = true;
        }
        q(fG, z13);
        return true;
    }

    private void r(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f33023F = f11;
        this.f33026I = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fI = i(this.f33028K);
        float fCos = width + (((float) Math.cos(this.f33026I)) * fI);
        float fSin = height + (fI * ((float) Math.sin(this.f33026I)));
        RectF rectF = this.f33021D;
        int i10 = this.f33018A;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator it = this.f33038z.iterator();
        while (it.hasNext()) {
            ((c) it.next()).f(f11, z10);
        }
        invalidate();
    }

    public void b(c cVar) {
        this.f33038z.add(cVar);
    }

    int e() {
        return this.f33028K;
    }

    public RectF f() {
        return this.f33021D;
    }

    public float h() {
        return this.f33023F;
    }

    public int j() {
        return this.f33018A;
    }

    public void m(boolean z10) {
        this.f33032t = z10;
    }

    public void n(int i10) {
        this.f33027J = i10;
        invalidate();
    }

    void o(int i10) {
        this.f33028K = i10;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f33031s.isRunning()) {
            return;
        }
        p(h());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        b bVar;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f33033u = x10;
            this.f33034v = y10;
            this.f33035w = true;
            this.f33024G = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f33033u);
            int i11 = (int) (y10 - this.f33034v);
            this.f33035w = (i10 * i10) + (i11 * i11) > this.f33036x;
            z11 = this.f33024G;
            boolean z13 = actionMasked == 1;
            if (this.f33037y) {
                c(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        boolean zL = this.f33024G | l(x10, y10, z11, z10, z12);
        this.f33024G = zL;
        if (zL && z12 && (bVar = this.f33025H) != null) {
            bVar.a(g(x10, y10), this.f33035w);
        }
        return true;
    }

    public void p(float f10) {
        q(f10, false);
    }

    public void q(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f33031s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            r(f10, false);
            return;
        }
        Pair pairK = k(f10);
        this.f33031s.setFloatValues(((Float) pairK.first).floatValue(), ((Float) pairK.second).floatValue());
        this.f33031s.setDuration(this.f33029q);
        this.f33031s.setInterpolator(this.f33030r);
        this.f33031s.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.a(this.f33054a, valueAnimator2);
            }
        });
        this.f33031s.addListener(new a());
        this.f33031s.start();
    }

    void s(boolean z10) {
        if (this.f33037y && !z10) {
            this.f33028K = 1;
        }
        this.f33037y = z10;
        invalidate();
    }

    public void t(b bVar) {
        this.f33025H = bVar;
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f33031s = new ValueAnimator();
        this.f33038z = new ArrayList();
        Paint paint = new Paint();
        this.f33020C = paint;
        this.f33021D = new RectF();
        this.f33028K = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B7.k.f1695L1, i10, B7.j.f1592x);
        this.f33029q = O7.d.f(context, B7.a.f1298K, 200);
        this.f33030r = O7.d.g(context, B7.a.f1305R, C7.a.f2534b);
        this.f33027J = typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f1713N1, 0);
        this.f33018A = typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f1722O1, 0);
        Resources resources = getResources();
        this.f33022E = resources.getDimensionPixelSize(B7.c.f1359D);
        this.f33019B = resources.getDimensionPixelSize(B7.c.f1357B);
        int color = typedArrayObtainStyledAttributes.getColor(B7.k.f1704M1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        p(0.0f);
        this.f33036x = ViewConfiguration.get(context).getScaledTouchSlop();
        AbstractC1735a0.v0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
