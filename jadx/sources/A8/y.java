package A8;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f447o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f448p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f449q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f450r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f451s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f452t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f453u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f454v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private GestureDetector f455w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f456x;

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            y.this.f452t = motionEvent.getX();
            y.this.f453u = motionEvent.getY();
            y.this.f454v = 1;
            return true;
        }
    }

    public interface b {
        boolean a(y yVar);

        void b(y yVar);

        boolean c(y yVar);
    }

    public y(Context context, b bVar) {
        this(context, bVar, null);
    }

    private boolean j() {
        return this.f454v != 0;
    }

    public float d() {
        return this.f439g;
    }

    public float e() {
        return this.f435c;
    }

    public float f() {
        return this.f436d;
    }

    public float g() {
        if (!j()) {
            float f10 = this.f440h;
            if (f10 > 0.0f) {
                return this.f439g / f10;
            }
            return 1.0f;
        }
        boolean z10 = this.f456x;
        boolean z11 = (z10 && this.f439g < this.f440h) || (!z10 && this.f439g > this.f440h);
        float fAbs = Math.abs(1.0f - (this.f439g / this.f440h)) * 0.5f;
        if (this.f440h <= this.f449q) {
            return 1.0f;
        }
        return z11 ? fAbs + 1.0f : 1.0f - fAbs;
    }

    public long h() {
        return this.f446n - this.f447o;
    }

    public double i() {
        return h() / 1000.0d;
    }

    public boolean k(MotionEvent motionEvent) {
        float f10;
        float f11;
        this.f446n = motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f437e) {
            this.f455w.onTouchEvent(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        boolean z10 = (motionEvent.getButtonState() & 32) != 0;
        boolean z11 = this.f454v == 2 && !z10;
        boolean z12 = actionMasked == 1 || actionMasked == 3 || z11;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z12) {
            if (this.f448p) {
                this.f434b.b(this);
                this.f448p = false;
                this.f441i = 0.0f;
                this.f454v = 0;
            } else if (j() && z12) {
                this.f448p = false;
                this.f441i = 0.0f;
                this.f454v = 0;
            }
            if (z12) {
                return true;
            }
        }
        if (!this.f448p && this.f438f && !j() && !z12 && z10) {
            this.f452t = motionEvent.getX();
            this.f453u = motionEvent.getY();
            this.f454v = 2;
            this.f441i = 0.0f;
        }
        boolean z13 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z11;
        boolean z14 = actionMasked == 6;
        int actionIndex = z14 ? motionEvent.getActionIndex() : -1;
        int i10 = z14 ? pointerCount - 1 : pointerCount;
        if (j()) {
            f11 = this.f452t;
            f10 = this.f453u;
            if (motionEvent.getY() < f10) {
                this.f456x = true;
            } else {
                this.f456x = false;
            }
        } else {
            float x10 = 0.0f;
            float y10 = 0.0f;
            for (int i11 = 0; i11 < pointerCount; i11++) {
                if (actionIndex != i11) {
                    x10 += motionEvent.getX(i11);
                    y10 += motionEvent.getY(i11);
                }
            }
            float f12 = i10;
            float f13 = x10 / f12;
            f10 = y10 / f12;
            f11 = f13;
        }
        float fAbs2 = 0.0f;
        for (int i12 = 0; i12 < pointerCount; i12++) {
            if (actionIndex != i12) {
                fAbs += Math.abs(motionEvent.getX(i12) - f11);
                fAbs2 += Math.abs(motionEvent.getY(i12) - f10);
            }
        }
        float f14 = i10;
        float f15 = (fAbs / f14) * 2.0f;
        float f16 = (fAbs2 / f14) * 2.0f;
        float fHypot = j() ? f16 : (float) Math.hypot(f15, f16);
        boolean z15 = this.f448p;
        this.f435c = f11;
        this.f436d = f10;
        if (!j() && this.f448p && (fHypot < this.f450r || z13)) {
            this.f434b.b(this);
            this.f448p = false;
            this.f441i = fHypot;
        }
        if (z13) {
            this.f442j = f15;
            this.f444l = f15;
            this.f443k = f16;
            this.f445m = f16;
            this.f439g = fHypot;
            this.f440h = fHypot;
            this.f441i = fHypot;
        }
        int i13 = j() ? this.f449q : this.f450r;
        if (!this.f448p && fHypot >= i13 && (z15 || Math.abs(fHypot - this.f441i) > this.f449q)) {
            this.f442j = f15;
            this.f444l = f15;
            this.f443k = f16;
            this.f445m = f16;
            this.f439g = fHypot;
            this.f440h = fHypot;
            this.f447o = this.f446n;
            this.f448p = this.f434b.a(this);
        }
        if (actionMasked == 2) {
            this.f442j = f15;
            this.f443k = f16;
            this.f439g = fHypot;
            if (this.f448p ? this.f434b.c(this) : true) {
                this.f444l = this.f442j;
                this.f445m = this.f443k;
                this.f440h = this.f439g;
                this.f447o = this.f446n;
            }
        }
        return true;
    }

    public void l(boolean z10) {
        this.f437e = z10;
        if (z10 && this.f455w == null) {
            this.f455w = new GestureDetector(this.f433a, new a(), this.f451s);
        }
    }

    public void m(boolean z10) {
        this.f438f = z10;
    }

    public y(Context context, b bVar, Handler handler) {
        this.f454v = 0;
        this.f433a = context;
        this.f434b = bVar;
        this.f449q = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        this.f450r = 0;
        this.f451s = handler;
        int i10 = context.getApplicationInfo().targetSdkVersion;
        if (i10 > 18) {
            l(true);
        }
        if (i10 > 22) {
            m(true);
        }
    }
}
