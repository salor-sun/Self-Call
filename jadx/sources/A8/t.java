package A8;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.J;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AbstractC0627d {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final a f363r0 = new a(null);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f364O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f365P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final float f366Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f367R;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f381f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f382g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f383h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f384i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f385j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f386k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private VelocityTracker f387l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f388m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private long f389n0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Handler f391p0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f368S = Float.MAX_VALUE;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private float f369T = Float.MIN_VALUE;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private float f370U = Float.MIN_VALUE;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f371V = Float.MAX_VALUE;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private float f372W = Float.MAX_VALUE;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private float f373X = Float.MIN_VALUE;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private float f374Y = Float.MIN_VALUE;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private float f375Z = Float.MAX_VALUE;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f376a0 = Float.MAX_VALUE;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f377b0 = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f378c0 = Float.MAX_VALUE;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f379d0 = 1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f380e0 = 10;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Runnable f390o0 = new Runnable() { // from class: A8.s
        @Override // java.lang.Runnable
        public final void run() {
            t.l1(this.f362q);
        }
    };

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private z f392q0 = new z(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(VelocityTracker velocityTracker, MotionEvent motionEvent) {
            float rawX = motionEvent.getRawX() - motionEvent.getX();
            float rawY = motionEvent.getRawY() - motionEvent.getY();
            motionEvent.offsetLocation(rawX, rawY);
            p026bb.n.d(velocityTracker);
            velocityTracker.addMovement(motionEvent);
            motionEvent.offsetLocation(-rawX, -rawY);
        }

        private a() {
        }
    }

    public static final class b extends AbstractC0627d.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f393d = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f394b = t.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f395c = "PanGestureHandler";

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f395c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f394b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public t a(Context context) {
            return new t(context);
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.g c(t tVar) {
            p026bb.n.g(tVar, "handler");
            return new B8.g(tVar);
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(t tVar, ReadableMap readableMap) {
            boolean z10;
            p026bb.n.g(tVar, "handler");
            p026bb.n.g(readableMap, "config");
            super.f(tVar, readableMap);
            boolean z11 = true;
            if (readableMap.hasKey("activeOffsetXStart")) {
                tVar.f368S = J.h(readableMap.getDouble("activeOffsetXStart"));
                z10 = true;
            } else {
                z10 = false;
            }
            if (readableMap.hasKey("activeOffsetXEnd")) {
                tVar.f369T = J.h(readableMap.getDouble("activeOffsetXEnd"));
                z10 = true;
            }
            if (readableMap.hasKey("failOffsetXStart")) {
                tVar.f370U = J.h(readableMap.getDouble("failOffsetXStart"));
                z10 = true;
            }
            if (readableMap.hasKey("failOffsetXEnd")) {
                tVar.f371V = J.h(readableMap.getDouble("failOffsetXEnd"));
                z10 = true;
            }
            if (readableMap.hasKey("activeOffsetYStart")) {
                tVar.f372W = J.h(readableMap.getDouble("activeOffsetYStart"));
                z10 = true;
            }
            if (readableMap.hasKey("activeOffsetYEnd")) {
                tVar.f373X = J.h(readableMap.getDouble("activeOffsetYEnd"));
                z10 = true;
            }
            if (readableMap.hasKey("failOffsetYStart")) {
                tVar.f374Y = J.h(readableMap.getDouble("failOffsetYStart"));
                z10 = true;
            }
            if (readableMap.hasKey("failOffsetYEnd")) {
                tVar.f375Z = J.h(readableMap.getDouble("failOffsetYEnd"));
                z10 = true;
            }
            if (readableMap.hasKey("minVelocity")) {
                tVar.f378c0 = J.h(readableMap.getDouble("minVelocity"));
                z10 = true;
            }
            if (readableMap.hasKey("minVelocityX")) {
                tVar.f376a0 = J.h(readableMap.getDouble("minVelocityX"));
                z10 = true;
            }
            if (readableMap.hasKey("minVelocityY")) {
                tVar.f377b0 = J.h(readableMap.getDouble("minVelocityY"));
            } else {
                z11 = z10;
            }
            if (readableMap.hasKey("minDist")) {
                tVar.f367R = J.h(readableMap.getDouble("minDist"));
            } else if (z11) {
                tVar.f367R = Float.MAX_VALUE;
            }
            if (readableMap.hasKey("minPointers")) {
                tVar.f379d0 = readableMap.getInt("minPointers");
            }
            if (readableMap.hasKey("maxPointers")) {
                tVar.f380e0 = readableMap.getInt("maxPointers");
            }
            if (readableMap.hasKey("avgTouches")) {
                tVar.f388m0 = readableMap.getBoolean("avgTouches");
            }
            if (readableMap.hasKey("activateAfterLongPress")) {
                tVar.f389n0 = readableMap.getInt("activateAfterLongPress");
            }
        }
    }

    public t(Context context) {
        this.f367R = Float.MIN_VALUE;
        p026bb.n.d(context);
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f366Q = scaledTouchSlop;
        this.f367R = scaledTouchSlop;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(t tVar) {
        tVar.k();
    }

    private final boolean r1() {
        float f10 = (this.f385j0 - this.f381f0) + this.f383h0;
        float f11 = this.f368S;
        if (f11 != Float.MAX_VALUE && f10 < f11) {
            return true;
        }
        float f12 = this.f369T;
        if (f12 != Float.MIN_VALUE && f10 > f12) {
            return true;
        }
        float f13 = (this.f386k0 - this.f382g0) + this.f384i0;
        float f14 = this.f372W;
        if (f14 != Float.MAX_VALUE && f13 < f14) {
            return true;
        }
        float f15 = this.f373X;
        if (f15 != Float.MIN_VALUE && f13 > f15) {
            return true;
        }
        float f16 = (f10 * f10) + (f13 * f13);
        float f17 = this.f367R;
        if (f17 != Float.MAX_VALUE && f16 >= f17 * f17) {
            return true;
        }
        float f18 = this.f364O;
        float f19 = this.f376a0;
        if (f19 != Float.MAX_VALUE && ((f19 < 0.0f && f18 <= f19) || (0.0f <= f19 && f19 <= f18))) {
            return true;
        }
        float f20 = this.f365P;
        float f21 = this.f377b0;
        if (f21 != Float.MAX_VALUE && ((f21 < 0.0f && f18 <= f21) || (0.0f <= f21 && f21 <= f18))) {
            return true;
        }
        float f22 = (f18 * f18) + (f20 * f20);
        float f23 = this.f378c0;
        return f23 != Float.MAX_VALUE && f22 >= f23 * f23;
    }

    private final boolean s1() {
        float f10 = (this.f385j0 - this.f381f0) + this.f383h0;
        float f11 = (this.f386k0 - this.f382g0) + this.f384i0;
        if (this.f389n0 > 0) {
            float f12 = (f10 * f10) + (f11 * f11);
            float f13 = this.f366Q;
            if (f12 > f13 * f13) {
                Handler handler = this.f391p0;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                return true;
            }
        }
        float f14 = this.f370U;
        if (f14 != Float.MIN_VALUE && f10 < f14) {
            return true;
        }
        float f15 = this.f371V;
        if (f15 != Float.MAX_VALUE && f10 > f15) {
            return true;
        }
        float f16 = this.f374Y;
        if (f16 != Float.MIN_VALUE && f11 < f16) {
            return true;
        }
        float f17 = this.f375Z;
        return f17 != Float.MAX_VALUE && f11 > f17;
    }

    @Override // A8.AbstractC0627d
    protected void j0() {
        Handler handler = this.f391p0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // A8.AbstractC0627d
    public void l(boolean z10) {
        if (S() != 4) {
            t0();
        }
        super.l(z10);
    }

    @Override // A8.AbstractC0627d
    protected void l0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (J0(motionEvent2)) {
            if (motionEvent.getToolType(0) == 2) {
                this.f392q0 = z.f458f.a(motionEvent);
            }
            int iS = S();
            int actionMasked = motionEvent2.getActionMasked();
            if (actionMasked == 5 || actionMasked == 6) {
                this.f383h0 += this.f385j0 - this.f381f0;
                this.f384i0 += this.f386k0 - this.f382g0;
                k kVar = k.f321a;
                this.f385j0 = kVar.b(motionEvent2, this.f388m0);
                float fC = kVar.c(motionEvent2, this.f388m0);
                this.f386k0 = fC;
                this.f381f0 = this.f385j0;
                this.f382g0 = fC;
            } else {
                k kVar2 = k.f321a;
                this.f385j0 = kVar2.b(motionEvent2, this.f388m0);
                this.f386k0 = kVar2.c(motionEvent2, this.f388m0);
            }
            if (iS != 0 || motionEvent2.getPointerCount() < this.f379d0) {
                VelocityTracker velocityTracker = this.f387l0;
                if (velocityTracker != null) {
                    f363r0.b(velocityTracker, motionEvent2);
                    VelocityTracker velocityTracker2 = this.f387l0;
                    p026bb.n.d(velocityTracker2);
                    velocityTracker2.computeCurrentVelocity(1000);
                    VelocityTracker velocityTracker3 = this.f387l0;
                    p026bb.n.d(velocityTracker3);
                    this.f364O = velocityTracker3.getXVelocity();
                    VelocityTracker velocityTracker4 = this.f387l0;
                    p026bb.n.d(velocityTracker4);
                    this.f365P = velocityTracker4.getYVelocity();
                }
            } else {
                t0();
                this.f383h0 = 0.0f;
                this.f384i0 = 0.0f;
                this.f364O = 0.0f;
                this.f365P = 0.0f;
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f387l0 = velocityTrackerObtain;
                f363r0.b(velocityTrackerObtain, motionEvent2);
                p();
                if (this.f389n0 > 0) {
                    if (this.f391p0 == null) {
                        this.f391p0 = new Handler(Looper.getMainLooper());
                    }
                    Handler handler = this.f391p0;
                    p026bb.n.d(handler);
                    handler.postDelayed(this.f390o0, this.f389n0);
                }
            }
            if (actionMasked == 1 || actionMasked == 12) {
                if (iS == 4) {
                    B();
                    return;
                } else {
                    D();
                    return;
                }
            }
            if (actionMasked == 5 && motionEvent2.getPointerCount() > this.f380e0) {
                if (iS == 4) {
                    q();
                    return;
                } else {
                    D();
                    return;
                }
            }
            if (actionMasked == 6 && iS == 4 && motionEvent2.getPointerCount() < this.f379d0) {
                D();
                return;
            }
            if (iS == 2) {
                if (s1()) {
                    D();
                } else if (r1()) {
                    k();
                }
            }
        }
    }

    public final z m1() {
        return this.f392q0;
    }

    public final float n1() {
        return (this.f385j0 - this.f381f0) + this.f383h0;
    }

    @Override // A8.AbstractC0627d
    protected void o0() {
        Handler handler = this.f391p0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        VelocityTracker velocityTracker = this.f387l0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f387l0 = null;
        }
        this.f392q0 = new z(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);
    }

    public final float o1() {
        return (this.f386k0 - this.f382g0) + this.f384i0;
    }

    public final float p1() {
        return this.f364O;
    }

    public final float q1() {
        return this.f365P;
    }

    @Override // A8.AbstractC0627d
    public void s0() {
        super.s0();
        this.f368S = Float.MAX_VALUE;
        this.f369T = Float.MIN_VALUE;
        this.f370U = Float.MIN_VALUE;
        this.f371V = Float.MAX_VALUE;
        this.f372W = Float.MAX_VALUE;
        this.f373X = Float.MIN_VALUE;
        this.f374Y = Float.MIN_VALUE;
        this.f375Z = Float.MAX_VALUE;
        this.f376a0 = Float.MAX_VALUE;
        this.f377b0 = Float.MAX_VALUE;
        this.f378c0 = Float.MAX_VALUE;
        this.f367R = this.f366Q;
        this.f379d0 = 1;
        this.f380e0 = 10;
        this.f389n0 = 0L;
        this.f388m0 = false;
    }

    @Override // A8.AbstractC0627d
    public void t0() {
        this.f381f0 = this.f385j0;
        this.f382g0 = this.f386k0;
    }
}
