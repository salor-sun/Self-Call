package A8;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f421i = new int[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f422j;

    public interface a {
        boolean a(w wVar);

        boolean b(w wVar);

        void c(w wVar);
    }

    public w(a aVar) {
        this.f413a = aVar;
    }

    private final void a() {
        if (this.f420h) {
            this.f422j = false;
            this.f420h = false;
            a aVar = this.f413a;
            if (aVar != null) {
                aVar.c(this);
            }
        }
    }

    private final void g() {
        if (this.f422j) {
            return;
        }
        this.f422j = true;
    }

    private final void h(double d10) {
        if (this.f422j) {
            this.f416d = d10;
            this.f422j = false;
        }
    }

    private final void i(MotionEvent motionEvent) {
        this.f415c = this.f414b;
        this.f414b = motionEvent.getEventTime();
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f421i[0]);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f421i[1]);
        if (iFindPointerIndex == -1 || iFindPointerIndex2 == -1) {
            return;
        }
        float x10 = motionEvent.getX(iFindPointerIndex);
        float y10 = motionEvent.getY(iFindPointerIndex);
        float x11 = motionEvent.getX(iFindPointerIndex2);
        float y11 = motionEvent.getY(iFindPointerIndex2);
        this.f418f = (x10 + x11) * 0.5f;
        this.f419g = (y10 + y11) * 0.5f;
        double d10 = -Math.atan2(y11 - y10, x11 - x10);
        h(d10);
        double d11 = Double.isNaN(this.f416d) ? 0.0d : this.f416d - d10;
        this.f417e = d11;
        this.f416d = d10;
        if (d11 > 3.141592653589793d) {
            this.f417e = d11 - 3.141592653589793d;
        } else if (d11 < -3.141592653589793d) {
            this.f417e = d11 + 3.141592653589793d;
        }
        double d12 = this.f417e;
        if (d12 > 1.5707963267948966d) {
            this.f417e = d12 - 3.141592653589793d;
        } else if (d12 < -1.5707963267948966d) {
            this.f417e = d12 + 3.141592653589793d;
        }
    }

    public final float b() {
        return this.f418f;
    }

    public final float c() {
        return this.f419g;
    }

    public final double d() {
        return this.f417e;
    }

    public final long e() {
        return this.f414b - this.f415c;
    }

    public final boolean f(MotionEvent motionEvent) {
        a aVar;
        p026bb.n.g(motionEvent, "event");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f420h = false;
            this.f421i[0] = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f421i[1] = -1;
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                if (!this.f420h || this.f422j) {
                    this.f421i[1] = motionEvent.getPointerId(motionEvent.getActionIndex());
                    i(motionEvent);
                }
                if (!this.f420h) {
                    this.f420h = true;
                    this.f415c = motionEvent.getEventTime();
                    this.f416d = Double.NaN;
                    a aVar2 = this.f413a;
                    if (aVar2 != null) {
                        aVar2.b(this);
                    }
                }
            } else if (actionMasked == 6 && this.f420h) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                int[] iArr = this.f421i;
                if (pointerId == iArr[0]) {
                    iArr[0] = iArr[1];
                    iArr[1] = -1;
                    g();
                } else if (pointerId == iArr[1]) {
                    iArr[1] = -1;
                    g();
                }
            }
        } else if (this.f420h) {
            i(motionEvent);
            if (!this.f422j && (aVar = this.f413a) != null) {
                aVar.a(this);
            }
        }
        return true;
    }
}
