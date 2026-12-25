package p133j5;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class B implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f38040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f38041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicInteger f38042d;

    public B(int i10, String str, boolean z10) {
        n.g(str, "prefix");
        this.f38039a = i10;
        this.f38040b = str;
        this.f38041c = z10;
        this.f38042d = new AtomicInteger(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(B b10, Runnable runnable) {
        n.g(b10, "this$0");
        n.g(runnable, "$runnable");
        try {
            Process.setThreadPriority(b10.f38039a);
        } catch (Throwable unused) {
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        String str;
        n.g(runnable, "runnable");
        Runnable runnable2 = new Runnable() { // from class: j5.A
            @Override // java.lang.Runnable
            public final void run() {
                B.b(this.f38037q, runnable);
            }
        };
        if (this.f38041c) {
            str = this.f38040b + "-" + this.f38042d.getAndIncrement();
        } else {
            str = this.f38040b;
        }
        return new Thread(runnable2, str);
    }
}
