package B4;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f1248a;

    /* JADX INFO: renamed from: B4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0019a {
        void a();
    }

    public static synchronized a b() {
        try {
            if (f1248a == null) {
                f1248a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1248a;
    }

    static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public abstract void a(InterfaceC0019a interfaceC0019a);

    public abstract void d(InterfaceC0019a interfaceC0019a);
}
