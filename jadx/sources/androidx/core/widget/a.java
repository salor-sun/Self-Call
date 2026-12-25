package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final int f23565H = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f23567B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f23568C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    boolean f23569D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    boolean f23570E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f23571F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f23572G;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final View f23575s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Runnable f23576t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f23579w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f23580x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final C0323a f23573q = new C0323a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Interpolator f23574r = new AccelerateInterpolator();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float[] f23577u = {0.0f, 0.0f};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float[] f23578v = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float[] f23581y = {0.0f, 0.0f};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f23582z = {0.0f, 0.0f};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private float[] f23566A = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0323a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f23585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f23586d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f23592j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f23593k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f23587e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f23591i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f23588f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f23589g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f23590h = 0;

        C0323a() {
        }

        private float e(long j10) {
            long j11 = this.f23587e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f23591i;
            if (j12 < 0 || j10 < j12) {
                return a.e((j10 - j11) / this.f23583a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f23592j;
            return (1.0f - f10) + (f10 * a.e((j10 - j12) / this.f23593k, 0.0f, 1.0f));
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f23588f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f23588f;
            this.f23588f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fG;
            this.f23589g = (int) (this.f23585c * f10);
            this.f23590h = (int) (f10 * this.f23586d);
        }

        public int b() {
            return this.f23589g;
        }

        public int c() {
            return this.f23590h;
        }

        public int d() {
            float f10 = this.f23585c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f23586d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f23591i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f23591i + ((long) this.f23593k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f23593k = a.f((int) (jCurrentAnimationTimeMillis - this.f23587e), 0, this.f23584b);
            this.f23592j = e(jCurrentAnimationTimeMillis);
            this.f23591i = jCurrentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f23584b = i10;
        }

        public void k(int i10) {
            this.f23583a = i10;
        }

        public void l(float f10, float f11) {
            this.f23585c = f10;
            this.f23586d = f11;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f23587e = jCurrentAnimationTimeMillis;
            this.f23591i = -1L;
            this.f23588f = jCurrentAnimationTimeMillis;
            this.f23592j = 0.5f;
            this.f23589g = 0;
            this.f23590h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f23570E) {
                if (aVar.f23568C) {
                    aVar.f23568C = false;
                    aVar.f23573q.m();
                }
                C0323a c0323a = a.this.f23573q;
                if (c0323a.h() || !a.this.u()) {
                    a.this.f23570E = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f23569D) {
                    aVar2.f23569D = false;
                    aVar2.c();
                }
                c0323a.a();
                a.this.j(c0323a.b(), c0323a.c());
                AbstractC1735a0.e0(a.this.f23575s, this);
            }
        }
    }

    public a(View view) {
        this.f23575s = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f23565H);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float fH = h(this.f23577u[i10], f11, this.f23578v[i10], f10);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f23581y[i10];
        float f14 = this.f23582z[i10];
        float f15 = this.f23566A[i10];
        float f16 = f13 * f12;
        return fH > 0.0f ? e(fH * f16, f14, f15) : -e((-fH) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f23579w;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f23570E && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fE = e(f10 * f11, 0.0f, f12);
        float fG = g(f11 - f13, fE) - g(f13, fE);
        if (fG < 0.0f) {
            interpolation = -this.f23574r.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f23574r.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f23568C) {
            this.f23570E = false;
        } else {
            this.f23573q.i();
        }
    }

    private void v() {
        int i10;
        if (this.f23576t == null) {
            this.f23576t = new b();
        }
        this.f23570E = true;
        this.f23568C = true;
        if (this.f23567B || (i10 = this.f23580x) <= 0) {
            this.f23576t.run();
        } else {
            AbstractC1735a0.f0(this.f23575s, this.f23576t, i10);
        }
        this.f23567B = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f23575s.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f23580x = i10;
        return this;
    }

    public a l(int i10) {
        this.f23579w = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f23571F && !z10) {
            i();
        }
        this.f23571F = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f23578v;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f23566A;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f23571F) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i();
                }
            }
            return !this.f23572G && this.f23570E;
        }
        this.f23569D = true;
        this.f23567B = false;
        this.f23573q.l(d(0, motionEvent.getX(), view.getWidth(), this.f23575s.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f23575s.getHeight()));
        if (!this.f23570E && u()) {
            v();
        }
        if (this.f23572G) {
        }
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f23582z;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f23573q.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f23573q.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f23577u;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f23581y;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0323a c0323a = this.f23573q;
        int iF = c0323a.f();
        int iD = c0323a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
