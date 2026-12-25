package p028c;

import android.window.BackEvent;
import p026bb.n;

/* JADX INFO: renamed from: c.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1956a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1956a f27448a = new C1956a();

    private C1956a() {
    }

    public final float a(BackEvent backEvent) {
        n.g(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int b(BackEvent backEvent) {
        n.g(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float c(BackEvent backEvent) {
        n.g(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float d(BackEvent backEvent) {
        n.g(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
