package p219p7;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;
import p177m7.C2661a;

/* JADX INFO: renamed from: p7.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2801h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f41320a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f41321b = 9;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static d0 f41322c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static HandlerThread f41323d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Executor f41324e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f41325f = false;

    public static AbstractC2801h a(Context context) {
        synchronized (f41320a) {
            try {
                if (f41322c == null) {
                    f41322c = new d0(context.getApplicationContext(), f41325f ? b().getLooper() : context.getMainLooper(), f41324e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f41322c;
    }

    public static HandlerThread b() {
        synchronized (f41320a) {
            try {
                HandlerThread handlerThread = f41323d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f41321b);
                f41323d = handlerThread2;
                handlerThread2.start();
                return f41323d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract C2661a c(a0 a0Var, ServiceConnection serviceConnection, String str, Executor executor);

    public final void d(String str, String str2, int i10, ServiceConnection serviceConnection, String str3, boolean z10) {
        e(new a0(str, str2, 4225, z10), serviceConnection, str3);
    }

    protected abstract void e(a0 a0Var, ServiceConnection serviceConnection, String str);
}
