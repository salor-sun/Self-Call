package A8;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f321a = new k();

    private k() {
    }

    public final double a(double d10) {
        return Math.cos(Math.toRadians(d10 / 2.0d));
    }

    public final float b(MotionEvent motionEvent, boolean z10) {
        p026bb.n.g(motionEvent, "event");
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z10) {
            int pointerCount = motionEvent.getPointerCount();
            int i10 = pointerCount - 1;
            if (i10 == actionIndex) {
                i10 = pointerCount - 2;
            }
            return motionEvent.getX(i10);
        }
        int pointerCount2 = motionEvent.getPointerCount();
        float x10 = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < pointerCount2; i12++) {
            if (i12 != actionIndex) {
                x10 += motionEvent.getX(i12);
                i11++;
            }
        }
        return x10 / i11;
    }

    public final float c(MotionEvent motionEvent, boolean z10) {
        p026bb.n.g(motionEvent, "event");
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z10) {
            int pointerCount = motionEvent.getPointerCount();
            int i10 = pointerCount - 1;
            if (i10 == actionIndex) {
                i10 = pointerCount - 2;
            }
            return motionEvent.getY(i10);
        }
        int pointerCount2 = motionEvent.getPointerCount();
        float y10 = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < pointerCount2; i12++) {
            if (i12 != actionIndex) {
                y10 += motionEvent.getY(i12);
                i11++;
            }
        }
        return y10 / i11;
    }
}
