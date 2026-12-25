package A8;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.J;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends AbstractC0627d {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final a f203f0 = new a(null);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private float f212W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private float f213X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private float f214Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private float f215Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f216a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f217b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Handler f218c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f219d0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f204O = Float.MIN_VALUE;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f205P = Float.MIN_VALUE;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f206Q = Float.MIN_VALUE;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f207R = 500;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f208S = 200;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f209T = 1;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f210U = 1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f211V = 1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final Runnable f220e0 = new Runnable() { // from class: A8.A
        @Override // java.lang.Runnable
        public final void run() {
            B.d1(this.f202q);
        }
    };

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends AbstractC0627d.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f221d = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f222b = B.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f223c = "TapGestureHandler";

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f223c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f222b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public B a(Context context) {
            return new B();
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.j c(B b10) {
            p026bb.n.g(b10, "handler");
            return new B8.j(b10);
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(B b10, ReadableMap readableMap) {
            p026bb.n.g(b10, "handler");
            p026bb.n.g(readableMap, "config");
            super.f(b10, readableMap);
            if (readableMap.hasKey("numberOfTaps")) {
                b10.f209T = readableMap.getInt("numberOfTaps");
            }
            if (readableMap.hasKey("maxDurationMs")) {
                b10.f207R = readableMap.getInt("maxDurationMs");
            }
            if (readableMap.hasKey("maxDelayMs")) {
                b10.f208S = readableMap.getInt("maxDelayMs");
            }
            if (readableMap.hasKey("maxDeltaX")) {
                b10.f204O = J.h(readableMap.getDouble("maxDeltaX"));
            }
            if (readableMap.hasKey("maxDeltaY")) {
                b10.f205P = J.h(readableMap.getDouble("maxDeltaY"));
            }
            if (readableMap.hasKey("maxDist")) {
                b10.f206Q = J.h(readableMap.getDouble("maxDist"));
            }
            if (readableMap.hasKey("minPointers")) {
                b10.f210U = readableMap.getInt("minPointers");
            }
        }
    }

    public B() {
        G0(true);
    }

    private final void c1() {
        Handler handler = this.f218c0;
        if (handler == null) {
            this.f218c0 = new Handler(Looper.getMainLooper());
        } else {
            p026bb.n.d(handler);
            handler.removeCallbacksAndMessages(null);
        }
        int i10 = this.f219d0 + 1;
        this.f219d0 = i10;
        if (i10 == this.f209T && this.f211V >= this.f210U) {
            k();
            return;
        }
        Handler handler2 = this.f218c0;
        p026bb.n.d(handler2);
        handler2.postDelayed(this.f220e0, this.f208S);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(B b10) {
        b10.D();
    }

    private final boolean e1() {
        float f10 = (this.f216a0 - this.f212W) + this.f214Y;
        if (this.f204O != Float.MIN_VALUE && Math.abs(f10) > this.f204O) {
            return true;
        }
        float f11 = (this.f217b0 - this.f213X) + this.f215Z;
        if (this.f205P != Float.MIN_VALUE && Math.abs(f11) > this.f205P) {
            return true;
        }
        float f12 = (f11 * f11) + (f10 * f10);
        float f13 = this.f206Q;
        return f13 != Float.MIN_VALUE && f12 > f13 * f13;
    }

    private final void f1() {
        Handler handler = this.f218c0;
        if (handler == null) {
            this.f218c0 = new Handler(Looper.getMainLooper());
        } else {
            p026bb.n.d(handler);
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f218c0;
        p026bb.n.d(handler2);
        handler2.postDelayed(this.f220e0, this.f207R);
    }

    @Override // A8.AbstractC0627d
    protected void j0() {
        Handler handler = this.f218c0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // A8.AbstractC0627d
    public void l(boolean z10) {
        super.l(z10);
        B();
    }

    @Override // A8.AbstractC0627d
    protected void l0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (J0(motionEvent2)) {
            int iS = S();
            int actionMasked = motionEvent2.getActionMasked();
            if (iS == 0) {
                this.f214Y = 0.0f;
                this.f215Z = 0.0f;
                k kVar = k.f321a;
                this.f212W = kVar.b(motionEvent2, true);
                this.f213X = kVar.c(motionEvent2, true);
            }
            if (actionMasked == 5 || actionMasked == 6) {
                this.f214Y += this.f216a0 - this.f212W;
                this.f215Z += this.f217b0 - this.f213X;
                k kVar2 = k.f321a;
                this.f216a0 = kVar2.b(motionEvent2, true);
                float fC = kVar2.c(motionEvent2, true);
                this.f217b0 = fC;
                this.f212W = this.f216a0;
                this.f213X = fC;
            } else {
                k kVar3 = k.f321a;
                this.f216a0 = kVar3.b(motionEvent2, true);
                this.f217b0 = kVar3.c(motionEvent2, true);
            }
            if (this.f211V < motionEvent2.getPointerCount()) {
                this.f211V = motionEvent2.getPointerCount();
            }
            if (e1()) {
                D();
                return;
            }
            if (iS == 0) {
                if (actionMasked == 0 || actionMasked == 11) {
                    p();
                }
                f1();
                return;
            }
            if (iS == 2) {
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 11) {
                            if (actionMasked != 12) {
                                return;
                            }
                        }
                    }
                    c1();
                    return;
                }
                f1();
            }
        }
    }

    @Override // A8.AbstractC0627d
    protected void o0() {
        this.f219d0 = 0;
        this.f211V = 0;
        Handler handler = this.f218c0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // A8.AbstractC0627d
    public void s0() {
        super.s0();
        this.f204O = Float.MIN_VALUE;
        this.f205P = Float.MIN_VALUE;
        this.f206Q = Float.MIN_VALUE;
        this.f207R = 500L;
        this.f208S = 200L;
        this.f209T = 1;
        this.f210U = 1;
        G0(true);
    }
}
