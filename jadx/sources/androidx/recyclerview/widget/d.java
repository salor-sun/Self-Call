package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: loaded from: classes.dex */
class d extends RecyclerView.o implements RecyclerView.s {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f25864D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f25865E = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f25866A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Runnable f25867B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RecyclerView.t f25868C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f25871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f25872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f25873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f25874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f25875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f25876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f25877i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f25878j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f25879k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f25880l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f25881m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f25882n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f25883o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f25884p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f25887s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f25894z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25885q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f25886r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f25888t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f25889u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f25890v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f25891w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f25892x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f25893y = new int[2];

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(500);
        }
    }

    class b extends RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            d.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f25897a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f25897a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f25897a) {
                this.f25897a = false;
                return;
            }
            if (((Float) d.this.f25894z.getAnimatedValue()).floatValue() == 0.0f) {
                d dVar = d.this;
                dVar.f25866A = 0;
                dVar.y(0);
            } else {
                d dVar2 = d.this;
                dVar2.f25866A = 2;
                dVar2.v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$d, reason: collision with other inner class name */
    private class C0346d implements ValueAnimator.AnimatorUpdateListener {
        C0346d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            d.this.f25871c.setAlpha(iFloatValue);
            d.this.f25872d.setAlpha(iFloatValue);
            d.this.v();
        }
    }

    d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f25894z = valueAnimatorOfFloat;
        this.f25866A = 0;
        this.f25867B = new a();
        this.f25868C = new b();
        this.f25871c = stateListDrawable;
        this.f25872d = drawable;
        this.f25875g = stateListDrawable2;
        this.f25876h = drawable2;
        this.f25873e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f25874f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f25877i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f25878j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f25869a = i11;
        this.f25870b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new C0346d());
        j(recyclerView);
    }

    private void C(float f10) {
        int[] iArrP = p();
        float fMax = Math.max(iArrP[0], Math.min(iArrP[1], f10));
        if (Math.abs(this.f25880l - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f25881m, fMax, iArrP, this.f25887s.computeVerticalScrollRange(), this.f25887s.computeVerticalScrollOffset(), this.f25886r);
        if (iX != 0) {
            this.f25887s.scrollBy(0, iX);
        }
        this.f25881m = fMax;
    }

    private void k() {
        this.f25887s.removeCallbacks(this.f25867B);
    }

    private void l() {
        this.f25887s.c1(this);
        this.f25887s.d1(this);
        this.f25887s.e1(this.f25868C);
        k();
    }

    private void m(Canvas canvas) {
        int i10 = this.f25886r;
        int i11 = this.f25877i;
        int i12 = i10 - i11;
        int i13 = this.f25883o;
        int i14 = this.f25882n;
        int i15 = i13 - (i14 / 2);
        this.f25875g.setBounds(0, 0, i14, i11);
        this.f25876h.setBounds(0, 0, this.f25885q, this.f25878j);
        canvas.translate(0.0f, i12);
        this.f25876h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f25875g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    private void n(Canvas canvas) {
        int i10 = this.f25885q;
        int i11 = this.f25873e;
        int i12 = i10 - i11;
        int i13 = this.f25880l;
        int i14 = this.f25879k;
        int i15 = i13 - (i14 / 2);
        this.f25871c.setBounds(0, 0, i11, i14);
        this.f25872d.setBounds(0, 0, this.f25874f, this.f25886r);
        if (!s()) {
            canvas.translate(i12, 0.0f);
            this.f25872d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f25871c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f25872d.draw(canvas);
        canvas.translate(this.f25873e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f25871c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f25873e, -i15);
    }

    private int[] o() {
        int[] iArr = this.f25893y;
        int i10 = this.f25870b;
        iArr[0] = i10;
        iArr[1] = this.f25885q - i10;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f25892x;
        int i10 = this.f25870b;
        iArr[0] = i10;
        iArr[1] = this.f25886r - i10;
        return iArr;
    }

    private void r(float f10) {
        int[] iArrO = o();
        float fMax = Math.max(iArrO[0], Math.min(iArrO[1], f10));
        if (Math.abs(this.f25883o - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f25884p, fMax, iArrO, this.f25887s.computeHorizontalScrollRange(), this.f25887s.computeHorizontalScrollOffset(), this.f25885q);
        if (iX != 0) {
            this.f25887s.scrollBy(iX, 0);
        }
        this.f25884p = fMax;
    }

    private boolean s() {
        return AbstractC1735a0.z(this.f25887s) == 1;
    }

    private void w(int i10) {
        k();
        this.f25887s.postDelayed(this.f25867B, i10);
    }

    private int x(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void z() {
        this.f25887s.h(this);
        this.f25887s.j(this);
        this.f25887s.k(this.f25868C);
    }

    public void A() {
        int i10 = this.f25866A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f25894z.cancel();
            }
        }
        this.f25866A = 1;
        ValueAnimator valueAnimator = this.f25894z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f25894z.setDuration(500L);
        this.f25894z.setStartDelay(0L);
        this.f25894z.start();
    }

    void B(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f25887s.computeVerticalScrollRange();
        int i12 = this.f25886r;
        this.f25888t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f25869a;
        int iComputeHorizontalScrollRange = this.f25887s.computeHorizontalScrollRange();
        int i13 = this.f25885q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f25869a;
        this.f25889u = z10;
        boolean z11 = this.f25888t;
        if (!z11 && !z10) {
            if (this.f25890v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f25880l = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f25879k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f25889u) {
            float f11 = i13;
            this.f25883o = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f25882n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f25890v;
        if (i14 == 0 || i14 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f25890v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (zU || zT) {
                if (zT) {
                    this.f25891w = 1;
                    this.f25884p = (int) motionEvent.getX();
                } else if (zU) {
                    this.f25891w = 2;
                    this.f25881m = (int) motionEvent.getY();
                }
                y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f25890v == 2) {
            this.f25881m = 0.0f;
            this.f25884p = 0.0f;
            y(1);
            this.f25891w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f25890v == 2) {
            A();
            if (this.f25891w == 1) {
                r(motionEvent.getX());
            }
            if (this.f25891w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f25890v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zU = u(motionEvent.getX(), motionEvent.getY());
        boolean zT = t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zU && !zT)) {
            return false;
        }
        if (zT) {
            this.f25891w = 1;
            this.f25884p = (int) motionEvent.getX();
        } else if (zU) {
            this.f25891w = 2;
            this.f25881m = (int) motionEvent.getY();
        }
        y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void c(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.A a10) {
        if (this.f25885q != this.f25887s.getWidth() || this.f25886r != this.f25887s.getHeight()) {
            this.f25885q = this.f25887s.getWidth();
            this.f25886r = this.f25887s.getHeight();
            y(0);
        } else if (this.f25866A != 0) {
            if (this.f25888t) {
                n(canvas);
            }
            if (this.f25889u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f25887s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f25887s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i10) {
        int i11 = this.f25866A;
        if (i11 == 1) {
            this.f25894z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.f25866A = 3;
        ValueAnimator valueAnimator = this.f25894z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f25894z.setDuration(i10);
        this.f25894z.start();
    }

    boolean t(float f10, float f11) {
        if (f11 < this.f25886r - this.f25877i) {
            return false;
        }
        int i10 = this.f25883o;
        int i11 = this.f25882n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    boolean u(float f10, float f11) {
        if (s()) {
            if (f10 > this.f25873e) {
                return false;
            }
        } else if (f10 < this.f25885q - this.f25873e) {
            return false;
        }
        int i10 = this.f25880l;
        int i11 = this.f25879k;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    void v() {
        this.f25887s.invalidate();
    }

    void y(int i10) {
        if (i10 == 2 && this.f25890v != 2) {
            this.f25871c.setState(f25864D);
            k();
        }
        if (i10 == 0) {
            v();
        } else {
            A();
        }
        if (this.f25890v == 2 && i10 != 2) {
            this.f25871c.setState(f25865E);
            w(1200);
        } else if (i10 == 1) {
            w(1500);
        }
        this.f25890v = i10;
    }
}
