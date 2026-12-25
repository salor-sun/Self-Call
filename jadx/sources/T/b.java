package T;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f16441a = new Handler(Looper.getMainLooper());

    public static final long b() {
        return System.currentTimeMillis();
    }

    public static final Object c(long j10, final p012ab.a aVar) {
        Runnable runnable = new Runnable() { // from class: T.a
            @Override // java.lang.Runnable
            public final void run() {
                b.d(aVar);
            }
        };
        f16441a.postDelayed(runnable, j10);
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(p012ab.a aVar) {
        aVar.invoke();
    }

    public static final void e(Object obj) {
        if ((obj instanceof Runnable ? (Runnable) obj : null) == null) {
            return;
        }
        f16441a.removeCallbacks((Runnable) obj);
    }
}
