package A8;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends AbstractC0627d {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private double f396O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private double f397P;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private y f400S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private float f401T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private float f402U;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f398Q = Float.NaN;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f399R = Float.NaN;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final y.b f403V = new b();

    public static final class a extends AbstractC0627d.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f404b = u.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f405c = "PinchGestureHandler";

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f405c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f404b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public u a(Context context) {
            return new u();
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.h c(u uVar) {
            p026bb.n.g(uVar, "handler");
            return new B8.h(uVar);
        }
    }

    public static final class b implements y.b {
        b() {
        }

        @Override // A8.y.b
        public boolean a(y yVar) {
            p026bb.n.g(yVar, "detector");
            u.this.f401T = yVar.d();
            return true;
        }

        @Override // A8.y.b
        public void b(y yVar) {
            p026bb.n.g(yVar, "detector");
        }

        @Override // A8.y.b
        public boolean c(y yVar) {
            p026bb.n.g(yVar, "detector");
            double dB1 = u.this.b1();
            u uVar = u.this;
            uVar.f396O = uVar.b1() * ((double) yVar.g());
            double dI = yVar.i();
            if (dI > 0.0d) {
                u uVar2 = u.this;
                uVar2.f397P = (uVar2.b1() - dB1) / dI;
            }
            if (Math.abs(u.this.f401T - yVar.d()) < u.this.f402U || u.this.S() != 2) {
                return true;
            }
            u.this.k();
            return true;
        }
    }

    public final float Z0() {
        return this.f398Q;
    }

    public final float a1() {
        return this.f399R;
    }

    public final double b1() {
        return this.f396O;
    }

    public final double c1() {
        return this.f397P;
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
            View viewW = W();
            p026bb.n.d(viewW);
            Context context = viewW.getContext();
            t0();
            this.f400S = new y(context, this.f403V);
            this.f402U = ViewConfiguration.get(context).getScaledTouchSlop();
            this.f398Q = motionEvent.getX();
            this.f399R = motionEvent.getY();
            p();
        }
        y yVar = this.f400S;
        if (yVar != null) {
            yVar.k(motionEvent2);
        }
        y yVar2 = this.f400S;
        if (yVar2 != null) {
            PointF pointFQ0 = Q0(new PointF(yVar2.e(), yVar2.f()));
            this.f398Q = pointFQ0.x;
            this.f399R = pointFQ0.y;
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
        this.f400S = null;
        this.f398Q = Float.NaN;
        this.f399R = Float.NaN;
        t0();
    }

    @Override // A8.AbstractC0627d
    public void t0() {
        this.f397P = 0.0d;
        this.f396O = 1.0d;
    }
}
