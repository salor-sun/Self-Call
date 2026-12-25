package L1;

import G1.AbstractC0879a;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f8467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Looper f8468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f8469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8470d;

    public I() {
        this(null);
    }

    public Looper a() {
        Looper looper;
        synchronized (this.f8467a) {
            try {
                if (this.f8468b == null) {
                    AbstractC0879a.g(this.f8470d == 0 && this.f8469c == null);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.f8469c = handlerThread;
                    handlerThread.start();
                    this.f8468b = this.f8469c.getLooper();
                }
                this.f8470d++;
                looper = this.f8468b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public void b() {
        HandlerThread handlerThread;
        synchronized (this.f8467a) {
            try {
                AbstractC0879a.g(this.f8470d > 0);
                int i10 = this.f8470d - 1;
                this.f8470d = i10;
                if (i10 == 0 && (handlerThread = this.f8469c) != null) {
                    handlerThread.quit();
                    this.f8469c = null;
                    this.f8468b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public I(Looper looper) {
        this.f8467a = new Object();
        this.f8468b = looper;
        this.f8469c = null;
        this.f8470d = 0;
    }
}
