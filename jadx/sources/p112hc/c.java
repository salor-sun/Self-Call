package p112hc;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f37328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f37329d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Lock lock, Runnable runnable, Function1 function1) {
        super(lock);
        n.g(lock, "lock");
        n.g(runnable, "checkCancelled");
        n.g(function1, "interruptedExceptionHandler");
        this.f37328c = runnable;
        this.f37329d = function1;
    }

    @Override // p112hc.d, p112hc.k
    public void lock() {
        while (!a().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.f37328c.run();
            } catch (InterruptedException e10) {
                this.f37329d.c(e10);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Runnable runnable, Function1 function1) {
        this(new ReentrantLock(), runnable, function1);
        n.g(runnable, "checkCancelled");
        n.g(function1, "interruptedExceptionHandler");
    }
}
