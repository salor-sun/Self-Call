package G1;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class J implements InterfaceC0887i {
    protected J() {
    }

    @Override // G1.InterfaceC0887i
    public long a() {
        return System.nanoTime();
    }

    @Override // G1.InterfaceC0887i
    public long b() {
        return System.currentTimeMillis();
    }

    @Override // G1.InterfaceC0887i
    public long c() {
        return SystemClock.uptimeMillis();
    }

    @Override // G1.InterfaceC0887i
    public r d(Looper looper, Handler.Callback callback) {
        return new K(new Handler(looper, callback));
    }

    @Override // G1.InterfaceC0887i
    public long e() {
        return SystemClock.elapsedRealtime();
    }

    @Override // G1.InterfaceC0887i
    public void f() {
    }
}
