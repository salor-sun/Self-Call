package N6;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f11474c = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f11475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicInteger f11476b;

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f11477a = new a();
    }

    public static a b() {
        return b.f11477a;
    }

    public int a() {
        return this.f11476b.getAndIncrement();
    }

    public Looper c(int i10) {
        int i11 = i10 % f11474c;
        if (i11 < this.f11475a.size()) {
            if (this.f11475a.get(i11) == null) {
                return Looper.getMainLooper();
            }
            Looper looper = ((HandlerThread) this.f11475a.get(i11)).getLooper();
            return looper != null ? looper : Looper.getMainLooper();
        }
        HandlerThread handlerThread = new HandlerThread("FrameDecoderExecutor-" + i11);
        handlerThread.start();
        this.f11475a.add(handlerThread);
        Looper looper2 = handlerThread.getLooper();
        return looper2 != null ? looper2 : Looper.getMainLooper();
    }

    private a() {
        this.f11475a = new ArrayList();
        this.f11476b = new AtomicInteger(0);
    }
}
