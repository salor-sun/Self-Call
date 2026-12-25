package p114i0;

import Z.e;
import android.view.MotionEvent;

/* JADX INFO: renamed from: i0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C2516l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2516l f37478a = new C2516l();

    private C2516l() {
    }

    public final long a(MotionEvent motionEvent, int i10) {
        float rawX = motionEvent.getRawX(i10);
        return e.e((((long) Float.floatToRawIntBits(motionEvent.getRawY(i10))) & 4294967295L) | (Float.floatToRawIntBits(rawX) << 32));
    }
}
