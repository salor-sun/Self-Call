package A8;

import Na.AbstractC1199u;
import Na.N;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.J;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends AbstractC0627d {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final a f331Y = new a(null);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f332O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final float f333P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f334Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f335R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f336S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private float f337T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f338U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f339V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Handler f340W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f341X;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends AbstractC0627d.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f342d = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f343b = o.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f344c = "LongPressGestureHandler";

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f344c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f343b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public o a(Context context) {
            p026bb.n.d(context);
            return new o(context);
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.d c(o oVar) {
            p026bb.n.g(oVar, "handler");
            return new B8.d(oVar);
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(o oVar, ReadableMap readableMap) {
            p026bb.n.g(oVar, "handler");
            p026bb.n.g(readableMap, "config");
            super.f(oVar, readableMap);
            if (readableMap.hasKey("minDurationMs")) {
                oVar.a1(readableMap.getInt("minDurationMs"));
            }
            if (readableMap.hasKey("maxDist")) {
                oVar.f334Q = J.h(readableMap.getDouble("maxDist"));
            }
            if (readableMap.hasKey("numberOfPointers")) {
                oVar.D0(readableMap.getInt("numberOfPointers"));
            }
        }
    }

    public o(Context context) {
        p026bb.n.g(context, "context");
        this.f332O = 500L;
        G0(true);
        float f10 = context.getResources().getDisplayMetrics().density * 10.0f;
        this.f333P = f10;
        this.f334Q = f10;
        this.f335R = 1;
    }

    private final Pair W0(MotionEvent motionEvent, boolean z10) {
        if (z10) {
            int pointerCount = motionEvent.getPointerCount();
            float x10 = 0.0f;
            float y10 = 0.0f;
            for (int i10 = 0; i10 < pointerCount; i10++) {
                if (i10 != motionEvent.getActionIndex()) {
                    x10 += motionEvent.getX(i10);
                    y10 += motionEvent.getY(i10);
                }
            }
            return new Pair(Float.valueOf(x10 / (motionEvent.getPointerCount() - 1)), Float.valueOf(y10 / (motionEvent.getPointerCount() - 1)));
        }
        p111hb.f fVarQ = p111hb.g.q(0, motionEvent.getPointerCount());
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(fVarQ, 10));
        Iterator it = fVarQ.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(motionEvent.getX(((N) it).nextInt())));
        }
        float fA0 = (float) AbstractC1199u.a0(arrayList);
        p111hb.f fVarQ2 = p111hb.g.q(0, motionEvent.getPointerCount());
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(fVarQ2, 10));
        Iterator it2 = fVarQ2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Float.valueOf(motionEvent.getY(((N) it2).nextInt())));
        }
        return new Pair(Float.valueOf(fA0), Float.valueOf((float) AbstractC1199u.a0(arrayList2)));
    }

    static /* synthetic */ Pair X0(o oVar, MotionEvent motionEvent, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return oVar.W0(motionEvent, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0(o oVar) {
        oVar.k();
    }

    public final int Y0() {
        return (int) (this.f339V - this.f338U);
    }

    public final void a1(long j10) {
        this.f332O = j10;
    }

    @Override // A8.AbstractC0627d
    protected void l0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (J0(motionEvent2)) {
            if (S() == 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                this.f339V = jUptimeMillis;
                this.f338U = jUptimeMillis;
                p();
                Pair pairX0 = X0(this, motionEvent2, false, 2, null);
                float fFloatValue = ((Number) pairX0.getFirst()).floatValue();
                float fFloatValue2 = ((Number) pairX0.getSecond()).floatValue();
                this.f336S = fFloatValue;
                this.f337T = fFloatValue2;
                this.f341X++;
            }
            if (motionEvent2.getActionMasked() == 5) {
                this.f341X++;
                Pair pairX1 = X0(this, motionEvent2, false, 2, null);
                float fFloatValue3 = ((Number) pairX1.getFirst()).floatValue();
                float fFloatValue4 = ((Number) pairX1.getSecond()).floatValue();
                this.f336S = fFloatValue3;
                this.f337T = fFloatValue4;
                if (this.f341X > this.f335R) {
                    D();
                    this.f341X = 0;
                }
            }
            if (S() == 2 && this.f341X == this.f335R && (motionEvent2.getActionMasked() == 0 || motionEvent2.getActionMasked() == 5)) {
                Handler handler = new Handler(Looper.getMainLooper());
                this.f340W = handler;
                long j10 = this.f332O;
                if (j10 > 0) {
                    p026bb.n.d(handler);
                    handler.postDelayed(new Runnable() { // from class: A8.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            o.Z0(this.f330q);
                        }
                    }, this.f332O);
                } else if (j10 == 0) {
                    k();
                }
            }
            if (motionEvent2.getActionMasked() == 1 || motionEvent2.getActionMasked() == 12) {
                this.f341X--;
                Handler handler2 = this.f340W;
                if (handler2 != null) {
                    handler2.removeCallbacksAndMessages(null);
                    this.f340W = null;
                }
                if (S() == 4) {
                    B();
                    return;
                } else {
                    D();
                    return;
                }
            }
            if (motionEvent2.getActionMasked() == 6) {
                int i10 = this.f341X - 1;
                this.f341X = i10;
                if (i10 < this.f335R && S() != 4) {
                    D();
                    this.f341X = 0;
                    return;
                }
                Pair pairW0 = W0(motionEvent2, true);
                float fFloatValue5 = ((Number) pairW0.getFirst()).floatValue();
                float fFloatValue6 = ((Number) pairW0.getSecond()).floatValue();
                this.f336S = fFloatValue5;
                this.f337T = fFloatValue6;
                return;
            }
            Pair pairX2 = X0(this, motionEvent2, false, 2, null);
            float fFloatValue7 = ((Number) pairX2.getFirst()).floatValue();
            float fFloatValue8 = ((Number) pairX2.getSecond()).floatValue();
            float f10 = fFloatValue7 - this.f336S;
            float f11 = fFloatValue8 - this.f337T;
            float f12 = (f10 * f10) + (f11 * f11);
            float f13 = this.f334Q;
            if (f12 > f13 * f13) {
                if (S() == 4) {
                    q();
                } else {
                    D();
                }
            }
        }
    }

    @Override // A8.AbstractC0627d
    protected void o0() {
        super.o0();
        this.f341X = 0;
    }

    @Override // A8.AbstractC0627d
    protected void p0(int i10, int i11) {
        Handler handler = this.f340W;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f340W = null;
        }
    }

    @Override // A8.AbstractC0627d
    public void s0() {
        super.s0();
        this.f332O = 500L;
        this.f334Q = this.f333P;
        G0(true);
    }

    @Override // A8.AbstractC0627d
    public void v(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "event");
        this.f339V = SystemClock.uptimeMillis();
        super.v(motionEvent);
    }

    @Override // A8.AbstractC0627d
    public void w(int i10, int i11) {
        this.f339V = SystemClock.uptimeMillis();
        super.w(i10, i11);
    }
}
