package p114i0;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f37386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MotionEvent f37387c;

    public E(long j10, List list, MotionEvent motionEvent) {
        this.f37385a = j10;
        this.f37386b = list;
        this.f37387c = motionEvent;
    }

    public final MotionEvent a() {
        return this.f37387c;
    }

    public final List b() {
        return this.f37386b;
    }

    public final void c(MotionEvent motionEvent) {
        this.f37387c = motionEvent;
    }
}
