package p104h4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class i extends e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static i f37100r;

    private i() {
        super(new Handler(Looper.getMainLooper()));
    }

    public static i z() {
        if (f37100r == null) {
            f37100r = new i();
        }
        return f37100r;
    }

    @Override // p104h4.e, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (b()) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }
}
