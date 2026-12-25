package A8;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC0627d {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final a f423U = new a(null);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private w f424O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private double f425P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private double f426Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f427R = Float.NaN;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f428S = Float.NaN;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final w.a f429T = new c();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends AbstractC0627d.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f430b = x.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f431c = "RotationGestureHandler";

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f431c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f430b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public x a(Context context) {
            return new x();
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.i c(x xVar) {
            p026bb.n.g(xVar, "handler");
            return new B8.i(xVar);
        }
    }

    public static final class c implements w.a {
        c() {
        }

        @Override // A8.w.a
        public boolean a(w wVar) {
            p026bb.n.g(wVar, "detector");
            double dY0 = x.this.Y0();
            x xVar = x.this;
            xVar.f425P = xVar.Y0() + wVar.d();
            long jE = wVar.e();
            if (jE > 0) {
                x xVar2 = x.this;
                xVar2.f426Q = (xVar2.Y0() - dY0) / jE;
            }
            if (Math.abs(x.this.Y0()) < 0.08726646259971647d || x.this.S() != 2) {
                return true;
            }
            x.this.k();
            return true;
        }

        @Override // A8.w.a
        public boolean b(w wVar) {
            p026bb.n.g(wVar, "detector");
            return true;
        }

        @Override // A8.w.a
        public void c(w wVar) {
            p026bb.n.g(wVar, "detector");
            x.this.B();
        }
    }

    public final float W0() {
        return this.f427R;
    }

    public final float X0() {
        return this.f428S;
    }

    public final double Y0() {
        return this.f425P;
    }

    public final double Z0() {
        return this.f426Q;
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
        if (S() == 0) {
            t0();
            this.f424O = new w(this.f429T);
            this.f427R = motionEvent.getX();
            this.f428S = motionEvent.getY();
            p();
        }
        w wVar = this.f424O;
        if (wVar != null) {
            wVar.f(motionEvent2);
        }
        w wVar2 = this.f424O;
        if (wVar2 != null) {
            PointF pointFQ0 = Q0(new PointF(wVar2.b(), wVar2.c()));
            this.f427R = pointFQ0.x;
            this.f428S = pointFQ0.y;
        }
        if (motionEvent2.getActionMasked() == 1) {
            if (S() == 4) {
                B();
            } else {
                D();
            }
        }
    }

    @Override // A8.AbstractC0627d
    protected void o0() {
        this.f424O = null;
        this.f427R = Float.NaN;
        this.f428S = Float.NaN;
        t0();
    }

    @Override // A8.AbstractC0627d
    public void t0() {
        this.f426Q = 0.0d;
        this.f425P = 0.0d;
    }
}
