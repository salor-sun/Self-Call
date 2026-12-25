package com.facebook.react.views.scroll;

import android.view.MotionEvent;
import android.view.VelocityTracker;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VelocityTracker f30622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f30623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f30624c;

    public final void a(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "ev");
        if (this.f30622a == null) {
            this.f30622a = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f30622a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action == 1 || action == 3) {
                velocityTracker.computeCurrentVelocity(1);
                this.f30623b = velocityTracker.getXVelocity();
                this.f30624c = velocityTracker.getYVelocity();
                velocityTracker.recycle();
                this.f30622a = null;
            }
        }
    }

    public final float b() {
        return this.f30623b;
    }

    public final float c() {
        return this.f30624c;
    }
}
