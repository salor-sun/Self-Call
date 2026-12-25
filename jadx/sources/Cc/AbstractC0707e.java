package Cc;

import java.util.Collection;
import java.util.ServiceLoader;

/* JADX INFO: renamed from: Cc.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0707e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Collection f2621a = p294uc.l.R(p294uc.l.g(ServiceLoader.load(p336xc.K.class, p336xc.K.class.getClassLoader()).iterator()));

    public static final Collection a() {
        return f2621a;
    }

    public static final void b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
